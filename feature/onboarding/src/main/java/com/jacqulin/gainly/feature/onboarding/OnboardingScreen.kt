package com.jacqulin.gainly.feature.onboarding

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview
import com.jacqulin.gainly.core.designsystem.theme.GainlyTheme

@Composable
fun OnboardingScreen(
    onFinish: () -> Unit,
) {
    var showPager by remember { mutableStateOf(false) }

    if (!showPager) {
        OnboardingStartScreen(
            onClick = { showPager = true }
        )
    } else {
        OnboardingPager(
            onFinish = onFinish
        )
    }
}

@Preview(
    showBackground = true
)
@Composable
fun OnboardingScreenPreview() {
    GainlyTheme {
        OnboardingScreen(
            onFinish = { }
        )
    }
}
