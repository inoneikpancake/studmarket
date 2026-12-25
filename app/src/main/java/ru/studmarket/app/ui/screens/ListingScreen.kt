package ru.studmarket.app.ui.screens

import android.widget.Toast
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import ru.studmarket.app.data.Listing
import ru.studmarket.app.ui.components.BrutalButton
import ru.studmarket.app.ui.components.PhotoPlaceholder
import ru.studmarket.app.ui.components.StudentBadge
import ru.studmarket.app.ui.components.brutal
import ru.studmarket.app.ui.theme.Bg
import ru.studmarket.app.ui.theme.Danger
import ru.studmarket.app.ui.theme.IndigoSoft
import ru.studmarket.app.ui.theme.Ink
import ru.studmarket.app.ui.theme.Lime
import ru.studmarket.app.ui.theme.PriceStyle
import ru.studmarket.app.ui.theme.Surface
import ru.studmarket.app.ui.theme.TextSecondary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListingScreen(
    listing: Listing?,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    var showContacts by remember { mutableStateOf(false) }

    if (listing == null) {
        Column(Modifier.fillMaxSize().padding(16.dp)) {
            TextButton(onClick = onBack) { Text("← Назад") }
            Text("Объявление не найдено", style = MaterialTheme.typography.titleLarge)
        }
        return
    }

    Column(Modifier.fillMaxSize().background(Bg)) {
        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
            Box {
                PhotoPlaceholder(listing, Modifier.fillMaxWidth().height(300.dp), iconSize = 64)
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.padding(12.dp).size(44.dp).brutal(CircleShape, Surface, shadow = false),
                ) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Назад", tint = Ink) }
            }
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        listing.category.title, style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.background(Lime, RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 3.dp),
                    )
                    Text(
                        if (listing.daysAgo == 0) "сегодня" else "${listing.daysAgo} дн. назад",
                        style = MaterialTheme.typography.labelSmall, color = TextSecondary,
                    )
                }
                Text(listing.title, style = MaterialTheme.typography.headlineSmall)
                Text(listing.priceText, style = PriceStyle.copy(fontSize = PriceStyle.fontSize * 1.5f))
                Text(listing.description, style = MaterialTheme.typography.bodyLarge)
                Text("${listing.views} просмотров", style = MaterialTheme.typography.labelMedium, color = TextSecondary)

                Column(
                    Modifier.fillMaxWidth().brutal(RoundedCornerShape(22.dp), Surface, shadow = false).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(listing.author.name, style = MaterialTheme.typography.titleMedium)
                    Text("${listing.author.institute} · ${listing.author.course} курс", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                    StudentBadge()
                }
                Text(
                    "Договаривайтесь о встрече в людных местах кампуса и не переводите предоплату незнакомцам.",
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier.fillMaxWidth().background(IndigoSoft, RoundedCornerShape(18.dp)).padding(14.dp),
                )
                TextButton(onClick = { Toast.makeText(context, "Жалоба отправлена (демо)", Toast.LENGTH_SHORT).show() }) {
                    Icon(Icons.Filled.Warning, contentDescription = null, tint = Danger)
                    Spacer(Modifier.size(6.dp))
                    Text("Пожаловаться на объявление", color = Danger)
                }
            }
        }

        Row(
            Modifier.fillMaxWidth().background(Surface).padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(onClick = onFavoriteClick, modifier = Modifier.size(52.dp).brutal(RoundedCornerShape(16.dp), Surface)) {
                Icon(
                    if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = if (isFavorite) "Убрать из избранного" else "В избранное",
                    tint = if (isFavorite) Color(0xFFD6245E) else Ink,
                )
            }
            BrutalButton("Связаться", onClick = { showContacts = true }, modifier = Modifier.weight(1f))
        }
    }

    if (showContacts) {
        ModalBottomSheet(onDismissRequest = { showContacts = false }, containerColor = Surface) {
            Column(Modifier.padding(start = 16.dp, end = 16.dp, bottom = 32.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text("Связаться с автором", style = MaterialTheme.typography.titleLarge)
                Text("Telegram: @${listing.author.telegram}", style = MaterialTheme.typography.bodyLarge)
                Text("Напиши, что увидел объявление в СтудМаркете.", style = MaterialTheme.typography.bodyMedium, color = TextSecondary)
                BrutalButton("Понятно", onClick = { showContacts = false })
            }
        }
    }
}
