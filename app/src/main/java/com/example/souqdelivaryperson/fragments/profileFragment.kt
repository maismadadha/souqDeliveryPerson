package com.example.souqdelivaryperson.fragments

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.souqdelivaryperson.R
import com.example.souqdelivaryperson.activities.AccountInformationActivity
import com.example.souqdelivaryperson.activities.LoginActivity
import com.example.souqdelivaryperson.databinding.FragmentProfileBinding
import com.example.souqdelivaryperson.viewModel.DeliveryProfileViewModel


class profileFragment : Fragment() {

    private lateinit var binding: FragmentProfileBinding

    private lateinit var viewModel: DeliveryProfileViewModel
    private var userId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        viewModel = ViewModelProvider(this)[DeliveryProfileViewModel::class.java]
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val prefs =
            requireContext().getSharedPreferences("souq_prefs", AppCompatActivity.MODE_PRIVATE)
        userId = prefs.getInt("USER_ID", 0)

        viewModel.getDeliveryProfile(userId)
        observeViewModel()

        binding.accountInformation.setOnClickListener {
            val intent = Intent(requireContext(), AccountInformationActivity::class.java)
            intent.putExtra("USER_FIRST_NAME", binding.firstName.text.toString())
            intent.putExtra("USER_LAST_NAME", binding.secondName.text.toString())
            intent.putExtra("VEHICLE_NUMBER", binding.vehicleNumber.text.toString())
            intent.putExtra("VEHICLE_TYPE", binding.vehicleType.text.toString())
            startActivity(intent)
        }
        binding.logOut.setOnClickListener {
            val editor = prefs.edit()
            editor.remove("USER_ID")
            editor.apply()
            val intent = Intent(requireContext(), LoginActivity::class.java)
            startActivity(intent)
            requireActivity().finish()
        }

    }

    private fun observeViewModel() {
        viewModel.getDeliveryProfileLiveData().observe(viewLifecycleOwner) { deliveryProfile ->
            if (deliveryProfile != null) {
               binding.firstName.text= deliveryProfile.first_name
                binding.secondName.text = deliveryProfile.last_name
                binding.vehicleNumber.text = deliveryProfile.vehicle_number
                binding.vehicleType.text = deliveryProfile.vehicle_type
                binding.delivaryChar.text = deliveryProfile.first_name?.get(0)?.toString()
            }
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getDeliveryProfile(userId)
    }



}