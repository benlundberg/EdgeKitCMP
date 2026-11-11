package com.app.edgekitcmp.ble.api.domain.error

sealed class BleException(message: String?, cause: Throwable? = null) : Exception(message, cause) {
    class NotConnected(cause: Throwable? = null) : BleException("BLE device not connected", cause)
    class Timeout(cause: Throwable? = null) : BleException("BLE operation timed out", cause)
    class Unsupported(feature: String) : BleException("Not supported: $feature")
    class CommandFailed(cause: Throwable?) : BleException(cause?.message, cause)
    class BluetoothOff : BleException("Bluetooth is turned off")
    class PermissionDenied(cause: Throwable? = null) : BleException("Missing Bluetooth permission", cause)
    class ScanFailed(errorCode: Int? = null, cause: Throwable? = null) : BleException("Scan failed (code $errorCode)", cause)
    class GattErrorStatus(status: Int, description: String? = null) : BleException("GATT status $status description: $description")
}