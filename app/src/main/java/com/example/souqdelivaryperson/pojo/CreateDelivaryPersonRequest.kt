package com.example.souqdelivaryperson.pojo

data class CreateDeliveryPersonRequest(
    val phone: String,
    val email: String?,
    val role: String = "delivery",
    val first_name: String,
    val last_name: String,
    val password: String,
    val profile_pic_url: String?,
    val vehicle_type: String,
    val vehicle_number: String
)