import org.jetbrains.kotlin.gradle.ExperimentalKotlinGradlePluginApi
import org.jetbrains.kotlin.konan.target.KonanTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
}

@OptIn(ExperimentalKotlinGradlePluginApi::class)
kotlin {
    listOf(
        iosArm64(),
        iosSimulatorArm64()
    ).forEach { iosTarget ->
        iosTarget.compilations.named("main") {
            cinterops.create("Alamofire") {
                compilerOpts(externalLinkerOption(iosTarget.konanTarget, "Alamofire"))
                extraOpts += listOf("-compiler-option", "-fmodules")
            }
            cinterops.create("ObjCInterop") {
                compilerOpts(externalLinkerOption(iosTarget.konanTarget, "ObjCInterop"))
                extraOpts += listOf("-compiler-option", "-fmodules")
            }
        }

        iosTarget.binaries.framework {
            binaryOption("bundleId", "KotlinFest2025Shared")
            binaryOption("bundleShortVersionString", "1.0.0")
            binaryOption("bundleVersion", "1.0.0")
            linkerOpts(externalCompilerOption(iosTarget.konanTarget, "Alamofire"))
            linkerOpts(externalCompilerOption(iosTarget.konanTarget, "ObjCInterop"))
            freeCompilerArgs += listOf("-Xoverride-konan-properties=osVersionMin.ios_simulator_arm64=18.0;osVersionMin.ios_arm64=18.0")
            exportKdoc.set(true)
            baseName = "KotlinFest2025Shared"
            isStatic = false
        }
    }

    sourceSets {
        commonMain.dependencies {
            implementation(compose.runtime)
            implementation(compose.foundation)
            implementation(compose.material3)
            implementation(compose.ui)
            implementation(compose.components.resources)
            implementation(compose.components.uiToolingPreview)
            implementation(libs.androidx.lifecycle.viewmodelCompose)
            implementation(libs.androidx.lifecycle.runtimeCompose)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
        }
    }
}

fun Project.xcfPath(target: KonanTarget, library: String): String {
    return layout.settingsDirectory
        .dir("Interop")
        .dir("XCFrameworks")
        .dir("$library.xcframework")
        .dir(if (target is KonanTarget.IOS_ARM64) "ios-arm64" else "ios-arm64_x86_64-simulator")
        .asFile
        .path
}

fun Project.externalCompilerOption(target: KonanTarget, library: String): List<String> {
    return listOf(
        "-framework",
        library,
        "-F${xcfPath(target, library)}",
    )
}

fun Project.externalLinkerOption(target: KonanTarget, library: String): List<String> {
    return externalCompilerOption(target, library) + listOf(
        "-rpath",
        xcfPath(target, library),
        "-ObjC",
    )
}
