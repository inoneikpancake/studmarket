package ru.studmarket.app.data

interface ListingRepository {
    fun getListings(): List<Listing>

    fun getListing(id: String): Listing?

    fun getCategories(): List<Category>
}
