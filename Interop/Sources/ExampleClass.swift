import Foundation

@objcMembers public class ExampleClass: NSObject {
    var count = 0

    public func increment() {
        count += 1
        NSLog("increment")
    }

    public func increment(by amount: Int) {
        count += amount
    }

    public func reset() {
        count = 0
    }
}
