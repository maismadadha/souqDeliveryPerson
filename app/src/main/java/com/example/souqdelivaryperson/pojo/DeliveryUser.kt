package com.example.souqdelivaryperson.pojo

data class DeliveryUser(
    val id: Int,
    val email: String?,
    val phone: String,
    val role: String,
    val delivery_profile: DeliveryProfile?
)
