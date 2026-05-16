package com.example.souqdelivaryperson.adapters

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.souqdelivaryperson.fragments.DoneOrdersFragment
import com.example.souqdelivaryperson.fragments.NewOrdersFragment
import com.example.souqdelivaryperson.fragments.PreparingOrdersFragment

class OrdersViewPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    override fun createFragment(position: Int): Fragment {
        return when(position){
            0 -> NewOrdersFragment()
            1 -> PreparingOrdersFragment()
            2 -> DoneOrdersFragment()
            else -> NewOrdersFragment()
        }
    }

    override fun getItemCount(): Int =3
}