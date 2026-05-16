package com.example.souqdelivaryperson.adapters


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.souqdelivaryperson.R
import com.example.souqdelivaryperson.pojo.ReadyOrdersResponseItem
import com.example.souqdelivaryperson.databinding.RvOrderItemWalletBinding

class WalletOrdersAdapter(
    private var orders: List<ReadyOrdersResponseItem>,
    private val incomeCalculator: (ReadyOrdersResponseItem) -> Double
) : RecyclerView.Adapter<WalletOrdersAdapter.ViewHolder>() {


    inner class ViewHolder(val binding: RvOrderItemWalletBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun updateList(newOrders: List<ReadyOrdersResponseItem>) {
        orders = newOrders
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = RvOrderItemWalletBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val order = orders[position]

        holder.binding.tvOrderNumber.text = "#${order.id}"
        holder.binding.orderDate.text = order.created_at?.take(10) ?: ""
        holder.binding.tvOrderStatus.text = walletStatus(order)

        holder.binding.payMethod.text = order.payment_method ?: ""
        holder.binding.tvdelivaryPrice.text = order.delivery_fee ?: ""

        val income = incomeCalculator(order)
        val total = order.total_price?.toDoubleOrNull() ?: 0.0

        if (income > 0) {
            holder.binding.tvOrderPrice.text =
                "+ ${String.format("%.2f JD", income)}"
            holder.binding.tvOrderPrice.setTextColor(
                holder.itemView.context.getColor(R.color.green_for_price)
            )
        } else {
            holder.binding.tvOrderPrice.text =
                "- ${String.format("%.2f JD", total)}"
            holder.binding.tvOrderPrice.setTextColor(
                holder.itemView.context.getColor(R.color.red)
            )
        }
    }


    override fun getItemCount(): Int = orders.size





    private fun walletStatus(order: ReadyOrdersResponseItem): String {
        return when {
            order.payment_method == "card" &&
                    order.status in listOf("OUT_FOR_DELIVERY", "DELIVERED") ->
                "مدفوع"

            order.payment_method == "cash" &&
                    order.status in listOf("DELIVERED", "CASH_COLLECTED") ->
                "مدفوع"

            else ->
                "قيد التنفيذ"
        }
    }


}