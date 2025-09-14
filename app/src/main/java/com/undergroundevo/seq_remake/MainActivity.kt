package com.undergroundevo.seq_remake

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat
import com.undergroundevo.seq_remake.databinding.MainActivityLayoutBinding

class MainActivity : AppCompatActivity() {
    lateinit var binding : MainActivityLayoutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = MainActivityLayoutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        WindowCompat.enableEdgeToEdge(window)
    }
}