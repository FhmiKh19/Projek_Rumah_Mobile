package com.example.projek_rumah_fahmi

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.example.projek_rumah_fahmi.Info.InfoActivity
import com.example.projek_rumah_fahmi.Info.WebViewActivity
import com.example.projek_rumah_fahmi.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Ambil data dari Intent persis seperti pola MessageActivity di fahmi_PraktikumMobile
        val nama = intent.getStringExtra("SENDER") ?: "Calm"
        val pesan = intent.getStringExtra("PESAN") ?: ""
        val emoji = intent.getStringExtra("EMOJI") ?: "😌"
        val time = intent.getStringExtra("TIME") ?: "Today, 09:30 AM"
        val tags = intent.getStringExtra("TAGS") ?: "☕ Coffee  •  🎓 University  •  🎨 Studio"

        // Pertemuan 5: Toolbar dijadikan ActionBar (judul, subjudul, tombol back)
        setSupportActionBar(binding.toolbarDetail)
        supportActionBar?.apply {
            title = "Detail Jurnal"
            subtitle = "Mood: $nama"
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            setHomeAsUpIndicator(R.drawable.ic_arrow_back)
        }

        binding.txtNama.text = nama
        binding.txtPesan.text = pesan
        binding.txtDetailEmoji.text = emoji
        binding.txtDetailTime.text = time
        binding.txtDetailTags.text = tags

        // Pertemuan 4: gambar pada halaman Detail (dimuat dengan Glide, gambar lokal sebagai cadangan)
        Glide.with(this)
            .load("https://picsum.photos/seed/mindspace-${nama.lowercase()}/800/400")
            .placeholder(R.drawable.man)
            .error(R.drawable.man)
            .centerCrop()
            .into(binding.imgDetailHeader)

        // Navigasi Kembali dari tombol sesuai pola btnKembali
        binding.btnKembali.setOnClickListener {
            finish()
        }
    }

    // Pertemuan 5: Option Menu di sisi kanan Toolbar
    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_detail, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                onBackPressedDispatcher.onBackPressed()
                true
            }
            R.id.action_share -> {
                // Implicit Intent: bagikan isi jurnal ke aplikasi lain
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "text/plain"
                    putExtra(
                        Intent.EXTRA_TEXT,
                        "Jurnal MindSpace (${binding.txtNama.text})\n${binding.txtPesan.text}"
                    )
                }
                startActivity(Intent.createChooser(shareIntent, "Bagikan jurnal lewat"))
                true
            }
            R.id.action_article -> {
                val intent = Intent(this, WebViewActivity::class.java)
                intent.putExtra(WebViewActivity.EXTRA_URL, WebViewActivity.DEFAULT_URL)
                intent.putExtra(WebViewActivity.EXTRA_TITLE, "Artikel Kesehatan Mental")
                startActivity(intent)
                true
            }
            R.id.action_info -> {
                startActivity(Intent(this, InfoActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
