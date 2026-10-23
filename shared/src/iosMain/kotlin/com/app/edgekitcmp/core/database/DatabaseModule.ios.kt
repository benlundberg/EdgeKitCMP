package com.app.edgekitcmp.core.database

import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.native.NativeSqliteDriver
import com.app.edgekitcmp.db.AppDatabase
import org.koin.core.module.Module
import org.koin.dsl.module

actual val databaseModule: Module = module {
    single<SqlDriver> { NativeSqliteDriver(AppDatabase.Schema, "edgekit.db") }
    single { AppDatabase(get()) }
}