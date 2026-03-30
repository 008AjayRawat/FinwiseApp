package com.android.smartexpensesplitter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import com.android.smartexpensesplitter.presentation.viewmodel.ExpenseViewModel
import com.android.smartexpensesplitter.ui.screen.ExpenseScreen
import com.android.smartexpensesplitter.ui.theme.SmartExpenseSplitterTheme

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<ExpenseViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // Collect the state from the ViewModel
            val state by viewModel.state.collectAsState()

            SmartExpenseSplitterTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    ExpenseScreen(
                        state = state,
                        onIntent = viewModel::onIntent, // Pass the intent handler to the screen
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
