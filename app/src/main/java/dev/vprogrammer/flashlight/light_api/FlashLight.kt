package dev.vprogrammer.flashlight.light_api

import android.hardware.Camera
import android.hardware.camera2.CameraAccessException

/**
 * For API < 23
 */
@Suppress("deprecation")
class FlashLight : ILight {

    private var camera: Camera? = null;
    private var parameters: Camera.Parameters? = null;

    override fun init() {
        try {
            camera = Camera.open()
            parameters = camera?.parameters
        } catch (e: CameraAccessException) {
            e.printStackTrace()
        }
    }

    override fun on() {
        parameters?.flashMode = Camera.Parameters.FLASH_MODE_TORCH
        camera?.parameters = parameters
        camera?.startPreview()

    }

    override fun off() {
        parameters?.flashMode = Camera.Parameters.FLASH_MODE_OFF
        camera?.parameters = parameters
        camera?.stopPreview()
    }

    override fun finish() {
        camera?.release()
    }
}