package com.ary.capacitycontrol.data.models

import com.ary.capacitycontrol.domain.models.SocketState

fun SocketStateData.toDomain(): SocketState {
    return when (this) {
        SocketStateData.CONNECTED -> SocketState.CONNECTED
        SocketStateData.PROCESSING -> SocketState.PROCESSING
        SocketStateData.RECONNECTING -> SocketState.RECONNECTING
        SocketStateData.DISCONNECTED -> SocketState.DISCONNECTED
    }
}
