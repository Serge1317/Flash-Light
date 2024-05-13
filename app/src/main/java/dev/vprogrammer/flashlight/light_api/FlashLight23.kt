package dev.vprogrammer.flashlight.light_api

import android.content.Context
import android.hardware.camera2.CameraAccessException
import android.hardware.camera2.CameraManager
import android.os.Build
import androidx.annotation.RequiresApi

/**
 * For API >= 23
 */
@RequiresApi(Build.VERSION_CODES.M)
class FlashLight23(private val context: Context) : ILight {

    private var cameraManager: CameraManager? = null
    private var cameraID: String? = null

    override fun init() {
        try {
            cameraManager = context.getSystemService(Context.CAMERA_SERVICE) as CameraManager
            // O means back camera unit,
            // 1 means front camera unit
            cameraID = cameraManager!!.cameraIdList[0]
        } catch (e: CameraAccessException) {
            e.printStackTrace()
        }
    }


    override fun on() {
        try {
        cameraManager!!.setTorchMode(cameraID!!, true)
        } catch (e: CameraAccessException) {
            e.printStackTrace()
        }
    }

    override fun off() {
        try {
        cameraManager!!.setTorchMode(cameraID!!, false)
        } catch (e: CameraAccessException) {
            e.printStackTrace()
        }
    }

    override fun finish() {
        try {
        cameraManager!!.setTorchMode(cameraID!!, false)
        } catch (e: CameraAccessException) {
            e.printStackTrace()
        }
    }
}