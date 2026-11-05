import SwiftUI
import Shared

@main
struct iOSApp: App {
    
    init() {
        #if DEBUG
        AppConfig.shared.isDebug = true
        #else
        AppConfig.shared.isDebug = false
        #endif
    }
    
    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}
