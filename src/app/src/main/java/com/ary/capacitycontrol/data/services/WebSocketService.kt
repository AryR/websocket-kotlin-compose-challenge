package com.ary.capacitycontrol.data.services

import android.os.Handler
import android.os.Looper
import com.ary.capacitycontrol.data.models.EventData
import com.ary.capacitycontrol.data.models.SocketStateData
import com.google.gson.Gson
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import okhttp3.WebSocket
import okhttp3.WebSocketListener
import okhttp3.logging.HttpLoggingInterceptor
import javax.inject.Inject

class WebSocketService @Inject constructor() {
    private val client : OkHttpClient
    private var webSocket: WebSocket? = null
    private val handler = Handler(Looper.getMainLooper())
    private var reconnectInterval = 3000L
    private var lastState = SocketStateData.DISCONNECTED

    private val _events = Channel<EventData>(Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    private val _state = MutableStateFlow<SocketStateData>(SocketStateData.DISCONNECTED)
    val state = _state.asStateFlow()

    init {
        val loggingInterceptor = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        client = OkHttpClient.Builder()
            .addInterceptor(loggingInterceptor)
            .build()
    }

    fun connect(url: String) {
        val request: Request = Request.Builder().url(url).build()
        val listener = object : WebSocketListener() {

            override fun onMessage(webSocket: WebSocket, text: String) {
                try {
                    val eventData = Gson().fromJson(text, EventData::class.java)
                    if(eventData.isValid()) {
                        _events.trySend(eventData)
                    }
                }
                catch (_: Exception) {}
            }

            override fun onClosed(webSocket: WebSocket, code: Int, reason: String) {
                super.onClosed(webSocket, code, reason)
                _state.update { SocketStateData.DISCONNECTED }
            }

            override fun onFailure(webSocket: WebSocket, t: Throwable, response: Response?) {
                super.onFailure(webSocket, t, response)

                _state.update { SocketStateData.RECONNECTING }

                handler.postDelayed({
                    connect(url)
                }, reconnectInterval)
            }

            override fun onOpen(webSocket: WebSocket, response: Response) {
                super.onOpen(webSocket, response)

                _state.update { SocketStateData.CONNECTED }
            }
        }

        webSocket = client.newWebSocket(request, listener)
    }

    fun close() {
        webSocket?.close(1000, "Closing")
        client.dispatcher.executorService.shutdown()
    }

    fun setProcessingState(isProcessing : Boolean) {
        if(isProcessing){
            lastState = state.value
            _state.update { SocketStateData.PROCESSING }
        }
        else {
            _state.update { lastState }
        }
    }
}