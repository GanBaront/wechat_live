package com.ganbaront.wechatlive.feature.profile.wallet

import kotlinx.serialization.Serializable

internal const val MAX_WALLET_CENTS = 999_999_999L

@Serializable
internal enum class WalletKind {
    ADJUSTMENT, TRANSFER_OUT, TRANSFER_IN, RED_PACKET_OUT, RED_PACKET_IN, FUND_IN, FUND_OUT, FUND_ADJUSTMENT, FUND_INTEREST
}

@Serializable
internal data class WalletEntry(
    val id: String,
    val kind: WalletKind,
    val amount: Long,
    val counterparty: String,
    val timestamp: Long,
    val claimed: Boolean = true
)

@Serializable
internal data class WalletState(
    val balance: Long = 0,
    val entries: List<WalletEntry> = emptyList(),
    val fundBalance: Long = 0,
    val fundDay: Long = 0,
    val interestRemainder: Long = 0,
    val totalInterest: Long = 0,
    val yesterdayInterest: Long = 0
)

internal fun parseWalletAmount(input: String): Long {
    val value = input.trim()
    require(Regex("""[0-9]{1,7}(\.[0-9]{1,2})?""").matches(value)) {
        "请输入有效金额，最多保留两位小数"
    }
    val parts = value.split('.')
    return parts[0].toLong() * 100 + (parts.getOrNull(1) ?: "").padEnd(2, '0').toLong()
}

internal object WalletLedger {
    fun setBalance(state: WalletState, balance: Long, id: String, timestamp: Long): WalletState {
        require(balance in 0..MAX_WALLET_CENTS) { "余额超出范围" }
        require(balance != state.balance) { "余额未变化" }
        val entry = WalletEntry(id, WalletKind.ADJUSTMENT, balance - state.balance, "", timestamp)
        return state.copy(balance = balance, entries = listOf(entry) + state.entries)
    }

    fun moveFund(state: WalletState, amount: Long, intoFund: Boolean, id: String, timestamp: Long): WalletState {
        require(amount in 1..MAX_WALLET_CENTS) { "请输入有效金额" }
        val day = timestamp / 86_400_000
        val current = accrueInterest(state, day)
        val source = if (intoFund) current.balance else current.fundBalance
        val target = if (intoFund) current.fundBalance else current.balance
        require(source >= amount) { "余额不足" }
        require(target + amount <= MAX_WALLET_CENTS) { "余额超出范围" }
        val delta = if (intoFund) amount else -amount
        val entry = WalletEntry(id, if (intoFund) WalletKind.FUND_IN else WalletKind.FUND_OUT,
            amount, "", timestamp)
        return current.copy(balance = current.balance - delta, fundBalance = current.fundBalance + delta,
            fundDay = day, entries = listOf(entry) + current.entries)
    }

    fun setFundBalance(state: WalletState, balance: Long, id: String, timestamp: Long): WalletState {
        require(balance in 0..MAX_WALLET_CENTS) { "余额超出范围" }
        val day = timestamp / 86_400_000
        val current = accrueInterest(state, day)
        require(balance != current.fundBalance) { "余额未变化" }
        val entry = WalletEntry(id, WalletKind.FUND_ADJUSTMENT, balance - current.fundBalance, "", timestamp)
        return current.copy(fundBalance = balance, fundDay = day, entries = listOf(entry) + current.entries)
    }

    // Local demonstration rate of 0.87% per year. Carry fractions of a cent forward.
    fun accrueInterest(state: WalletState, day: Long): WalletState {
        if (state.fundDay == 0L) return state.copy(fundDay = day)
        if (day <= state.fundDay) return state
        val days = (day - state.fundDay).coerceAtMost(36_500)
        val numerator = state.fundBalance * 87 * days + state.interestRemainder
        val earned = (numerator / 3_650_000).coerceAtMost(MAX_WALLET_CENTS - state.fundBalance)
        return state.copy(fundBalance = state.fundBalance + earned, fundDay = day,
            interestRemainder = numerator % 3_650_000, totalInterest = state.totalInterest + earned,
            yesterdayInterest = if (days == 1L) earned else 0)
    }

    fun record(
        state: WalletState, kind: WalletKind, amount: Long, counterparty: String,
        id: String, timestamp: Long
    ): WalletState {
        require(amount in 1..MAX_WALLET_CENTS) { "金额必须大于零且在允许范围内" }
        require(counterparty.isNotBlank() && counterparty.trim().length <= 40) { "请输入 1 至 40 字的对方名称" }
        require(kind != WalletKind.ADJUSTMENT) { "请选择交易类型" }
        val balance = when (kind) {
            WalletKind.TRANSFER_OUT, WalletKind.RED_PACKET_OUT -> {
                require(state.balance >= amount) { "模拟余额不足" }
                state.balance - amount
            }
            WalletKind.TRANSFER_IN -> {
                require(state.balance + amount <= MAX_WALLET_CENTS) { "模拟余额超出上限" }
                state.balance + amount
            }
            WalletKind.RED_PACKET_IN -> state.balance
            WalletKind.ADJUSTMENT, WalletKind.FUND_IN, WalletKind.FUND_OUT,
            WalletKind.FUND_ADJUSTMENT, WalletKind.FUND_INTEREST -> error("Unexpected adjustment")
        }
        val entry = WalletEntry(id, kind, amount, counterparty.trim(), timestamp, kind != WalletKind.RED_PACKET_IN)
        return state.copy(balance = balance, entries = listOf(entry) + state.entries)
    }

    fun claim(state: WalletState, id: String): WalletState {
        val entry = state.entries.find { it.id == id }
        require(entry != null && entry.kind == WalletKind.RED_PACKET_IN && !entry.claimed) {
            "红包不存在或已领取"
        }
        require(state.balance + entry.amount <= MAX_WALLET_CENTS) { "模拟余额超出上限" }
        return state.copy(
            balance = state.balance + entry.amount,
            entries = state.entries.map { if (it.id == id) it.copy(claimed = true) else it }
        )
    }
}
