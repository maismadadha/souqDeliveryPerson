package com.example.souqdelivaryperson.viewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.souqcustomer.retrofit.RetrofitInterface
import com.example.souqdelivaryperson.pojo.AcceptOrderRequest
import com.example.souqdelivaryperson.pojo.ReadyOrdersResponseItem
import kotlinx.coroutines.launch

class ReadyOrdersViewModel : ViewModel() {

    private val _orders = MutableLiveData<List<ReadyOrdersResponseItem>>()
    val orders: LiveData<List<ReadyOrdersResponseItem>> = _orders

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _acceptSuccess = MutableLiveData<Boolean>()
    val acceptSuccess: LiveData<Boolean> = _acceptSuccess


    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    private val _isWorking = MutableLiveData(false)
    val isWorking: LiveData<Boolean> = _isWorking

    fun acceptOrder(orderId: Int, deliveryId: Int) {
        viewModelScope.launch {
            try {
                val response = RetrofitInterface.api.acceptOrder(
                    orderId,
                    AcceptOrderRequest(deliveryId)
                )

                if (response.isSuccessful) {
                    _orders.value = _orders.value?.filter { it.id != orderId }
                    _acceptSuccess.value = true
                    getReadyOrders()
                } else if (response.code() == 409) {
                    _acceptSuccess.value = false
                }
            } catch (e: Exception) {
                _acceptSuccess.value = false
                e.printStackTrace()
            }
        }
    }

    fun clearAcceptState() {
        _acceptSuccess.value = null
    }


    fun startWorking() {
        _isWorking.value = true
        getReadyOrders()
    }

    fun stopWorking() {
        _isWorking.value = false
    }
    fun getReadyOrders() {
        _loading.value = true

        viewModelScope.launch {
            try {
                val response = RetrofitInterface.api.getReadyOrders()

                if (response.isSuccessful) {
                    _orders.value = response.body() ?: emptyList()
                    Log.d("orders", _orders.value.toString())
                } else {
                    _error.value = "فشل تحميل الطلبات"
                }

            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }
}
