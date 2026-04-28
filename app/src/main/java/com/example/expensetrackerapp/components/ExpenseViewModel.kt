package com.example.expensetrackerapp.components

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetrackerapp.data.AppDatabase
import com.example.expensetrackerapp.data.Expense
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).expenseDao()
    val expenses: Flow<List<Expense>> = dao.getALLExpenses()

    fun addExpense(expense: Expense){
        viewModelScope.launch {
            dao.insertExpense(expense)
        }
    }
    fun deleteExpense(expense: Expense){
        viewModelScope.launch {
            dao.deleteExpense(expense)
        }
    }

    fun clearAll(){
        viewModelScope.launch {
            dao.deleteAllExpenses()
        }
    }
}