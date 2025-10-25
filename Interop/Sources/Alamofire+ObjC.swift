import Alamofire
import Foundation

@objc public class AlamofireObjC: NSObject {
    @objc public static func makeRequest(urlString: String, completion: @escaping @Sendable (String?) -> Void) {
        AF.request(urlString).responseString(queue: .global()) { response in
            switch response.result {
            case .success(let value):
                completion(value)
            case .failure(_):
                completion(nil)
            }
        }
    }
}
