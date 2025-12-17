package com.example.lab_week_9_r

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lab_week_9_r.ui.theme.LAB_WEEK_9_RTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LAB_WEEK_9_RTheme {
                val navController = rememberNavController()

                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                    content = {
                        NavHost(
                            navController = navController,
                            startDestination = "home"
                        ) {
                            composable("home") {
                                HomeScreen(navController)
                            }
                            composable("finish") {
                                FinishScreen()
                            }
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun HomeScreen(navController: androidx.navigation.NavHostController) {

    var inputText by remember { mutableStateOf("") }
    val itemList = remember { mutableStateListOf("Tanu", "Tina", "Tono") }

    LazyColumn {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(text = stringResource(id = R.string.list_title))

                Spacer(modifier = Modifier.height(8.dp))

                Text(text = stringResource(id = R.string.enter_item))

                TextField(
                    value = inputText,
                    onValueChange = { inputText = it }
                )

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    Button(
                        modifier = Modifier.weight(1f),
                        onClick = {
                            if (inputText.isNotBlank()) {
                                itemList.add(inputText)
                                inputText = ""
                            }
                        }
                    ) {
                        Text(text = stringResource(id = R.string.button_click))
                    }

                    Button(
                        modifier = Modifier.weight(1f),
                        onClick = {
                            navController.navigate("finish")
                        }
                    ) {
                        Text(text = stringResource(id = R.string.button_navigate))
                    }
                }
            }
        }

        items(itemList) { name ->
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = name)
            }
        }
    }
}

@Composable
fun FinishScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Finish Screen")
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHome() {
    LAB_WEEK_9_RTheme {
        HomeScreen(rememberNavController())
    }
}
