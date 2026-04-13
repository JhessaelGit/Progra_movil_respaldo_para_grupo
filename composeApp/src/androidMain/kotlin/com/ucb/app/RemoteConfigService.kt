package com.ucb.app

import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings

class RemoteConfigService {

    private val remoteConfig: FirebaseRemoteConfig = FirebaseRemoteConfig.getInstance()

    fun init() {
        val configSettings = FirebaseRemoteConfigSettings.Builder()
            .setMinimumFetchIntervalInSeconds(3600) // 1 hora
            .build()

        remoteConfig.setConfigSettingsAsync(configSettings)
    }

    fun fetchAndActivate(onComplete: () -> Unit) {
        remoteConfig.fetchAndActivate()
            .addOnCompleteListener {
                onComplete()
            }
    }

    fun getString(key: String): String {
        return remoteConfig.getString(key)
    }

    fun getBoolean(key: String): Boolean {
        return remoteConfig.getBoolean(key)
    }

    fun getInt(key: String): Long {
        return remoteConfig.getLong(key)
    }
}