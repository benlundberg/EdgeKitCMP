package com.app.edgekitcmp.ble.api.domain.model

sealed class BleCommand<out T> {

    data class Read(val target: BleCharacteristic) : BleCommand<ByteArray>()

    class Write(
        val target: BleCharacteristic,
        val payload: ByteArray,
        val withResponse: Boolean = true,
    ) : BleCommand<Unit>()

    class Request(
        val target: BleCharacteristic,
        val payload: ByteArray,
        val responseTarget: BleCharacteristic = target,
        val isResponse: (ByteArray) -> Boolean = { true }
    ) : BleCommand<ByteArray>()

    data class EnableNotification(val target: BleCharacteristic) : BleCommand<Unit>()

    data object RequestMtu : BleCommand<Int>()

    data object ReadRemoteRssi : BleCommand<Int>()
}