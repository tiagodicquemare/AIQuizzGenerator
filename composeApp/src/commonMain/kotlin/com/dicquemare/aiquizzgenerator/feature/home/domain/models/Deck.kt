package com.dicquemare.aiquizzgenerator.feature.home.domain.models



data class Deck (
    val id: Long? = null,
    val title: String,
    val cards: List<QuizCard>
) {
    fun cardsCount(): Int = cards.size
}