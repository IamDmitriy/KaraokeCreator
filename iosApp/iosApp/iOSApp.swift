import SwiftUI
import ComposeApp

@main
struct iOSApp: App {
    init() {
        AppInitializerIOSKt.doInitAppIOS()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}