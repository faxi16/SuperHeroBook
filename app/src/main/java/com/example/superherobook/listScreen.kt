package com.example.superherobook

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.gson.Gson

@Composable
fun SuperHeroRow(superHero: SuperHero,navController: NavController){
    Column(modifier = Modifier
        .fillMaxWidth()
        .background(MaterialTheme.colorScheme.onPrimary)
        .clickable {
                navController.navigate("Details_screen/${Gson().toJson(superHero)}")
        }) {
        Text(
            text = superHero.name, style = MaterialTheme.typography.displayMedium, modifier = Modifier.padding(2.dp), fontWeight = FontWeight.Bold
        )
        Text(
            text = superHero.universe, style = MaterialTheme.typography.displaySmall, modifier = Modifier.padding(2.dp)
        )
    }
}

@Composable
fun SuperHeroList(superheros : ArrayList<SuperHero>,navController: NavController){
    LazyColumn (modifier = Modifier
        .padding(5.dp)
        .fillMaxSize()
        .background(Color.Gray)) {

        items(superheros){ superhero ->
            SuperHeroRow(superhero,navController)
        }

    }
}