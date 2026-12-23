package com.ganbaront.wechatlive.core.data.usecase

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import com.ganbaront.wechatlive.core.data.repository.AddFriendRepository
import com.ganbaront.wechatlive.core.qrcode.QRCodeFormat
import com.ganbaront.wechatlive.core.qrcode.QRCodeResult
import com.ganbaront.wechatlive.core.qrcode.QRCodeType
import javax.inject.Inject
import javax.inject.Singleton

/**
 * 二维码相关用例
 */
@Singleton
class QRCodeUseCase @Inject constructor(
    private val addFriendRepository: AddFriendRepository
) {
    suspend fun generateMyQRCode(): Result<String> = withContext(Dispatchers.IO) {
        runCatching {
            val beaconBase64 = addFriendRepository.generateMyQRCode()
            QRCodeFormat.generateAddFriendQRCode(beaconBase64)
        }
    }

    suspend fun handleScannedQRCode(qrContent: String): QRCodeResult =
        when (val type = QRCodeFormat.parseQRCode(qrContent)) {
            is QRCodeType.AddFriend -> {
                addFriendRepository.handleScannedQRCode(type.beaconBase64).fold(
                    onSuccess = { contact -> QRCodeResult.AddFriend(contact.id) },
                    onFailure = { e -> QRCodeResult.Error(e.message ?: "添加失败") }
                )
            }

            is QRCodeType.JoinGroup -> QRCodeResult.JoinGroup(type.groupId)
            is QRCodeType.WebUrl -> QRCodeResult.OpenUrl(type.url)
            is QRCodeType.PlainText -> QRCodeResult.ShowText(type.text)
        }
}
