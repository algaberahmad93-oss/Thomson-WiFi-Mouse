package com.thomson.wifimouse.phone

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import java.net.DatagramPacket
import java.net.DatagramSocket
import java.net.InetAddress

class MainActivity : Activity() {
    private lateinit var host: EditText
    private fun send(command: String) {
        val ip = host.text.toString().trim()
        Thread {
            try {
                val data = command.toByteArray()
                DatagramSocket().use { it.send(DatagramPacket(data, data.size, InetAddress.getByName(ip), 39172)) }
            } catch (_: Exception) { runOnUiThread { Toast.makeText(this, "Check TV IP and Wi-Fi", Toast.LENGTH_SHORT).show() } }
        }.start()
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply { orientation = 1; setPadding(20,24,20,20) }
        root.addView(TextView(this).apply { text = "THOMSON WIFI REMOTE"; textSize = 22f; gravity = Gravity.CENTER })
        host = EditText(this).apply { hint = "TV IP address (example 192.168.1.20)"; setSingleLine() }
        root.addView(host)
        val pad = GridLayout(this).apply { columnCount = 3 }
        listOf("↑" to "UP","←" to "LEFT","OK" to "OK","→" to "RIGHT","↓" to "DOWN","Back" to "BACK","Home" to "HOME","Vol +" to "VOL_UP","Vol −" to "VOL_DOWN").forEach { (label,cmd) ->
            pad.addView(Button(this).apply { text=label; setOnClickListener { send(cmd) } }, GridLayout.LayoutParams().apply { width=0; columnSpec=GridLayout.spec(GridLayout.UNDEFINED,1f) })
        }
        root.addView(pad)
        root.addView(TextView(this).apply { text = "Touchpad and mouse pointer will be enabled after TV receiver permissions and input integration are completed." })
        setContentView(root)
    }
}
