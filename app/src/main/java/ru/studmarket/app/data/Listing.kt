package ru.studmarket.app.data

enum class Category(val title: String) {
    STUDY("Учёба"),
    BOOKS("Учебники"),
    TECH("Техника"),
    REPAIR("Ремонт"),
    DESIGN("Дизайн"),
    PHOTO("Фото"),
    BEAUTY("Красота"),
    RIDES("Поездки"),
}

enum class PriceType { FIXED, HOURLY, DEAL }

data class Author(
    val name: String,
    val institute: String,
    val course: Int,
    val telegram: String,
)

data class Listing(
    val id: String,
    val title: String,
    val description: String,
    val category: Category,
    val price: Int,
    val priceType: PriceType,
    val author: Author,
    val daysAgo: Int,
    val views: Int,
) {
    val priceText: String
        get() = when (priceType) {
            PriceType.DEAL -> "Договорная"
            PriceType.HOURLY -> "${formatRub(price)} / час"
            PriceType.FIXED -> formatRub(price)
        }

    val authorShort: String
        get() {
            val parts = author.name.split(" ")
            val short = if (parts.size >= 2) "${parts[0]} ${parts[1].first()}." else author.name
            return "$short · ${author.institute}, ${author.course} курс"
        }
}

fun formatRub(value: Int): String {
    val digits = value.toString().reversed().chunked(3).joinToString("\u00A0").reversed()
    return "$digits\u00A0₽"
}
