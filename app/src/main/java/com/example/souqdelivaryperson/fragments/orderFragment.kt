package com.example.souqdelivaryperson.fragments

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.example.souqdelivaryperson.R
import com.example.souqdelivaryperson.adapters.OrdersViewPagerAdapter
import com.example.souqdelivaryperson.databinding.FragmentOrderBinding
import com.example.souqdelivaryperson.viewModel.SharedOrdersViewModel
import com.google.android.material.tabs.TabLayoutMediator


class orderFragment : Fragment() {
    private lateinit var binding: FragmentOrderBinding
    private lateinit var sharedVM: SharedOrdersViewModel


    override fun onCreateView(

        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentOrderBinding.inflate(inflater, container, false)
        return binding.root
    }


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val adapter = OrdersViewPagerAdapter(requireActivity())
        binding.viewPager.adapter = adapter

        sharedVM = ViewModelProvider(requireActivity())[SharedOrdersViewModel::class.java]

        sharedVM.refresh.observe(viewLifecycleOwner) {
            refreshCurrentTab()
        }


        val tabTitles =arrayOf("جديدة","قيد التوصيل","منتهية")

        TabLayoutMediator(binding.tabLayout, binding.viewPager){tab, position ->
            tab.text = tabTitles[position]
        }.attach()

    }

    private fun refreshCurrentTab() {
        val currentItem = binding.viewPager.currentItem
        val fragment =
            childFragmentManager.findFragmentByTag("f$currentItem")

        when (fragment) {
            is NewOrdersFragment -> fragment.refresh()
            is PreparingOrdersFragment -> fragment.refresh()
            is DoneOrdersFragment -> fragment.refresh()
        }
    }



}