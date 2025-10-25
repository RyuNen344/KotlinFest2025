// swift-tools-version: 6.0
// The swift-tools-version declares the minimum version of Swift required to build this package.

import PackageDescription

let package = Package(
    name: "InteropDependencies",
    platforms: [
        // Specify platforms to build
        .iOS(.v18),
    ],
    products: [
        .library(
            name: "ObjCInterop",
            targets: ["ObjCInterop"])
    ],
    dependencies: [
        // Add dependencies
        .package(url: "https://github.com/Alamofire/Alamofire.git", exact: "5.10.2"),
    ],
    targets: [
        .target(
            name: "ObjCInterop",
            dependencies: [
                // List all dependencies to build
                .product(name: "Alamofire", package: "Alamofire"),
            ],
            path: "Sources"
        ),
    ]
)
