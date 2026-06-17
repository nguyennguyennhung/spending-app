package com.example.spendingapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.compose.ui.graphics.Color

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val amount: Double,
    val note: String,
    val date: Long,
    val category: String,
    val isExpense: Boolean = true
)

data class TransactionCategory(
    val name: String,
    val icon: String,
    val color: Color
)

object TransactionConstants {
    val categories = listOf(
        TransactionCategory("Ăn uống", "🍔", Color(0xFFFF9800)),
        TransactionCategory("Di chuyển", "🚗", Color(0xFF2196F3)),
        TransactionCategory("Mua sắm", "🛍️", Color(0xFFE91E63)),
        TransactionCategory("Nhà cửa", "🏠", Color(0xFF4CAF50)),
        TransactionCategory("Tiện ích", "💡", Color(0xFF9C27B0)),
        TransactionCategory("Khác", "📦", Color(0xFF607D8B))
    )

    val incomeCategories = listOf(
        TransactionCategory("Lương", "💵", Color(0xFF4CAF50)),
        TransactionCategory("Thưởng", "🎁", Color(0xFFFFC107)),
        TransactionCategory("Đầu tư", "📈", Color(0xFF00BCD4)),
        TransactionCategory("Khác", "💰", Color(0xFF8BC34A))
    )

    fun getIconForCategory(name: String): String {
        return (categories + incomeCategories).find { it.name == name }?.icon ?: "💰"
    }

    fun getColorForCategory(name: String): Color {
        return (categories + incomeCategories).find { it.name == name }?.color ?: Color.Gray
    }
}
