package com.ucb.app.cripto.presentation.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.rememberAsyncImagePainter
//import coil.compose.rememberAsyncImagePainter
import com.ucb.app.cripto.presentation.viewmodel.CriptoViewModel
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun CriptoScreen(viewModel: CriptoViewModel = koinViewModel()) {
    val state = viewModel.state.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text(
            text = "Mi Portafolio Cripto",
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        if (state.value.isLoading) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(state.value.list) { item ->
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column {
                                    Text(text = item.symbol, style = MaterialTheme.typography.titleMedium)
                                    Text(text = item.name, style = MaterialTheme.typography.bodyMedium)
                                }
                                Text(text = item.priceUsd, style = MaterialTheme.typography.titleMedium)
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(text = "Cambio 24h: ${item.changePercent24h}")
                                Button(onClick = { viewModel.saveCrypto(item) }) {
                                    Text(text = "Guardar")
                                }
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            if (item.imageUrl.isNotBlank()) {
//                                Image(
//                                    painter = rememberAsyncImagePainter(item.imageUrl),
//                                    contentDescription = item.name,
//                                    modifier = Modifier
//                                        .fillMaxWidth()
//                                        .height(140.dp),
//                                    contentScale = ContentScale.Crop
//                                )
                            }
                        }
                    }
                }
            }
        }

        if (state.value.lastSavedMessage.isNotBlank()) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = state.value.lastSavedMessage,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)
            )
        }
    }
}
