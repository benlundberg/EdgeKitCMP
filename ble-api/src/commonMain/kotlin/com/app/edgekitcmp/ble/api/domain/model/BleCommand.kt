package com.app.edgekitcmp.ble.api.domain.model

sealed class BleCommand<T> {
    data class Read(val target: BleCharacteristic) : BleCommand<ByteArray>()

    class Write(
        val target: BleCharacteristic,
        val payload: ByteArray,
        val withResponse: Boolean = true,
    ) : BleCommand<Unit>()

    class Request(
        val target: BleCharacteristic,
        val payload: ByteArray,
    ) : BleCommand<ByteArray>()

    data object RequestMtu : BleCommand<Int>()

    data object ReadRemoteRssi : BleCommand<Int>()
}