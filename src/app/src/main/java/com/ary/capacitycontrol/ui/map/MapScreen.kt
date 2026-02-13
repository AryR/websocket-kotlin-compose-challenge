package com.ary.capacitycontrol.ui.map

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ary.capacitycontrol.R
import com.ary.capacitycontrol.domain.models.Block
import com.ary.capacitycontrol.domain.models.BlockName
import com.ary.capacitycontrol.domain.models.Gate
import com.ary.capacitycontrol.domain.models.GateName
import com.ary.capacitycontrol.domain.models.SocketState
import com.ary.capacitycontrol.domain.models.Stadium
import com.ary.capacitycontrol.ui.theme.CapacityControlTheme
import com.ary.capacitycontrol.ui.utils.blockNameToResource
import com.ary.capacitycontrol.ui.utils.gateNameToResource
import com.ary.capacitycontrol.ui.utils.socketStateToResource

@Composable
fun MapScreen (viewModel: MapViewModel = hiltViewModel()){
    val stadiumState by viewModel.stadiumState.collectAsState(initial = Stadium())
    val webSocketState by viewModel.webSocketState.collectAsState(initial = SocketState.DISCONNECTED)

    MapUI(
        stadiumState,
        webSocketState
    )
}

@Composable
fun MapUI(
    stadiumState: Stadium,
    webSocketState: SocketState
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)) {

        Text(
            modifier = Modifier
                .align(Alignment.End),
            text = socketStateToResource(webSocketState)
        )

        StadiumPercentage(stadiumState)

        Text(
            text = stringResource(R.string.used_percentage),
            style = MaterialTheme.typography.headlineSmall
        )

        LazyVerticalGrid(
            modifier = Modifier.fillMaxSize(),
            columns = GridCells.Fixed(2), 
            contentPadding = PaddingValues(8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(stadiumState.gates) { gate ->
                GateItem(gate)
            }
        }
    }
}

@Composable
fun StadiumPercentage(stadium: Stadium){
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "${stadium.getUsed()}/${stadium.getCapacity()}"
            )
        }
        LinearProgressIndicator(
            modifier = Modifier.fillMaxWidth(),
            progress = { stadium.getUsedPercentage() }
        )
    }
}

@Composable
fun GateItem(gate: Gate) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(5.dp)
    ) {
        Text(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    MaterialTheme.colorScheme.surfaceVariant
                ),
            text = gateNameToResource(gate.name)
        )

        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            items(gate.blocks) { block ->
                Box(
                    modifier = Modifier
                        .fillParentMaxWidth(1f / gate.blocks.size)
                ) {
                    BlockItem(block)
                }
            }
        }

        HorizontalLinearProgressIndicator(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            progress = gate.getUsedPercentage()
        )
    }
}

@Composable
fun BlockItem(block: Block) {
    Column(
        modifier = Modifier
            .height(100.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        VerticalLinearProgressIndicator(
            modifier = Modifier
                .fillMaxHeight(0.7f)
                .fillMaxWidth(0.7f),
            progress = block.getUsedPercentage()
        )
        Text(
            text = blockNameToResource(block.name)
        )
    }
}

@Composable
fun VerticalLinearProgressIndicator(
    progress: Float,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary,
    trackColor: Color = MaterialTheme.colorScheme.surfaceVariant
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(trackColor),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .fillMaxHeight(progress)
                    .align(Alignment.BottomCenter)
                    .background(color)
            )
        }
        Text(
            text = "${(progress * 100).toInt()}%"
        )
    }
}

@Composable
fun HorizontalLinearProgressIndicator(
    progress: Float,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary,
    trackColor: Color = MaterialTheme.colorScheme.surfaceVariant
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(8.dp))
            .background(trackColor),
        contentAlignment = Alignment.Center
    ) {
        Box(
            modifier = Modifier
                .matchParentSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(progress)
                    .fillMaxHeight()
                    .background(color)
            )
        }
        Text(
            text = "${(progress * 100).toInt()}%"
        )
    }
}

@Preview(showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES, apiLevel = 34)
@Preview(showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_NO, apiLevel = 34)
@Composable
fun MapUIPreview() {
    CapacityControlTheme {
        MapUI(
            webSocketState = SocketState.CONNECTED,
            stadiumState = Stadium(
                gates = listOf(
                    Gate(
                        name = GateName.NORTH,
                        blocks = listOf(
                            Block(
                                name = BlockName.A,
                                capacity = 34,
                                distance = 150,
                                used = 5,
                                distanceTraveled = 600
                            ),
                            Block(
                                name = BlockName.B,
                                capacity = 34,
                                distance = 150,
                                used = 20,
                                distanceTraveled = 600
                            ),
                            Block(
                                name = BlockName.C,
                                capacity = 34,
                                distance = 150,
                                used = 30,
                                distanceTraveled = 600
                            )
                        )
                    ),
                    Gate(
                        name = GateName.EAST,
                        blocks = listOf(
                            Block(
                                name = BlockName.A,
                                capacity = 34,
                                distance = 150,
                                used = 4,
                                distanceTraveled = 400
                            )
                        )
                    ),
                    Gate(
                        name = GateName.SOUTH,
                        blocks = listOf(
                            Block(
                                name = BlockName.A,
                                capacity = 34,
                                distance = 150,
                                used = 22,
                                distanceTraveled = 2322
                            )
                        )
                    ),
                    Gate(
                        name = GateName.WEST,
                        blocks = listOf(
                            Block(
                                name = BlockName.A,
                                capacity = 34,
                                distance = 150,
                                used = 10,
                                distanceTraveled = 22
                            )
                        )
                    )
                ),
                gatesDistances = emptyList(),
                entriesDenied = 4
            )
        )
    }
}
