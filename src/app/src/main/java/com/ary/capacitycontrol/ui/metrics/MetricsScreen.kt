package com.ary.capacitycontrol.ui.metrics

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.PersonOff
import androidx.compose.material.icons.filled.StackedLineChart
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ary.capacitycontrol.R
import com.ary.capacitycontrol.domain.models.Block
import com.ary.capacitycontrol.domain.models.BlockName
import com.ary.capacitycontrol.domain.models.Gate
import com.ary.capacitycontrol.domain.models.GateName
import com.ary.capacitycontrol.domain.models.Stadium
import com.ary.capacitycontrol.ui.components.DetailCard
import com.ary.capacitycontrol.ui.theme.CapacityControlTheme
import com.ary.capacitycontrol.ui.utils.gateNameToResource

@Composable
fun MetricsScreen (viewModel: MetricsViewModel = hiltViewModel()){
    val stadiumState by viewModel.stadiumState.collectAsState(initial = Stadium())

    MetricUI(
        stadiumState
    )
}

@Composable
fun MetricUI(
    stadiumState: Stadium
){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)) {

        Text(
            text = stringResource(R.string.metrics),
            style = MaterialTheme.typography.headlineMedium
        )

        Row(modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
            Arrangement.spacedBy(10.dp)
        ) {
            DetailCard(
                title = stringResource(R.string.total_processed),
                value = (stadiumState.entriesDenied + stadiumState.getUsed()).toString(),
                icon = Icons.Default.Groups,
                modifier = Modifier.weight(1f)
            )

            DetailCard(
                title = stringResource(R.string.status_accepted),
                value = (stadiumState.getUsed()).toString(),
                icon = Icons.Default.PersonAdd,
                modifier = Modifier.weight(1f)
            )
        }

        Row(modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
            Arrangement.spacedBy(10.dp)

        ) {
            DetailCard(
                title = stringResource(R.string.status_denied),
                value = (stadiumState.entriesDenied).toString(),
                icon = Icons.Default.PersonOff,
                modifier = Modifier.weight(1f)
            )

            DetailCard(
                title = stringResource(R.string.distance_mediumship),
                value = stadiumState.getDistanceMediumship().toString(),
                icon = Icons.Default.StackedLineChart,
                modifier = Modifier.weight(1f)
            )
        }


        HorizontalDivider()

        Text(
            text = stringResource(R.string.used_percentage),
            style = MaterialTheme.typography.headlineSmall
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(stadiumState.gates) { gate ->
                GateItem(gate)
            }
        }
    }
}

@Composable
fun GateItem(gate: Gate) {

    val percentage = gate.getUsedPercentage()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = gateNameToResource(gate.name)
            )
            Text(
                text = "${(percentage * 100).toInt()}%"
            )
        }
        LinearProgressIndicator(
            modifier = Modifier.fillMaxWidth(),
            progress = { percentage }
        )
    }
}

@Preview(showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES, apiLevel = 34)
@Preview(showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_NO, apiLevel = 34)
@Composable
fun MetricUIPreview() {
    CapacityControlTheme {
        MetricUI(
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
