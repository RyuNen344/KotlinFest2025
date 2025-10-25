@file:OptIn(BetaInteropApi::class, ExperimentalObjCRefinement::class, ExperimentalObjCName::class, ExperimentalForeignApi::class)

package io.github.ryunen344.kotlinfest2025

import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.ObjCObjectVar
import kotlinx.cinterop.alloc
import kotlinx.cinterop.cValue
import kotlinx.cinterop.memScoped
import kotlinx.cinterop.value
import platform.CoreLocation.CLLocationCoordinate2D
import platform.Foundation.NSBundle
import platform.Foundation.NSCoder
import platform.Foundation.NSError
import platform.MapKit.MKCoordinateRegionMakeWithDistance
import platform.MapKit.MKMapView
import platform.MapKit.MKPointAnnotation
import platform.UIKit.UIViewController
import kotlin.experimental.ExperimentalObjCName
import kotlin.experimental.ExperimentalObjCRefinement

fun call(): UIViewController = KotlinMapKitViewController()
fun call(coder: NSCoder): UIViewController = KotlinMapKitViewController(coder)
fun call(nibName: String? = null, bundle: NSBundle? = null): UIViewController = KotlinMapKitViewController(nibName, bundle)

class KotlinMapKitViewController : UIViewController {

    @OverrideInit
    constructor() : super(nibName = null, bundle = null)

    @OverrideInit
    constructor(coder: NSCoder) : super(coder)

    @OverrideInit
    constructor(nibName: String?, bundle: NSBundle?) : super(nibName, bundle)

    private val mapView: MKMapView by lazy { MKMapView() }

    override fun viewDidLoad() {
        super.viewDidLoad()
        view.addSubview(mapView)
        mapView.setFrame(view.bounds)

        val coordinate = cValue<CLLocationCoordinate2D> {
            latitude = 35.63033318787999
            longitude = 139.74219817308494
        }
        val region = MKCoordinateRegionMakeWithDistance(coordinate, 500.0, 500.0)
        mapView.setRegion(region, animated = false)

        val annotation = MKPointAnnotation().apply {
            setCoordinate(coordinate)
            setTitle("Kotlin Fest 2025")
        }
        mapView.addAnnotation(annotation)
    }
}

fun foo() {
    memScoped {
        val error = alloc<ObjCObjectVar<NSError?>>()

        // Some Objective-C API call that takes an NSError** parameter
        // func(...., error.ptr)

        // if (error.value != null) handle error
        error.value
    }
}
