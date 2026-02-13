package com.ary.capacitycontrol.domain.usecases

import com.ary.capacitycontrol.domain.models.Event
import com.ary.capacitycontrol.domain.models.EventState
import com.ary.capacitycontrol.domain.models.Gate
import com.ary.capacitycontrol.domain.models.Log
import com.ary.capacitycontrol.domain.repositories.ICapacityRepository
import com.ary.capacitycontrol.domain.repositories.ILogRepository
import javax.inject.Inject

class AssignToGateUseCase @Inject constructor(
    private val capacityRepository: ICapacityRepository,
    private val logRepository: ILogRepository
) {
    fun execute(event : Event, gate: Gate) {
        val assignedGate = gate.name
        val assignedBlock = gate.blocks.first { !it.isBlocked() }
        val distance = assignedBlock.distance

        capacityRepository.updateUsed(assignedGate, assignedBlock.name, 1, distance)

        logRepository.saveLog(
            Log(
                state = EventState.Accepted,
                timeStamp = event.timeStamp,
                shirtColor = event.shirtColor,
                gateName = gate.name,
                assignedGate = assignedGate,
                assignedBlock = assignedBlock.name,
                distance = distance
            )
        )
    }
}