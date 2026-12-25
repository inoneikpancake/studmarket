package ru.studmarket.app.ui.screens

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import kotlinx.coroutines.launch
import ru.studmarket.app.ui.components.BrutalButton
import ru.studmarket.app.ui.components.Logo
import ru.studmarket.app.ui.components.brutal
import ru.studmarket.app.ui.theme.Indigo
import ru.studmarket.app.ui.theme.Ink
import ru.studmarket.app.ui.theme.Lime
import ru.studmarket.app.ui.theme.Surface
import ru.studmarket.app.ui.theme.SurfaceGray
import ru.studmarket.app.ui.theme.TextSecondary

private data class Slide(val title: String, val text: String, val color: Color, val icon: ImageVector)

private val slides = listOf(
    Slide("Услуги от своих — студентов СибГИУ", "Репетиторы, фотографы, мастера и дизайнеры из твоего вуза. Без посредников и наценок.", Indigo, Icons.Filled.Person),
    Slide("Здесь только студенты", "У каждого автора видно институт и курс. Если что-то не так, можно пожаловаться.", Lime, Icons.Filled.CheckCircle),
    Slide("Умеешь что-то? Предложи", "Размести услугу бесплатно: фото, цена, пара строк — и тебе напишут однокурсники.", Color(0xFFFFD9E6), Icons.Filled.Add),
)

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun OnboardingScreen(onFinish: () -> Unit) {
    val pager = rememberPagerState(pageCount = { slides.size })
    val scope = rememberCoroutineScope()
    val last = pager.currentPage == slides.lastIndex

    Column(Modifier.fillMaxSize().background(Surface).padding(16.dp)) {
        Row(Modifier.fillMaxWidth().height(48.dp), verticalAlignment = Alignment.CenterVertically) {
            Logo()
            Spacer(Modifier.weight(1f))
            if (!last) TextButton(onClick = onFinish) { Text("Пропустить", color = TextSecondary) }
        }
        HorizontalPager(state = pager, modifier = Modifier.weight(1f)) { page ->
            val s = slides[page]
            Column(Modifier.fillMaxSize().padding(top = 8.dp)) {
                Box(
                    Modifier.fillMaxWidth().height(300.dp).brutal(RoundedCornerShape(28.dp), s.color),
                    contentAlignment = Alignment.Center,
                ) {
                    Box(Modifier.size(120.dp).brutal(RoundedCornerShape(36.dp), Surface), contentAlignment = Alignment.Center) {
                        Icon(s.icon, contentDescription = null, tint = Ink, modifier = Modifier.size(56.dp))
                    }
                }
                Spacer(Modifier.height(28.dp))
                Text(s.title, style = MaterialTheme.typography.displaySmall)
                Spacer(Modifier.height(12.dp))
                Text(s.text, style = MaterialTheme.typography.bodyLarge, color = TextSecondary)
            }
        }

        Row(Modifier.fillMaxWidth().padding(vertical = 20.dp), horizontalArrangement = Arrangement.Center) {
            repeat(slides.size) { i ->
                Box(
                    Modifier.padding(horizontal = 3.dp).height(8.dp).width(if (i == pager.currentPage) 28.dp else 8.dp)
                        .clip(RoundedCornerShape(4.dp)).background(if (i == pager.currentPage) Ink else SurfaceGray)
                )
            }
        }
        BrutalButton(
            text = if (last) "Начать" else "Дальше",
            onClick = { if (last) onFinish() else scope.launch { pager.animateScrollToPage(pager.currentPage + 1) } },
        )
    }
}
