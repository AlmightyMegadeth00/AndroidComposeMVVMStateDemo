package com.dkessler.composemvvmstatedemo.ui.presentation

import android.graphics.Color
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.CircularWavyProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.WavyProgressIndicatorDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.navigation.NavHostController

@Composable
fun ListItemScreen(navHostController: NavHostController, modifier: Modifier, demoId: Int) {
    val viewModel: ListItemViewModel = viewModel()
    viewModel.setDemoId(demoId)
    val viewModelState = viewModel.viewModelState.collectAsStateWithLifecycle()
    val items by viewModel.listData.collectAsStateWithLifecycle()
    when (viewModelState.value) {
        is Init -> {
            Log.i("ListItemScreen", "Init")
        }
        is Loading -> {
            LoadingUi()
        }
        is FinishedOk -> {
            ListItemContent(navHostController, modifier, items)
        }
        is Error -> {
            ErrorUi(navHostController = navHostController, viewModelState = viewModelState.value)
        }
        Cancelled -> TODO()
    }
}

@Composable
fun ListItemContent(navHostController: NavHostController, modifier: Modifier, items: List<ListItem>) {
    val scrollState = rememberLazyListState()
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        state = scrollState
    ) {
        items(items, key = { item -> item.id }) { listItem ->
            ListItem(listItem)
        }
    }
}

@Composable
fun ListItem(listItem: ListItem) {
    Card(modifier = Modifier.fillMaxSize().clickable {
            // I'm just here to enable the click animation
        },
        elevation = CardDefaults.cardElevation(4.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = listItem.title)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = listItem.description)
        }
    }
}

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun LoadingUi() {
    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
        CircularWavyProgressIndicator()
    }
}

@Composable
fun ErrorUi(viewModelState: ViewModelState, navHostController: NavHostController) {
    Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "Error: ${(viewModelState as Error).error}")
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { navHostController.navigateUp() }) {
                Text(text = "Go Back")
            }
        }
    }
}
