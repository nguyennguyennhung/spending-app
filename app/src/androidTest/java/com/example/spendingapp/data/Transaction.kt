package com.example.spendingapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

// @Entity báo cho Android biết: Đây là một cái bảng trong Database
@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true) // Tự động đánh số thứ tự 1, 2, 3...
    val id: Int = 0,
    val amount: Double,  // Số tiền
    val note: String,    // Ghi chú
    val date: Long,      // Ngày tháng (lưu dạng số để dễ tính toán)
    val category: String // Danh mục (Ăn uống, Di chuyển...)
)
