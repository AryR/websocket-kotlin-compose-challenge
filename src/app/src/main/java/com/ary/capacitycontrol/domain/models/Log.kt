package com.ary.capacitycontrol.domain.models

data class Log(
    val timeStamp : Int,
    val gateName : GateName,
    val shirtColor : ShirtColor,
    val state : EventState,
    val assignedGate : GateName? = null,
    val assignedBlock : BlockName? = null,
    val distance : Int? = null
)
