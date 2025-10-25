package io.github.ryunen344.kotlinfest2025

import external.ObjCInterop.AlamofireObjC
import external.ObjCInterop.Person
import external.ObjCInterop.encode
import kotlinx.cinterop.ExperimentalForeignApi

@OptIn(ExperimentalForeignApi::class)
internal class Greeting {

    private val platform = getPlatform()

    fun greet(): String {
        return "Hello, ${platform.name}!"
    }

    fun callAlamofire() {
        Logger.debug("callAlamofire")
        val encoded = Person("John", 30).encode()
        Logger.debug("Encoded Person: $encoded")
        AlamofireObjC.makeRequestWithUrlString("https://2025.kotlinfest.dev/") {
            if (it != null) {
                Logger.debug("Response: $it")
            } else {
                Logger.debug("Response is null or error")
            }
        }
    }
}
