package com.ary.capacitycontrol.ui.metrics

import androidx.lifecycle.ViewModel
import com.ary.capacitycontrol.domain.models.Stadium
import com.ary.capacitycontrol.domain.repositories.ICapacityRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class MetricsViewModel @Inject constructor(
    private val capacityRepository: ICapacityRepository
) : ViewModel() {

    val stadiumState : StateFlow<Stadium> = capacityRepository.stadiumData

}