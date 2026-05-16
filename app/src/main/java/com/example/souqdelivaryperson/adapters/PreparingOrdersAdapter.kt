package com.example.souqdelivaryperson.adapters

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.souqdelivaryperson.databinding.RvPreparingOrdersItemBinding
import com.example.souqdelivaryperson.interface0.OnPreparingOrderClick
import com.example.souqdelivaryperson.pojo.ReadyOrdersResponseItem

class PreparingOrdersAdapter(
    private var list: List<ReadyOrdersResponseItem>,
    private val listener: OnPreparingOrderClick
) : RecyclerView.Adapter<PreparingOrdersAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: RvPreparingOrdersItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = RvPreparingOrdersItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        // اسم الزبون
        holder.binding.customerName.text =
            item.customer_name ?: "عميل"

        // حالة الطلب
        holder.binding.orderStatus.text = "قيد التوصيل"

        // رقم الطلب
        holder.binding.orderNumber.text = "#${item.id}"

        // عدد المنتجات
        holder.binding.itemNumber.text =
            item.items_count?.toString() ?: "0"

        // سعر الطلب
        holder.binding.orderPrice.text =
            item.total_price ?: "0.00"

        // سعر التوصيل
        holder.binding.delivaryPrice.text =
            item.delivery_fee ?: "0.00"

        // رقم العميل
        holder.binding.customerNumberPhone.text =
            item.customer?.phone ?: "-"


        holder.binding.customerLocation.setOnClickListener {
            val lat = item.address?.latitude
            val lng = item.address?.longitude

            if (lat != null && lng != null) {
                val uri = Uri.parse("geo:$lat,$lng?q=$lat,$lng")
                val mapIntent = Intent(Intent.ACTION_VIEW, uri)
                mapIntent.setPackage("com.google.android.apps.maps")
                holder.itemView.context.startActivity(mapIntent)
            }

        }

        holder.binding.orderStatus.setOnClickListener {
            item.id?.let { orderId ->
                listener.onStatusClick(orderId)
            }
        }
    }

    override fun getItemCount(): Int = list.size

    fun updateList(newList: List<ReadyOrdersResponseItem>) {
        list = newList
        notifyDataSetChanged()
    }
}
