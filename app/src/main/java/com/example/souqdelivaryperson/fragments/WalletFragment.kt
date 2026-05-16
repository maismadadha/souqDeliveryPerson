package com.example.souqdelivaryperson.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.souqdelivaryperson.R
import com.example.souqdelivaryperson.adapters.WalletOrdersAdapter
import com.example.souqdelivaryperson.databinding.FragmentWalletBinding
import com.example.souqdelivaryperson.pojo.ReadyOrdersResponseItem
import com.example.souqdelivaryperson.viewModel.OrdersViewModel
import java.util.Locale


class WalletFragment : Fragment() {
    private lateinit var binding: FragmentWalletBinding
    private lateinit var viewModel: OrdersViewModel
    private val walletOrders = mutableListOf<ReadyOrdersResponseItem>()
    private lateinit var adapter: WalletOrdersAdapter
    private var userId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this)[OrdersViewModel::class.java]

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentWalletBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs =
            requireContext().getSharedPreferences("souq_prefs", AppCompatActivity.MODE_PRIVATE)
        userId = prefs.getInt("USER_ID", 0)

        adapter = WalletOrdersAdapter(walletOrders) { orderIncome(it) }
        binding.rvOrders.layoutManager = LinearLayoutManager(requireContext())
        binding.rvOrders.adapter = adapter


        viewModel.loadWalletOrders(userId)
        observeViewModel()

    }

    private fun observeViewModel() {
        viewModel.orders.observe(viewLifecycleOwner) { orders ->
            if (orders.isNullOrEmpty()) {
                binding.tvTotalIncome.text = "0 JD"
                adapter.updateList(emptyList())
                return@observe
            }

            val visibleOrders = orders.filter { shouldShowInWallet(it) }

            adapter.updateList(visibleOrders)

            val totalIncome = visibleOrders.sumOf { orderIncome(it) }
            binding.tvTotalIncome.text =
                String.format(Locale.US, "%.2f JD", totalIncome)


            val finishedCount = visibleOrders.count { it.status in listOf("DELIVERED", "CASH_COLLECTED") }
            val processingCount = visibleOrders.count { it.status in listOf("READY_FOR_PICKUP", "OUT_FOR_DELIVERY") }


            binding.finishedOrders.text = finishedCount.toString()
            binding.processingOrders.text = processingCount.toString()

        }

    }


    fun shouldShowInWallet(order: ReadyOrdersResponseItem): Boolean {
        return order.status in listOf("READY_FOR_PICKUP","OUT_FOR_DELIVERY", "DELIVERED", "CASH_COLLECTED")
    }


    fun orderIncome(order: ReadyOrdersResponseItem): Double {
        val total = order.delivery_fee?.toDoubleOrNull() ?: 0.0

        return when {
            order.payment_method == "card" &&
                    order.status in listOf("OUT_FOR_DELIVERY", "DELIVERED") -> total

            order.payment_method == "cash" &&
                    order.status in listOf("DELIVERED", "CASH_COLLECTED") -> total

            else -> 0.0
        }
    }



}