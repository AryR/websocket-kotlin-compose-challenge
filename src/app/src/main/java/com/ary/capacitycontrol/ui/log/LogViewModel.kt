package com.ary.capacitycontrol.ui.log

import androidx.lifecycle.ViewModel
import com.ary.capacitycontrol.domain.models.Event
import com.ary.capacitycontrol.domain.models.Log
import com.ary.capacitycontrol.domain.repositories.ILogRepository
import com.ary.capacitycontrol.domain.repositories.IWebSocketRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class LogViewModel @Inject constructor(
    private val repository: ILogRepository
) : ViewModel() {

    val logState : StateFlow<List<Log>> = repository.log

}