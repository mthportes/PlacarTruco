package com.example.placartruco.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.placartruco.R

@Composable
fun AppBrandIcon(modifier: Modifier = Modifier) {
    val outerShape = RoundedCornerShape(26.dp)
    val innerShape = RoundedCornerShape(20.dp)
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val frameTop = if (isDark) Color.White.copy(alpha = 0.2f) else Color.White.copy(alpha = 0.5f)
    val frameBottom = if (isDark) Color.White.copy(alpha = 0.06f) else Color.White.copy(alpha = 0.22f)

    Box(
        modifier = modifier
            .size(104.dp)
            .shadow(
                elevation = 20.dp,
                shape = outerShape,
                ambientColor = Color.Black.copy(alpha = 0.2f),
                spotColor = Color.Black.copy(alpha = 0.24f),
            )
            .clip(outerShape)
            .background(
                brush = Brush.verticalGradient(listOf(frameTop, frameBottom)),
            )
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color.White.copy(alpha = if (isDark) 0.4f else 0.75f),
                        Color.White.copy(alpha = 0.15f),
                    ),
                ),
                shape = outerShape,
            )
            .padding(6.dp),
    ) {
        Image(
            painter = painterResource(R.drawable.ic_app_logo),
            contentDescription = null,
            modifier = Modifier
                .fillMaxSize()
                .clip(innerShape),
            contentScale = ContentScale.Crop,
        )
    }
}

private fun Color.luminance(): Float = 0.299f * red + 0.587f * green + 0.114f * blue
