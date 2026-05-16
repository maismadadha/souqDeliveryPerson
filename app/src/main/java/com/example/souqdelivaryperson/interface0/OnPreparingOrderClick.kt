package com.example.souqdelivaryperson.interface0

import com.example.souqdelivaryperson.pojo.ReadyOrdersResponseItem

interface OnPreparingOrderClick {
    fun onLocationClick(order: ReadyOrdersResponseItem)
    fun onStatusClick(orderId: Int)
}
