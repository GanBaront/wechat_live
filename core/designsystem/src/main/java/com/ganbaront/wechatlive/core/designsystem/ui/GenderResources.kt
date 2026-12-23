package com.ganbaront.wechatlive.core.designsystem.ui

import androidx.annotation.StringRes
import com.ganbaront.wechatlive.core.designsystem.R
import com.ganbaront.wechatlive.core.model.Gender

@get:StringRes
val Gender.labelRes: Int
    get() = when (this) {
        Gender.Male -> R.string.gender_male
        Gender.Female -> R.string.gender_female
    }

@get:StringRes
val Gender.pronounRes: Int
    get() = when (this) {
        Gender.Male -> R.string.gender_male_pronoun
        Gender.Female -> R.string.gender_female_pronoun
    }

val Gender?.safePronounRes: Int
    get() = (this ?: Gender.Male).pronounRes
