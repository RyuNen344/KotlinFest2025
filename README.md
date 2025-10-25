This is a Kotlin Multiplatform project targeting iOS.

* [/composeApp](./composeApp/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./composeApp/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./composeApp/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./composeApp/src/jvmMain/kotlin)
    folder is the appropriate location.

* [/iosApp](./iosApp/iosApp) contains iOS applications. Even if you’re sharing your UI with Compose Multiplatform,
  you need this entry point for your iOS app. This is also where you should add SwiftUI code for your project.

### Build and Run iOS Application

To build and run the development version of the iOS app, use the run configuration from the run widget
in your IDE’s toolbar or open the [/iosApp](./iosApp) directory in Xcode and run it from there.

---

Learn more about [Kotlin Multiplatform](https://www.jetbrains.com/help/kotlin-multiplatform-dev/get-started.html)…

## Scipio

https://github.com/giginet/Scipio/issues/139

```shell
scipio create --support-simulators --overwrite --verbose Interop
```

## Carthage

```shell
XCODE_XCCONFIG_FILE=Interop/carthage.xcconfig
carthage update --platform iOS --use-xcframeworks --no-use-binaries
```

## CocoaPods

if you use CocoaPods to integrate 3rd party libraries

```Makefile
PROJECT_ROOT = $(cd $(dirname $0); cd ..; pwd)
PODS_ROOT = ./Pods
PODS_PROJECT = $(PODS_ROOT)/Pods.xcodeproj
SYMROOT = $(PODS_ROOT)/Build
IPHONEOS_DEPLOYMENT_TARGET = 18.0

.PHONY: clean
clean:
	@rm -rf Pods
	@rm -rf *.xcframework

.PHONY: bootstrap-cocoapods
bootstrap-cocoapods: clean
	@bundle install
	@bundle exec pod install

.PHONY: build-cocoapods
build-cocoapods: bootstrap-cocoapods
	@xcodebuild -project "$(PODS_PROJECT)" \
		-sdk iphoneos \
		-configuration Release \
		-alltargets \
		ONLY_ACTIVE_ARCH=NO \
		ENABLE_TESTABILITY=NO \
		SYMROOT="$(SYMROOT)" \
		CLANG_ENABLE_MODULE_DEBUGGING=NO \
		BITCODE_GENERATION_MODE=bitcode \
		IPHONEOS_DEPLOYMENT_TARGET="$(IPHONEOS_DEPLOYMENT_TARGET)" | bundle exec xcpretty -c
	@xcodebuild -project "$(PODS_PROJECT)" \
		-sdk iphonesimulator \
		-configuration Release \
		-alltargets \
		ONLY_ACTIVE_ARCH=NO \
		ENABLE_TESTABILITY=NO \
		SYMROOT="$(SYMROOT)" \
		CLANG_ENABLE_MODULE_DEBUGGING=NO \
		BITCODE_GENERATION_MODE=bitcode \
		IPHONEOS_DEPLOYMENT_TARGET="$(IPHONEOS_DEPLOYMENT_TARGET)" | bundle exec xcpretty -c

.PHONY: archive
archive: build-cocoapods
	@xcodebuild -create-xcframework \
		-framework Pods/Pods/Build/Release-iphonesimulator/${Library}/${Library}.framework \
		-framework Pods/Pods/Build/Release-iphoneos/${Library}/${Library}.framework \
		-output ${Library}.xcframework | bundle exec xcpretty -c

.PHONY: check
check:
	xcrun lipo -info Pods/${Library}/Frameworks/${Library}.framework/${Library}
```
