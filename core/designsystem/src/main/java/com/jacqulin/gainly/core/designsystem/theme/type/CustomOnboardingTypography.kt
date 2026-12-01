package com.jacqulin.gainly.core.designsystem.theme.type

import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.jacqulin.gainly.core.designsystem.theme.GainlyFontFamily
import com.jacqulin.gainly.core.designsystem.theme.OnboardingDescriptionTextColor
import com.jacqulin.gainly.core.designsystem.theme.OnboardingTitleTextColor

data class CustomOnboardingTypography(
    val onboardingTitle: TextStyle,
    val onboardingDescription: TextStyle,
)

val LocalCustomOnboardingTypography = staticCompositionLocalOf {
    CustomOnboardingTypography(
        onboardingTitle = TextStyle(
            fontFamily = GainlyFontFamily,
            fontWeight = FontWeight.W700,
            color = OnboardingTitleTextColor,
            fontSize = 24.sp,
        ),
        onboardingDescription = TextStyle(
            fontFamily = GainlyFontFamily,
            fontWeight = FontWeight.W400,
            color = OnboardingDescriptionTextColor,
            fontSize = 14.sp,
            lineHeight = 18.sp,
        ),
    )
}
