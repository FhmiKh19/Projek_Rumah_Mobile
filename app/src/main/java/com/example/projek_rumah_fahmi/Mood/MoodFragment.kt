package com.example.projek_rumah_fahmi.Mood

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.projek_rumah_fahmi.MainActivity
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.databinding.FragmentMoodBinding
import com.google.android.material.card.MaterialCardView
import com.google.android.material.snackbar.Snackbar

class MoodFragment : Fragment() {

    private var _binding: FragmentMoodBinding? = null
    private val binding get() = _binding!!

    private var selectedMood = MoodPrefs.DEFAULT_MOOD

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMoodBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Mood Selection (tampilkan mood yang tersimpan, default Calm)
        selectMood(MoodPrefs.get(requireContext()))
        binding.cardOptionHappy.setOnClickListener { selectMood("Happy") }
        binding.cardOptionCalm.setOnClickListener { selectMood("Calm") }
        binding.cardOptionOkay.setOnClickListener { selectMood("Okay") }
        binding.cardOptionSad.setOnClickListener { selectMood("Sad") }
        binding.cardOptionAnxious.setOnClickListener { selectMood("Anxious") }

        // Setup Tag Chips Toggle
        val chips = listOf(
            binding.chipAcademics, binding.chipRest, binding.chipFitness,
            binding.chipFriends, binding.chipNature, binding.chipSleep
        )
        for (chip in chips) {
            chip.setOnClickListener {
                chip.isSelected = !chip.isSelected
                if (chip.isSelected) {
                    chip.setBackgroundResource(R.drawable.bg_circle_purple)
                    chip.backgroundTintList = ContextCompat.getColorStateList(requireContext(), R.color.primary)
                    chip.setTextColor(ContextCompat.getColor(requireContext(), R.color.white))
                } else {
                    chip.setBackgroundResource(R.drawable.bg_chip)
                    chip.backgroundTintList = null
                    chip.setTextColor(ContextCompat.getColor(requireContext(), R.color.tag_text))
                }
            }
        }

        // TextWatcher for Character Count
        binding.edtThoughts.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val len = s?.length ?: 0
                binding.txtCharCount.text = "$len / 280"
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Save Button Click
        binding.btnSaveMood.setOnClickListener {
            val thoughts = binding.edtThoughts.text.toString().trim()
            val message = if (thoughts.isNotEmpty()) {
                "Mood ($selectedMood) dan catatan berhasil disimpan! ✨"
            } else {
                "Mood ($selectedMood) berhasil dicatat ke grafik mingguan! ✨"
            }

            Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG)
                .setAction("LIHAT JURNAL") {
                    (activity as? MainActivity)?.navigateToTab(R.id.nav_journal)
                }
                .show()
        }

        // Back Button to Home
        binding.btnBackMood.setOnClickListener {
            (activity as? MainActivity)?.navigateToTab(R.id.nav_home)
        }
    }

    private fun selectMood(mood: String) {
        selectedMood = mood
        MoodPrefs.set(requireContext(), mood)
        val ctx = requireContext()
        val primary = ContextCompat.getColor(ctx, R.color.primary)
        val textPrimary = ContextCompat.getColor(ctx, R.color.text_primary)
        val density = resources.displayMetrics.density

        val options = listOf(
            MoodOption("Happy", binding.cardOptionHappy, binding.txtMoodHappy, binding.badgeCurrentHappy, binding.indicatorHappy),
            MoodOption("Calm", binding.cardOptionCalm, binding.txtMoodCalm, binding.badgeCurrentCalm, binding.indicatorCalm),
            MoodOption("Okay", binding.cardOptionOkay, binding.txtMoodOkay, binding.badgeCurrentOkay, binding.indicatorOkay),
            MoodOption("Sad", binding.cardOptionSad, binding.txtMoodSad, binding.badgeCurrentSad, binding.indicatorSad),
            MoodOption("Anxious", binding.cardOptionAnxious, binding.txtMoodAnxious, binding.badgeCurrentAnxious, binding.indicatorAnxious)
        )

        for (option in options) {
            val isSelected = option.mood == mood
            option.card.strokeColor =
                if (isSelected) primary else ContextCompat.getColor(ctx, MoodPrefs.borderColor(option.mood))
            option.card.strokeWidth = ((if (isSelected) 2f else 1f) * density).toInt()
            option.title.setTextColor(if (isSelected) primary else textPrimary)
            option.badge.visibility = if (isSelected) View.VISIBLE else View.GONE
            if (isSelected) {
                option.indicator.setBackgroundResource(R.drawable.bg_circle_purple)
                option.indicator.backgroundTintList = null
                option.indicator.setImageResource(R.drawable.ic_check)
            } else {
                option.indicator.setBackgroundResource(R.drawable.bg_chip)
                option.indicator.backgroundTintList = ColorStateList.valueOf(Color.WHITE)
                option.indicator.setImageDrawable(null)
            }
        }
    }

    private data class MoodOption(
        val mood: String,
        val card: MaterialCardView,
        val title: TextView,
        val badge: TextView,
        val indicator: ImageView
    )

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
