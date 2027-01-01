package com.simsim.ai.connection.api

import com.simsim.ai.core.model.ConnectionStatus
import com.simsim.ai.core.model.WhatsAppAccount
import kotlinx.coroutines.flow.Flow

/** Contract only. Concrete providers are implemented in later phases. */
interface ConnectionProvider {
    val type: com.simsim.ai.core.model.ConnectionType
    suspend fun connect(account: WhatsAppAccount): Result<Unit>
    suspend fun disconnect(accountId: String): Result<Unit>
    suspend fun status(accountId: String): ConnectionStatus
    fun observeStatus(accountId: String): Flow<ConnectionStatus>
}
