// swift-tools-version: 6.0
import PackageDescription

let package = Package(
    name: "Bookshelf",
    platforms: [.iOS(.v17), .macOS(.v14)],
    products: [
        .library(name: "Bookshelf", targets: ["Bookshelf"]),
    ],
    targets: [
        .target(name: "Bookshelf"),
        .testTarget(name: "BookshelfTests", dependencies: ["Bookshelf"]),
    ]
)
