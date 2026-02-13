package com.ary.capacitycontrol.domain.models

data class Gate (
    val name : GateName,
    val blocks : List<Block>
){
    fun isBlocked() : Boolean {
        return blocks.all { it.isBlocked() }
    }

    fun getCapacity() : Int {
        return blocks.sumOf { it.capacity }
    }

    fun getUsed() : Int {
        return blocks.sumOf { it.used }
    }

    fun getDistance() : Int {
        return blocks.sumOf { it.distance }
    }

    fun getUsedPercentage() : Float {
        val capacity = getCapacity()
        return if (capacity == 0) 0.0f else (getUsed().toFloat() / capacity)
    }
}