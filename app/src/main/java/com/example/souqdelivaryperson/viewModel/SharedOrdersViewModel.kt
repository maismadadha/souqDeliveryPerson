package com.example.souqdelivaryperson.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class SharedOrdersViewModel : ViewModel() {

    private val _refresh = MutableLiveData<Long>()
    val refresh: LiveData<Long> = _refresh

    fun triggerRefresh() {
        _refresh.value = System.currentTimeMillis()
    }
}
