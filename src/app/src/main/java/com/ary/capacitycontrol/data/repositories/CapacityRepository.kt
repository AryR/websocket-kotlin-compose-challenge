package com.ary.capacitycontrol.data.repositories

import com.ary.capacitycontrol.domain.models.Block
import com.ary.capacitycontrol.domain.models.BlockName
import com.ary.capacitycontrol.domain.models.Gate
import com.ary.capacitycontrol.domain.models.GateName
import com.ary.capacitycontrol.domain.models.Stadium
import com.ary.capacitycontrol.domain.repositories.ICapacityRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

private const val BLOCK_DISTANCE : Int = 50
private const val GATE_DISTANCE : Int = 100

class CapacityRepository @Inject constructor(

) : ICapacityRepository {
    private val _stadiumData = MutableStateFlow(Stadium(
        entriesDenied = 0,
        gatesDistances = listOf(
            // NORTH, SOUTH, EAST, WEST
            intArrayOf(0, GATE_DISTANCE * 2, GATE_DISTANCE, GATE_DISTANCE), // NORTH
            intArrayOf(GATE_DISTANCE * 2, 0, GATE_DISTANCE, GATE_DISTANCE), // SOUTH
            intArrayOf(GATE_DISTANCE, GATE_DISTANCE, 0, GATE_DISTANCE * 2), // EAST
            intArrayOf(GATE_DISTANCE, GATE_DISTANCE, GATE_DISTANCE * 2, 0)  // WEST
        ),
        gates = listOf(
            Gate(
                name = GateName.NORTH,
                blocks = listOf(
                    Block(
                        name = BlockName.A,
                        capacity = 34,
                        distance = BLOCK_DISTANCE * 3
                    ),
                    Block(
                        name = BlockName.B,
                        capacity = 33,
                        distance = BLOCK_DISTANCE * 2
                    ),
                    Block(
                        name = BlockName.C,
                        capacity = 33,
                        distance = BLOCK_DISTANCE
                    )
                )
            ),
            Gate(
                name = GateName.SOUTH,
                blocks = listOf(
                    Block(
                        name = BlockName.A,
                        capacity = 34,
                        distance = BLOCK_DISTANCE * 3
                    ),
                    Block(
                        name = BlockName.B,
                        capacity = 33,
                        distance = BLOCK_DISTANCE * 2
                    ),
                    Block(
                        name = BlockName.C,
                        capacity = 33,
                        distance = BLOCK_DISTANCE
                    )
                )
            ),
            Gate(
                name = GateName.EAST,
                blocks = listOf(
                    Block(
                        name = BlockName.A,
                        capacity = 34,
                        distance = BLOCK_DISTANCE * 3
                    ),
                    Block(
                        name = BlockName.B,
                        capacity = 33,
                        distance = BLOCK_DISTANCE * 2
                    ),
                    Block(
                        name = BlockName.C,
                        capacity = 33,
                        distance = BLOCK_DISTANCE
                    )
                )
            ),
            Gate(
                name = GateName.WEST,
                blocks = listOf(
                    Block(
                        name = BlockName.A,
                        capacity = 34,
                        distance = BLOCK_DISTANCE * 3
                    ),
                    Block(
                        name = BlockName.B,
                        capacity = 33,
                        distance = BLOCK_DISTANCE * 2
                    ),
                    Block(
                        name = BlockName.C,
                        capacity = 33,
                        distance = BLOCK_DISTANCE
                    )
                )
            ),
        )
    ))

    override val stadiumData = _stadiumData.asStateFlow()

    override fun updateDeniedEntry(quantity : Int) {
        _stadiumData.update {
            it.copy(
                entriesDenied = it.entriesDenied + quantity
            )
        }
    }

    override fun updateUsed(gateName: GateName, blockName: BlockName, quantity: Int, distance: Int) {
        _stadiumData.update { stadium ->
            stadium.copy(
                gates = stadium.gates.map { gate ->
                    if (gate.name == gateName) {
                        gate.copy(
                            blocks = gate.blocks.map { block ->
                                if (block.name == blockName) {
                                    block.copy(
                                        used = block.used + quantity,
                                        distanceTraveled = block.distanceTraveled + distance
                                    )
                                } else block
                            }
                        )
                    } else gate
                }
            )
        }
    }
}