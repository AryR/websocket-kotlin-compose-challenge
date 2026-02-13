package com.ary.capacitycontrol.domain.repositories

import com.ary.capacitycontrol.domain.models.Log
import kotlinx.coroutines.flow.StateFlow

interface ILogRepository {
    val log : StateFlow<List<Log>>
    fun saveLog(log: Log)
}