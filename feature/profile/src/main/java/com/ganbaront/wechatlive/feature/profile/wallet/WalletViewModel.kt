package com.ganbaront.wechatlive.feature.profile.wallet

import android.content.Context
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.serialization.json.Json
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class LocalWalletStore @Inject constructor(@ApplicationContext context: Context) {
    private val preferences = context.getSharedPreferences("local_demo_wallet", Context.MODE_PRIVATE)
    private val json = Json { ignoreUnknownKeys = true }
    private val mutableState = MutableStateFlow(
        preferences.getString("ledger", null)?.let { json.decodeFromString<WalletState>(it) } ?: WalletState()
    )
    val state = mutableState.asStateFlow()

    @Synchronized
    fun update(change: (WalletState, String, Long) -> WalletState) {
        val updated = change(mutableState.value, UUID.randomUUID().toString(), System.currentTimeMillis())
        preferences.edit().putString("ledger", json.encodeToString(WalletState.serializer(), updated)).apply()
        mutableState.value = updated
    }
}

@HiltViewModel
internal class WalletViewModel @Inject constructor(private val store: LocalWalletStore) : ViewModel() {
    val state = store.state

    fun setBalance(amount: String): String? = attempt {
        val cents = parseWalletAmount(amount)
        store.update { state, id, time -> WalletLedger.setBalance(state, cents, id, time) }
    }

    fun adjustBalance(amount: String, increase: Boolean): String? = attempt {
        val cents = parseWalletAmount(amount)
        require(cents > 0) { "金额必须大于零" }
        store.update { state, id, time ->
            val balance = if (increase) state.balance + cents else state.balance - cents
            WalletLedger.setBalance(state, balance, id, time)
        }
    }

    fun moveFund(amount: String, intoFund: Boolean): String? = attempt {
        val cents = parseWalletAmount(amount)
        store.update { state, id, time -> WalletLedger.moveFund(state, cents, intoFund, id, time) }
    }

    fun setFundBalance(amount: String): String? = attempt {
        val cents = parseWalletAmount(amount)
        store.update { state, id, time -> WalletLedger.setFundBalance(state, cents, id, time) }
    }

    fun refreshInterest() {
        store.update { state, _, time -> WalletLedger.accrueInterest(state, time / 86_400_000) }
    }

    fun record(kind: WalletKind, amount: String, counterparty: String): String? = attempt {
        val cents = parseWalletAmount(amount)
        store.update { state, id, time -> WalletLedger.record(state, kind, cents, counterparty, id, time) }
    }

    fun claim(id: String): String? = attempt {
        store.update { state, _, _ -> WalletLedger.claim(state, id) }
    }

    private inline fun attempt(action: () -> Unit): String? = try {
        action()
        null
    } catch (error: IllegalArgumentException) {
        error.message ?: "操作失败"
    }
}
