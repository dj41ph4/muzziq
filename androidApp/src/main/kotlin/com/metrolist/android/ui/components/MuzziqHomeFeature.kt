package com.metrolist.android.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.MotionDurationScale
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.metrolist.shared.generated.resources.Res
import com.metrolist.shared.generated.resources.play
import com.metrolist.shared.model.SongItem
import com.metrolist.shared.state.SongMetadataState
import com.metrolist.shared.ui.components.images.AsyncImage
import com.metrolist.shared.ui.icons.MetrolistIcons
import org.jetbrains.compose.resources.stringResource
import kotlin.math.absoluteValue

@Composable
internal fun MuzziqHomeFeature(
    songs: List<SongItem>,
    onPlay: (SongItem) -> Unit,
    modifier: Modifier = Modifier,
) {
    val pagerState = rememberPagerState(pageCount = { songs.size })
    val motionScale = rememberCoroutineScope().coroutineContext[MotionDurationScale]?.scaleFactor ?: 1f
    val colors = MaterialTheme.colorScheme
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 16.dp),
            pageSpacing = 10.dp,
            key = { songs[it].id },
        ) { page ->
            val song = songs[page]
            FeaturedSongCard(
                song = song,
                onPlay = { onPlay(song) },
                artworkModifier =
                    Modifier.graphicsLayer {
                        if (motionScale > 0f) {
                            val distance = pagerState.getOffsetDistanceInPages(page).coerceIn(-1f, 1f)
                            translationX = distance * size.width * 0.045f
                            scaleX = 1f + distance.absoluteValue * 0.1f
                            scaleY = scaleX
                        }
                    },
            )
        }
        if (songs.size > 1) {
            Row(
                modifier = Modifier.padding(top = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(7.dp),
            ) {
                repeat(songs.size) { page ->
                    val active = page == pagerState.currentPage
                    val color by animateColorAsState(
                        if (active) colors.primary else colors.onSurfaceVariant.copy(alpha = 0.4f),
                        tween(160),
                        label = "featureDot",
                    )
                    Box(Modifier.size(6.dp).background(color, CircleShape))
                }
            }
        }
    }
}

@Composable
private fun FeaturedSongCard(
    song: SongItem,
    onPlay: () -> Unit,
    artworkModifier: Modifier,
) {
    val displaySong = SongMetadataState.apply(song)
    val colors = MaterialTheme.colorScheme
    val shape = RoundedCornerShape(24.dp)
    val backdrop = Color(0xFF13151B)
    val artist = displaySong.artists.joinToString { it.name }
    val playInteraction = remember { MutableInteractionSource() }
    val pressed by playInteraction.collectIsPressedAsState()
    val playScale =
        animateFloatAsState(
            if (pressed) 0.97f else 1f,
            tween(120, easing = CubicBezierEasing(0.23f, 1f, 0.32f, 1f)),
            label = "featurePlayPress",
        )
    Box(
        modifier =
            Modifier
                .fillMaxWidth()
                .clip(shape)
                .background(backdrop)
                .border(1.dp, Color.White.copy(alpha = 0.12f), shape),
    ) {
        AsyncImage(
            url = displaySong.thumbnail,
            alignment = Alignment.TopCenter,
            modifier = Modifier.matchParentSize().then(artworkModifier),
        )
        Box(
            Modifier.matchParentSize().background(
                Brush.verticalGradient(
                    0f to Color(0xFF382A61).copy(alpha = 0.16f),
                    0.32f to backdrop.copy(alpha = 0.38f),
                    0.58f to backdrop.copy(alpha = 0.92f),
                    1f to backdrop,
                ),
            ),
        )
        Column(
            modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 96.dp, bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = displaySong.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color(0xFFF5F2EB),
                minLines = 2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            if (artist.isNotEmpty()) {
                Text(
                    text = artist,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFFD8D1E6),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            Button(
                onClick = onPlay,
                modifier =
                    Modifier.padding(top = 4.dp).graphicsLayer {
                        scaleX = playScale.value
                        scaleY = playScale.value
                    },
                shape = RoundedCornerShape(14.dp),
                interactionSource = playInteraction,
                colors = ButtonDefaults.buttonColors(containerColor = colors.primary, contentColor = colors.onPrimary),
            ) {
                Icon(MetrolistIcons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.padding(end = 4.dp))
                Text(stringResource(Res.string.play))
            }
        }
    }
}
