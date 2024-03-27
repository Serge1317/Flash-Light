package dev.vprogrammer.flashlight

import android.annotation.SuppressLint
import android.content.Context
import android.hardware.Camera
import android.hardware.camera2.CameraAccessException
import android.hardware.camera2.CameraManager
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.widget.Toast
import android.widget.ToggleButton
import androidx.annotation.RequiresApi


const val API_23: Int = Build.VERSION_CODES.M

class MainActivity : AppCompatActivity() {


    private var toggleFlashLightOnOff: ToggleButton? = null
    private var cameraManager: CameraManager? = null
    private var getCameraID: String? = null
    private lateinit var camera: Camera;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)




        // Register the ToggleButton with specific ID
        toggleFlashLightOnOff = findViewById(R.id.toggle_flashlight)

        // cameraManager to interact with camera devices
        cameraManager = getSystemService(Context.CAMERA_SERVICE) as CameraManager

        // Exception is handled, because to check whether
        // the camera resource is being used by another
        // service or not.
        try {
            // O means back camera unit,
            // 1 means front camera unit
            getCameraID = cameraManager!!.cameraIdList[0]
        } catch (e: CameraAccessException) {
            e.printStackTrace()
        }
    }


    private fun getApiLevel(): Int{
        TODO()
    }
    private fun init(apiLevel: Int){

    }
    private fun flashLightOn(apiLevel: Int){

    }
    private fun lashLightOff(apiLevel: Int){

    }

    // RequiresApi is set because, the devices which are
    // below API level 10 don't have the flash unit with
    // camera.
    @RequiresApi(api = API_23)
    fun toggleFlashLight(view: View?) {
        if (toggleFlashLightOnOff!!.isChecked) {
            // Exception is handled, because to check
            // whether the camera resource is being used by
            // another service or not.
            try {
                // true sets the torch in ON mode
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    cameraManager!!.setTorchMode(getCameraID!!, true)
                    // Inform the user about the flashlight
                    // status using Toast message
                    Toast.makeText(this@MainActivity, "Flashlight is turned ON", Toast.LENGTH_SHORT)
                        .show()
                } else {
                    turnOnFlashlight(true)
                }
            } catch (e: CameraAccessException) {
                // prints stack trace on standard error
                // output error stream
                e.printStackTrace()
            }
        } else {
            // Exception is handled, because to check
            // whether the camera resource is being used by
            // another service or not.
            try {
                // true sets the torch in OFF mode
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    cameraManager!!.setTorchMode(getCameraID!!, false)

                    // Inform the user about the flashlight
                    // status using Toast message
                    Toast.makeText(
                        this@MainActivity,
                        "Flashlight is turned OFF",
                        Toast.LENGTH_SHORT
                    )
                        .show()
                } else {
                    turnOnFlashlight(false)
                }
            } catch (e: CameraAccessException) {
                // prints stack trace on standard error
                // output error stream
                e.printStackTrace()
            }
        }
    }

    @SuppressLint("ObsoleteSdkInt")
    @Suppress("Deprecation")
    private fun turnOnFlashlight(isFlash: Boolean) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
            camera = Camera.open()
            val parameters = camera.parameters
            if (isFlash) {
                parameters.flashMode = Camera.Parameters.FLASH_MODE_TORCH
                camera.parameters = parameters
                camera.startPreview()
            } else {
                parameters.flashMode = Camera.Parameters.FLASH_MODE_OFF
                camera.parameters = parameters
                camera.stopPreview()
                camera.release()
            }
        }
    }

//    @SuppressLint("ObsoleteSdkInt")
//    @Suppress("Deprecation")
//    private fun turnOffFlashlight() {
//        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
//            //camera = Camera.open()
//            val parameters = camera.parameters
//            parameters.flashMode = Camera.Parameters.FLASH_MODE_OFF
//            camera.parameters = parameters
//            camera.stopPreview()
//            camera.release()
//        }
//    }

    // when you click on button and torch open and
    // you do not close the tourch again this code
    // will off the tourch automatically
    @RequiresApi(api = API_23)
    override fun finish() {
        super.finish()
        try {
            // true sets the torch in OFF mode
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                cameraManager!!.setTorchMode(getCameraID!!, false)

                // Inform the user about the flashlight
                // status using Toast message
                Toast.makeText(this, "Flashlight is turned OFF", Toast.LENGTH_SHORT).show()
            } else {
                turnOnFlashlight(false)
            }
        } catch (e: CameraAccessException) {
            // prints stack trace on standard error
            // output error stream
            e.printStackTrace()
        }
    }
}