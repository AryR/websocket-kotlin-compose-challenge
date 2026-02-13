package com.ary.capacitycontrol.data.repositories

import com.ary.capacitycontrol.data.models.toDomain
import com.ary.capacitycontrol.data.services.WebSocketService
import com.ary.capacitycontrol.domain.models.Event
import com.ary.capacitycontrol.domain.repositories.IWebSocketRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class WebSocketRepository @Inject constructor(
    private val service: WebSocketService
) : IWebSocketRepository {

    override fun connect(url: String) = service.connect(url)

    override fun close() = service.close()

    override fun observeEvents(): Flow<Event> = service.events.map { it.toDomain() }

    override fun setProcessingState(isProcessing: Boolean) {
        service.setProcessingState(isProcessing)
    }

    override val state = service.state.map { it.toDomain() }

}