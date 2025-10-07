package com.example.tugas5pamter

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@ExperimentalMaterial3Api
@Composable
fun DetailScreen(navController: NavHostController, nim: String, nama: String) {
    Scaffold(
        topBar = { CenterAlignedTopAppBar(title = { Text("Halaman Detail") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "NIM: $nim", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Nama: $nama", style = MaterialTheme.typography.bodyLarge)

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { navController.navigate("daftar") },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("DAFTAR")
            }
        }
    }
}

