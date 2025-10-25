package io.github.ryunen344.kotlinfest2025

import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.ptr
import platform.CoreFoundation.kCFBundleIdentifierKey
import platform.Foundation.CFBridgingRelease
import platform.Foundation.NSBundle
import platform.darwin.OS_LOG_TYPE_DEBUG
import platform.darwin.OS_LOG_TYPE_INFO
import platform.darwin.__dso_handle
import platform.darwin._os_log_internal
import platform.darwin.os_log_create
import platform.darwin.os_log_t

@Suppress("UNUSED")
@OptIn(ExperimentalForeignApi::class)
object Logger {
    private val platformLogger: os_log_t by lazy {
        val bundleIdKey = CFBridgingRelease(kCFBundleIdentifierKey) as String
        val identifier = NSBundle.mainBundle.infoDictionary?.get(bundleIdKey)?.toString() ?: "unknown"
        os_log_create(identifier, this::class.simpleName)
    }

    fun debug(message: String) {
        _os_log_internal(
            __dso_handle.ptr,
            platformLogger,
            OS_LOG_TYPE_DEBUG,
            "%s",
            message,
        )
    }

    fun info(message: String) {
        _os_log_internal(
            __dso_handle.ptr,
            platformLogger,
            OS_LOG_TYPE_INFO,
            "%s",
            message,
        )
    }
}
