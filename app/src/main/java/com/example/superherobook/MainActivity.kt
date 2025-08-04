package com.example.superherobook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme

import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalMap
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.core.app.NotificationCompat.Style
import androidx.navigation.NavArgument
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.superherobook.ui.theme.SuperHeroBookTheme
import com.google.gson.Gson

class MainActivity : ComponentActivity() {

    private val superherolist = ArrayList<SuperHero>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        getData()
        enableEdgeToEdge()
        setContent {
            val navcontroller = rememberNavController()
            SuperHeroBookTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box ( modifier = Modifier.padding(innerPadding)){
                        NavHost(navController = navcontroller, startDestination = "list_screen") {
                            composable("list_screen") {

                                SuperHeroList(superherolist,navcontroller)
                            }
                            composable("Details_screen/{superhero}",
                                arguments = listOf(navArgument("superhero"){
                                    type = NavType.StringType
                                })

                            ){
                                val herostring = remember{
                                    it.arguments?.getString("superhero")
                                }
                                val selectedSuperHero = Gson().fromJson(herostring,SuperHero::class.java)
                                Details_Screen(selectedSuperHero)
                            }

                        }
                    }
                }
            }
        }
    }

    fun getData(){

        val batman = SuperHero("Batman","DC",R.drawable.batman)
        val superman = SuperHero("Superman","DC",R.drawable.superman)
        val deadpool = SuperHero("Deadpool","Marvel",R.drawable.deadpool)
        val spiderman = SuperHero("Spiderman","Marvel",R.drawable.spiderman)
        val ironman = SuperHero("Ironman","Marvel",R.drawable.ironman)
        val joker = SuperHero("Joker","DC",R.drawable.joker)

        superherolist.add(batman)
        superherolist.add(superman)
        superherolist.add(deadpool)
        superherolist.add(spiderman)
        superherolist.add(ironman)
        superherolist.add(joker)

    }

}