package com.example.souqdelivaryperson.viewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.souqcustomer.retrofit.RetrofitInterface
import com.example.souqdelivaryperson.pojo.DeliveryProfileRequest
import com.example.souqdelivaryperson.pojo.GetDeliveryProfile
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class DeliveryProfileViewModel: ViewModel() {
    private var deliveryProfile= MutableLiveData<GetDeliveryProfile>()
    private var deliveryProfileUpdate= MutableLiveData<GetDeliveryProfile>()

    fun getDeliveryProfile(id: Int) {
        RetrofitInterface.api.getDeliveryProfileById(id).enqueue(object :
            Callback<GetDeliveryProfile> {
            override fun onResponse(
                call: Call<GetDeliveryProfile?>,
                response: Response<GetDeliveryProfile?>
            ) {
                if (response.isSuccessful) {
                    deliveryProfile.value = response.body()
                }
            }

            override fun onFailure(
                call: Call<GetDeliveryProfile?>,
                t: Throwable
            ) {
                Log.e("DeliveryProfileViewModel", "Error fetching delivery profile", t)
            }
        })
    }

    fun updateDeliveryProfile(id: Int, body: DeliveryProfileRequest){
        RetrofitInterface.api.updateDeliveryProfile(id, body).enqueue(object :Callback<GetDeliveryProfile> {
            override fun onResponse(
                call: Call<GetDeliveryProfile?>,
                response: Response<GetDeliveryProfile?>
            ) {
                if (response.isSuccessful) {
                    deliveryProfileUpdate.value = response.body()
                }
            }

            override fun onFailure(
                call: Call<GetDeliveryProfile?>,
                t: Throwable
            ) {
                Log.e("DeliveryProfileViewModel", "Error fetching delivery profile", t)
            }
        })

    }

    fun getDeliveryProfileLiveData(): LiveData<GetDeliveryProfile> {
        return deliveryProfile
    }

    fun getUpdateDeliveryProfileLiveData(): LiveData<GetDeliveryProfile> {
        return deliveryProfileUpdate
    }





}