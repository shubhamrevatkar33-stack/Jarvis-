
package com.shubhamrevatkar.jarvis

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.math.cos
import kotlin.math.sin

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                JarvisHome()
            }
        }
    }
}

@Composable
fun JarvisHome() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF050B16),
                        Color(0xFF101B2B),
                        Color(0xFF03060D)
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                "J.A.R.V.I.S.",
                color = Color(0xFFFFB547),
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(
                "PERSONAL AI ASSISTANT",
                color = Color(0xFF8FAFCB),
                fontSize = 12.sp,
                letterSpacing = 3.sp
            )

            Spacer(Modifier.height(45.dp))

            HologramCore()

            Spacer(Modifier.height(35.dp))

            Text(
                "SYSTEM INITIALIZED",
                color = Color(0xFFFFB547),
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(10.dp))

            Text(
                "AI ENGINE: WAITING",
                color = Color(0xFF65D9FF),
                fontSize = 13.sp
            )

            Text(
                "VOICE ENGINE: NOT CONNECTED",
                color = Color.LightGray,
                fontSize = 12.sp
            )

            Spacer(Modifier.height(35.dp))

            Surface(
                color = Color(0xFF14273A),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "AWAITING YOUR COMMAND",
                        color = Color(0xFFFFC36A),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        "Hey Jarvis, I am ready.",
                        color = Color.White,
                        fontSize = 14.sp
                    )
                }
            }

            Spacer(Modifier.height(35.dp))

            Text(
                "DEVELOPED BY",
                color = Color.Gray,
                fontSize = 10.sp,
                letterSpacing = 2.sp
            )

            Text(
                "SHUBHAM REVATKAR",
                color = Color(0xFFFFB547),
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun HologramCore() {
    val transition = rememberInfiniteTransition(label = "hologram")

    val rotation by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 12000,
                easing = LinearEasing
            )
        ),
        label = "rotation"
    )

    val pulse by transition.animateFloat(
        initialValue = 0.75f,
        targetValue = 1.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    Box(
        modifier = Modifier.size(250.dp),
        contentAlignment = Alignment.Center
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .graphicsLayer {
                    rotationZ = rotation
                }
        ) {
            val cx = size.width / 2
            val cy = size.height / 2
            val radius = size.width * 0.43f

            drawCircle(
                color = Color(0xFFFFA629),
                radius = radius,
                style = Stroke(width = 2.dp.toPx())
            )

            drawCircle(
                color = Color(0xFF29CFFF),
                radius = radius * 0.78f,
                style = Stroke(width = 1.5.dp.toPx())
            )

            drawCircle(
                color = Color(0xFFFFC56C),
                radius = radius * 0.55f,
                style = Stroke(width = 2.dp.toPx())
            )

            for (i in 0 until 48) {
                val angle = Math.toRadians(i * 7.5)
                val r1 = radius * 0.85f
                val r2 = if (i % 4 == 0) {
                    radius * 1.02f
                } else {
                    radius * 0.94f
                }

                drawLine(
                    color = Color(0xFFFFB547),
                    start = androidx.compose.ui.geometry.Offset(
                        cx + cos(angle).toFloat() * r1,
                        cy + sin(angle).toFloat() * r1
                    ),
                    end = androidx.compose.ui.geometry.Offset(
                        cx + cos(angle).toFloat() * r2,
                        cy + sin(angle).toFloat() * r2
                    ),
                    strokeWidth = 2.dp.toPx()
                )
            }
        }

        Canvas(
            modifier = Modifier.size(105.dp)
        ) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFFFFF1C4),
                        Color(0xFFFFA629),
                        Color(0xFFB84A00),
                        Color.Transparent
                    )
                ),
                radius = size.minDimension * 0.48f * pulse
            )
        }
    }
}
