package com.example.souqdelivaryperson.viewModel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.souqcustomer.retrofit.RetrofitInterface
import com.example.souqdelivaryperson.pojo.CreateDeliveryPersonRequest
import com.example.souqdelivaryperson.pojo.CreateDeliveryPersonResponse
import com.example.souqdelivaryperson.pojo.LoginRequest
import com.example.souqdelivaryperson.pojo.LoginResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SignUpViewModel : ViewModel() {


    private val signupLiveData = MutableLiveData<CreateDeliveryPersonResponse>()
    private val loginLiveData = MutableLiveData<LoginResponse>()
    private val errorLiveData = MutableLiveData<String>()


    fun signUp(
        phone: String,
        email: String?,
        firstName: String,
        lastName: String,
        password: String,
        profilePicUrl: String? = null,
        vehicleType: String,
        vehicleNumber: String
    ) {
        val body = CreateDeliveryPersonRequest(
            phone = phone,
            email = email,
            first_name = firstName,
            last_name = lastName,
            password = password,
            profile_pic_url = profilePicUrl,
            vehicle_type = vehicleType,
            vehicle_number = vehicleNumber,
            role = "delivery"
        )

        RetrofitInterface.api.createUser(body).enqueue(object :
            Callback<CreateDeliveryPersonResponse> {

            override fun onResponse(
                call: Call<CreateDeliveryPersonResponse>,
                response: Response<CreateDeliveryPersonResponse>
            ) {

                if (response.isSuccessful && response.body() != null) {
                    signupLiveData.value = response.body()
                    Log.d("DeliverySignUpVM", "Success: ${response.body()}")
                } else {
                    val msg = when (response.code()) {
                        409 -> "الرقم أو الإيميل مستخدم بالفعل"
                        422 -> "البيانات المدخلة غير صحيحة"
                        500 -> "مشكلة في الخادم، جرّب بعد شوي"
                        else -> "صار خطأ غير متوقع"
                    }
                    errorLiveData.value = msg
                }
            }

            override fun onFailure(
                call: Call<CreateDeliveryPersonResponse>,
                t: Throwable
            ) {
                val msg = t.message ?: "مشكلة في الاتصال"
                errorLiveData.value = msg
                Log.e("DeliverySignUpVM", "Failure: $msg")
            }
        })
    }


    fun loginDelivery(
        phone: String,
        password: String
    ){
        val body = LoginRequest(
            phone = phone,
            password = password
        )
        RetrofitInterface.api.loginUser(body).enqueue(object : Callback<LoginResponse> {
            override fun onResponse(
                call: Call<LoginResponse?>,
                response: Response<LoginResponse?>
            ) {
                if (response.isSuccessful && response.body() != null) {
                    loginLiveData.value = response.body()
                } else {
                    val msg = when (response.code()) {
                        401 -> "رقم الهاتف أو كلمة السر غير صحيحة"
                        422 -> "البيانات المدخلة غير صحيحة"
                        else -> "فشل تسجيل الدخول"
                    }
                    errorLiveData.value = msg
                }
            }

            override fun onFailure(
                call: Call<LoginResponse?>,
                t: Throwable
            ) {
                val msg = t.message ?: "مشكلة في الاتصال"
                errorLiveData.value = msg
                Log.e("SellerLoginVM", "Failure: $msg")
            }
        })



    }



    fun observeSignUpLiveData(): LiveData<CreateDeliveryPersonResponse> {
        return signupLiveData
    }

    fun observeLoginLiveData(): LiveData<LoginResponse> {
        return loginLiveData
    }


    fun observeErrorLiveData(): LiveData<String> {
        return errorLiveData
    }




}