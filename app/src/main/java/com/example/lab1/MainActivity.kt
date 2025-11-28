package com.example.lab1

import android.content.Context
import android.content.res.Resources
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lab1.ui.theme.Lab1Theme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    private val viewModel = ItemViewModel() //модель данных нашего списка
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val lazyListState = rememberLazyListState() //объект для сохранения состояния списка
            Lab1Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Column(Modifier.fillMaxSize()) { //создаем колонку
                        MakeInputPart(
                            viewModel,
                            lazyListState
                        )//вызываем ф-ию для создания полей ввода данных
                        MakeList(
                            viewModel,
                            lazyListState
                        ) //вызываем ф-ию для самого списка с данными
                    }
                }
            }
        }

    }
}

@Composable
fun MakeAlertDialog(context: Context, dialogTitle: String, openDialog: MutableState<Boolean>) {
//создаем переменную, в ней будет сохраняться текст, полученный из строковых ресурсов для выбранного языка
    var strValue = remember{ mutableStateOf("") } //для получения значения строки из ресурсов
//получаем id нужной строки из ресурсов через имя в dialogTitle
    val strId = context.resources.getIdentifier(dialogTitle, "string", context.packageName)
//секция try..catch нужна для обработки ошибки Resources.NotFoundException – отсутствие искомого ресурса
    try{ //если такой ресурс есть (т.е. его id не равен 0), то берем само значение этого ресурса
        if (strId != 0) strValue.value = context.getString(strId)
    } catch (e: Resources.NotFoundException) {
        //если произошла ошибка Resources.NotFoundException, то ничего не делаем
    }
    AlertDialog( // создаем AlertDialog
        onDismissRequest = { openDialog.value = false },//действия при закрытии окна
        title = { Text(text = dialogTitle) }, //заголовок окна
        text = { Text(text = strValue.value, fontSize = 20.sp) },//содержимое окна
        confirmButton = { //кнопка Ok, которая будет закрывать окно
            Button(onClick = { openDialog.value = false })
            { Text(text = "OK") }
        }
    )
}


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun ListRow(model: ProgrLang) {
    val context = LocalContext.current
    val openDialog = remember { mutableStateOf(false)} //по умолчанию – false, т.е. окно не вызвано
    val langSelected = remember { mutableStateOf("") } // и переменная для сохранения названия языка
    if (openDialog.value) //если дочернее окно (AlertDialog) вызвано
        MakeAlertDialog(context, langSelected.value, openDialog) //то создаем его

    Column(
        modifier = Modifier.border(BorderStroke(2.dp, Color.Blue))
            .combinedClickable(
                onClick = {
                    println("item = ${model.name}")
                    langSelected.value = model.name //сохраняем имя языка, чтобы вставить в заголовок
// AlertDialog
                    Toast.makeText(context, "item = ${model.name}", Toast.LENGTH_LONG).show()
                    openDialog.value = true //присваиваем признаку открытия дочернего окна true
                },
            )
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween, //для правильного расположения эл-ов
//в данном случае они будут располагаться по краям ряда
            modifier = Modifier
                .wrapContentHeight()
                .fillMaxWidth()
        ) {
            Column { //ряд для текстовых полей
                Text(
                    text = model.name,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(start = 20.dp)
                )
                Text(
                    text = model.population.toString(),
                    fontSize = 20.sp,
                    modifier = Modifier.padding(10.dp),
                    fontStyle = FontStyle.Italic
                )
            }
            Image(
//нужен import androidx.compose.foundation.Image
                painter = painterResource(id = model.picture.toInt()), //указываем источник изображения
                contentDescription = "", //можно вставить описание изображения
                contentScale = ContentScale.Fit, //параметры масштабирования изображения
                modifier = Modifier.size(90.dp)
            )
        }
        Text(
            text = model.region,
            fontSize = 15.sp,
            modifier = Modifier.padding(10.dp),
            fontStyle = FontStyle.Italic
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MakeInputPart(model: ItemViewModel, lazyListState: LazyListState) {
    var cityName by remember { //объект для работы с текстом, для названия языка
        mutableStateOf("") //его начальное значение
    }//в функцию mutableStateOf() в качестве параметра передается отслеживаемое значение
    var cityPopulation by remember { //объект для работы с текстом, для года создания языка
        mutableStateOf(0) //его начальное значение
    }
    var cityRegion by remember {
        mutableStateOf("")
    }

    val scope = rememberCoroutineScope() //объект для прокручивания списка при вставке нового эл-та
    Row(
        //ряд для расположения эл-ов
        verticalAlignment = Alignment.CenterVertically, //центруем по вертикали
        horizontalArrangement = Arrangement.spacedBy(10.dp), //и добавляем отступы между эл-ми
    ) {
        TextField( //текстовое поле для ввода имени языка
            value = cityName, //связываем текст из поля с созданным ранее объектом
            onValueChange = { newText -> //обработчик ввода значений в поле
                cityName = newText //все изменения сохраняем в наш объект
            },
            textStyle = androidx.compose.ui.text.TextStyle( //объект для изменения стиля текста
                fontSize = 20.sp //увеличиваем шрифт
            ),
            label = { Text("Название города: ") }, //это надпись в текстовом поле
            modifier = Modifier.weight(2f)//это вес колонки.Нужен для распределения долей в ряду.
//Контейнер Row позволяет назначить вложенным компонентам ширину в соответствии с их весом.
//Поэтому полям с данными назначаем вес 2, кнопке вес 1, получается сумма
// всех весов будет 5, и для полей с весом 2 будет выделяться по 2/5 от всей ширины ряда, для
//кнопки с весом 1 будет выделяться 1/5 от всей ширины ряда
        )
        TextField( //текстовое поле для ввода года создания языка
            value = cityPopulation.toString(), //связываем текст из поля с созданным ранее объектом
            onValueChange = { newText -> //обработчик ввода значений в поле
//т.к. newText (измененный текст) – это строка, а langYear – целое, то нужно преобразовывать
                cityPopulation = if (newText != "") newText.toInt() else 0 //в нужный формат
            }, //с учетом возможной пустой строки
            textStyle = androidx.compose.ui.text.TextStyle( //объект для изменения стиля текста
                fontSize = 20.sp //увеличиваем шрифт
            ),
//и меняем тип допустимых символов для ввода – только цифры
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = { Text("Население: ") },
            modifier = Modifier.weight(2f) //назначаем вес поля
        )
        TextField(
            value = cityRegion,
            onValueChange = { newText ->
                cityRegion = newText
            },
            textStyle = androidx.compose.ui.text.TextStyle(
                fontSize = 20.sp
            ),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            label = { Text("Область: ") },
            modifier = Modifier.weight(2f)
        )
        Button( //кнопка для добавления нового языка
            onClick = { //при нажатии кнопки делаем отладочный вывод
                println("added $cityName $cityPopulation $cityRegion")
                //и добавляем в начало списка новый язык с нужными параметрами
                model.addLangToHead(ProgrLang(cityName, cityPopulation, cityRegion))
                scope.launch {//прокручиваем список, чтобы был виден добавленный элемент
                    lazyListState.scrollToItem(0)
                }
                cityName = "" //и очищаем поля
                cityPopulation = 0
                cityRegion = ""
            },
            modifier = Modifier.weight(1f) //назначаем вес кнопки
        ) {
            Text("Add") //надпись для кнопки
        }
    }
}

@Composable
fun MakeList(viewModel: ItemViewModel, lazyListState: LazyListState) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        state = lazyListState //состояние списка соотносим с переданным объектом
    ) {
        items(
            items = viewModel.langListFlow.value,
            key = { lang -> lang.name },
            itemContent = { item ->
                ListRow(item)
            }
        )
    }
}

