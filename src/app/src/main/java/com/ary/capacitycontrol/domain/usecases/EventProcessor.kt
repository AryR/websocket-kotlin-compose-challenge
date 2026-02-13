package com.ary.capacitycontrol.domain.usecases

import com.ary.capacitycontrol.domain.models.BlockName
import com.ary.capacitycontrol.domain.models.Event
import com.ary.capacitycontrol.domain.models.GateName
import com.ary.capacitycontrol.domain.models.ShirtColor
import com.ary.capacitycontrol.domain.models.Stadium
import com.ary.capacitycontrol.domain.repositories.ICapacityRepository
import com.ary.capacitycontrol.domain.repositories.IWebSocketRepository
import javax.inject.Inject
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import javax.inject.Singleton

@Singleton
class EventProcessor @Inject constructor(
    private val webSocketRepository: IWebSocketRepository,
    private val capacityRepository: ICapacityRepository,
    private val denyEntryUseCase: DenyEntryUseCase,
    private val assignToGateUseCase: AssignToGateUseCase,
    private val assignToClosestGateUseCase: AssignToClosestGateUseCase,
    private val assignToClosedCBlockUseCase: AssignToClosestCBlockUseCase
) {
    private val mutex = Mutex()

    suspend fun process(event: Event) {
        mutex.withLock {

            webSocketRepository.setProcessingState(true)

            val stadium = capacityRepository.stadiumData.value

            if(stadium.isBlocked() || event.shirtColor == ShirtColor.MULTICOLOR) {
                denyEntryUseCase.execute(event)
            }
            else if(event.shirtColor == ShirtColor.BLUE) {
                processBlueShirt(event, stadium)
            }
            else {
                processEvent(event, stadium)
            }

            webSocketRepository.setProcessingState(false)
        }
    }

    private fun processBlueShirt(event: Event, stadium: Stadium){
        val north = stadium.gates.first() { it.name == GateName.NORTH }
        if(!north.isBlocked()) {
            assignToGateUseCase.execute(event, north)
        }
        else if (stadium.gates.any { gate ->
                gate.blocks.any {
                    block -> block.name == BlockName.C && !block.isBlocked()
                }
            }) {
            assignToClosedCBlockUseCase.execute(event, stadium, north)
        }
        else {
            denyEntryUseCase.execute(event)
        }
    }

    private fun processEvent(event: Event, stadium: Stadium) {
        val gate = stadium.gates.first { it.name == event.gate }
        if (!gate.isBlocked()) {
            assignToGateUseCase.execute(event, gate)
        } else {
            assignToClosestGateUseCase.execute(event, stadium, gate)
        }
    }
}
