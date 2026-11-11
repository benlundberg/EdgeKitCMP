package com.app.edgekitcmp.ble.api.domain.model

data class BleScanSettings(
    val deviceAddress: String? = null,
    val useCdmForAndroid: Boolean = false,
    val singleDevice: Boolean = false,
    val namePatternRegex: String? = null
)