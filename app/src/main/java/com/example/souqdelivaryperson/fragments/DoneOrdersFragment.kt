package com.example.souqdelivaryperson.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.souqdelivaryperson.R
import com.example.souqdelivaryperson.adapters.DoneOrdersAdapter
import com.example.souqdelivaryperson.adapters.PreparingOrdersAdapter
import com.example.souqdelivaryperson.databinding.FragmentDoneOrdersBinding
import com.example.souqdelivaryperson.databinding.FragmentPreparingOrdersBinding
import com.example.souqdelivaryperson.viewModel.OrdersViewModel


class DoneOrdersFragment : Fragment() {
    private lateinit var viewModel: OrdersViewModel
    private lateinit var binding: FragmentDoneOrdersBinding

    private lateinit var adapter: DoneOrdersAdapter

    private var userId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this)[OrdersViewModel::class.java]
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentDoneOrdersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs =
            requireContext().getSharedPreferences("souq_prefs", AppCompatActivity.MODE_PRIVATE)
        userId = prefs.getInt("USER_ID", 0)

        binding.rvDoneOrders.layoutManager =
            androidx.recyclerview.widget.LinearLayoutManager(requireContext())
        adapter = DoneOrdersAdapter(
            emptyList())

        binding.rvDoneOrders.adapter = adapter


        viewModel.finishedOrders.observe(viewLifecycleOwner) { orders ->
            adapter.updateList(orders)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getFinishedOrders(userId)
    }

    fun refresh() {
        viewModel.getFinishedOrders(userId)
    }

}