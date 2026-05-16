package com.example.souqdelivaryperson.activities

import android.content.Intent
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.souqdelivaryperson.R
import com.example.souqdelivaryperson.databinding.ActivityMainBinding
import com.example.souqdelivaryperson.viewModel.SignUpViewModel
import kotlin.toString

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: SignUpViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[SignUpViewModel::class.java]
        observeSignUpLiveData()

        val userid= this.getSharedPreferences("souq_prefs", AppCompatActivity.MODE_PRIVATE).getInt("USER_ID", 0)
        if(userid!=0)
        {
            var intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }

        binding.confirmButton.setOnClickListener {
            val firstName = binding.firstName.text.toString().trim()
            val secondName = binding.secondName.text.toString().trim()
            val carType = binding.carType.text.toString().trim()
            val carNumber = binding.carNumber.text.toString().trim()
            val phoneNumber = binding.phoneNumber.text.toString().trim()
            val password = binding.password.text.toString().trim()
            val email: String? = null

            if (firstName.isEmpty() || secondName.isEmpty() || phoneNumber.isEmpty() || password.isEmpty() || carType.isEmpty() || carNumber.isEmpty()
            ) {
                showCustomToast("يرجى تعبئة جميع الحقول")
                return@setOnClickListener
            }


            viewModel.signUp(
                phone = phoneNumber,
                email = email,
                firstName = firstName,
                lastName = secondName,
                password = password,
                profilePicUrl = null,
                vehicleType = carType,
                vehicleNumber = carNumber,
            )

            binding.doYouHaveAccount.setOnClickListener {
                val intent = Intent(this, LoginActivity::class.java)
                startActivity(intent)
            }

        }

    }

    private fun observeSignUpLiveData() {
        viewModel.observeSignUpLiveData().observe(this) { response ->
            val deliveryPresonId = response.user.id

            if (deliveryPresonId == 0) {
                showCustomToast("صار خطأ: ما وصل deliveryPresonId من السيرفر")
                return@observe
            }
            showCustomToast("يرجى ادخال رمز التحقق لإنشاء الحساب")
            val intent = Intent(this, OtpActivity::class.java)
            intent.putExtra("deliveryPresonId", deliveryPresonId)
            startActivity(intent)
            finish()
        }

        binding.doYouHaveAccount.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }
    }


    private fun showCustomToast(message: String) {
        val inflater = layoutInflater
        val layout = inflater.inflate(R.layout.custom_toast, null)

        val tvMessage = layout.findViewById<TextView>(R.id.tvMessage)
        tvMessage.text = message

        val toast = Toast(applicationContext)
        toast.duration = Toast.LENGTH_LONG
        toast.view = layout
        toast.setGravity(Gravity.BOTTOM or Gravity.CENTER_HORIZONTAL, 0, 160)
        toast.show()
    }
}