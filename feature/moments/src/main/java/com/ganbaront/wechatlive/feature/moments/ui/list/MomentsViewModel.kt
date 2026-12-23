package com.ganbaront.wechatlive.feature.moments.ui.list

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import com.ganbaront.wechatlive.core.data.repository.ProfileRepository
import com.ganbaront.wechatlive.feature.moments.data.MomentsLanSync
import com.ganbaront.wechatlive.feature.moments.data.MomentsRepository
import javax.inject.Inject

@HiltViewModel
class MomentsViewModel @Inject constructor(
    private val repository: MomentsRepository,
    profileRepository: ProfileRepository,
    lanSync: MomentsLanSync
) : ViewModel() {
    val state = repository.state
    val profile = profileRepository.requireProfile()

    init {
        lanSync.start()
    }

    fun toggleLike(id: String) = repository.toggleLike(id)
    fun comment(id: String, text: String) = repository.comment(id, text)
    fun delete(id: String) = repository.delete(id)
    fun setCover(uri: Uri) = repository.setCover(uri)
    fun setCoverFromUrl(url: String, onComplete: (Boolean) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val success = repository.setCoverFromUrl(url)
            withContext(Dispatchers.Main) {
                onComplete(success)
            }
        }
    }
}
