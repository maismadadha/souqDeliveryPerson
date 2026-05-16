package com.example.souqdelivaryperson.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.souqdelivaryperson.adapters.NewOrderForDeliveryAdapter
import com.example.souqdelivaryperson.databinding.FragmentNewOrdersBinding
import com.example.souqdelivaryperson.viewModel.OrdersViewModel
import com.example.souqseller.activities.interface0.OnClick

class NewOrdersFragment : Fragment() {

    private lateinit var binding: FragmentNewOrdersBinding
    private lateinit var viewModel: OrdersViewModel

    private lateinit var adapter: NewOrderForDeliveryAdapter

    private var userId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this)[OrdersViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentNewOrdersBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs =
            requireContext().getSharedPreferences("souq_prefs", AppCompatActivity.MODE_PRIVATE)
        userId = prefs.getInt("USER_ID", 0)

        binding.rvNewOrders.layoutManager =
            androidx.recyclerview.widget.LinearLayoutManager(requireContext())

        adapter = NewOrderForDeliveryAdapter(
            emptyList(),
            object : OnClick {
                override fun onClick(storeId: Int) {
                    // click logic
                }
            }
        )

        binding.rvNewOrders.adapter = adapter


        viewModel.orders.observe(viewLifecycleOwner) { orders ->
            adapter.updateList(orders)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getMyOrders(userId)
    }

    fun refresh() {
        viewModel.getMyOrders(userId)
    }


}