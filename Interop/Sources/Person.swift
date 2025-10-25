import Foundation

@objcMembers public class Person: NSObject, Codable {

    @objc public enum Child: Int, RawRepresentable, Codable {
        case son, daughter

        public typealias RawValue = String

        public var rawValue: RawValue {
            switch self {
            case .son:
                return "SON"
            case .daughter:
                return "DAUGHER"
            }
        }

        public init?(rawValue: RawValue) {
            switch rawValue {
            case "SON":
                self = .son
            case "DAUGHER":
                self = .daughter
            default:
                return nil
            }
        }
    }

    public let name: String
    public let age: Int
    public let children: [Child]

    public init(name: String, age: Int, children: [Child]) {
        self.name = name
        self.age = age
        self.children = children
        super.init()
    }

    @objc public convenience init(name: String, age: Int) {
        self.init(name: name, age: age, children: [])
    }

    @objc public convenience init?(name: String, age: Int, childrenRawValues: [String]) {
        let converted = childrenRawValues.compactMap {
            Child(rawValue: $0)
        }
        guard converted.count == childrenRawValues.count else {
            return nil
        }
        self.init(name: name, age: age, children: converted)
    }
}

extension Person {
    @objc public func encode() -> String {
        let data = try! JSONEncoder().encode(self)
        return String(data: data, encoding: .utf8) ?? ""
    }
}
