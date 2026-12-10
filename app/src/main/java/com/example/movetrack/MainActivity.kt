package com.example.movetrack

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.movetrack.databinding.ActivityMainBinding
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        showCurrentDate()
        loadDashboardDemoData()
        setupActions()
    }

    private fun showCurrentDate() {
        val dateFormat = SimpleDateFormat("EEEE, dd MMMM yyyy", Locale("id", "ID"))
        binding.tvToday.text = dateFormat.format(Date()).uppercase(Locale("id", "ID"))
    }

    /**
     * Data berikut masih berupa data simulasi untuk preview dashboard.
     * Nantinya bagian ini dapat diganti dengan data dari Room Database.
     */
    private fun loadDashboardDemoData() {
        binding.tvActivityCount.text = "12"
        binding.tvTotalDuration.text = "385"
        binding.tvAverageDuration.text = "32"
        binding.tvFavoriteActivity.text = "Walking"
    }

    private fun setupActions() {
        // Membuka halaman tambah aktivitas
        binding.fabAddActivity.setOnClickListener {
            val intent = Intent(this, ActivityFormActivity::class.java)
            startActivity(intent)
        }

        // Membuka halaman daftar aktivitas
        binding.tvSeeAll.setOnClickListener {
            val intent = Intent(this, ActivityListActivity::class.java)
            startActivity(intent)
        }
    }
}
