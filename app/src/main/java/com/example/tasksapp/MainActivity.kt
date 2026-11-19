package com.example.tasksapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.modifier.modifierLocalConsumer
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

@Preview(showSystemUi = true)
@Preview(showSystemUi = true, device = "spec:orientation=landscape,width=411dp,height=891dp")
@Preview(showSystemUi = true, device = "spec:width=200dp,height=200dp,isRound=true")
@Composable
fun MainScreenUI(){
    Task4()
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Task5()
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