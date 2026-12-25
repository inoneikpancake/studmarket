package ru.studmarket.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import ru.studmarket.app.ui.theme.Ink
import ru.studmarket.app.ui.theme.Lime
import ru.studmarket.app.ui.theme.Unbounded

@Composable
fun Logo(large: Boolean = false) {
    val size = if (large) 30.sp else 20.sp
    val dot = if (large) 14.dp else 10.dp
    Row(verticalAlignment = Alignment.CenterVertically) {
        Text("студмаркет", style = TextStyle(fontFamily = Unbounded, fontWeight = FontWeight.Bold, fontSize = size, color = Ink))
        Spacer(Modifier.width(4.dp))
        Box(Modifier.size(dot).clip(CircleShape).background(Lime).border(1.5.dp, Ink, CircleShape))
    }
}
