package com.keepfound.app.utils

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import android.util.Log
import java.io.File
import java.io.IOException

class AudioRecorder(private val context: Context) {

    private var recorder: MediaRecorder? = null

    private fun createRecorder(): MediaRecorder {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            MediaRecorder(context)
        } else {
            MediaRecorder()
        }
    }

    fun start(outputFile: File) {
        createRecorder().apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            setOutputFile(outputFile.absolutePath)

            try {
                prepare()
                start()
                recorder = this
            } catch (e: IOException) {
                Log.e("AudioRecorder", "prepare() failed")
            }
        }
    }

    fun stop() {
        recorder?.apply {
            try {
                stop()
                release()
            } catch (e: Exception) {
                 Log.e("AudioRecorder", "stop() failed", e)
            }
        }
        recorder = null
    }
}
