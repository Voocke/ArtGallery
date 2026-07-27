package com.example.artgallery

enum class Artwork(
    val imageResourceId: Int,
    val titleResourceId: Int,
    val yearResourceId: Int
) {
    FEODOSIA(R.drawable.feodosia,R.string.feodosia_title,R.string.feodosia_year),
    NAPLES(R.drawable.naples, R.string.naples_title, R.string.naples_year),
    SEACOAST(R.drawable.sea_coast, R.string.sea_coast_title, R.string.sea_coast_year),
    TOWER(R.drawable.tower_in_konstantinopil, R.string.tower_title, R.string.tower_year)
}