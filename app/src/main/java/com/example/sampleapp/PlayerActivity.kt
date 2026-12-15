package com.example.sampleapp

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class PlayerActivity : AppCompatActivity() {

    private lateinit var player: ExoPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_player)

        val playerView = findViewById<PlayerView>(R.id.playerView)
        player = ExoPlayer.Builder(this).build()
        playerView.player = player

        val animeId = intent.getIntExtra("anime_id", -1)
        if (animeId == -1) {
            Toast.makeText(this, "ID tidak valid", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        val api = Retrofit.Builder()
            .baseUrl("https://ani.emmmm.eu.org/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(VodApi::class.java)

        lifecycleScope.launch {
            try {
                val response = api.getVod(animeId)
                val url = response.url ?: response.play_url
                if (url.isNullOrEmpty()) {
                    Toast.makeText(
                        this@PlayerActivity,
                        "URL video kosong",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    player.setMediaItem(MediaItem.fromUri(url))
                    player.prepare()
                    player.playWhenReady = true
                }
            } catch (e: Exception) {
                Toast.makeText(
                    this@PlayerActivity,
                    "Gagal memuat video: ${e.message}",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        player.release()
    }
}
