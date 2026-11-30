package com.jacqulin.gainly.feature.onboarding.components

import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

class OnboardingWaveShape(
    private val rightY: Float,
    private val centerY: Float,
    private val leftY: Float
) : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val path = Path().apply {
            moveTo(0f, 0f)
            lineTo(size.width, 0f)
            lineTo(size.width, size.height * rightY)

            cubicTo(
                size.width * 0.85f, size.height * 0.55f,
                size.width * 0.70f, size.height * 0.85f,
                size.width * 0.50f, size.height * centerY
            )

            cubicTo(
                size.width * 0.30f, size.height * 0.75f,
                size.width * 0.15f, size.height * 0.55f,
                0f, size.height * leftY
            )

            close()
        }

        return Outline.Generic(path)
    }
}

val onboardingWaves = listOf(
    OnboardingWaveShape(
        rightY = 0.35f,
        centerY = 0.80f,
        leftY = 0.40f
    ),
    OnboardingWaveShape(
        rightY = 0.55f,
        centerY = 0.65f,
        leftY = 0.25f
    ),
    OnboardingWaveShape(
        rightY = 0.30f,
        centerY = 0.85f,
        leftY = 0.55f
    ),
    OnboardingWaveShape(
        rightY = 0.45f,
        centerY = 0.45f,
        leftY = 0.30f
    )
)
