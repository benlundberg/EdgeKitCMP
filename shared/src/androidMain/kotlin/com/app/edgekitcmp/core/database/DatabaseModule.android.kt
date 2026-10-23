package com.app.edgekitcmp.core.database

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.android.AndroidSqliteDriver
import com.app.edgekitcmp.db.AppDatabase
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.Module
import org.koin.dsl.module

actual val databaseModule: Module = module {
    single<SqlDriver> {
        AndroidSqliteDriver(AppDatabase.Schema, androidContext(), "edgekit.db")
    }
    single { AppDatabase(get()) }
}