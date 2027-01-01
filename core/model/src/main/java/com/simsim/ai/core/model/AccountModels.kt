package com.simsim.ai.core.model

enum class ConnectionType { CLOUD_API, LINKED_DEVICE }
enum class ConnectionStatus { DISCONNECTED, CONNECTING, CONNECTED, RECONNECTING, ERROR }

data class WhatsAppAccount(
    val id: String,
    val displayName: String,
    val connectionType: ConnectionType,
    val status: ConnectionStatus = ConnectionStatus.DISCONNECTED
)
