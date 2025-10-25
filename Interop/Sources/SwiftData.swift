import Foundation

@objcMembers
public class SwiftData: NSObject {
    var name: String
    var age: NSNumber

    public init(name: String, age: NSNumber) {
        self.name = name
        self.age = age
        super.init()
    }

    public func askName() {
        print("My name is \(self.name)")
    }
}
