package com.ary.capacitycontrol.ui.utils

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import com.ary.capacitycontrol.R
import com.ary.capacitycontrol.domain.models.BlockName
import com.ary.capacitycontrol.domain.models.EventState
import com.ary.capacitycontrol.domain.models.GateName
import com.ary.capacitycontrol.domain.models.ShirtColor
import com.ary.capacitycontrol.domain.models.SocketState

@Composable
fun gateNameToResource(gate: GateName): String {
    return when (gate) {
        GateName.NORTH -> stringResource(R.string.north)
        GateName.SOUTH -> stringResource(R.string.south)
        GateName.EAST -> stringResource(R.string.east)
        GateName.WEST -> stringResource(R.string.west)
    }
}

@Composable
fun blockNameToResource(block: BlockName): String {
    return when (block) {
        BlockName.A -> stringResource(R.string.A)
        BlockName.B -> stringResource(R.string.B)
        BlockName.C -> stringResource(R.string.C)
    }
}

@Composable
fun shirtColorToResource(color: ShirtColor): String {
    return when (color) {
        ShirtColor.RED -> stringResource(R.string.red)
        ShirtColor.BLUE -> stringResource(R.string.blue)
        ShirtColor.GREEN -> stringResource(R.string.green)
        ShirtColor.BLACK -> stringResource(R.string.black)
        ShirtColor.WHITE -> stringResource(R.string.white)
        ShirtColor.MULTICOLOR -> stringResource(R.string.multicolor)
    }
}

@Composable
fun shirtColorToColor(color: ShirtColor): Color {
    return when (color) {
        ShirtColor.RED -> Color.Red
        ShirtColor.BLUE -> Color.Blue
        ShirtColor.GREEN -> Color.Green
        ShirtColor.BLACK -> Color.Black
        ShirtColor.WHITE -> Color.White
        ShirtColor.MULTICOLOR -> Color.Unspecified
    }
}

@Composable
fun eventStateToResource(state: EventState) : String {
    return when(state){
        EventState.Accepted -> stringResource(R.string.status_accepted)
        EventState.Denied -> stringResource(R.string.status_denied)
    }
}

@Composable
fun socketStateToResource(state: SocketState) : String {
    return when(state){
        SocketState.CONNECTED -> stringResource(R.string.status_connected)
        SocketState.PROCESSING -> stringResource(R.string.status_processing)
        SocketState.DISCONNECTED -> stringResource(R.string.status_disconnected)
        SocketState.RECONNECTING -> stringResource(R.string.status_reconnecting)
    }
}