package com.example.poslovi.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun SearchField(searchText: String, onSearchTextChange: (String) -> Unit) {
    OutlinedTextField(
        value = searchText,
        onValueChange = onSearchTextChange,
        placeholder = { Text("Traži oglase po naslovu") },
        trailingIcon = {
            if (searchText.isNotEmpty()) {
                TextButton(onClick = { onSearchTextChange("") }) {
                    Text("Obriši")
                }
            }
        },
        singleLine = true,
        modifier = Modifier.fillMaxWidth()
    )
}
