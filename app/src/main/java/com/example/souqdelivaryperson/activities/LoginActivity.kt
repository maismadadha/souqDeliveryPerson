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
import com.example.souqdelivaryperson.databinding.ActivityLoginBinding
import com.example.souqdelivaryperson.viewModel.SignUpViewModel
import kotlin.toString

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var viewModel: SignUpViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[SignUpViewModel::class.java]
        observeLoginLiveData()
        observeErrorLoginLiveData()

        binding.confirmButton.setOnClickListener {
            val phoneNumber = binding.phoneNumber.text.toString().trim()
            val password = binding.storePassword.text.toString().trim()
            if (phoneNumber.isEmpty() || password.isEmpty()) {
                showCustomToast("يرجى تعبئة جميع الحقول")
                return@setOnClickListener
            }
            viewModel.loginDelivery(phoneNumber, password)

        }

        binding.createNewAccount.setOnClickListener {
            var intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }


    }

    private fun observeErrorLoginLiveData() {
        viewModel.observeErrorLiveData().observe(this) { errorMsg ->
            showCustomToast(errorMsg)
        }
    }

    private fun observeLoginLiveData() {
        viewModel.observeLoginLiveData().observe(this){response ->
            val deliveryPresonId = response.user.id

            if (deliveryPresonId == 0) {
                showCustomToast("صار خطأ: ما وصل userId من السيرفر")
                return@observe
            }
            showCustomToast("يرجى ادخال رمز التحقق لتسحيل الدخول")
            var intent = Intent(this, OtpActivity::class.java)
            intent.putExtra("deliveryPresonId", deliveryPresonId)
            startActivity(intent)
            finish()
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