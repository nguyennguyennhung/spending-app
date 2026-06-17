package com.example.spendingapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.spendingapp.data.TransactionConstants
import com.example.spendingapp.viewmodel.SpendingViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StatisticsScreen(
    viewModel: SpendingViewModel = viewModel()
) {
    val transactions by viewModel.allTransactions.collectAsState(initial = emptyList())
    
    // Lọc danh sách chỉ lấy khoản CHI TIÊU
    val expenseTransactions = transactions.filter { it.isExpense }
    val totalExpense = expenseTransactions.sumOf { it.amount }

    // Nhóm theo danh mục và tính tổng từng loại
    val categoryStats = expenseTransactions
        .groupBy { it.category }
        .mapValues { entry -> entry.value.sumOf { it.amount } }
        .toList()
        .sortedByDescending { it.second } // Sắp xếp cái nào tiêu nhiều nhất lên đầu

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Thống kê chi tiêu", fontWeight = FontWeight.Bold) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            // Hiển thị Tổng chi tiêu của tháng
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFF5252).copy(alpha = 0.1f)),
                shape = RoundedCornerShape(24.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("Tổng chi tiêu", color = Color.Gray, fontSize = 14.sp)
                    Text(
                        "${String.format("%,.0f", totalExpense)} đ",
                        color = Color(0xFFFF5252),
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Phân tích danh mục", fontWeight = FontWeight.Bold, fontSize = 18.sp)
            
            Spacer(modifier = Modifier.height(16.dp))

            if (categoryStats.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Chưa có dữ liệu chi tiêu", color = Color.Gray)
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    items(categoryStats) { (categoryName, amount) ->
                        val percentage = if (totalExpense > 0) (amount / totalExpense).toFloat() else 0f
                        CategoryStatItem(categoryName, amount, percentage)
                    }
                }
            }
        }
    }
}

@Composable
fun CategoryStatItem(name: String, amount: Double, percentage: Float) {
    val color = TransactionConstants.getColorForCategory(name)
    val icon = TransactionConstants.getIconForCategory(name)

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(color.copy(alpha = 0.1f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(icon, fontSize = 20.sp)
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(name, fontWeight = FontWeight.Bold)
            }
            Text(
                "${String.format("%,.0f", amount)} đ",
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )
        }
        
        Spacer(modifier = Modifier.height(8.dp))
        
        // Thanh tiến trình (ProgressBar) thể hiện phần trăm
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .background(Color(0xFFF0F0F0), RoundedCornerShape(4.dp))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(percentage)
                    .fillMaxHeight()
                    .background(color, RoundedCornerShape(4.dp))
            )
        }
        
        Text(
            text = "${(percentage * 100).toInt()}%",
            fontSize = 12.sp,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.End).padding(top = 4.dp)
        )
    }
}
