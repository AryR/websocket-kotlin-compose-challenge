package com.ary.capacitycontrol.data.repositories

import com.ary.capacitycontrol.domain.models.Log
import com.ary.capacitycontrol.domain.repositories.ILogRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

class LogRepository @Inject constructor()
    : ILogRepository {

    private val _log = MutableStateFlow<List<Log>>(emptyList())
    override val log = _log.asStateFlow()

    override fun saveLog(log: Log) {
        _log.update {
            listOf(log) + it
        }
    }
}