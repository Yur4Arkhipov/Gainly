package com.jacqulin.gainly.feature.onboarding.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jacqulin.gainly.core.designsystem.theme.GainlyTheme
import com.jacqulin.gainly.core.designsystem.theme.PrimaryBlue
import com.jacqulin.gainly.core.designsystem.theme.type.LocalCustomOnboardingTypography

@Composable
fun OnboardingItem(
    onboardingModel: OnboardingModel,
    wave: OnboardingWaveShape
) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
                .background(
                    color = PrimaryBlue,
                    shape = wave
                )
        )

        Image(
            painter = painterResource(id = onboardingModel.image),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .height(380.dp)
                .align(Alignment.TopCenter)
                .padding(top = 100.dp)
        )

        Column(
            modifier = Modifier
                .align(Alignment.TopStart)
                .fillMaxWidth()
                .padding(
                    start = 20.dp,
                    end = 20.dp,
                    top = 400.dp
                )
        ) {
            Text(
                text = onboardingModel.title,
                style = LocalCustomOnboardingTypography.current.onboardingTitle
            )

            Spacer(modifier = Modifier.height(10.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = Color(0xFFEEEEEE),
                        shape = RoundedCornerShape(12.dp)
                    )
                    .padding(12.dp)
            ) {
                Text(
                    text = onboardingModel.description,
                    style = LocalCustomOnboardingTypography.current.onboardingDescription
                )
            }
        }
    }
}

@Preview(
    name = "First onboarding screen",
    showBackground = true
)
@Composable
fun OnboardingFirstItemPreview() {
    GainlyTheme {
        OnboardingItem(
            onboardingModel = OnboardingModel.FirstPage,
            wave = onboardingWaves[0]
        )
    }
}

@Preview(
    name = "Second onboarding screen",
    showBackground = true
)
@Composable
fun OnboardingSecondItemPreview() {
    GainlyTheme {
        OnboardingItem(
            onboardingModel = OnboardingModel.SecondPage,
            wave = onboardingWaves[1]
        )
    }
}
