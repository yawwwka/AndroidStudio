package com.example.lab1

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.io.Serializable

//создаем дата-класс для представления языка программирования
data class ProgrLang(val name: String, val population: Int, val region: String, var picture: String = R.drawable.no_picture.toString()) : Serializable

class ItemViewModel : ViewModel() {

    private var langList = mutableStateListOf( //преподавателей
        ProgrLang("Мегион", 52000, "Ханты-Мансийский автономный округ", R.drawable.megion.toString()),
        ProgrLang("Нижневартовск", 275000, "Ханты-Мансийский автономный округ", R.drawable.nizhnevartovsk.toString()),
        ProgrLang("Москва", 13000000, "Центральный федеральный округ", R.drawable.moscow.toString()),
        ProgrLang("Стрежевой", 41000, "Томская область", R.drawable.strezhevoy.toString()),
        ProgrLang("Сургут", 395000, "Ханты-Мансийский автономный округ", R.drawable.surgut.toString()),
        ProgrLang("Тюмень", 847000, "Тюменская область", R.drawable.tumen.toString()),
        ProgrLang("Казань", 1257000, "Татарстан", R.drawable.kazan.toString()),
        ProgrLang("Уфа", 1140000, "Башкортостан", R.drawable.ufa.toString()),
        ProgrLang("Орёл", 303000, "Орловская область", R.drawable.orel.toString())
    )

    //добавляем объект, который будет отвечать за изменения в созданном списке
    private val _langListFlow = MutableStateFlow(langList)

    //и геттер для него, который его возвращает
    val langListFlow: StateFlow<List<ProgrLang>> get() = _langListFlow
    fun clearList() { //метод для очистки списка, понадобится в лаб.раб.№5
        langList.clear()
    }

    fun addLangToHead(lang: ProgrLang) { //метод для добавления нового языка в начало списка
        langList.add(0, lang)
    }

    fun addLangToEnd(lang: ProgrLang) { //метод для добавления нового языка в конец списка
        langList.add(lang)
    }

    fun removeItem(item: ProgrLang) { //метод для удаления элемента из списка
        val index = langList.indexOf(item)
        langList.remove(langList[index])
    }
}
