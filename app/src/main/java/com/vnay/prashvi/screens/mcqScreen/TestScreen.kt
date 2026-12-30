package com.vnay.prashvi.screens.mcqScreen

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Companion.BottomCenter
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.vnay.prashvi.model.Question


@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Preview(showSystemUi = true)
@Composable
fun TestScreen(){
    // dummy data
    val question = Question(1,"Which Android component is responsible for managing the lifecycle of an application screen?",
        listOf("Service","Activity","Broadcast Receiver", "Content Provider"),1)

    // Use scaffold - top(submit, exit, test title), bottom(skip, reset, save)
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Test Topic Here") },
                actions = {
                    OutlinedButton(onClick = {}) {Text(text = "Submit", fontSize = 16.sp) }
                }
            )
        },
        bottomBar = {
            BottomAppBar() {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    OutlinedButton(onClick = {}) {Text("Prev", fontSize = 18.sp) }
                    OutlinedButton(onClick = {}) {Text("Reset",fontSize = 18.sp) }
                    OutlinedButton(onClick = {}) {Text("Next",fontSize = 18.sp) }
                }
            }
        }

    ) { innerPadding->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.Start
        ) {

                Box(){
                    Text(
                        text = "${question.id}. ${question.question}",
                        style = MaterialTheme.typography.titleLarge,
                        fontSize = 24.sp
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                question.options.forEach { item ->
                    OptionCard(item)
                    Spacer(modifier = Modifier.height(4.dp))
                }


        }

    }

}

@Composable
fun OptionCard(option:String){
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(12.dp),
        border = CardDefaults.outlinedCardBorder(true),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.onBackground,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ),
        onClick = {}
    ) {
        Text(
            text = option,
            style = MaterialTheme.typography.bodyLarge,
            fontSize = 18.sp,
            modifier = Modifier.padding(8.dp)
        )
    }
}