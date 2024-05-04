import SwiftUI
import ComposeApp

@main
struct iOSApp: App {
    init() {
        AppInitializerKt.doInitApp()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}