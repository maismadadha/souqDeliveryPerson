package com.example.souqdelivaryperson.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.souqdelivaryperson.R
import com.example.souqdelivaryperson.adapters.NewOrderForDeliveryAdapter
import com.example.souqdelivaryperson.adapters.PreparingOrdersAdapter
import com.example.souqdelivaryperson.databinding.FragmentNewOrdersBinding
import com.example.souqdelivaryperson.databinding.FragmentPreparingOrdersBinding
import com.example.souqdelivaryperson.interface0.OnPreparingOrderClick
import com.example.souqdelivaryperson.pojo.ReadyOrdersResponseItem
import com.example.souqdelivaryperson.viewModel.OrdersViewModel
import com.example.souqseller.activities.interface0.OnClick


class PreparingOrdersFragment : Fragment() {
    private lateinit var viewModel: OrdersViewModel
    private lateinit var binding: FragmentPreparingOrdersBinding

    private lateinit var adapter: PreparingOrdersAdapter

    private var userId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this)[OrdersViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentPreparingOrdersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs =
            requireContext().getSharedPreferences("souq_prefs", AppCompatActivity.MODE_PRIVATE)
        userId = prefs.getInt("USER_ID", 0)

        binding.rvPreparingOrders.layoutManager =
            androidx.recyclerview.widget.LinearLayoutManager(requireContext())
        adapter = PreparingOrdersAdapter(
            emptyList(),
            object : OnPreparingOrderClick{
                override fun onLocationClick(order: ReadyOrdersResponseItem) {
                    //
                }

                override fun onStatusClick(orderId: Int) {
                    AlertDialog.Builder(requireContext())
                        .setTitle("تأكيد التسليم")
                        .setMessage("هل أنت متأكد أن الطلب تم تسليمه؟")
                        .setPositiveButton("نعم") { _, _ ->
                            viewModel.markOrderDelivered(orderId)
                        }
                        .setNegativeButton("إلغاء", null)
                        .show()
                }
            }
        )

        binding.rvPreparingOrders.adapter = adapter


        viewModel.orders.observe(viewLifecycleOwner) { orders ->
            adapter.updateList(orders)
        }



    }

    override fun onResume() {
        super.onResume()
        viewModel.getOrdersInDelivery(userId)
    }
    fun refresh() {
        viewModel.getOrdersInDelivery(userId)
    }






}