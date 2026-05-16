package com.example.souqdelivaryperson.pojo


data class ReadyOrdersResponseItem(
    val id: Int?,
    val customer_id: Int?,
    val store_id: Int?,
    val delivery_id: Int?,
    val picked_at: String?,
    val delivered_at: String?,
    val address_id: Int?,

    val subtotal: String?,
    val delivery_fee: String?,
    val discount_total: String?,
    val total_price: String?,

    val items_count: Int?,
    val note: String?,
    val payment_method: String?,
    val status: String?,

    val created_at: String?,
    val updated_at: String?,

    val customer_name: String?,
    val store_name: String?,

    // جاية {} فاضية → لازم Object مش String
    val store_address: StoreAddress?,

    val address: Address?,
    val store: Store?,
    val customer: Customer?
)



data class Address(
    val id: Int?,
    val user_id: Int?,
    val city_name: String?,
    val street: String?,
    val building_number: Int?,
    val address_note: String?,
    val latitude: Double?,
    val longitude: Double?,
    val address_name: String?,
    val is_default: Int?,   // 0 أو 1
    val created_at: String?,
    val updated_at: String?
)



data class Store(
    val id: Int?,
    val email: String?,
    val phone: String?,
    val role: String?,
    val addresses: List<Address>?,
    val seller_profile: SellerProfile?
)
data class SellerProfile(
    val user_id: Int?,
    val name: String?,
    val store_description: String?,
    val store_logo_url: String?,
    val store_cover_url: String?,
    val preparation_days: Int?,
    val preparation_hours: Int?,
    val delivery_price: String?
)



data class Customer(
    val id: Int?,
    val email: String?,
    val phone: String?,
    val role: String?,
    val customer_profile: CustomerProfile?
)

data class CustomerProfile(
    val user_id: Int?,
    val first_name: String?,
    val last_name: String?
)
data class StoreAddress(
    val id: Int? = null,
    val city_name: String? = null,
    val street: String? = null,
    val latitude: Double? = null,
    val longitude: Double? = null
)


