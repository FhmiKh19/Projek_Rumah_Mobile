package com.example.projek_rumah_fahmi.Info

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.projek_rumah_fahmi.R
import com.example.projek_rumah_fahmi.databinding.ActivityWebViewBinding

/**
 * Pertemuan 5 - WebView
 * Menampilkan artikel kesehatan mental di dalam aplikasi.
 */
class WebViewActivity : AppCompatActivity() {

    private lateinit var binding: ActivityWebViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityWebViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val url = intent.getStringExtra(EXTRA_URL) ?: DEFAULT_URL
        val judul = intent.getStringExtra(EXTRA_TITLE) ?: "Artikel"

        setSupportActionBar(binding.toolbarWeb)
        supportActionBar?.apply {
            title = judul
            subtitle = "Memuat..."
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
            setHomeAsUpIndicator(R.drawable.ic_arrow_back)
        }
        binding.toolbarWeb.navigationIcon?.setTint(getColor(R.color.white))

        binding.webView.apply {
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            // Halaman tetap dibuka di dalam aplikasi, bukan di browser luar
            webViewClient = object : WebViewClient() {
                override fun onPageFinished(view: WebView?, url: String?) {
                    supportActionBar?.subtitle = view?.title
                }
            }
            // Progress bar mengikuti proses loading halaman
            webChromeClient = object : WebChromeClient() {
                override fun onProgressChanged(view: WebView?, newProgress: Int) {
                    binding.progressWeb.progress = newProgress
                    binding.progressWeb.visibility = if (newProgress < 100) View.VISIBLE else View.GONE
                }
            }
            loadUrl(url)
        }

        // Tombol back HP: mundur di riwayat WebView dulu, baru tutup halaman
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (binding.webView.canGoBack()) {
                    binding.webView.goBack()
                } else {
                    finish()
                }
            }
        })
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    companion object {
        const val EXTRA_URL = "EXTRA_URL"
        const val EXTRA_TITLE = "EXTRA_TITLE"
        const val DEFAULT_URL =
            "https://www.who.int/news-room/fact-sheets/detail/mental-health-strengthening-our-response"
    }
}
