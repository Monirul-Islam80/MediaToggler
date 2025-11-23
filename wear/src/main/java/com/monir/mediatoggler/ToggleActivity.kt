package com.monir.mediatoggler

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.TextView
import com.google.android.gms.wearable.Wearable

class ToggleActivity : Activity() {

    private lateinit var statusText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        statusText = TextView(this)
        statusText.text = "Connecting..."
        statusText.gravity = android.view.Gravity.CENTER
        statusText.setBackgroundColor(android.graphics.Color.BLACK)
        statusText.setTextColor(android.graphics.Color.WHITE)
        setContentView(statusText)

        sendMessageAndExit()
    }

    private fun sendMessageAndExit() {
        Wearable.getNodeClient(this).connectedNodes.addOnSuccessListener { nodes ->
            if (nodes.isEmpty()) {
                statusText.text = "No Phone Connected"
                closeAfterDelay()
                return@addOnSuccessListener
            }

            val messagePath = "/toggle_music"
            val uniquePayload = System.currentTimeMillis().toString().toByteArray()

            nodes.forEach { node ->
                statusText.text = "Found: ${node.displayName}"

                Wearable.getMessageClient(this).sendMessage(node.id, messagePath, uniquePayload)
                    .addOnSuccessListener {
                        statusText.text = "One Tap Toggle"
                        closeAfterDelay()
                    }
                    .addOnFailureListener { e ->
                        statusText.text = "Fail: ${e.message}"
                        closeAfterDelay()
                    }
            }
        }.addOnFailureListener {
            statusText.text = "Bluetooth Error"
            closeAfterDelay()
        }
    }

    private fun closeAfterDelay() {
        Handler(Looper.getMainLooper()).postDelayed({
            finishAndRemoveTask()
        }, 1000)
    }
}