package com.vnay.prashvi.screens.result

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview(showSystemUi = true)
@Composable
fun ResultScreen(/*navController: NavController*/){
    Scaffold(
        topBar = {
            TopAppBar(
                title = {Text("Result")},
                navigationIcon = {
                    IconButton(onClick = {/*navController.popBackStack()*/}) {
                        Icon(Icons.AutoMirrored.Outlined.ArrowBack,"Back")
                    }
                }
            )
        }
    ) { innerPadding->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 8.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Top
        ) {
            OutlinedCard(
                modifier = Modifier.fillMaxWidth().height(200.dp),
                elevation = CardDefaults.cardElevation(12.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly){
                    Text("Question Paper Name")
                    Text("Other Details")
                }
                Spacer(modifier = Modifier.height(18.dp))
                Card(
                    modifier = Modifier.padding(12.dp),
                    elevation = CardDefaults.cardElevation(12.dp),
                ) {
                    //Column(modifier = Modifier.fillMaxWidth()) {
                        Text("Marks Obtained: 69/100")
                    //}
                }
            }
        }
    }
}