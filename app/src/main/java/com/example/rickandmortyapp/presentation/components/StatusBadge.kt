package com.example.rickandmortyapp.presentation.components


import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun StatusBadge(status: String) {
    val backgroundColor = when (status.lowercase()) {
        "alive"   -> Color(0xFFF0F0F0)
        "dead"    -> Color(0xFF1A1A1A)
        else      -> Color(0xFFE0E0E0)
    }
    val borderColor = when (status.lowercase()) {
        "alive"   -> Color(0xFF1A1A1A)
        "dead"    -> Color(0xFF1A1A1A)
        else      -> Color(0xFF6B6B6B)
    }
    val textColor = when (status.lowercase()) {
        "dead"    -> Color.White
        else      -> Color(0xFF1A1A1A)
    }

    Box(
        modifier = Modifier
            .background(color = backgroundColor, shape = RoundedCornerShape(4.dp))
            .border(width = 1.dp, color = borderColor, shape = RoundedCornerShape(4.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = status,
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium,
            color = textColor,
            letterSpacing = 0.5.sp
        )
    }
}