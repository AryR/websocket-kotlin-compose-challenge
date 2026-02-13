package com.ary.capacitycontrol.domain.repositories

import com.ary.capacitycontrol.domain.models.Event
import com.ary.capacitycontrol.domain.models.SocketState
import kotlinx.coroutines.flow.Flow

interface IWebSocketRepository {
    fun connect(url: String)
    fun close()
    fun observeEvents(): Flow<Event>
    fun setProcessingState(isProcessing : Boolean)
    val state : Flow<SocketState>
}