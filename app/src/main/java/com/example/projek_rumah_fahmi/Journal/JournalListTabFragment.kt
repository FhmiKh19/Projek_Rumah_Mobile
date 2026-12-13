package com.example.projek_rumah_fahmi.Journal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projek_rumah_fahmi.MainActivity
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.databinding.FragmentJournalTabListBinding

class JournalListTabFragment : Fragment() {

    private var _binding: FragmentJournalTabListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentJournalTabListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Data entri jurnal MindSpace
        val journalEntries = listOf(
            JournalModel(
                moodEmoji = "😌",
                moodName = "Calm",
                moodBgColor = "#EDEFFE",
                moodTextColor = "#5B6FE8",
                timeAgo = "Today, 09:30 AM",
                note = "Menikmati secangkir kopi pagi yang tenang sambil menyelesaikan tugas UI design. Merasa seimbang dan siap untuk kuliah.",
                tag1 = "☕ Coffee",
                tag2 = "🎓 University",
                tag3 = "🎨 Studio"
            ),
            JournalModel(
                moodEmoji = "😄",
                moodName = "Happy",
                moodBgColor = "#FFF8E6",
                moodTextColor = "#8A6508",
                timeAgo = "Yesterday, 08:15 PM",
                note = "Sesi belajar kelompok yang seru bersama teman-teman kampus. Sprint tugas berhasil selesai lebih cepat dari jadwal.",
                tag1 = "👥 Friends",
                tag2 = "✓ Sprint Done",
                tag3 = null
            ),
            JournalModel(
                moodEmoji = "😐",
                moodName = "Okay",
                moodBgColor = "#E6F8EE",
                moodTextColor = "#1F7D4E",
                timeAgo = "23 Oct, 06:40 PM",
                note = "Hari kuliah yang padat dengan presentasi berturut-turut. Lelah namun bersyukur semuanya berjalan dengan lancar.",
                tag1 = "👤 Lectures",
                tag2 = "🛌 Rest Needed",
                tag3 = null
            )
        )

        // Setup RecyclerView dengan LinearLayoutManager
        val journalAdapter = JournalAdapter(journalEntries)
        binding.rvJournalEntries.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = journalAdapter
        }

        // Tombol tambah jurnal baru -> Navigasi ke Mood Check-in
        binding.btnAddJournalEntry.setOnClickListener {
            (activity as? MainActivity)?.navigateToTab(R.id.nav_mood)
        }

        // Kartu banner refleksi mingguan -> Berpindah ke Tab Refleksi (Tab 1)
        binding.cardWeeklyReflection.setOnClickListener {
            (parentFragment as? JournalFragment)?.selectTab(1)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
