package ru.studmarket.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import ru.studmarket.app.ui.theme.Indigo
import ru.studmarket.app.ui.theme.Ink
import ru.studmarket.app.ui.theme.Surface
import ru.studmarket.app.ui.theme.TextSecondary

enum class Tab { FEED, SEARCH, CREATE, FAVORITES, PROFILE }

@Composable
fun BottomBar(current: Tab, onSelect: (Tab) -> Unit) {
    Column(Modifier.fillMaxWidth().background(Surface)) {
        HorizontalDivider(thickness = 1.5.dp, color = Ink)
        Row(
            Modifier.fillMaxWidth().height(64.dp).padding(horizontal = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            BarItem(Icons.Filled.Home, "Лента", current == Tab.FEED) { onSelect(Tab.FEED) }
            BarItem(Icons.Filled.Search, "Поиск", current == Tab.SEARCH) { onSelect(Tab.SEARCH) }
            Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
                Box(
                    Modifier.size(52.dp).brutal(RoundedCornerShape(16.dp), Indigo).clickable { onSelect(Tab.CREATE) },
                    contentAlignment = Alignment.Center,
                ) { Icon(Icons.Filled.Add, contentDescription = "Разместить объявление", tint = Surface, modifier = Modifier.size(28.dp)) }
            }
            BarItem(Icons.Filled.FavoriteBorder, "Избранное", current == Tab.FAVORITES) { onSelect(Tab.FAVORITES) }
            BarItem(Icons.Filled.Person, "Профиль", current == Tab.PROFILE) { onSelect(Tab.PROFILE) }
        }
    }
}

@Composable
private fun RowScope.BarItem(icon: ImageVector, label: String, selected: Boolean, onClick: () -> Unit) {
    Column(
        Modifier.weight(1f).height(56.dp).clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        Icon(icon, contentDescription = null, tint = if (selected) Indigo else TextSecondary)
        Text(label, style = MaterialTheme.typography.labelSmall, color = if (selected) Indigo else TextSecondary)
    }
}
