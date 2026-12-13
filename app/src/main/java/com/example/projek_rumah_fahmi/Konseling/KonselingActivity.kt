package com.example.projek_rumah_fahmi.Konseling

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.projek_rumah_fahmi.databinding.ActivityKonselingBinding
import com.google.android.material.tabs.TabLayoutMediator

/**
 * Pertemuan 13 - Halaman "Konseling Online" (REST API Supabase)
 * Berisi 2 tab, masing-masing mewakili 1 tabel di Supabase:
 *   Tab 0 -> mobile.konselor
 *   Tab 1 -> mobile.jadwal_konseling
 */
class KonselingActivity : AppCompatActivity() {
    private lateinit var binding: ActivityKonselingBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityKonselingBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        binding.btnBack.setOnClickListener { finish() }

        binding.viewPagerKonseling.adapter = KonselingTabsAdapter(this)
        TabLayoutMediator(binding.tabLayoutKonseling, binding.viewPagerKonseling) { tab, position ->
            tab.text = if (position == 0) "Konselor" else "Jadwal Sesi"
        }.attach()
    }
}
