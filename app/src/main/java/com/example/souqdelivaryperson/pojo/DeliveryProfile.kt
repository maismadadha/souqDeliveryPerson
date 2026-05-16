package com.example.souqdelivaryperson.pojo

data class DeliveryProfile(
    val user_id: Int,
    val first_name: String?,
    val last_name: String?,
    val profile_pic_url: String?,
    val vehicle_type: String?,
    val vehicle_number: String?
)
