package com.vnay.prashvi.screens.home

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.vnay.prashvi.navigation.Screens
import com.vnay.prashvi.screens.classroom.JoinRoomBottomSheet

@OptIn(ExperimentalMaterial3Api::class)
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun HomeScreen(navController: NavController){
    var showJoinSheet by remember { mutableStateOf(false) }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Prashvi") },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Outlined.Person,"Profile")
                    }
                }
            )
        }
    ) { innerPadding->
        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                OutlinedButton(onClick = { showJoinSheet = true }) { Text("Join", fontSize = 18.sp)}
                OutlinedButton(onClick = {navController.navigate(Screens.Result.route)}) { Text("Results", fontSize = 18.sp)}
                OutlinedButton(onClick = {navController.navigate(Screens.Test.route)}) { Text("Saved Test", fontSize = 18.sp)}
            }
        }
    }

    if(showJoinSheet){
        JoinRoomBottomSheet(
            onDismiss = {showJoinSheet = false},
            onJoin = {roomId,password -> Unit }
        )
    }
}
