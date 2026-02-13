package com.ary.capacitycontrol.domain.usecases

import com.ary.capacitycontrol.domain.models.BlockName
import com.ary.capacitycontrol.domain.models.Event
import com.ary.capacitycontrol.domain.models.EventState
import com.ary.capacitycontrol.domain.models.Gate
import com.ary.capacitycontrol.domain.models.Log
import com.ary.capacitycontrol.domain.models.Stadium
import com.ary.capacitycontrol.domain.repositories.ICapacityRepository
import com.ary.capacitycontrol.domain.repositories.ILogRepository
import javax.inject.Inject

class AssignToClosestCBlockUseCase @Inject constructor(
    private val capacityRepository: ICapacityRepository,
    private val logRepository: ILogRepository
) {
    fun execute(event: Event, stadium: Stadium, gate: Gate) {
        val candidates = stadium.gates
            .filter { it.name != event.gate }
            .map { other -> other to getDistanceToEmptyCBlock(stadium, gate, other) }
            .filter { (_, distance) -> distance != -1 }

        val closestGate = candidates.minBy { it.second }
        val assignedGate = closestGate.first.name
        val assignedBlock = BlockName.C
        val distance = closestGate.second

        capacityRepository.updateUsed(assignedGate, assignedBlock, 1, distance)
        logRepository.saveLog(
            Log(
                state = EventState.Accepted,
                timeStamp = event.timeStamp,
                shirtColor = event.shirtColor,
                gateName = gate.name,
                assignedGate = assignedGate,
                assignedBlock = assignedBlock,
                distance = distance
            )
        )
    }

    private fun getDistanceToEmptyCBlock(stadium: Stadium, from: Gate, to: Gate): Int {
        if(getDistanceToEmptyCBlock(to) == -1){
            return -1
        }

        val fromIndex = stadium.gates.indexOf(from)
        val toIndex = stadium.gates.indexOf(to)

        return stadium.gatesDistances[fromIndex][toIndex] + getDistanceToEmptyCBlock(to)
    }

    private fun getDistanceToEmptyCBlock(gate: Gate): Int {
        return gate.blocks.firstOrNull() { !it.isBlocked() && it.name == BlockName.C }?.distance ?: -1
    }
}