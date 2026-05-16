package com.example.souqdelivaryperson.activities

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.souqdelivaryperson.R
import com.example.souqdelivaryperson.databinding.ActivityAccountInformationBinding
import com.example.souqdelivaryperson.pojo.DeliveryProfile
import com.example.souqdelivaryperson.pojo.DeliveryProfileRequest
import com.example.souqdelivaryperson.viewModel.DeliveryProfileViewModel

class AccountInformationActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAccountInformationBinding
    private lateinit var viewModel: DeliveryProfileViewModel
    private var userId: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAccountInformationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val prefs =
            this.getSharedPreferences("souq_prefs", AppCompatActivity.MODE_PRIVATE)
        userId = prefs.getInt("USER_ID", 0)

        val firstName = intent.getStringExtra("USER_FIRST_NAME")
        val lastName = intent.getStringExtra("USER_LAST_NAME")
        val vehicleNumber = intent.getStringExtra("VEHICLE_NUMBER")
        val vehicleType = intent.getStringExtra("VEHICLE_TYPE")

        binding.firstName.setText(firstName)
        binding.secondName.setText(lastName)
        binding.vehicleNumber.setText(vehicleNumber)
        binding.vehicleType.setText(vehicleType)

        viewModel = ViewModelProvider(this)[DeliveryProfileViewModel::class.java]
        observeViewModel()

        binding.changeInfo.setOnClickListener {
            binding.firstName.isFocusableInTouchMode = true
            binding.firstName.isClickable = true
            binding.secondName.isFocusableInTouchMode = true
            binding.secondName.isClickable = true
            binding.vehicleType.isFocusableInTouchMode = true
            binding.vehicleType.isClickable = true
            binding.vehicleNumber.isFocusableInTouchMode = true
            binding.vehicleNumber.isClickable = true
            binding.saveButton.visibility = View.VISIBLE
            binding.changeInfo.visibility = View.GONE
        }

        binding.back.setOnClickListener {
            finish()
        }

        binding.saveButton.setOnClickListener {
            val newFirstName = binding.firstName.text.toString()
            val newLastName = binding.secondName.text.toString()
            val newVehicleNumber = binding.vehicleNumber.text.toString()
            val newVehicleType = binding.vehicleType.text.toString()

            val body = DeliveryProfileRequest(
                newFirstName,
                newLastName,
                newVehicleType,
                newVehicleNumber
            )

            viewModel.updateDeliveryProfile(userId, body)

            binding.firstName.isFocusableInTouchMode = false
            binding.firstName.isClickable = false
            binding.secondName.isFocusableInTouchMode = false
            binding.secondName.isClickable = false
            binding.vehicleType.isFocusableInTouchMode = false
            binding.vehicleType.isClickable = false
            binding.vehicleNumber.isFocusableInTouchMode = false
            binding.vehicleNumber.isClickable = false
            binding.saveButton.visibility = View.GONE
            binding.changeInfo.visibility = View.VISIBLE

        }


    }

    private fun observeViewModel() {
        viewModel.getUpdateDeliveryProfileLiveData().observe(this) { deliveryProfile ->
            if (deliveryProfile != null) {
                binding.firstName.setText(deliveryProfile.first_name)
                binding.secondName.setText(deliveryProfile.last_name)
                binding.vehicleNumber.setText(deliveryProfile.vehicle_number)
                binding.vehicleType.setText(deliveryProfile.vehicle_type)
            }
        }
    }
}