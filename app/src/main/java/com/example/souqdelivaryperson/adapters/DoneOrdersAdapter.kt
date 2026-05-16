package com.example.souqdelivaryperson.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.souqdelivaryperson.databinding.RvDoneOrdersItemBinding
import com.example.souqdelivaryperson.pojo.ReadyOrdersResponseItem

class DoneOrdersAdapter(private var list: List<ReadyOrdersResponseItem>) :
    RecyclerView.Adapter<DoneOrdersAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: RvDoneOrdersItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = RvDoneOrdersItemBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]

        holder.binding.storeName.text = item.store_name ?: "-"
        holder.binding.orderNumber.text = "#${item.id ?: ""}"
        holder.binding.itemNumber.text = item.items_count?.toString() ?: "0"
        holder.binding.orderPrice.text = item.total_price ?: "0.00"
        holder.binding.delivaryPrice.text = item.delivery_fee ?: "0.00"
        holder.binding.storeNumberPhone.text = item.store?.phone ?: "-"
        holder.binding.customerNumberPhone.text=item.customer?.phone?:"_"


        val statusText = when (item.status) {
            "CASH_COLLECTED" -> "تم التوصيل - مدفوع"
            "DELIVERED" -> {
                if (item.payment_method == "card") {
                    "تم التوصيل - مدفوع"
                } else {
                    // cash + delivered (حسب طلبك: يدل انه بده يرجع مصاري للمتجر)
                    "تم التوصيل - بحاجة تسليم كاش للمتجر"
                }
            }
            else -> item.status ?: "-"
        }

        holder.binding.status.text = statusText


    }

    override fun getItemCount(): Int = list.size

    fun updateList(newList: List<ReadyOrdersResponseItem>) {
        list = newList
        notifyDataSetChanged()
    }
}
