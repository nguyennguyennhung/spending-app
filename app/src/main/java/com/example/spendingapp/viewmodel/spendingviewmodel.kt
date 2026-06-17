package com.example.spendingapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.spendingapp.data.AppDatabase
import com.example.spendingapp.data.Transaction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class SpendingViewModel(application: Application) : AndroidViewModel(application) {
    private val transactionDao = AppDatabase.getDatabase(application).transactionDao()
    
    val allTransactions: Flow<List<Transaction>> = transactionDao.getAllTransactions()

    fun addTransaction(amount: Double, note: String, category: String, isExpense: Boolean, date: Long) {
        viewModelScope.launch {
            val newTransaction = Transaction(
                amount = amount,
                note = note,
                date = date,
                category = category,
                isExpense = isExpense
            )
            transactionDao.insertTransaction(newTransaction)
        }
    }

    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            transactionDao.deleteTransaction(transaction)
        }
    }
}
