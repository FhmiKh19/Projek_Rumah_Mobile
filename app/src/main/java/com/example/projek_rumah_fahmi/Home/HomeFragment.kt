package com.example.projek_rumah_fahmi.Home

import android.content.Context.MODE_PRIVATE
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.projek_rumah_fahmi.MainActivity
import com.example.projek_rumah_fahmi.Mood.MoodPrefs
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.TutorialActivity
import com.example.projek_rumah_fahmi.databinding.FragmentHomeBinding
import com.google.android.material.card.MaterialCardView
import com.google.android.material.snackbar.Snackbar

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val sharedPref = requireContext().getSharedPreferences("user_pref", MODE_PRIVATE)
        val username = sharedPref.getString("username", "Fahmi") ?: "Fahmi"
        binding.txtGreetingName.text = "$username 👋"

        // Tombol Tutorial / Panduan Fitur di Toolbar
        binding.btnTutorialTop.setOnClickListener {
            startActivity(Intent(requireContext(), TutorialActivity::class.java))
        }

        // Quick mood pick: kartu yang diklik jadi terpilih (sinkron dengan halaman Mood)
        highlightHomeMood(MoodPrefs.get(requireContext()))
        val moodMessages = mapOf(
            "Happy" to "Senang melihatmu bahagia hari ini! 😄",
            "Calm" to "Ketenangan adalah kunci kedamaian batin. 😌",
            "Okay" to "Hari yang tenang dan seimbang. Tetap semangat! 😐",
            "Sad" to "Tidak apa-apa merasa sedih. Ambil jeda sejenak ya. 😔",
            "Anxious" to "Tarik napas dalam-dalam. Semua akan baik-baik saja. 😰"
        )
        for ((mood, views) in homeMoodViews()) {
            views.first.setOnClickListener {
                MoodPrefs.set(requireContext(), mood)
                highlightHomeMood(mood)
                Snackbar.make(binding.root, moodMessages.getValue(mood), Snackbar.LENGTH_SHORT).show()
            }
        }

        // Navigasi ke Tab Mood Check-in
        binding.btnCheckInHome.setOnClickListener {
            (activity as? MainActivity)?.navigateToTab(R.id.nav_mood)
        }

        binding.txtSelectOne.setOnClickListener {
            (activity as? MainActivity)?.navigateToTab(R.id.nav_mood)
        }

        // Navigasi ke Tab Journal / History
        binding.txtHistoryLink.setOnClickListener {
            (activity as? MainActivity)?.navigateToTab(R.id.nav_journal)
        }

        // Breathing pacer play click
        binding.btnPlayBreathing.setOnClickListener {
            Snackbar.make(binding.root, "Memulai panduan pernapasan 3 menit...", Snackbar.LENGTH_LONG)
                .setAction("MULAI") {
                    Snackbar.make(binding.root, "Tarik napas... 1.. 2.. 3.. 4.. Hembuskan...", Snackbar.LENGTH_SHORT).show()
                }
                .show()
        }

        binding.btnQuickAlert.setOnClickListener {
            Snackbar.make(binding.root, "Pengingat check-in harian Anda aktif pada pukul 20:00", Snackbar.LENGTH_SHORT).show()
        }

        // ── ChipGroup Material (Pola P8) ──────────────────────────────────────
        binding.chipGroupFilter.setOnCheckedStateChangeListener { _, checkedIds ->
            val selectedChipId = checkedIds.firstOrNull()
            if (selectedChipId != null) {
                when (selectedChipId) {
                    R.id.chipMood -> (activity as? MainActivity)?.navigateToTab(R.id.nav_mood)
                    R.id.chipJournal -> (activity as? MainActivity)?.navigateToTab(R.id.nav_journal)
                    R.id.chipBreathe -> Snackbar.make(binding.root, "Latihan Pernapasan - Box Breathing dimulai!", Snackbar.LENGTH_SHORT).show()
                    R.id.chipTips -> Snackbar.make(binding.root, "Menampilkan Tips Wellness...", Snackbar.LENGTH_SHORT).show()
                    R.id.chipAll -> Snackbar.make(binding.root, "Menampilkan Semua Kategori", Snackbar.LENGTH_SHORT).show()
                }
            }
        }

        // ── Grid Layout Click Handlers ────────────────────────────────────────
        binding.gridItemMoodCheckin.setOnClickListener {
            (activity as? MainActivity)?.navigateToTab(R.id.nav_mood)
        }
        binding.gridItemBreathing.setOnClickListener {
            Snackbar.make(binding.root, "Memulai panduan pernapasan 3 menit...", Snackbar.LENGTH_LONG)
                .setAction("MULAI") {
                    Snackbar.make(binding.root, "Tarik napas... 1.. 2.. 3.. 4.. Hembuskan...", Snackbar.LENGTH_SHORT).show()
                }.show()
        }
        binding.gridItemJournal.setOnClickListener {
            (activity as? MainActivity)?.navigateToTab(R.id.nav_journal)
        }
        binding.gridItemStats.setOnClickListener {
            Snackbar.make(binding.root, "Fitur Statistik akan segera hadir! 📊", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun homeMoodViews(): Map<String, Pair<MaterialCardView, TextView>> = mapOf(
        "Happy" to (binding.cardMoodHappy to binding.txtHomeMoodHappy),
        "Calm" to (binding.cardMoodCalm to binding.txtHomeMoodCalm),
        "Okay" to (binding.cardMoodOkay to binding.txtHomeMoodOkay),
        "Sad" to (binding.cardMoodSad to binding.txtHomeMoodSad),
        "Anxious" to (binding.cardMoodAnxious to binding.txtHomeMoodAnxious)
    )

    private fun highlightHomeMood(selected: String) {
        val ctx = requireContext()
        val primary = ContextCompat.getColor(ctx, R.color.primary)
        val textPrimary = ContextCompat.getColor(ctx, R.color.text_primary)
        val density = resources.displayMetrics.density
        for ((mood, views) in homeMoodViews()) {
            val (card, label) = views
            val isSelected = mood == selected
            card.strokeColor =
                if (isSelected) primary else ContextCompat.getColor(ctx, MoodPrefs.borderColor(mood))
            card.strokeWidth = ((if (isSelected) 2f else 1f) * density).toInt()
            label.setTextColor(if (isSelected) primary else textPrimary)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
