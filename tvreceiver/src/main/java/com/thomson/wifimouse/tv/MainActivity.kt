package com.thomson.wifimouse.tv

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView
import java.net.DatagramPacket
import java.net.DatagramSocket

class MainActivity : Activity() {
    @Volatile private var running = true
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val info = TextView(this).apply {
            text = "THOMSON WIFI RECEIVER\n\nWaiting for remote commands on UDP port 39172.\n\nThis starter build receives commands only. Pointer overlay and system input control require TV firmware permission testing."
            textSize = 20f; gravity = Gravity.CENTER; setPadding(28,28,28,28)
        }
        setContentView(info)
        Thread {
            try {
                DatagramSocket(39172).use { socket ->
                    val buffer = ByteArray(512)
                    while (running) {
                        val packet = DatagramPacket(buffer, buffer.size)
                        socket.receive(packet)
                        val command = String(packet.data, 0, packet.length)
                        runOnUiThread { info.text = "THOMSON WIFI RECEIVER\n\nLast command: $command\n\nUDP port: 39172" }
                    }
                }
            } catch (_: Exception) {}
        }.start()
    }
    override fun onDestroy() { running = false; super.onDestroy() }
}
