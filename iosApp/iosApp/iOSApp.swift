import SwiftUI
import ComposeApp

@main
struct iOSApp: App {
    init() {
        UtilsKt.doInitKoin()
    }

	var body: some Scene {
		WindowGroup {
			ContentView()
		}
	}
}