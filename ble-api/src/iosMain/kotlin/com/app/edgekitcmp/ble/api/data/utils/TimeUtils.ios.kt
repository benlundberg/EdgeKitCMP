package com.app.edgekitcmp.ble.api.data.utils

import platform.Foundation.NSDate
import platform.Foundation.timeIntervalSince1970

actual val currentMillis: Long
    get() = (NSDate().timeIntervalSince1970 * 1000).toLong()