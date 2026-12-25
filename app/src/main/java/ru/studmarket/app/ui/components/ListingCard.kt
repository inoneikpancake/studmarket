package ru.studmarket.app.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import ru.studmarket.app.data.Listing
import ru.studmarket.app.ui.theme.Ink
import ru.studmarket.app.ui.theme.Lime
import ru.studmarket.app.ui.theme.PriceStyle
import ru.studmarket.app.ui.theme.Surface
import ru.studmarket.app.ui.theme.TextSecondary

@Composable
fun PhotoPlaceholder(listing: Listing, modifier: Modifier = Modifier, iconSize: Int = 40) {
    val st = listing.category.style()
    Box(modifier.background(st.background), contentAlignment = Alignment.Center) {
        Icon(st.icon, contentDescription = null, tint = st.foreground, modifier = Modifier.size(iconSize.dp))
    }
}

@Composable
fun ListingCard(
    listing: Listing,
    isFavorite: Boolean,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val shape = RoundedCornerShape(22.dp)
    Row(
        modifier = modifier
            .fillMaxWidth()
            .brutal(shape, Surface)
            .clickable(onClick = onClick)
            .padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        PhotoPlaceholder(listing, Modifier.size(104.dp).clip(RoundedCornerShape(16.dp)))
        Column(Modifier.weight(1f).padding(top = 4.dp, end = 4.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                listing.category.title,
                style = MaterialTheme.typography.labelSmall,
                color = Ink,
                modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(Lime).padding(horizontal = 8.dp, vertical = 2.dp),
            )
            Text(listing.title, style = MaterialTheme.typography.titleMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Text(listing.authorShort, style = MaterialTheme.typography.labelSmall, color = TextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(listing.priceText, style = PriceStyle, modifier = Modifier.weight(1f))
                IconButton(onClick = onFavoriteClick, modifier = Modifier.size(44.dp)) {
                    Icon(
                        if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = if (isFavorite) "Убрать из избранного" else "В избранное",
                        tint = if (isFavorite) Color(0xFFD6245E) else Ink,
                    )
                }
            }
            Spacer(Modifier.size(0.dp))
        }
    }
}
