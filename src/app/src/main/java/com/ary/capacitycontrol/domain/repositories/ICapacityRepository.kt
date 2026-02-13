package com.ary.capacitycontrol.domain.repositories

import com.ary.capacitycontrol.domain.models.BlockName
import com.ary.capacitycontrol.domain.models.Stadium
import com.ary.capacitycontrol.domain.models.GateName
import kotlinx.coroutines.flow.StateFlow

interface ICapacityRepository {
    val stadiumData : StateFlow<Stadium>

    fun updateDeniedEntry(quantity : Int)
    fun updateUsed(gateName: GateName, blockName: BlockName, quantity: Int, distance: Int)
}