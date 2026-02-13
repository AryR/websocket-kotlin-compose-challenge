package com.ary.capacitycontrol.ui.log

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.PersonOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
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
import com.ary.capacitycontrol.domain.models.BlockName
import com.ary.capacitycontrol.domain.models.EventState
import com.ary.capacitycontrol.domain.models.GateName
import com.ary.capacitycontrol.domain.models.Log
import com.ary.capacitycontrol.domain.models.ShirtColor
import com.ary.capacitycontrol.ui.components.DetailCard
import com.ary.capacitycontrol.ui.theme.CapacityControlTheme
import com.ary.capacitycontrol.ui.utils.blockNameToResource
import com.ary.capacitycontrol.ui.utils.eventStateToResource
import com.ary.capacitycontrol.ui.utils.gateNameToResource
import com.ary.capacitycontrol.ui.utils.shirtColorToColor
import com.ary.capacitycontrol.ui.utils.shirtColorToResource

@Composable
fun LogScreen (viewModel: LogViewModel = hiltViewModel()){
    val logState by viewModel.logState.collectAsState(initial = emptyList())

    LogUI(logState)
}

@Composable
fun LogUI(
    logState: List<Log>
){
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {

        Text(
            text = stringResource(R.string.log),
            style = MaterialTheme.typography.headlineMedium
        )

        Row(modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
            Arrangement.spacedBy(10.dp)

        ) {
            DetailCard(
                title = stringResource(R.string.status_accepted),
                value = logState.count { it.state == EventState.Accepted }.toString(),
                icon = Icons.Default.Groups,
                modifier = Modifier.weight(1f)
            )

            DetailCard(
                title = stringResource(R.string.status_denied),
                value = logState.count { it.state == EventState.Denied }.toString(),
                icon = Icons.Default.PersonOff,
                modifier = Modifier.weight(1f)
            )
        }

        HorizontalDivider()

        Text(
            text = stringResource(R.string.log_feed),
            style = MaterialTheme.typography.headlineSmall
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            items(logState) { log ->
                LogItem(log)
            }
        }
    }
}

@Composable
fun LogItem(log: Log) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp)
            .background(MaterialTheme.colorScheme.background, RoundedCornerShape(1.dp)),
        elevation = CardDefaults.cardElevation(0.dp),
    ) {
        Column(modifier = Modifier.padding(5.dp)) {
            Row() {
                Column() {
                    Text(
                        text = stringResource(R.string.gate_name, gateNameToResource(log.gateName)),
                        modifier = Modifier
                            .border(
                                1.dp,
                                MaterialTheme.colorScheme.onBackground,
                                RoundedCornerShape(25.dp)
                            )
                            .padding(5.dp),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }

            Row() {
                Column() {
                    Text(
                        text = shirtColorToResource(log.shirtColor),
                        modifier = Modifier
                            .background(
                                shirtColorToColor(log.shirtColor),
                                RoundedCornerShape(25.dp)
                            )
                            .padding(5.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimary
                    )
                }
                Column() {
                    Text(
                        text = eventStateToResource(log.state),
                        style = MaterialTheme.typography.bodySmall)
                }
            }

            Row() {
                if(log.state == EventState.Accepted) {
                    Text(
                        text = stringResource(
                            R.string.log_description,
                            gateNameToResource(log.assignedGate!!),
                            blockNameToResource(log.assignedBlock!!),
                            log.distance!!
                        ),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                else{
                    Text(
                        text = stringResource(R.string.status_denied),
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Preview(showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES, apiLevel = 34)
@Preview(showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_NO, apiLevel = 34)
@Composable
fun LogUIPreview() {
    CapacityControlTheme {
        LogUI(
            logState = listOf(
                Log(
                    state = EventState.Accepted,
                    timeStamp = 12341231,
                    shirtColor = ShirtColor.BLUE,
                    gateName = GateName.NORTH,
                    assignedGate = GateName.EAST,
                    assignedBlock = BlockName.A,
                    distance = 100
                ),
                Log(
                    state = EventState.Denied,
                    timeStamp = 12341231,
                    shirtColor = ShirtColor.BLUE,
                    gateName = GateName.NORTH,
                )
            )
        )
    }
}
