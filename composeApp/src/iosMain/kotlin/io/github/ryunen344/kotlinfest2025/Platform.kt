package io.github.ryunen344.kotlinfest2025

import platform.UIKit.UIDevice

internal class IOSPlatform {
    val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

internal fun getPlatform() = IOSPlatform()
