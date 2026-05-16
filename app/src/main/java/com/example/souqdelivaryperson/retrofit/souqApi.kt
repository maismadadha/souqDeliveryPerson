package com.example.souqdelivaryperson.retrofit



import com.example.souqdelivaryperson.pojo.AcceptOrderRequest
import com.example.souqdelivaryperson.pojo.AcceptOrderResponse
import com.example.souqdelivaryperson.pojo.CreateDeliveryPersonRequest
import com.example.souqdelivaryperson.pojo.CreateDeliveryPersonResponse
import com.example.souqdelivaryperson.pojo.DeliveryProfile
import com.example.souqdelivaryperson.pojo.DeliveryProfileRequest
import com.example.souqdelivaryperson.pojo.GetDeliveryProfile
import com.example.souqdelivaryperson.pojo.LoginRequest
import com.example.souqdelivaryperson.pojo.LoginResponse
import com.example.souqdelivaryperson.pojo.ReadyOrdersResponseItem
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface souqApi {

    @POST("users")
    fun createUser(
        @Body request: CreateDeliveryPersonRequest
    ): Call<CreateDeliveryPersonResponse>

    @POST("delivery/login")
    fun loginUser(@Body body: LoginRequest
    ): Call<LoginResponse>


    @GET("orders/ready")
    suspend fun getReadyOrders(): Response<List<ReadyOrdersResponseItem>>


    @POST("orders/{orderId}/accept")
    suspend fun acceptOrder(
        @Path("orderId") orderId: Int,
        @Body body: AcceptOrderRequest
    ): Response<AcceptOrderResponse>

    @GET("orders/delivery")
    suspend fun getOrdersForDelivery(
        @Query("delivery_id") deliveryId: Int
    ): Response<List<ReadyOrdersResponseItem>>


    @GET("orders/in-delivery")
    suspend fun getOrdersInDelivery(
        @Query("delivery_id") deliveryId: Int
    ): Response<List<ReadyOrdersResponseItem>>


    @POST("orders/{orderId}/delivered")
    suspend fun markOrderDelivered(
        @Path("orderId") orderId: Int
    ): Response<Any>

    @GET("orders/delivery/finished")
    suspend fun getFinishedOrdersForDelivery(
        @Query("delivery_id") deliveryId: Int
    ): Response<List<ReadyOrdersResponseItem>>


    @GET("delivery-profiles/{id}")
    fun getDeliveryProfileById(
        @Path("id") id: Int
    ): Call<GetDeliveryProfile>

    @PATCH("delivery-profiles/{id}")
    fun updateDeliveryProfile(
        @Path("id") id: Int,
        @Body body: DeliveryProfileRequest
    ): Call<GetDeliveryProfile>

}




