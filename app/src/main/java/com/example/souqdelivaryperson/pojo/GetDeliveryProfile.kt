package com.example.souqdelivaryperson.pojo

data class GetDeliveryProfile(
    val created_at: String,
    val first_name: String,
    val last_name: String,
    val password: String,
    val profile_pic_url: String,
    val updated_at: String,
    val user: User,
    val user_id: Int,
    val vehicle_number: String,
    val vehicle_type: String
)