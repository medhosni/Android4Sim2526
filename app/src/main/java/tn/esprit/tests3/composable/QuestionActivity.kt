package tn.esprit.tests3.composable

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Snackbar
import androidx.compose.material3.Text
import androidx.compose.material3.TextField

import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import tn.esprit.tests3.ui.theme.TestS3Theme


@Composable
fun QuestionScreen(navController: NavController, modifier: Modifier) {

    var name by remember { mutableStateOf("") }

    var isBlueChecked by remember { mutableStateOf(false) }
    var isRedChecked by remember { mutableStateOf(false) }
    var isYellowChecked by remember { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,

        ) {

        Text("Entrer your name ",
            style = TextStyle(fontSize = 30.sp, fontWeight = FontWeight.Bold))
        Box (modifier = Modifier.height(200.dp))

        TextField(value = name , onValueChange = { e -> name = e}, placeholder = { Text("your name") })
        Box (modifier = Modifier.height(20.dp))

        Text("Choose 2 colors ", style = TextStyle(fontSize = 30.sp, fontWeight = FontWeight.Bold))
        Box (modifier = Modifier.height(100.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(checked = isBlueChecked, onCheckedChange = { isBlueChecked = !isBlueChecked})

            Box(modifier = Modifier
                .padding(8.dp)
                .size(50.dp)
                .background(Color.Blue))
            Checkbox(checked = isRedChecked, onCheckedChange = { isRedChecked =!isRedChecked})

            Box(modifier = Modifier
                .padding(8.dp)
                .size(50.dp)
                .background(Color.Red))
            Checkbox(checked = isYellowChecked, onCheckedChange = {isYellowChecked= !isYellowChecked})

            Box(modifier = Modifier
                .padding(8.dp)
                .size(50.dp)
                .background(Color.Yellow))
        }
        Spacer (modifier = Modifier.weight(1f))

        Button(onClick = {navigate(name,isBlueChecked,isRedChecked,isYellowChecked,navController)},modifier= Modifier.fillMaxWidth()) {
            Text("Mix")
        }
    }

}



fun navigate(name :String ,cbBlue: Boolean ,cbRed : Boolean ,cbYellow : Boolean,navCon : NavController){
  var color1 =""
  var color2 =""
    if (name.isEmpty())
        print ("the name is empty")
    if (cbBlue && cbRed && cbYellow)
        print ("choose only 2 colors ")
    if (cbBlue && cbRed)
    {
        color1="red"
        color2="blue"
        navCon.navigate("answer/$name/$color1/$color2")


    }
    if (cbRed && cbYellow)
    {
        color1="red"
        color2="yellow"
        navCon.navigate("answer/$name/$color1/$color2")

    }
    if (cbBlue && cbYellow)
    {
        color1="yellow"
        color2="blue"
        navCon.navigate("answer/$name/$color1/$color2"){}

    }

}

@Preview(showBackground = true)
@Composable
fun previewQuestion() {
    TestS3Theme(dynamicColor = true) {
        QuestionScreen(rememberNavController(), Modifier.padding(8.dp))
    }
}