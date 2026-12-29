package com.ganbaront.wechatlive.feature.profile.wallet

import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Assert.assertThrows
import org.junit.Test

class WalletLedgerTest {
    @Test
    fun `fund interest carries fractional cents and preserves wallet balance`() {
        val state = WalletState(balance = 123, fundBalance = 365_000, fundDay = 10)
        val next = WalletLedger.accrueInterest(state, 11)
        assertEquals(8L, next.totalInterest)
        assertEquals(365_008L, next.fundBalance)
        assertEquals(123L, next.balance)
        assertEquals(next, WalletLedger.accrueInterest(next, 11))
        assertTrue(next.interestRemainder > 0)
    }

    @Test
    fun `ordinary wallet transactions preserve fund balance`() {
        val state = WalletState(balance = 1000, fundBalance = 500)
        val sent = WalletLedger.record(state, WalletKind.TRANSFER_OUT, 100, "测试", "a", 1)
        assertEquals(500L, sent.fundBalance)
        val adjusted = WalletLedger.setFundBalance(sent, 750, "b", 1)
        assertEquals(900L, adjusted.balance)
        assertEquals(750L, adjusted.fundBalance)
    }

    @Test
    fun `fund transfers move cents between balances without creating money`() {
        val funded = WalletLedger.setBalance(WalletState(), 1000, "a", 1)
        val invested = WalletLedger.moveFund(funded, 400, true, "b", 2)
        assertEquals(600L, invested.balance)
        assertEquals(400L, invested.fundBalance)
        val returned = WalletLedger.moveFund(invested, 150, false, "c", 3)
        assertEquals(750L, returned.balance)
        assertEquals(250L, returned.fundBalance)
        val adjusted = WalletLedger.setBalance(returned, 800, "d", 4)
        assertEquals(250L, adjusted.fundBalance)
    }

    @Test
    fun `fund transfers reject insufficient funds and invalid amounts`() {
        val state = WalletState(balance = 100, fundBalance = 50)
        assertThrows(IllegalArgumentException::class.java) { WalletLedger.moveFund(state, 101, true, "a", 1) }
        assertThrows(IllegalArgumentException::class.java) { WalletLedger.moveFund(state, 51, false, "b", 2) }
        assertThrows(IllegalArgumentException::class.java) { WalletLedger.moveFund(state, 0, true, "c", 3) }
        assertEquals(100L, state.balance)
        assertEquals(50L, state.fundBalance)
    }

    @Test
    fun `old saved wallets default to zero fund balance`() {
        val state = Json.decodeFromString(WalletState.serializer(), """{"balance":123,"entries":[]}""")
        assertEquals(123L, state.balance)
        assertEquals(0L, state.fundBalance)
    }

    @Test
    fun `amounts use cents and reject invalid input`() {
        assertEquals(123L, parseWalletAmount("1.23"))
        assertEquals(10L, parseWalletAmount("0.1"))
        assertEquals(0L, parseWalletAmount("0"))
        listOf("", "-1", "1.234", "1e3", "999999999999").forEach {
            assertThrows(IllegalArgumentException::class.java) { parseWalletAmount(it) }
        }
    }

    @Test
    fun `transfers and adjustments record actual balance changes`() {
        val funded = WalletLedger.setBalance(WalletState(), 1000, "a", 1)
        val sent = WalletLedger.record(funded, WalletKind.TRANSFER_OUT, 325, "小明", "b", 2)
        val received = WalletLedger.record(sent, WalletKind.TRANSFER_IN, 125, "小红", "c", 3)
        assertEquals(800L, received.balance)
        assertEquals(listOf("c", "b", "a"), received.entries.map { it.id })
        val adjusted = WalletLedger.setBalance(received, 500, "d", 4)
        assertEquals(-300L, adjusted.entries.first().amount)
    }

    @Test
    fun `red packets debit on send and credit only once on claim`() {
        val funded = WalletLedger.setBalance(WalletState(), 500, "a", 1)
        val sent = WalletLedger.record(funded, WalletKind.RED_PACKET_OUT, 200, "小明", "b", 2)
        val incoming = WalletLedger.record(sent, WalletKind.RED_PACKET_IN, 150, "小红", "c", 3)
        assertEquals(300L, incoming.balance)
        assertFalse(incoming.entries.first().claimed)
        val claimed = WalletLedger.claim(incoming, "c")
        assertEquals(450L, claimed.balance)
        assertTrue(claimed.entries.first().claimed)
        assertThrows(IllegalArgumentException::class.java) { WalletLedger.claim(claimed, "c") }
    }

    @Test
    fun `invalid transactions leave the original state intact`() {
        val state = WalletLedger.setBalance(WalletState(), 100, "a", 1)
        assertThrows(IllegalArgumentException::class.java) {
            WalletLedger.record(state, WalletKind.TRANSFER_OUT, 101, "小明", "b", 2)
        }
        assertThrows(IllegalArgumentException::class.java) {
            WalletLedger.record(state, WalletKind.TRANSFER_IN, 0, "小明", "b", 2)
        }
        assertEquals(100L, state.balance)
        assertEquals(1, state.entries.size)
    }

    @Test
    fun `pending packets survive serialization and can be claimed`() {
        val state = WalletLedger.record(WalletState(), WalletKind.RED_PACKET_IN, 120, "小明", "a", 1)
        val encoded = Json.encodeToString(WalletState.serializer(), state)
        val restored = Json.decodeFromString(WalletState.serializer(), encoded)
        assertEquals(state, restored)
        assertEquals(120L, WalletLedger.claim(restored, "a").balance)
    }

    @Test
    fun `credits and claims cannot exceed the balance limit`() {
        val funded = WalletLedger.setBalance(WalletState(), MAX_WALLET_CENTS, "a", 1)
        assertThrows(IllegalArgumentException::class.java) {
            WalletLedger.record(funded, WalletKind.TRANSFER_IN, 1, "小明", "b", 2)
        }
        val pending = WalletLedger.record(funded, WalletKind.RED_PACKET_IN, 1, "小明", "c", 3)
        assertThrows(IllegalArgumentException::class.java) { WalletLedger.claim(pending, "c") }
        assertFalse(pending.entries.first().claimed)
    }
}
