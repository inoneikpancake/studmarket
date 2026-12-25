package ru.studmarket.app.data

object FakeListingRepository : ListingRepository {
    private val anna = Author("Анна Ковалёва", "ИИТиАС", 3, "anna_kov_math")
    private val daniil = Author("Даниил Смирнов", "АСИ", 2, "dan_smirnov_photo")
    private val ilya = Author("Илья Морозов", "ИИТиАС", 4, "ilya_fix")
    private val daria = Author("Дарья Соколова", "Колледж", 3, "dasha_books")
    private val nikita = Author("Никита Павлов", "ИИТиАС", 2, "nik_pavlov")
    private val polina = Author("Полина Руденко", "ИЭиМ", 1, "polina_nails")
    private val timur = Author("Тимур Ахметов", "ИМиТ", 2, "timur_ride")
    private val ksenia = Author("Ксения Волкова", "АСИ", 4, "ks_volkova")

    private val listings = listOf(
        Listing("1", "Математика: ЕГЭ и вышмат 1 курса",
            "Объясняю пределы, производные и интегралы простым языком. Помогу подтянуться перед сессией. Занятия в библиотеке или онлайн.",
            Category.STUDY, 600, PriceType.HOURLY, anna, 0, 124),
        Listing("2", "Фотосессия на набережной, 1 час",
            "Сниму портреты на набережной или в парке. В цене — час съёмки и 30 фото в цветокоррекции, готовые через 5 дней.",
            Category.PHOTO, 1500, PriceType.FIXED, daniil, 2, 86),
        Listing("3", "Чистка ноутбука и замена термопасты",
            "Разберу, почищу от пыли, заменю термопасту. Ноутбук перестанет греться и шуметь. Обычно за один вечер.",
            Category.REPAIR, 500, PriceType.FIXED, ilya, 1, 73),
        Listing("4", "Учебники по высшей математике, 1–2 курс",
            "Пискунов, задачник Бермана и Шипачёв. Состояние хорошее, без пометок. Отдам комплектом.",
            Category.BOOKS, 700, PriceType.FIXED, daria, 3, 36),
        Listing("5", "Продаю ноутбук Lenovo IdeaPad, 16 ГБ",
            "Ryzen 5, 16 ГБ памяти, SSD 512 ГБ. Батарея держит 5 часов, царапин нет. Отдам с зарядкой.",
            Category.TECH, 32000, PriceType.FIXED, nikita, 0, 140),
        Listing("6", "Маникюр с покрытием гель-лак",
            "Аккуратный маникюр с покрытием, держится до трёх недель. Принимаю в общежитии, инструменты стерилизую.",
            Category.BEAUTY, 900, PriceType.FIXED, polina, 0, 51),
        Listing("7", "Еду в Кемерово по пятницам, 2 места",
            "Выезжаю в пятницу в 16:00 от главного корпуса, обратно в воскресенье вечером. Делим бензин.",
            Category.RIDES, 400, PriceType.FIXED, timur, 1, 27),
        Listing("8", "Логотип и афиша для студклуба",
            "Сделаю логотип, цвета и шаблоны постов для клуба или мероприятия. Покажу 2–3 варианта на выбор.",
            Category.DESIGN, 0, PriceType.DEAL, ksenia, 4, 40),
    )

    override fun getListings(): List<Listing> = listings

    override fun getListing(id: String): Listing? = listings.find { it.id == id }

    override fun getCategories(): List<Category> = Category.entries
}
