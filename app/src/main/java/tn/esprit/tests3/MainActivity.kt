package tn.esprit.tests3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import tn.esprit.tests3.composable.Answer
import tn.esprit.tests3.composable.QuestionScreen
import tn.esprit.tests3.ui.theme.TestS3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestS3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                  //  QuestionScreen(modifier = Modifier.padding(innerPadding))

                    val navController = rememberNavController()
                    NavHost(
                        navController,
                        startDestination = "Question" ,
                        modifier = Modifier.padding(innerPadding)){
                        composable ("question"){
                            QuestionScreen(navController,
                            modifier = Modifier.padding(innerPadding)) }
                        composable ("answer/{name}/{color1}/{color2}"
                            , arguments = listOf(
                                navArgument("name") {
                                    type = NavType.StringType

                                } ,navArgument("color1") {
                                    type = NavType.StringType

                                } ,navArgument("color2") {
                                    type = NavType.StringType

                                }
                            )
                        ){
                           entry ->
                            val name = entry.arguments!!.getString("name","")
                            val color1 = entry.arguments!!.getString("color1","")
                            val color2 = entry.arguments!!.getString("color2","")

                            Answer(navController,name ,color1,color2)
                        }

                    }
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TestS3Theme {
        Greeting("Android")
    }
}