package com.example.spendingapp.ui.screens

import android.app.DatePickerDialog
import android.widget.DatePicker
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.spendingapp.viewmodel.SpendingViewModel
import com.example.spendingapp.data.TransactionConstants
import com.example.spendingapp.data.TransactionCategory
import java.text.DecimalFormat
import java.text.SimpleDateFormat
import java.util.*

// Bộ định dạng dấu chấm phân cách (1.000.000)
class CurrencyVisualTransformation : VisualTransformation {
    override fun filter(text: AnnotatedString): TransformedText {
        val originalText = text.text
        if (originalText.isEmpty()) return TransformedText(text, OffsetMapping.Identity)

        val formatted = DecimalFormat("#,###").format(originalText.toLong()).replace(",", ".")
        
        val offsetMapping = object : OffsetMapping {
            override fun originalToTransformed(offset: Int): Int {
                if (offset <= 0) return 0
                val beforeOriginal = originalText.substring(0, offset)
                val beforeFormatted = DecimalFormat("#,###").format(beforeOriginal.toLong()).replace(",", ".")
                return beforeFormatted.length
            }

            override fun transformedToOriginal(offset: Int): Int {
                val digitsOnly = formatted.substring(0, offset.coerceAtMost(formatted.length)).replace(".", "")
                return digitsOnly.length
            }
        }

        return TransformedText(AnnotatedString(formatted), offsetMapping)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTransactionScreen(
    navController: NavHostController,
    viewModel: SpendingViewModel = viewModel()
) {
    val context = LocalContext.current
    var amount by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var isExpense by remember { mutableStateOf(true) }
    
    val calendar = remember { Calendar.getInstance() }
    var selectedDate by remember { mutableLongStateOf(calendar.timeInMillis) }
    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())

    val currentCategories = if (isExpense) TransactionConstants.categories else TransactionConstants.incomeCategories
    var selectedCategory by remember(isExpense) { mutableStateOf(currentCategories[0]) }

    val datePickerDialog = DatePickerDialog(
        context,
        { _: DatePicker, year: Int, month: Int, dayOfMonth: Int ->
            calendar.set(year, month, dayOfMonth)
            selectedDate = calendar.timeInMillis
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (isExpense) "Thêm khoản chi" else "Thêm thu nhập", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Quay lại")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            TabRow(
                selectedTabIndex = if (isExpense) 0 else 1,
                containerColor = Color.Transparent,
                contentColor = if (isExpense) Color(0xFFE91E63) else Color(0xFF4CAF50),
                divider = {}
            ) {
                Tab(selected = isExpense, onClick = { isExpense = true }, text = { Text("CHI TIÊU", fontWeight = FontWeight.Bold) })
                Tab(selected = !isExpense, onClick = { isExpense = false }, text = { Text("THU NHẬP", fontWeight = FontWeight.Bold) })
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text("Ngày tháng", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Color.Gray)
            OutlinedCard(
                onClick = { datePickerDialog.show() },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CalendarToday, contentDescription = null, tint = Color.Gray)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(sdf.format(Date(selectedDate)), fontSize = 16.sp, fontWeight = FontWeight.Medium)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text("Số tiền", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Color.Gray)
            OutlinedTextField(
                value = amount,
                onValueChange = { if (it.length <= 12 && it.all { char -> char.isDigit() }) amount = it },
                placeholder = { Text("0") },
                suffix = { Text("đ") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                singleLine = true,
                visualTransformation = CurrencyVisualTransformation(), // ÁP DỤNG ĐỊNH DẠNG Ở ĐÂY
                textStyle = LocalTextStyle.current.copy(fontSize = 24.sp, fontWeight = FontWeight.Bold)
            )

            Spacer(modifier = Modifier.height(20.dp))

            Text("Danh mục", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(8.dp))
            
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(currentCategories) { category ->
                    CategoryChip(category = category, isSelected = selectedCategory == category, onClick = { selectedCategory = category })
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("Ghi chú", fontWeight = FontWeight.SemiBold, fontSize = 14.sp, color = Color.Gray)
            OutlinedTextField(
                value = note,
                onValueChange = { note = it },
                placeholder = { Text("Ví dụ: Ăn trưa, Lương tháng 5...") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { 
                    if (amount.isNotEmpty()) {
                        viewModel.addTransaction(
                            amount = amount.toDouble(),
                            note = if (note.isEmpty()) selectedCategory.name else note,
                            category = selectedCategory.name,
                            isExpense = isExpense,
                            date = selectedDate
                        )
                        navController.popBackStack() 
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = if (isExpense) Color(0xFFE91E63) else Color(0xFF4CAF50)),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("LƯU GIAO DỊCH", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun CategoryChip(category: TransactionCategory, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        color = if (isSelected) category.color else Color(0xFFF5F5F5),
        contentColor = if (isSelected) Color.White else Color.Black
    ) {
        Row(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(category.icon, fontSize = 18.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Text(category.name, fontWeight = FontWeight.Medium)
        }
    }
}
