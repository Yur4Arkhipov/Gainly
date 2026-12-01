package com.jacqulin.gainly.core.util.auth.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.jacqulin.gainly.core.designsystem.theme.GainlyTheme
import com.jacqulin.gainly.core.designsystem.theme.White
import com.jacqulin.gainly.core.designsystem.theme.authGradientButton
import com.jacqulin.gainly.core.designsystem.theme.type.LocalCustomAuthTypography

@Composable
fun GradientButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false
) {
    val colors = MaterialTheme.colorScheme.authGradientButton()
    val colorsAlpha = MaterialTheme.colorScheme.authGradientButton(alpha = 0.4f)

    val transition = rememberInfiniteTransition(label = "buttonGradient")

    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 6000,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "gradientProgress"
    )

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(24.dp))
            .drawBehind {
                if (isLoading) {
                    val offset = progress * size.width

                    drawRect(
                        brush = Brush.linearGradient(
                            colors = listOf(
                                colors[0],
                                colors[1],
                                colors[0]
                            ),
                            start = Offset(-size.width + offset, 0f),
                            end = Offset(offset, size.height)
                        )
                    )
                } else {
                    drawRect(
                        brush = Brush.linearGradient(
                            colors = if (enabled) {
                                colors
                            } else {
                                colorsAlpha
                            }
                        )
                    )
                }
            }
            .clickable(
                enabled = enabled && !isLoading,
                onClick = onClick
            )
            .padding(vertical = 12.dp, horizontal = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = if (isLoading) "Signing in..." else text,
            color = White.copy(
                alpha = if (enabled && !isLoading) 1f else 0.7f
            ),
            style = LocalCustomAuthTypography.current.button
        )
    }
}

@Preview(showBackground = true)
@Composable
fun GradientButtonPreview() {
    GainlyTheme {
        GradientButton(
            text = "Зарегистрироваться",
            onClick = {  }
        )
    }
}
