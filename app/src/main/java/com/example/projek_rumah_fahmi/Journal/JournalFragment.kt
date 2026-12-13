package com.example.projek_rumah_fahmi.Journal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.databinding.FragmentJournalBinding
import com.google.android.material.snackbar.Snackbar
import com.google.android.material.tabs.TabLayoutMediator

class JournalFragment : Fragment() {

    private var _binding: FragmentJournalBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentJournalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. Inisialisasi adapter ViewPager2 (Pola Pertemuan 10)
        val tabsAdapter = JournalTabsAdapter(this)
        binding.viewPagerJournal.adapter = tabsAdapter

        // 2. Hubungkan TabLayout & ViewPager2 via TabLayoutMediator (Pola Pertemuan 10)
        // Kustomisasi tab dengan judul, ikon berbeda, dan notifikasi badge (angka & titik)
        TabLayoutMediator(binding.tabLayoutJournal, binding.viewPagerJournal) { tab, position ->
            when (position) {
                0 -> {
                    tab.text = "Jurnal"
                    tab.icon = ContextCompat.getDrawable(requireContext(), R.drawable.ic_nav_journal)
                    // Badge dengan angka (Tahap 2.1 Modul)
                    val badge = tab.getOrCreateBadge()
                    badge.isVisible = true
                    badge.number = 3
                }
                1 -> {
                    tab.text = "Refleksi"
                    tab.icon = ContextCompat.getDrawable(requireContext(), R.drawable.ic_bulb)
                }
                2 -> {
                    tab.text = "Relaksasi"
                    tab.icon = ContextCompat.getDrawable(requireContext(), R.drawable.ic_wave)
                    // Badge titik tanpa angka (Tahap 2.1 Modul)
                    val badge = tab.getOrCreateBadge()
                    badge.isVisible = true
                }
            }
        }.attach()

        // Notifikasi klik pada ikon lonceng di Top Bar
        binding.imgNotificationTop.setOnClickListener {
            Snackbar.make(binding.root, "Semua pengingat jurnal harianmu aktif.", Snackbar.LENGTH_SHORT).show()
        }
    }

    // Helper navigasi antar tab dari child fragment
    fun selectTab(position: Int) {
        if (_binding != null && position in 0..2) {
            binding.viewPagerJournal.currentItem = position
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
