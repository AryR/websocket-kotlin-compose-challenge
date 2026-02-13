package com.ary.capacitycontrol.domain.models

data class Event (
    val type : String,
    val timeStamp : Int,
    val gate : GateName,
    val shirtColor : ShirtColor
)