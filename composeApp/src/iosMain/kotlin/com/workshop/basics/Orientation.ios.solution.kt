//package com.workshop.basics.solutions
//
//import platform.UIKit.*
//
//actual fun setScreenOrientationSolution(isLandscape: Boolean) {
//    val scene = UIApplication.sharedApplication.connectedScenes
//        .mapNotNull { it as? UIWindowScene }
//        .firstOrNull { it.activationState == UISceneActivationStateForegroundActive }
//
//    val orientationMask = if (isLandscape) {
//        UIInterfaceOrientationMaskLandscape
//    } else {
//        UIInterfaceOrientationMaskPortrait
//    }
//
//    val preferences = UIWindowSceneGeometryPreferencesIOS(orientationMask)
//    scene?.requestGeometryUpdateWithPreferences(preferences, errorHandler = null)
//}
