package at.winter.musictranspose.metronome.ui.homeScreen

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import at.winter.musictranspose.metronome.data.homeScreen.MetronomeScreenEvent
import at.winter.musictranspose.metronome.data.homeScreen.MetronomeScreenState
import at.winter.musictranspose.metronome.data.homeScreen.MetronomeScreenViewmodel
import kotlin.math.abs

@Composable
fun HomeScreen(
//    viewModel: MetronomeScreenViewmodel,
    state: MetronomeScreenState
) {
    Scaffold(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surface)
    ) { contentPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CarouselNumberPicker(
                1..300,
                onValueChange = { println("Value Changed: $it") }
            )
//            StartButton(
//                state.bpm,
//                { viewModel.onEvent(MetronomeScreenEvent.OnStartButtonPressed) },
//                modifier = Modifier
//                    .size(256.dp)
//            )
        }
    }
}

@Composable
fun StartButton(
    bpm: Int,
    onBpmChange: (Int) -> Unit,
    modifier: Modifier = Modifier
){
    Box(
        modifier = modifier
            .clip(CircleShape)
    )
}

@Composable
fun CarouselNumberPicker(
    range: IntRange,
    modifier: Modifier = Modifier,
    visibleCount: Int = 5,
    onValueChange: (Int) -> Unit
) {
    val listState = rememberLazyListState(initialFirstVisibleItemIndex = (range.count() / 2))
    val flingBehavior = rememberSnapFlingBehavior(listState)

    val itemHeight = 48.dp
    val totalHeight = itemHeight * visibleCount

    Box(
        modifier = modifier
            .height(totalHeight)
            .fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        LazyColumn(
            state = listState,
            flingBehavior = flingBehavior,
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(vertical = totalHeight / 2 - itemHeight / 2),
        ) {
            itemsIndexed(range.toList()) { index, number ->
                val centerIndex = listState.firstVisibleItemIndex

                val scale by animateFloatAsState(
                    targetValue = if (index == centerIndex) 1.2f else 0.8f,
                    label = ""
                )
                val alpha by animateFloatAsState(
                    targetValue = if (index == centerIndex) 1f else 0.4f,
                    label = ""
                )

                Text(
                    text = number.toString(),
                    style = MaterialTheme.typography.bodyLarge.copy(fontSize = 22.sp),
                    modifier = Modifier
                        .height(itemHeight)
                        .scale(scale)
                        .alpha(alpha),
                )
            }
        }
    }

    LaunchedEffect(listState) {
        val currentItemIndex = listState.firstVisibleItemIndex + visibleCount / 2
        if (currentItemIndex in range) {
            onValueChange(range.toList()[currentItemIndex])
        }
    }
}