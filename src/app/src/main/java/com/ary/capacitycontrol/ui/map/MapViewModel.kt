package com.ary.capacitycontrol.ui.map

import androidx.lifecycle.ViewModel
import com.ary.capacitycontrol.data.repositories.WebSocketRepository
import com.ary.capacitycontrol.domain.models.SocketState
import com.ary.capacitycontrol.domain.models.Stadium
import com.ary.capacitycontrol.domain.repositories.ICapacityRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject


@HiltViewModel
class MapViewModel @Inject constructor(
    private val capacityRepository: ICapacityRepository,
    private val webSocketRepository: WebSocketRepository
) : ViewModel() {

    val stadiumState : StateFlow<Stadium> = capacityRepository.stadiumData
    val webSocketState : Flow<SocketState> = webSocketRepository.state

}
