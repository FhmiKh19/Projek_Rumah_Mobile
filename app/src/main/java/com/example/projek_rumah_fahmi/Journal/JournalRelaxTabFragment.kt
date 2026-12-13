package com.example.projek_rumah_fahmi.Journal

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.databinding.FragmentJournalTabRelaxBinding

class JournalRelaxTabFragment : Fragment() {

    private var _binding: FragmentJournalTabRelaxBinding? = null
    private val binding get() = _binding!!

    // Data sesi relaksasi & audio panduan bertema MindSpace
    private val relaxList = listOf(
        RelaxationModel(
            id = "1",
            title = "Box Breathing 4-4-4-4",
            category = "Pernapasan",
            duration = "3 Mnt",
            imageUrl = "https://picsum.photos/seed/relaxbreathe1/400/300",
            description = "Teknik napas kotak terbukti meredakan stres instan."
        ),
        RelaxationModel(
            id = "2",
            title = "Deep Forest Rain",
            category = "Suara Alam",
            duration = "15 Mnt",
            imageUrl = "https://picsum.photos/seed/relaxforest2/400/300",
            description = "Suara gemercik air hujan di hutan pinus untuk fokus."
        ),
        RelaxationModel(
            id = "3",
            title = "Night Sleep Waves",
            category = "Meditasi",
            duration = "20 Mnt",
            imageUrl = "https://picsum.photos/seed/relaxsleep3/400/300",
            description = "Deburan ombak lembut memandu tidur lelap alami."
        ),
        RelaxationModel(
            id = "4",
            title = "Sensory Grounding 5-4-3-2-1",
            category = "Pernapasan",
            duration = "5 Mnt",
            imageUrl = "https://picsum.photos/seed/relaxground4/400/300",
            description = "Redakan kepanikan dengan 5 sensasi inderawi."
        ),
        RelaxationModel(
            id = "5",
            title = "Morning Sunlight Mind",
            category = "Meditasi",
            duration = "10 Mnt",
            imageUrl = "https://picsum.photos/seed/relaxmorning5/400/300",
            description = "Afirmasi positif dan ketenangan menyambut hari baru."
        ),
        RelaxationModel(
            id = "6",
            title = "Zen Garden Bells",
            category = "Suara Alam",
            duration = "12 Mnt",
            imageUrl = "https://picsum.photos/seed/relaxzen6/400/300",
            description = "Aliran air bambu dan lonceng zen yang hening."
        ),
        RelaxationModel(
            id = "7",
            title = "Body Scan Relaxation",
            category = "Meditasi",
            duration = "8 Mnt",
            imageUrl = "https://picsum.photos/seed/relaxscan7/400/300",
            description = "Pelepasan ketegangan dari otot kepala hingga kaki."
        ),
        RelaxationModel(
            id = "8",
            title = "Mountain Campfire Night",
            category = "Suara Alam",
            duration = "25 Mnt",
            imageUrl = "https://picsum.photos/seed/relaxcamp8/400/300",
            description = "Kehangatan suara gemertak kayu api di pegunungan."
        ),
        RelaxationModel(
            id = "9",
            title = "4-7-8 Sleep Breathing",
            category = "Pernapasan",
            duration = "4 Mnt",
            imageUrl = "https://picsum.photos/seed/relaxsleepbreath9/400/300",
            description = "Ritme napas relaksasi dalam sebelum tidur malam."
        ),
        RelaxationModel(
            id = "10",
            title = "River Stream Harmony",
            category = "Suara Alam",
            duration = "18 Mnt",
            imageUrl = "https://picsum.photos/seed/relaxriver10/400/300",
            description = "Gemericik air sungai alami meredakan lelah mental."
        )
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentJournalTabRelaxBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup RecyclerView Grid 2 Kolom (Pola Pertemuan 10)
        val relaxAdapter = RelaxationAdapter(relaxList) { selectedItem ->
            Toast.makeText(
                requireContext(),
                "Memulai sesi: ${selectedItem.title} (${selectedItem.duration}) 🎧",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.rvRelaxation.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = relaxAdapter
        }

        // Filter ChipGroup (Pola Pertemuan 10)
        binding.chipGroupRelaxFilter.setOnCheckedStateChangeListener { _, checkedIds ->
            val selectedId = checkedIds.firstOrNull()
            val filtered = when (selectedId) {
                R.id.chipRelaxPernapasan -> relaxList.filter { it.category == "Pernapasan" }
                R.id.chipRelaxMeditasi -> relaxList.filter { it.category == "Meditasi" }
                R.id.chipRelaxSuaraAlam -> relaxList.filter { it.category == "Suara Alam" }
                else -> relaxList
            }
            relaxAdapter.updateData(filtered)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
