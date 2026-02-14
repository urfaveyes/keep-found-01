package com.keepfound.app.utils

import android.media.MediaPlayer
import android.util.Log
import java.io.File
import java.io.IOException

class AudioPlayer {

    private var player: MediaPlayer? = null

    fun start(filePath: String) {
        stop() // Stop previous playback if any
        
        player = MediaPlayer().apply {
            try {
                setDataSource(filePath)
                prepare()
                start()
                setOnCompletionListener { 
                    stop() 
                }
            } catch (e: IOException) {
                Log.e("AudioPlayer", "prepare() failed")
            }
        }
    }

    fun stop() {
        player?.release()
        player = null
    }
}
