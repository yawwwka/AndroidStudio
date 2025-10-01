package com.example.lab1

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

//создаем дата-класс для представления языка программирования
data class ProgrLang(val name: String, val year: Int, val popularity: Int)
class ItemViewModel : ViewModel() {
    private var langList = mutableStateListOf( //создаем список из языков программирования
        ProgrLang("Basic", 1964, 0),
        ProgrLang("Pascal", 1975, 20),
        ProgrLang("C", 1972, 30),
        ProgrLang("C++", 1983, 40),
        ProgrLang("C#", 2000, 50),
        ProgrLang("Java", 1995, 100),
        ProgrLang("Python", 1991, 70),
        ProgrLang("JavaScript", 1995, 1),
        ProgrLang("Kotlin", 2011, -100)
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
