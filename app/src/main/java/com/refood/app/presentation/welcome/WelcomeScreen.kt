package com.refood.app.presentation.welcome

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.refood.app.R
import com.refood.app.presentation.theme.PrimaryRed
import com.refood.app.presentation.theme.ReFoodTheme
import kotlinx.coroutines.delay

@Composable
fun WelcomeScreen(
    onTimeout: () -> Unit
) {
    val infiniteTransition = rememberInfiniteTransition(label = "background")
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.15f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "alpha"
    )

    var logoScale by remember { mutableStateOf(0f) }
    var textAlpha by remember { mutableStateOf(0f) }
    var screenAlpha by remember { mutableStateOf(1f) }

    LaunchedEffect(Unit) {
        logoScale = 1f
        delay(300)
        textAlpha = 1f
        delay(1900)
        screenAlpha = 0f
        delay(350)
        onTimeout()
    }

    val animatedLogoScale by animateFloatAsState(
        targetValue = logoScale,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "logoScale"
    )

    val animatedTextAlpha by animateFloatAsState(
        targetValue = textAlpha,
        animationSpec = tween(800, easing = LinearEasing),
        label = "textAlpha"
    )

    val animatedScreenAlpha by animateFloatAsState(
        targetValue = screenAlpha,
        animationSpec = tween(400, easing = FastOutSlowInEasing),
        label = "screenAlpha"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .alpha(animatedScreenAlpha)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFFFFBFB),
                        Color(0xFFFFF5F5),
                        Color(0xFFFFFBFB)
                    )
                )
            )
    ) {
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = null,
            modifier = Modifier
                .size(220.dp)
                .align(Alignment.TopStart)
                .offset(x = (-40).dp, y = (-40).dp)
                .alpha(alpha)
        )

        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = null,
            modifier = Modifier
                .size(200.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 50.dp, y = 50.dp)
                .alpha(alpha)
        )

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 40.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = "Logo ReFood",
                modifier = Modifier
                    .size(140.dp)
                    .scale(animatedLogoScale)
            )

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "ReFood",
                color = PrimaryRed,
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 2.sp,
                modifier = Modifier.alpha(animatedTextAlpha)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Conectando personas,\ncompartiendo recursos",
                color = Color(0xFF5D4037),
                fontSize = 17.sp,
                fontWeight = FontWeight.Normal,
                textAlign = TextAlign.Center,
                lineHeight = 24.sp,
                modifier = Modifier
                    .padding(horizontal = 20.dp)
                    .alpha(animatedTextAlpha)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun WelcomeScreenPreview() {
    ReFoodTheme {
        WelcomeScreen(onTimeout = {})
    }
}