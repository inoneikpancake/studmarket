package ru.studmarket.app.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ru.studmarket.app.data.Category
import ru.studmarket.app.data.Listing
import ru.studmarket.app.ui.components.BottomBar
import ru.studmarket.app.ui.components.ListingCard
import ru.studmarket.app.ui.components.Logo
import ru.studmarket.app.ui.components.Tab
import ru.studmarket.app.ui.components.brutal
import ru.studmarket.app.ui.theme.Bg
import ru.studmarket.app.ui.theme.Indigo
import ru.studmarket.app.ui.theme.Ink
import ru.studmarket.app.ui.theme.Lime
import ru.studmarket.app.ui.theme.Surface
import ru.studmarket.app.ui.theme.TextHint
import ru.studmarket.app.ui.theme.TextSecondary

@Composable
fun FeedScreen(
    listings: List<Listing>,
    categories: List<Category>,
    favorites: List<String>,
    onListingClick: (String) -> Unit,
    onFavoriteClick: (String) -> Unit,
    onTab: (Tab) -> Unit,
) {
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<Category?>(null) }

    val visible = listings.filter { item ->
        (selected == null || item.category == selected) &&
            (query.isBlank() || item.title.contains(query, ignoreCase = true) || item.description.contains(query, ignoreCase = true))
    }

    Column(Modifier.fillMaxSize().background(Bg)) {
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Row(Modifier.fillMaxWidth().height(52.dp), verticalAlignment = Alignment.CenterVertically) {
                    Logo()
                    Spacer(Modifier.weight(1f))
                    Box(
                        Modifier.size(44.dp).clip(CircleShape).background(Lime).border(1.5.dp, Ink, CircleShape).clickable { onTab(Tab.PROFILE) },
                        contentAlignment = Alignment.Center,
                    ) { Text("ВМ", style = MaterialTheme.typography.labelMedium) }
                }
            }
            item { SearchBanner(query) { query = it } }
            item { CategoryChips(categories, selected) { selected = it } }
            item {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(selected?.title ?: "Свежее", style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f))
                    Text("Найдено: ${visible.size}", style = MaterialTheme.typography.labelMedium, color = TextSecondary)
                }
            }
            if (visible.isEmpty()) {
                item {
                    Text(
                        "Ничего не нашлось. Попробуй другие слова или выбери «Все».",
                        style = MaterialTheme.typography.bodyLarge, color = TextSecondary,
                        modifier = Modifier.fillMaxWidth().padding(vertical = 32.dp),
                    )
                }
            }

            items(visible, key = { it.id }) { listing ->
                ListingCard(
                    listing = listing,
                    isFavorite = listing.id in favorites,
                    onClick = { onListingClick(listing.id) },
                    onFavoriteClick = { onFavoriteClick(listing.id) },
                )
            }
        }
        BottomBar(current = Tab.FEED, onSelect = onTab)
    }
}

@Composable
private fun SearchBanner(query: String, onQuery: (String) -> Unit) {
    Column(
        Modifier.fillMaxWidth().brutal(RoundedCornerShape(22.dp), Indigo).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text("Привет, Вадим!\nЧто ищем сегодня?", style = MaterialTheme.typography.titleLarge, color = Surface)
        TextField(
            value = query,
            onValueChange = onQuery,
            placeholder = { Text("Репетитор, учебники, ремонт…", color = TextHint) },
            leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
            singleLine = true,
            shape = RoundedCornerShape(14.dp),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Surface,
                unfocusedContainerColor = Surface,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
            ),
            modifier = Modifier.fillMaxWidth().border(1.5.dp, Ink, RoundedCornerShape(14.dp)),
        )
    }
}

@Composable
private fun CategoryChips(categories: List<Category>, selected: Category?, onSelect: (Category?) -> Unit) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        item { Chip("Все", selected == null) { onSelect(null) } }
        items(categories) { c -> Chip(c.title, selected == c) { onSelect(if (selected == c) null else c) } }
    }
}

@Composable
private fun Chip(text: String, active: Boolean, onClick: () -> Unit) {
    val shape = RoundedCornerShape(50)
    Box(
        Modifier.height(44.dp).clip(shape).background(if (active) Lime else Surface).border(1.5.dp, Ink, shape)
            .clickable(onClick = onClick).padding(horizontal = 16.dp),
        contentAlignment = Alignment.Center,
    ) { Text(text, style = MaterialTheme.typography.labelMedium, color = Ink) }
}
