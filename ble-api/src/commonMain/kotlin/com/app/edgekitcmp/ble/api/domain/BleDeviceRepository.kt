package com.app.edgekitcmp.ble.api.domain

import com.app.edgekitcmp.ble.api.domain.model.BleDevice

interface BleDeviceRepository {
    fun addDevice(device: BleDevice)
    fun getConnectedDevice(): BleDevice?
    fun getDeviceList(): List<BleDevice>
    fun getDevice(macAddress: String): BleDevice?
    fun removeDevice(macAddress: String)
}