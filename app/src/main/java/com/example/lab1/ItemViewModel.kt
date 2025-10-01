package com.example.lab1

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

data class Cities(val name: String, val population: Int, val oblast: String)

class ItemViewModel : ViewModel() {
    private var citiesList = mutableStateListOf(
        Cities("Megion", 59730, "HMAO"),
        Cities("Nizhnevartovsk", 293130, "HMAO"),
        Cities("Langepas", 42713, "HMAO"),
        Cities("Tyumen", 807271, "Tyumen Oblast"),
        Cities("Moscow", 12655050, "Moscow Oblast"),
        Cities("Saint-Petersburg", 5384342, "Leningrad Oblast"),
        Cities("Yaroslavl", 601403, "Yaroslavl Oblast"),
        Cities("Ekaterinburg", 1493749, "Sverdlovsk Oblast"),
        Cities("Krasnodar", 1099344, "Krasnodar Krai")
    )

    private val _citiesListFlow = MutableStateFlow(citiesList)

    //и геттер для него, который его возвращает
    val citiesListFlow: StateFlow<List<Cities>> get() = _citiesListFlow

    fun clearList() {
        citiesList.clear()
    }

    fun addCityToHead(city: Cities) {
        citiesList.add(0, city)
    }

    fun addCityToEnd(city: Cities) {
        citiesList.add(city)
    }

    fun removeItem(item: Cities) {
        citiesList.remove(item)
    }
}