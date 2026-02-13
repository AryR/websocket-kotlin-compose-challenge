package com.ary.capacitycontrol.domain.models

data class Stadium (
    val gates : List<Gate> = emptyList(),
    val gatesDistances : List<IntArray> = emptyList(),
    val entriesDenied : Int = 0
){
    fun isBlocked() : Boolean {
        return gates.all { it.isBlocked() }
    }

    fun getCapacity() : Int {
        return gates.sumOf { it.getCapacity() }
    }

    fun getUsed() : Int {
        return gates.sumOf { it.getUsed() }
    }

    fun getDistance() : Int {
        return gates.sumOf { it.getDistance() }
    }

    fun getUsedPercentage() : Float {
        val capacity = getCapacity()
        return if (capacity == 0) 0.0f else (getUsed().toFloat() / capacity)
    }

    fun getDistanceMediumship() : Float {
        return if(getUsed() == 0) 0.0f else (getDistance().toFloat() / getUsed())
    }
}