package com.ary.capacitycontrol.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ary.capacitycontrol.domain.repositories.IWebSocketRepository
import com.ary.capacitycontrol.domain.usecases.EventProcessor
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val webSocketRepository: IWebSocketRepository,
    private val eventProcessor: EventProcessor
) : ViewModel() {

    init {
        viewModelScope.launch {
            webSocketRepository.observeEvents().collect { event ->
                eventProcessor.process(event)
            }
        }
    }

    fun connect() {
        webSocketRepository.connect("ws://10.0.2.2:8765")
    }
}