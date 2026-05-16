package com.example.souqdelivaryperson.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.souqdelivaryperson.databinding.ItemOrderBinding
import com.example.souqdelivaryperson.pojo.ReadyOrdersResponseItem
import com.example.souqseller.activities.interface0.OnClick

class NewOrdersAdapter(
    private var list: List<ReadyOrdersResponseItem>,
    private val listener: OnClick
) : RecyclerView.Adapter<NewOrdersAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: ItemOrderBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemOrderBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        // رقم الطلب
        holder.binding.orderNumber.text = "#${item.id ?: ""}"

        // اسم المتجر
        holder.binding.storeName.text =
            item.store?.seller_profile?.name
                ?: item.store_name
                        ?: "متجر غير معروف"


        // سعر التوصيل
        holder.binding.delivaryPrice.text =
            item.delivery_fee ?: "0.00"




        val storeAddress = item.store?.addresses
            ?.firstOrNull { it.is_default == 1 }


        val city = storeAddress?.city_name ?: "غير محدد"
        val street = storeAddress?.street ?: "غير محدد"

        holder.binding.storeLocation.text = "$city - $street"

        // زر قبول الطلب (لسه مش شغّال)
        holder.binding.acceptTheOdrer.setOnClickListener {
            item.id?.let { orderId ->
                listener.onClick(orderId)
            }
        }
    }

    override fun getItemCount(): Int = list.size

    fun updateList(newList: List<ReadyOrdersResponseItem>) {
        list = newList
        notifyDataSetChanged()
    }
}
