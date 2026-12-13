package com.example.projek_rumah_fahmi.Journal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.projek_rumah_fahmi.MainActivity
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.databinding.FragmentJournalTabReflectionBinding
import com.google.android.material.snackbar.Snackbar

class JournalReflectionTabFragment : Fragment() {

    private var _binding: FragmentJournalTabReflectionBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentJournalTabReflectionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Interaksi klik prompt refleksi untuk mencatat pikiran
        binding.cardPromptGrowth.setOnClickListener {
            showPromptSnackbar("Refleksi Pertumbuhan: Ingin mencatatnya ke jurnal?")
        }

        binding.cardPromptGratitude.setOnClickListener {
            showPromptSnackbar("Rasa Syukur: Tuliskan 3 hal baik ini ke catatanmu!")
        }

        binding.cardPromptRelease.setOnClickListener {
            showPromptSnackbar("Melepaskan Kekhawatiran: Ambil napas dalam & rileks.")
        }
    }

    private fun showPromptSnackbar(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG)
            .setAction("TULIS") {
                (activity as? MainActivity)?.navigateToTab(R.id.nav_mood)
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
