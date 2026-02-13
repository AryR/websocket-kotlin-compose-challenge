package com.ary.capacitycontrol.data.models

import com.ary.capacitycontrol.domain.models.Event
import com.ary.capacitycontrol.domain.models.GateName
import com.ary.capacitycontrol.domain.models.ShirtColor

fun EventData.toDomain(): Event {
    return Event(
        type = this.type,
        timeStamp = this.timeStamp,
        gate = getGateName(this.gate.uppercase()),
        shirtColor = ShirtColor.valueOf(this.shirtColor.uppercase())
    )
}

private fun getGateName(name: String) : GateName {
    return when(name) {
        "NORTE" -> GateName.NORTH
        "SUR" -> GateName.SOUTH
        "ESTE" -> GateName.EAST
        "OESTE" -> GateName.WEST
        else -> GateName.NORTH
    }
}
