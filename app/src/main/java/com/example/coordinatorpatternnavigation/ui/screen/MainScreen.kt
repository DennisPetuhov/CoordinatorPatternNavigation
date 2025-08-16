package com.example.coordinatorpatternnavigation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.coordinatorpatternnavigation.ui.intent.MainScreenIntent
import com.example.coordinatorpatternnavigation.ui.state.MainScreenState
import com.example.coordinatorpatternnavigation.ui.theme.CoordinatorPatternNavigationTheme

/**
 * Main Screen Composable following MVI pattern with State Hoisting.
 * 
 * Architecture principles applied:
 * - State Hoisting: State is passed from parent, intents flow up
 * - Separation of Concerns: UI only handles presentation
 * - Reusability: Can be used with any state and intent handler
 * 
 * Design Patterns applied:
 * - Observer Pattern: Observes state changes
 * - Command Pattern: Intents represent user intentions
 * 
 * Benefits:
 * - Testable: Can test with mock state
 * - Previewable: Can preview with sample state
 * - Reusable: Not tied to specific ViewModel
 * - Predictable: Clear intent modeling
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    state: MainScreenState,
    onIntent: (MainScreenIntent) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(state.title) },
                navigationIcon = {
                    IconButton(onClick = { onIntent(MainScreenIntent.BackPressed) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        },
        modifier = modifier
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = state.question,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )
                    
                    Spacer(modifier = Modifier.height(32.dp))
                    
                    // Yes Checkbox
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Checkbox(
                            checked = state.yesCheckboxChecked,
                            onCheckedChange = { onIntent(MainScreenIntent.YesCheckboxClicked) }
                        )
                        Text(
                            text = "Yes, I want to proceed",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // No Checkbox
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Start
                    ) {
                        Checkbox(
                            checked = state.noCheckboxChecked,
                            onCheckedChange = { onIntent(MainScreenIntent.NoCheckboxClicked) }
                        )
                        Text(
                            text = "No, I don't want to proceed",
                            style = MaterialTheme.typography.bodyLarge,
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(32.dp))
                    
                    // Proceed Button
                    Button(
                        onClick = { onIntent(MainScreenIntent.ProceedClicked) },
                        enabled = state.canProceed,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Proceed")
                    }
                    
                    if (!state.hasSelection) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = "Please select an option to proceed",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.outline
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    CoordinatorPatternNavigationTheme {
        MainScreen(
            state = MainScreenState(
                yesCheckboxChecked = false,
                noCheckboxChecked = false
            ),
            onIntent = {}
        )
    }
}

@Preview(showBackground = true)
@Composable
fun MainScreenYesSelectedPreview() {
    CoordinatorPatternNavigationTheme {
        MainScreen(
            state = MainScreenState(
                yesCheckboxChecked = true,
                noCheckboxChecked = false,
                canProceed = true
            ),
            onIntent = {}
        )
    }
}
