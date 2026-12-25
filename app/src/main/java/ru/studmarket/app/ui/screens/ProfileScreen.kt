package ru.studmarket.app.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import ru.studmarket.app.ui.components.BottomBar
import ru.studmarket.app.ui.components.StudentBadge
import ru.studmarket.app.ui.components.Tab
import ru.studmarket.app.ui.components.brutal
import ru.studmarket.app.ui.theme.Bg
import ru.studmarket.app.ui.theme.Danger
import ru.studmarket.app.ui.theme.Indigo
import ru.studmarket.app.ui.theme.Ink
import ru.studmarket.app.ui.theme.Lime
import ru.studmarket.app.ui.theme.Surface
import ru.studmarket.app.ui.theme.SurfaceGray

@Composable
fun ProfileScreen(favoritesCount: Int, onTab: (Tab) -> Unit, onLogout: () -> Unit) {
    val context = LocalContext.current
    val soon: (String) -> Unit = { what -> Toast.makeText(context, "$what — этап 3.6", Toast.LENGTH_SHORT).show() }

    Column(Modifier.fillMaxSize().background(Bg)) {
        Column(
            Modifier.weight(1f).verticalScroll(rememberScrollState()).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text("Профиль", style = MaterialTheme.typography.headlineSmall)

            Row(
                Modifier.fillMaxWidth().brutal(RoundedCornerShape(22.dp), Indigo).padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(14.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(
                    Modifier.size(72.dp).clip(CircleShape).background(Lime).border(2.dp, Ink, CircleShape),
                    contentAlignment = Alignment.Center,
                ) { Text("ВМ", style = MaterialTheme.typography.titleLarge) }
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Вадим Мерзляков", style = MaterialTheme.typography.titleLarge, color = Surface)
                    Text("Колледж СибГИУ · 3 курс", style = MaterialTheme.typography.bodyMedium, color = Color(0xFFE4E3FF))
                    StudentBadge()
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Stat("0", "активных", Modifier.weight(1f))
                Stat("0", "просмотров", Modifier.weight(1f))
                Stat("$favoritesCount", "в избранном", Modifier.weight(1f))
            }

            Column(Modifier.fillMaxWidth().brutal(RoundedCornerShape(22.dp), Surface, shadow = false)) {
                MenuRow("Мои объявления") { soon("Мои объявления") }
                HorizontalDivider(color = SurfaceGray)
                MenuRow("Избранное") { soon("Экран избранного") }
                HorizontalDivider(color = SurfaceGray)
                MenuRow("Контакты для связи") { soon("Редактирование профиля") }
                HorizontalDivider(color = SurfaceGray)
                MenuRow("Правила площадки") { soon("Правила") }
            }
            Column(Modifier.fillMaxWidth().brutal(RoundedCornerShape(22.dp), Surface, shadow = false)) {
                MenuRow("Выйти из аккаунта", color = Danger, onClick = onLogout)
            }
            Text("СтудМаркет 0.3.5 · этап 3.5 · тестовые данные", style = MaterialTheme.typography.labelSmall, color = Color(0xFF6A6A8C))
        }
        BottomBar(current = Tab.PROFILE, onSelect = onTab)
    }
}

@Composable
private fun Stat(value: String, label: String, modifier: Modifier = Modifier) {
    Column(
        modifier.brutal(RoundedCornerShape(18.dp), Surface, shadow = false).padding(vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(value, style = MaterialTheme.typography.titleLarge)
        Text(label, style = MaterialTheme.typography.labelSmall)
    }
}

@Composable
private fun MenuRow(title: String, color: Color = Ink, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth().height(56.dp).clickable(onClick = onClick).padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(title, style = MaterialTheme.typography.titleMedium, color = color, modifier = Modifier.weight(1f))
        Text("›", style = MaterialTheme.typography.titleLarge, color = Color(0xFF6A6A8C))
    }
}
