package com.example.souqdelivaryperson.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.souqcustomer.retrofit.RetrofitInterface
import com.example.souqdelivaryperson.pojo.ReadyOrdersResponseItem
import kotlinx.coroutines.launch

class OrdersViewModel : ViewModel() {
    private val _orders = MutableLiveData<List<ReadyOrdersResponseItem>>()
    val orders: LiveData<List<ReadyOrdersResponseItem>> = _orders

    private val _finishedOrders = MutableLiveData<List<ReadyOrdersResponseItem>>()
    val finishedOrders: LiveData<List<ReadyOrdersResponseItem>> = _finishedOrders

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun getMyOrders(deliveryId: Int) {
        viewModelScope.launch {
            try {
                val response =
                    RetrofitInterface.api.getOrdersForDelivery(deliveryId)

                if (response.isSuccessful) {
                    _orders.value = response.body() ?: emptyList()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun getOrdersInDelivery(deliveryId: Int) {
        _loading.value = true

        viewModelScope.launch {
            try {
                val response =
                    RetrofitInterface.api.getOrdersInDelivery(deliveryId)

                if (response.isSuccessful) {
                    _orders.value = response.body() ?: emptyList()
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


    fun markOrderDelivered(orderId: Int) {
        viewModelScope.launch {
            try {
                val response = RetrofitInterface.api.markOrderDelivered(orderId)
                if (response.isSuccessful) {
                    // نحدّث القائمة
                    _orders.value = _orders.value?.filter { it.id != orderId }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun getFinishedOrders(deliveryId: Int) {
        viewModelScope.launch {
            try {
                val response = RetrofitInterface.api.getFinishedOrdersForDelivery(deliveryId)
                if (response.isSuccessful) {
                    _finishedOrders.value = response.body() ?: emptyList()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun loadWalletOrders(deliveryId: Int) {
        _loading.value = true

        viewModelScope.launch {
            try {
                val inDeliveryRes = RetrofitInterface.api.getOrdersInDelivery(deliveryId)
                val finishedRes = RetrofitInterface.api.getFinishedOrdersForDelivery(deliveryId)

                val inDeliveryList = if (inDeliveryRes.isSuccessful) inDeliveryRes.body() ?: emptyList() else emptyList()
                val finishedList = if (finishedRes.isSuccessful) finishedRes.body() ?: emptyList() else emptyList()

                // دمج + منع التكرار بالـ id
                val merged = (inDeliveryList + finishedList)
                    .distinctBy { it.id }

                _orders.value = merged

            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _loading.value = false
            }
        }
    }



}

