package com.example.poslovi.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.poslovi.R

@Composable
fun AppLogo() {
    Image(
        painter = painterResource(id = R.drawable.logo_poslovi),
        contentDescription = "Logotip aplikacije Poslovi",
        modifier = Modifier.size(48.dp)
    )
}
