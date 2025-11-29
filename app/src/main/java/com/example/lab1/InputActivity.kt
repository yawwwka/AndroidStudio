package com.example.lab1

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab1.ui.theme.Lab1Theme
import kotlinx.coroutines.launch

class InputActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MakeInputPart()//наша функция по созданию интерфейса для ввода нового языка
                }
            }
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    @Composable
    fun MakeInputPart() {
        var cityName by remember { //объект для работы с текстом, для названия языка
            mutableStateOf("") //его начальное значение
        }//в функцию mutableStateOf() в качестве параметра передается отслеживаемое значение
        var cityPopulation by remember { //объект для работы с текстом, для года создания языка
            mutableStateOf(0) //его начальное значение
        }
        var cityRegion by remember { //объект для работы с текстом, для года создания языка
            mutableStateOf("") //его начальное значение
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            TextField( //текстовое поле для ввода имени языка
                value = cityName, //связываем текст из поля с созданным ранее объектом
                onValueChange = { newText -> //обработчик ввода значений в поле
                    cityName = newText //все изменения сохраняем в наш объект
                },
                textStyle = TextStyle( //объект для изменения стиля текста
                    fontSize = 20.sp //увеличиваем шрифт
                ),
                label = { Text("Название") },
                modifier = Modifier.weight(2f)
            )
            TextField( //текстовое поле для ввода года создания языка
                value = cityPopulation.toString(), //связываем текст из поля с созданным ранее объектом
                onValueChange = { newText -> //обработчик ввода значений в поле
                    cityPopulation = if (newText != "") newText.toInt() else 0 //в нужный формат
                }, //с учетом возможной пустой строки
                textStyle = TextStyle( //объект для изменения стиля текста
                    fontSize = 20.sp //увеличиваем шрифт
                ),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                label = { Text("Население") },
                modifier = Modifier.weight(2f) //назначаем вес поля
            )
            TextField( //текстовое поле для ввода имени языка
                value = cityRegion, //связываем текст из поля с созданным ранее объектом
                onValueChange = { newText -> //обработчик ввода значений в поле
                    cityRegion = newText //все изменения сохраняем в наш объект
                },
                textStyle = TextStyle( //объект для изменения стиля текста
                    fontSize = 20.sp //увеличиваем шрифт
                ),
                label = { Text("Область") },
                modifier = Modifier.weight(2f)
            )
            Button(
                onClick = {
                    println("added $cityName $cityPopulation $cityRegion")
                    val newLang = ProgrLang(cityName, cityPopulation, cityRegion)//вызов конструктора класса
                    val intent = Intent() //создаем намерение
                    //задаем доп.данные для намерения – наш новый объект
                    intent.putExtra("newItem", newLang)
//вставляем намерение в результат текущего окна
                    setResult(RESULT_OK, intent);
                    cityName = ""
                    cityPopulation = 0
                    cityRegion = ""
                    finish() //и закрываем текущее окно
                },
                modifier = Modifier
                    .wrapContentWidth()
            ) {
                Text("Add")
            }
        }
    }
}