package com.example.souqdelivaryperson.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.souqdelivaryperson.R
import com.example.souqdelivaryperson.adapters.NewOrdersAdapter
import com.example.souqdelivaryperson.databinding.FragmentHomeBinding
import com.example.souqdelivaryperson.viewModel.ReadyOrdersViewModel
import com.example.souqdelivaryperson.viewModel.SharedOrdersViewModel

import com.example.souqseller.activities.interface0.OnClick


class homeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private lateinit var viewModel: ReadyOrdersViewModel
    private lateinit var adapter: NewOrdersAdapter

    private lateinit var sharedVM: SharedOrdersViewModel

    private var userId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this)[ReadyOrdersViewModel::class.java]
        sharedVM = ViewModelProvider(requireActivity())[SharedOrdersViewModel::class.java]

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs =
            requireContext().getSharedPreferences("souq_prefs", AppCompatActivity.MODE_PRIVATE)
        userId = prefs.getInt("USER_ID", 0)

        // RecyclerView
        binding.rvOrders.layoutManager =
            androidx.recyclerview.widget.LinearLayoutManager(requireContext())

        adapter = NewOrdersAdapter(emptyList(), object : OnClick {
            override fun onClick(orderId: Int) {
                viewModel.acceptOrder(orderId, userId)
            }
        })

        binding.rvOrders.adapter = adapter


        viewModel.orders.observe(viewLifecycleOwner) { orders ->
            adapter.updateList(orders)
            if (orders.isEmpty()) {
                binding.tvEmpty.visibility = View.VISIBLE
                binding.rvOrders.visibility = View.GONE
            } else {
                binding.tvEmpty.visibility = View.GONE
                binding.rvOrders.visibility = View.VISIBLE
        }}

        viewModel.acceptSuccess.observe(viewLifecycleOwner) { success ->
            if (success) {
                sharedVM.triggerRefresh()
                viewModel.clearAcceptState()
            }
        }


        viewModel.isWorking.observe(viewLifecycleOwner) { working ->
            if (working) {
                binding.statusButton.text = "إيقاف العمل"
                binding.tvInfo.visibility = View.GONE
                binding.rvOrders.visibility = View.VISIBLE
            } else {
                binding.statusButton.text = "ابدأ العمل الآن"
                binding.tvInfo.visibility = View.VISIBLE
                binding.rvOrders.visibility = View.GONE
                binding.tvEmpty.visibility = View.GONE
            }
        }

        // 👈 الزر فقط يغيّر الحالة
        binding.statusButton.setOnClickListener {
            val working = viewModel.isWorking.value ?: false
            if (!working) {
                viewModel.startWorking()
            } else {
                viewModel.stopWorking()
            }
        }

}
}
