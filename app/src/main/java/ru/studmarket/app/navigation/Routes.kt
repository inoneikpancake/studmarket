package ru.studmarket.app.navigation

object Routes {
    const val ONBOARDING = "onboarding"
    const val LOGIN = "login"
    const val FEED = "feed"
    const val LISTING = "listing/{id}"
    const val PROFILE = "profile"

    fun listing(id: String) = "listing/$id"
}
