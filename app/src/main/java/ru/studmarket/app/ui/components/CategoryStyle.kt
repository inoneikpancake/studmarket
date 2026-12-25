package ru.studmarket.app.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Face
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import ru.studmarket.app.data.Category

data class CategoryStyle(val background: Color, val foreground: Color, val icon: ImageVector)

fun Category.style(): CategoryStyle = when (this) {
    Category.STUDY -> CategoryStyle(Color(0xFFE4E3FF), Color(0xFF3D3BD9), Icons.Filled.Edit)
    Category.BOOKS -> CategoryStyle(Color(0xFFF1E0FF), Color(0xFF6B21A8), Icons.AutoMirrored.Filled.List)
    Category.TECH -> CategoryStyle(Color(0xFFD7F1F1), Color(0xFF0F6464), Icons.Filled.ShoppingCart)
    Category.REPAIR -> CategoryStyle(Color(0xFFD9F2E3), Color(0xFF1C6B40), Icons.Filled.Build)
    Category.DESIGN -> CategoryStyle(Color(0xFFFFE6CC), Color(0xFF9A4A00), Icons.Filled.Star)
    Category.PHOTO -> CategoryStyle(Color(0xFFCDEBFF), Color(0xFF0B5A8C), Icons.Filled.PlayArrow)
    Category.BEAUTY -> CategoryStyle(Color(0xFFFFD9E6), Color(0xFFA3164F), Icons.Filled.Face)
    Category.RIDES -> CategoryStyle(Color(0xFFFFF1C7), Color(0xFF7A5000), Icons.Filled.LocationOn)
}
