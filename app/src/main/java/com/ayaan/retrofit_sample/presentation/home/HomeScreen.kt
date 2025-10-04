package com.ayaan.retrofit_sample.presentation.home

import android.R.attr.padding
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
     homeViewModel: HomeViewModel= hiltViewModel()
){
//    LaunchedEffect(Unit) {
//        delay(5000)
//        Log.d("HomeScreen", " Posts: ${homeViewModel.postList}")
//    }
    val posts=homeViewModel.postList
    Column(modifier = Modifier.background(Color.White).fillMaxSize().padding(8.dp).verticalScroll(rememberScrollState())) {
        posts.forEach { post->
            Text("ID: ${post.id}", color = Color.Black
            )
            Text("Title: ${post.title}", color = Color.Black)
            Text("Body: ${post.body}", color = Color.Black)
            Text("USER ID: ${post.userId}", color = Color.Black)
            HorizontalDivider()
        }
    }
}