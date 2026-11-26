package com.example.tasksapp

import android.media.Image
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Abc
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tasksapp.ui.theme.TasksAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MainScreenUI()
        }
    }
}
@Preview(showSystemUi = true)
@Composable
fun TestPreview(){
    MainScreenUI()
}

// task 2
@Preview(showSystemUi = true)
@Preview(showSystemUi = true, device = "spec:orientation=landscape,width=411dp,height=891dp")
@Preview(showSystemUi = true, device = "spec:width=200dp,height=200dp,isRound=true")
@Composable
fun MainScreenUI(){
    val testHumans = listOf(
        TaskSevenHuman(
            stringResource(R.string.task_7_human_1_name),
            stringResource(R.string.task_7_human_1_surname),
            stringResource(R.string.task_7_human_1_address),
            stringResource(R.string.task_7_human_1_second_name),
            stringResource(R.string.task_7_human_1_phone_number)
        ),
        TaskSevenHuman(
            stringResource(R.string.task_7_human_2_name),
            stringResource(R.string.task_7_human_2_surname),
            stringResource(R.string.task_7_human_2_address),
            stringResource(R.string.task_7_human_2_second_name),
            null
        ),
        TaskSevenHuman(
            stringResource(R.string.task_7_human_3_name),
            stringResource(R.string.task_7_human_3_surname),
            stringResource(R.string.task_7_human_3_address),
            stringResource(R.string.task_7_human_3_second_name),
            stringResource(R.string.task_7_human_3_phone_number)
        )
    )
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        WaterTrackerTask8()
        //Task7(testHumans, painterResource(android.R.drawable.btn_star_big_on))
    }
}

@Composable
fun Hello(name: String?){
    Text(name ?: stringResource(R.string.task_1_null_value_text))
}

@Composable
fun Task1(){
    var str1: String? by remember { mutableStateOf(null) }
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Hello(str1)
        TextField(
            value = str1 ?:"",
            onValueChange = { newVal: String -> str1 = if (newVal == "") null else newVal },
            modifier = Modifier.padding(8.dp),
            label = { Text("input test value") }
        )
    }
}

@Composable
fun Task3(){
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(stringResource(R.string.task_3_text), color = Color.Green, fontSize = 16.sp, fontWeight = FontWeight.Bold, fontStyle = FontStyle.Italic, textAlign = TextAlign.Center)
        Text(stringResource(R.string.task_3_text), overflow = TextOverflow.Ellipsis, softWrap = false)
        Text(stringResource(R.string.task_3_text), color = Color.Black, fontSize = 24.sp, style = TextStyle(textIndent = TextIndent(firstLine = 48.sp), textDecoration = TextDecoration.Underline, background = Color.Green))
    }
}

@Composable
fun Task4(){
    val buttonShape = RoundedCornerShape(16.dp)
    Column {
        Button(
            onClick = {},
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
                .shadow(4.dp),
            shape = buttonShape,
            border = BorderStroke(2.dp,Color.Gray),
            colors = ButtonColors(Color.LightGray, Color.Unspecified, Color.Gray, Color.Unspecified)
        ) {
            Text(stringResource(R.string.task_4_button_text))
        }
    }
}
@Composable
fun Task5(){
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .size(100.dp)
            .background(color = Color.Gray, shape = CircleShape),
        contentAlignment = Alignment.Center
    ){
        Text(stringResource(R.string.task_5_initials_text), modifier = Modifier.fillMaxHeight().padding(vertical = 16.dp))
    }
}

@Composable
fun Task6(){
    var checked: Boolean by remember { mutableStateOf(true) }
    Box(
        modifier = Modifier
            .width(240.dp)
            .height(120.dp)
            .background(if(checked) Color.Black else Color.Blue)
            .toggleable(value = checked, onValueChange = { checked = it })
    ) {
        Image(painter = painterResource(R.drawable.circle), contentDescription = null, modifier = if(checked) Modifier else Modifier.fillMaxSize(), contentScale = ContentScale.FillBounds, colorFilter = if(checked) null else ColorFilter.tint(colorResource(R.color.purple_task_6)))
    }
}
@Composable
fun Task7(list:List<TaskSevenHuman>, image: Painter? = null){
    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        for(human in list) Task7(human, false, image)
    }
}
@Composable
fun Task7(human: TaskSevenHuman, single: Boolean, image: Painter? = null){
    Row(
        modifier = if(single) Modifier else Modifier.padding(8.dp).background(Color.LightGray).padding(8.dp),
        verticalAlignment = if(single) Alignment.Top else Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.let { if(single) it.fillMaxSize() else it.fillMaxWidth().weight(6F)},
            horizontalAlignment = if(single) Alignment.Start else Alignment.CenterHorizontally
        ) {
            Text("${stringResource(R.string.task_7_name_text_field)}: ${human.name}", textAlign = if(single) TextAlign.Unspecified else TextAlign.Center)
            Text("${stringResource(R.string.task_7_surname_text_field)}: ${human.surname}", textAlign = if(single) TextAlign.Unspecified else TextAlign.Center)
            Text("${stringResource(R.string.task_7_second_name_text_field)}: ${human.secondName ?: "—"}", textAlign = if(single) TextAlign.Unspecified else TextAlign.Center)
            Text("${stringResource(R.string.task_7_mobile_phone_text_field)}: ${human.phoneNumber ?: "—"}", textAlign = if(single) TextAlign.Unspecified else TextAlign.Center)
            Text("${stringResource(R.string.task_7_address_text_field)}: ${human.address}", textAlign = if(single) TextAlign.Unspecified else TextAlign.Center)
        }
        if(!single&&image!=null) Icon(image, null, modifier = Modifier.weight(1F), tint = Color.Unspecified)
    }
}

@Composable
fun WaterTrackerTask8() {
    val primaryColor = colorResource(R.color.primary_color_task_8)
    val secondaryColor = colorResource(R.color.text_color_task_8)
    val buttonTextColor = Color.White
    var waterCount by remember { mutableIntStateOf(100) }
    var daysCount by remember { mutableIntStateOf(0) }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Трекер воды",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )

        Spacer(modifier = Modifier.height(48.dp))

        Text(
            text = "$waterCount мл",
            fontSize = 48.sp,
            fontWeight = FontWeight.Bold,
            color = secondaryColor
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Кол-во соблюденных суточных норм: $daysCount",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = primaryColor
        )

        Spacer(modifier = Modifier.height(48.dp))

        val buttonShape = RoundedCornerShape(4.dp)

        Button(
            //modifier = Modifier.shadow(4.dp, buttonShape),
            colors = ButtonColors(containerColor = primaryColor, Color.Unspecified, Color.Unspecified, Color.Unspecified),
            onClick = { waterCount += 250 },
            shape = buttonShape
        ) {
            Text(
                text = "+250 мл",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = buttonTextColor
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        Button(
            //modifier = Modifier.shadow(4.dp, buttonShape),
            colors = ButtonColors(containerColor = Color.LightGray, Color.Unspecified, Color.Unspecified, Color.Unspecified),
            onClick = { if(waterCount>=1500) daysCount++ else daysCount = 0; waterCount = 0 },
            shape = buttonShape
        ) {
            Text(
                text = "Завершить день",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = secondaryColor
            )
        }
    }
}