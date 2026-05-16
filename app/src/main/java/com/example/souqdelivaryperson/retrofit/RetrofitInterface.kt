package com.example.souqcustomer.retrofit

import com.example.souqdelivaryperson.retrofit.souqApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.jvm.java

object RetrofitInterface {
    private const val URL = "http://127.0.0.1:8000/api/";
    //    private const val URL = "http://10.0.2.2:8000/api/";
    val retrofit = Retrofit.Builder()
        .baseUrl(URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api = retrofit.create(souqApi::class.java)

}