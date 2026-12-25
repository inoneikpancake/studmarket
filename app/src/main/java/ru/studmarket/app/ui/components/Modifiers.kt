package ru.studmarket.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.graphics.drawOutline
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ru.studmarket.app.ui.theme.Ink

fun Modifier.hardShadow(shape: Shape, offset: Dp = 3.dp, color: Color = Ink): Modifier =
    this.drawBehind {
        val outline = shape.createOutline(size, layoutDirection, this)
        val shift = offset.toPx()
        translate(left = shift, top = shift) {
            drawOutline(outline, color)
        }
    }

fun Modifier.brutal(shape: Shape, background: Color, shadow: Boolean = true): Modifier =
    (if (shadow) this.hardShadow(shape) else this)
        .clip(shape)
        .background(background)
        .border(1.5.dp, Ink, shape)
