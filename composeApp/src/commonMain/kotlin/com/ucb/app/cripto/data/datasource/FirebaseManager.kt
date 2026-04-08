package com.ucb.app.cripto.data.datasource

import kotlinx.coroutines.flow.Flow

expect class FirebaseManager() {
    suspend fun saveData(path: String, value: String)
    suspend fun getData(): Flow<String>
}
