package com.example.expensetrackerapp.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.expensetrackerapp.components.ExpenseViewModel
import com.example.expensetrackerapp.data.Expense

@Composable
fun FirstUIScreen() {
    var text by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    val viewModel: ExpenseViewModel = viewModel()
    val expenses by viewModel.expenses.collectAsState(initial = emptyList())

    val total = expenses.sumOf { it.amount }




    Column(modifier = Modifier.padding(16.dp)) {

        Text(text = "Expense Tracker",
            fontSize = 24.sp)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Enter Expense") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Enter Amount") }
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            val amountValue = amount.toDoubleOrNull()

            if (text.isNotEmpty() && amountValue != null) {
                viewModel.addExpense(Expense(title = text, amount = amountValue))

                text = ""
                amount = ""
            }
        }) {
            Text("Add Expense")
        }

        Button(onClick = {
            viewModel.clearAll()
        }) {
            Text("Clear All")
        }

        Spacer(modifier = Modifier.height(16.dp))


        Text(
            text = "Total: ₹$total",
            fontSize = 20.sp
        )

        LazyColumn {
            items(expenses) { expense ->
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(expense.title)
                        Text("₹${expense.amount}")
                    }

                    Button(onClick = {
                        viewModel.deleteExpense(expense)
                    }) {
                        Text("Delete")
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Prev(){
    FirstUIScreen()
}