package com.ary.capacitycontrol.domain.models

data class Block (
    val name : BlockName,
    val capacity : Int,
    val distance : Int,
    val used : Int = 0,
    val distanceTraveled : Int = 0
){
    fun isBlocked() : Boolean {
        return getUsedPercentage() > 0.7
    }

    fun getUsedPercentage() : Float {
        return if (capacity == 0) 0.0f else (used.toFloat() / capacity)
    }
}