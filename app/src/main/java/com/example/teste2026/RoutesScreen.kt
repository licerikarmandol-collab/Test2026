package com.example.teste2026

sealed class ScreenRoutes: NameRoutes {
    object MainScreen: ScreenRoutes(){
        override val nameFlow: String = this.toString()
    }
}

interface NameRoutes{
    val nameFlow: String
}