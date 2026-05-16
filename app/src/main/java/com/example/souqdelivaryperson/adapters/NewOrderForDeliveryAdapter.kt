package com.example.souqdelivaryperson.adapters

import android.content.Intent
import android.net.Uri
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.souqdelivaryperson.databinding.RvNewOrdersItemBinding
import com.example.souqdelivaryperson.pojo.ReadyOrdersResponseItem
import com.example.souqseller.activities.interface0.OnClick

class NewOrderForDeliveryAdapter(
    private var list: List<ReadyOrdersResponseItem>,
    private val listener: OnClick
) :
    RecyclerView.Adapter<NewOrderForDeliveryAdapter.ViewHolder>() {
    inner class ViewHolder(val binding: RvNewOrdersItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = RvNewOrdersItemBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val item = list[position]

        holder.binding.storeName.text =
            item.store_name

        holder.binding.orderNumber.text = "#${item.id}"
        holder.binding.itemNumber.text = item.items_count?.toString() ?: "0"
        holder.binding.orderPrice.text = item.total_price ?: "0.00"
        holder.binding.delivaryPrice.text = item.delivery_fee ?: "0.00"
        holder.binding.storeNumberPhone.text = item.store?.phone ?: "-"



        holder.binding.storeLocation.setOnClickListener {
            val lat = item.address?.latitude
            val lng = item.address?.longitude

            if (lat != null && lng != null) {
                val uri = Uri.parse("geo:$lat,$lng?q=$lat,$lng")
                val mapIntent = Intent(Intent.ACTION_VIEW, uri)
                mapIntent.setPackage("com.google.android.apps.maps")
                holder.itemView.context.startActivity(mapIntent)
            }

        }

    }

    override fun getItemCount(): Int = list.size

    fun updateList(newList: List<ReadyOrdersResponseItem>) {
        list = newList
        notifyDataSetChanged()
    }
}