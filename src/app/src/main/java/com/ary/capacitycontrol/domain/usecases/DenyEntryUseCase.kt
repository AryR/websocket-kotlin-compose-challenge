package com.ary.capacitycontrol.domain.usecases

import com.ary.capacitycontrol.domain.models.Event
import com.ary.capacitycontrol.domain.models.EventState
import com.ary.capacitycontrol.domain.models.Log
import com.ary.capacitycontrol.domain.repositories.ICapacityRepository
import com.ary.capacitycontrol.domain.repositories.ILogRepository
import javax.inject.Inject

class DenyEntryUseCase @Inject constructor(
    private val capacityRepository: ICapacityRepository,
    private val logRepository: ILogRepository
) {
    fun execute(event: Event){
        capacityRepository.updateDeniedEntry(1)
        logRepository.saveLog(
            Log(
                state = EventState.Denied,
                timeStamp = event.timeStamp,
                shirtColor = event.shirtColor,
                gateName = event.gate,
            )
        )
    }
}