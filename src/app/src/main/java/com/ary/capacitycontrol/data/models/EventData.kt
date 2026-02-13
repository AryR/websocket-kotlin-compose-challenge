package com.ary.capacitycontrol.data.models

import kotlinx.serialization.Serializable

@Serializable
data class EventData(
    val type: String,
    val timeStamp: Int,
    val gate: String,
    val shirtColor: String
){
    fun isValid() : Boolean {
        return type == "ENTRY" && gate.isNotEmpty() && shirtColor.isNotEmpty()
    }
}
