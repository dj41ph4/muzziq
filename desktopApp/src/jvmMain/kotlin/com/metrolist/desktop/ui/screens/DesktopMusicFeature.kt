package com.metrolist.desktop.ui.screens

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.metrolist.shared.generated.resources.Res
import com.metrolist.shared.generated.resources.next
import com.metrolist.shared.generated.resources.play
import com.metrolist.shared.generated.resources.previous
import com.metrolist.shared.model.SongItem
import com.metrolist.shared.state.SongMetadataState
import com.metrolist.shared.ui.components.images.AsyncImage
import com.metrolist.shared.ui.icons.MetrolistIcons
import kotlinx.coroutines.launch
import org.jetbrains.compose.resources.stringResource

@Composable
internal fun DesktopMusicFeature(
    songs: List<SongItem>,
    onPlay: (SongItem) -> Unit,
) {
    val pager = rememberPagerState(pageCount = { songs.size })
    val scope = rememberCoroutineScope()
    val background = Color(0xFF13151B)
    val ink = Color(0xFFF5F2EB)
    val shape = RoundedCornerShape(24.dp)
    Box(Modifier.fillMaxWidth().padding(vertical = 12.dp)) {
        HorizontalPager(
            state = pager,
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 24.dp),
            pageSpacing = 12.dp,
            key = { songs[it].id },
        ) { index ->
            val song = SongMetadataState.apply(songs[index])
            Box(
                Modifier
                    .fillMaxWidth()
                    .height(276.dp)
                    .clip(shape)
                    .background(background)
                    .border(1.dp, Color.White.copy(alpha = 0.1f), shape),
            ) {
                AsyncImage(
                    song.thumbnail,
                    Modifier.align(Alignment.CenterEnd).fillMaxHeight().fillMaxWidth(0.7f),
                )
                Box(
                    Modifier.matchParentSize().background(
                        Brush.horizontalGradient(
                            0f to background,
                            0.34f to background,
                            0.66f to background.copy(alpha = 0.44f),
                            1f to background.copy(alpha = 0.18f),
                        ),
                    ),
                )
                Column(
                    modifier = Modifier.align(Alignment.CenterStart).fillMaxWidth(0.76f).padding(horizontal = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Text(
                        song.title,
                        color = ink,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        song.artists.joinToString { it.name },
                        color = Color(0xFFD8D1E6),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Button(onClick = { onPlay(songs[index]) }, shape = RoundedCornerShape(14.dp)) {
                        Icon(MetrolistIcons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.padding(end = 4.dp))
                        Text(stringResource(Res.string.play))
                    }
                }
            }
        }
        if (songs.size > 1) {
            Row(
                Modifier.align(Alignment.BottomEnd).padding(end = 36.dp, bottom = 8.dp)
                    .background(background.copy(alpha = 0.88f), RoundedCornerShape(18.dp)),
            ) {
                fun select(page: Int) {
                    scope.launch {
                        pager.animateScrollToPage(
                            page,
                            animationSpec = tween(240, easing = CubicBezierEasing(0.77f, 0f, 0.175f, 1f)),
                        )
                    }
                }
                IconButton(onClick = { select(pager.targetPage - 1) }, enabled = pager.targetPage > 0) {
                    Icon(MetrolistIcons.Rounded.SkipPrevious, stringResource(Res.string.previous), tint = ink)
                }
                IconButton(onClick = { select(pager.targetPage + 1) }, enabled = pager.targetPage < songs.lastIndex) {
                    Icon(MetrolistIcons.Rounded.SkipNext, stringResource(Res.string.next), tint = ink)
                }
            }
        }
    }
}
