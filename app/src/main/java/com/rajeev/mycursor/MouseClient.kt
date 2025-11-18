package com.rajeev.mycursor

import android.util.Log
import java.io.OutputStream
import java.net.Socket

private const val TAG_CLIENT = "MouseClient"
class MouseClient(private val host: String, private val port: Int) {

    private var socket: Socket? = null
    private var output: OutputStream? = null

    fun connect() {
        Log.d(TAG_CLIENT, "Attempting to connect to $host:$port...")
        Thread {
            try {
                socket = Socket(host, port)
                output = socket!!.getOutputStream()
                Log.i(TAG_CLIENT, "Connection successful to $host:$port")
            } catch (e: Exception) {
                // Log the exception for connection failure
                Log.e(TAG_CLIENT, "Connection failed: ${e.message}", e)
            }
        }.start()
    }

    fun send(json: String) {
        // Log the JSON data being sent
        Log.v(TAG_CLIENT, "Attempting to send data: $json")
        Thread {
            try {
                val dataToSend = json + "\n"
                output?.write(dataToSend.toByteArray())
                output?.flush()
                // Log success or the data sent
                Log.d(TAG_CLIENT, "Data successfully sent: $dataToSend")
            } catch (e: Exception) {
                // Log the exception for send failure
                Log.e(TAG_CLIENT, "Failed to send data: ${e.message}", e)
            }
        }.start()
    }

    fun close() {
        Log.d(TAG_CLIENT, "Attempting to close socket connection.")
        try {
            socket?.close()
            Log.i(TAG_CLIENT, "Socket connection closed successfully.")
        } catch (e: Exception) {
            Log.e(TAG_CLIENT, "Error closing socket: ${e.message}", e)
        }
    }
}