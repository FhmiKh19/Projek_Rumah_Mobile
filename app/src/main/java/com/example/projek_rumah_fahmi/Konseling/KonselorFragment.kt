package com.example.projek_rumah_fahmi.Konseling

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.projek_rumah_fahmi.data.api.ApiError
import com.example.projek_rumah_fahmi.data.api.RetrofitClient
import com.example.projek_rumah_fahmi.data.model.Konselor
import com.example.projek_rumah_fahmi.databinding.FragmentKonselingListBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.launch

/**
 * Tab "Konselor": CRUD tabel mobile.konselor lewat Retrofit.
 * GET di loadKonselor(), POST/PATCH di KonselorFormActivity, DELETE di confirmDelete().
 */
class KonselorFragment : Fragment() {
    private var _binding: FragmentKonselingListBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: KonselorAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentKonselingListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.tvSubtitle.text = "Daftar konselor dari database online Supabase."
        binding.tvEmptyTitle.text = "Belum ada konselor"
        binding.tvEmptyDesc.text = "Tekan tombol + untuk menambah konselor."
        binding.fabAdd.contentDescription = "Tambah konselor"

        adapter = KonselorAdapter(
            onEdit = { openForm(it) },
            onDelete = { confirmDelete(it) }
        )
        binding.rvData.layoutManager = LinearLayoutManager(requireContext())
        binding.rvData.adapter = adapter
        binding.fabAdd.setOnClickListener { openForm() }
        binding.swipeRefresh.setOnRefreshListener { loadKonselor() }
    }

    // Muat ulang setiap kembali dari form
    override fun onResume() {
        super.onResume()
        if (_binding != null) loadKonselor()
    }

    private fun openForm(k: Konselor? = null) {
        val intent = Intent(requireContext(), KonselorFormActivity::class.java)
        if (k != null) {
            intent.putExtra("id", k.id)
            intent.putExtra("nama", k.nama)
            intent.putExtra("spesialisasi", k.spesialisasi)
            intent.putExtra("no_whatsapp", k.noWhatsapp)
            intent.putExtra("pengalaman_tahun", k.pengalamanTahun)
        }
        startActivity(intent)
    }

    // READ -> GET /rest/v1/konselor
    private fun loadKonselor() {
        binding.swipeRefresh.isRefreshing = true
        viewLifecycleOwner.lifecycleScope.launch {
            try {
                val data = RetrofitClient.konselorService.getKonselor(RetrofitClient.API_KEY)
                val b = _binding ?: return@launch
                adapter.updateData(data)
                b.layoutEmpty.isVisible = data.isEmpty()
            } catch (e: Exception) {
                if (_binding != null) toast("Gagal memuat konselor → ${ApiError.from(e)}")
            } finally {
                _binding?.swipeRefresh?.isRefreshing = false
            }
        }
    }

    // DELETE -> DELETE /rest/v1/konselor?id=eq.N
    private fun confirmDelete(k: Konselor) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Hapus Konselor")
            .setMessage("Hapus '${k.nama}'? Semua jadwal sesi dengan konselor ini juga ikut terhapus.")
            .setNegativeButton("Batal", null)
            .setPositiveButton("Hapus") { _, _ ->
                viewLifecycleOwner.lifecycleScope.launch {
                    try {
                        val response = RetrofitClient.konselorService.deleteKonselor(
                            RetrofitClient.API_KEY, "eq.${k.id}"
                        )
                        if (response.isSuccessful) {
                            toast("Konselor dihapus")
                            loadKonselor()
                        } else toast(ApiError.from(response))
                    } catch (e: Exception) {
                        toast("Koneksi gagal: ${ApiError.from(e)}")
                    }
                }
            }
            .show()
    }

    private fun toast(msg: String) =
        Toast.makeText(requireContext(), msg, Toast.LENGTH_LONG).show()

    override fun onDestroyView() {
        binding.rvData.adapter = null
        _binding = null
        super.onDestroyView()
    }
}
