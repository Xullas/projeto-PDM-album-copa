package com.pdm.grupo2.albumfigurinhas.ui.components

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.pdm.grupo2.albumfigurinhas.R
import com.pdm.grupo2.albumfigurinhas.data.models.Coach
import com.pdm.grupo2.albumfigurinhas.data.models.Player
import com.pdm.grupo2.albumfigurinhas.data.models.Sticker
import com.pdm.grupo2.albumfigurinhas.data.models.TeamInfo

@SuppressLint("ConfigurationScreenWidthHeight")
@Composable
fun StickerSlot(
    sticker: Sticker,
    onStickerClick: (Sticker) -> Unit,
    badgeColor: Color,
    modifier: Modifier = Modifier
) {

    val configuration = LocalConfiguration.current
    val isTablet = configuration.screenWidthDp >= 600

    val badgeSize = if (isTablet) 66.dp else 40.dp
    val badgeOffset = if (isTablet) 6.dp else 4.dp

    val hasBadge = when (sticker) {
        is Player -> sticker.isStarPlayer
        is Coach -> sticker.isStarPlayer
        else -> false
    }

    val finalBadgeRes = when (sticker) {
        is Coach -> if (sticker.badgeRes != null && sticker.badgeRes > 0) sticker.badgeRes else R.drawable.ic_badge_tecnico
        is Player -> if (sticker.badgeRes != null && sticker.badgeRes > 0) sticker.badgeRes else {
            if (sticker.positionTag == "GOL") R.drawable.ic_badge_goleiro else R.drawable.ic_badge_jogador
        }
        else -> null
    }

    val isHorizontal = when (sticker) {
        is TeamInfo -> sticker.isHorizontal
        else -> false
    }

    Column(
        modifier = modifier.padding(4.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(badgeColor, RoundedCornerShape(4.dp))
                .padding(vertical = 4.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = sticker.positionTag,
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                style = TextStyle(
                    shadow = Shadow(
                        color = Color.Black.copy(alpha = 0.8f),
                        offset = Offset(2f, 2f),
                        blurRadius = 4f
                    )
                )
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Box(contentAlignment = Alignment.TopEnd) {

            AsyncImage(
                model = sticker.imageUrl,
                contentDescription = sticker.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(if (isHorizontal) 1.38f else 0.72f)
                    .clip(RoundedCornerShape(8.dp))
                    .clickable { onStickerClick(sticker) },
                contentScale = ContentScale.Crop
            )

            if (hasBadge && finalBadgeRes != null && finalBadgeRes > 0) {
                Image(
                    painter = painterResource(id = finalBadgeRes),
                    contentDescription = "Destaque",
                    modifier = Modifier
                        .size(badgeSize)
                        .offset(x = badgeOffset, y = -badgeOffset)
                )
            }
        }
    }
}