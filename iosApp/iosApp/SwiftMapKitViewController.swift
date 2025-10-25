import UIKit
import MapKit
import SwiftUI
import KotlinFest2025Shared

class SwiftMapKitViewController: UIViewController {

    private let mapView = MKMapView()

    override func viewDidLoad() {
        super.viewDidLoad()
        view.addSubview(mapView)
        mapView.frame = view.bounds

        let coordinate = CLLocationCoordinate2D(latitude: 55.638115628373896, longitude: 12.578820724863316)
        let region = MKCoordinateRegion(
            center: coordinate,
            latitudinalMeters: 500,
            longitudinalMeters: 500
        )
        mapView.setRegion(region, animated: false)

        let annotation = MKPointAnnotation()
        annotation.coordinate = coordinate
        annotation.title = "KotlinConf 2025"
        mapView.addAnnotation(annotation)
    }
}

struct MapKitView: UIViewControllerRepresentable {
    func makeUIViewController(context: Context) -> UIViewController {
        KotlinMapKitViewControllerKt.call()
    }

    func updateUIViewController(_ uiViewController: UIViewController, context: Context) {
    }
}
