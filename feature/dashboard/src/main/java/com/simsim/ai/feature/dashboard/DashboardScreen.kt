package com.simsim.ai.feature.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

private data class DashboardTile(val title: String, val detail: String)

@Composable
fun DashboardScreen() {
    val tiles = listOf(
        DashboardTile("الحسابات", "إدارة حسابات واتساب والاتصال"),
        DashboardTile("المحادثات", "صندوق وارد موحد"),
        DashboardTile("الأتمتة", "قواعد الرد والمهام"),
        DashboardTile("المساعد الذكي", "تكامل Smart Advisor"),
        DashboardTile("الحملات", "إدارة التواصل المصرّح به"),
        DashboardTile("الإحصائيات", "حالة التشغيل والأحداث")
    )

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        Text("SIMSIM AI", style = MaterialTheme.typography.headlineMedium)
        Text("إدارة أعمالك ومحادثاتك بذكاء", color = MaterialTheme.colorScheme.secondary)
        Row(modifier = Modifier.fillMaxWidth()) {
            Text("حالة النظام", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.weight(1f))
            Text("مرحلة التأسيس", color = MaterialTheme.colorScheme.secondary)
        }
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(tiles) { tile ->
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
                    Column(Modifier.padding(16.dp)) {
                        Text(tile.title, style = MaterialTheme.typography.titleMedium)
                        Spacer(Modifier.height(8.dp))
                        Text(tile.detail, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}
