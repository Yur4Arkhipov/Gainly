package com.jacqulin.gainly.feature.onboarding.components

import androidx.annotation.DrawableRes
import com.jacqulin.gainly.core.designsystem.R

sealed class OnboardingModel(
    @DrawableRes val image: Int,
    val title: String,
    val description: String
) {

    data object FirstPage : OnboardingModel(
        image = R.drawable.image_pager_1,
        title = "Записывай тренировки",
        description = "Создавай тренировки, добавляй упражнения, фиксируй подходы и результаты. " +
                "Всё самое важное о твоих занятиях — в одном месте."
    )

    data object SecondPage : OnboardingModel(
        image = R.drawable.image_pager_2,
        title = "Отслеживай прогресс",
        description = "Сохраняй историю тренировок, возвращайся к прошлым результатам и наблюдай, " +
                "как меняется твоя сила со временем."
    )

    data object ThirdPage : OnboardingModel(
        image = R.drawable.image_pager_3,
        title = "Бросай вызов друзьям",
        description = "Добавляй друзей, участвуйте в челленджах и мотивируйте друг друга не " +
                "останавливаться на достигнутом."
    )

    data object FourthPage : OnboardingModel(
        image = R.drawable.image_pager_4,
        title = "Становись сильнее",
        description = "Каждая тренировка — это шаг вперед. Создавай собственную историю " +
                "достижений и работай над собой день за днем."
    )
}
