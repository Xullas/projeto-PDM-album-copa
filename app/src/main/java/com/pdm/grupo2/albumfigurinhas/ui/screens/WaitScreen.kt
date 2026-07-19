package com.pdm.grupo2.albumfigurinhas.ui.screens

import android.annotation.SuppressLint
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.pdm.grupo2.albumfigurinhas.R
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun WaitScreen(
    onLoadingComplete: () -> Unit,
    modifier: Modifier = Modifier
) {
    val configuration = LocalConfiguration.current
    val isTablet = configuration.screenWidthDp >= 600

    val ballSize = if (isTablet) 180.dp else 100.dp

    val bounceStart = if (isTablet) -350f else -200f
    val bounceEnd = if (isTablet) 800f else 500f

    LaunchedEffect(Unit) {
        delay(1500.milliseconds)
        onLoadingComplete()
    }

    val infiniteTransition = rememberInfiniteTransition(label = "BallBounce")
    val bounceTranslationY by infiniteTransition.animateFloat(
        initialValue = bounceStart,
        targetValue = bounceEnd,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 600, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "VerticalMovement"
    )

    val bolaFrames = remember {
        listOf(
            R.drawable.bola_rotacao_1,
            R.drawable.bola_rotacao_2,
            R.drawable.bola_rotacao_3,
            R.drawable.bola_rotacao_4,
            R.drawable.bola_rotacao_5,
            R.drawable.bola_rotacao_6,
            R.drawable.bola_rotacao_7
        )
    }

    val frameValue by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 7f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 600),
            repeatMode = RepeatMode.Restart
        ),
        label = "BallRotationFrame"
    )

    val currentBallDrawable = remember(frameValue) {
        val index = frameValue.toInt().coerceIn(0, bolaFrames.lastIndex)
        bolaFrames[index]
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF6B1D2F)),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.bkg_espera),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .scale(1.15f),
            contentScale = ContentScale.Crop
        )

        Image(
            painter = painterResource(id = currentBallDrawable),
            contentDescription = "Bola da Copa girando e quicando",
            modifier = Modifier
                .size(ballSize)
                .graphicsLayer {
                    translationY = bounceTranslationY
                }
        )
    }
}