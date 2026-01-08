package com.shipsy.shipsymachineround.ui.nav

object MovieNavigation {
    const val MOVIE_LIST = "movie_list"
    const val MOVIE_DETAILS = "movie_details"
    
    fun movieDetailsRoute(imdbId: String) = "$MOVIE_DETAILS/$imdbId"
}