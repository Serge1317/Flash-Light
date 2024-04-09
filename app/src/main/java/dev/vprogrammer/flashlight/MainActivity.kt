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
import android.widget.Checkable
import android.widget.Toast
import androidx.annotation.RequiresApi
import dev.vprogrammer.flashlight.databinding.ActivityMainBinding

@RequiresApi(Build.VERSION_CODES.M)
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding;
    private val currentApi = Build.VERSION.SDK_INT

    private val light = AppFlashLight.getLight(this, currentApi)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater).also {
            setContentView(it.root)
        }

        light.init()

        binding.toggleFlashlight.isChecked = true;
        binding.toggleFlashlight.setOnClickListener {
            if ((it as Checkable).isChecked) {
                "The light has switched OFF".showToast();
                flashLightOff()

            } else {
                "The light has switched ON".showToast()
                flashLightOn()
            }
        }
    }


    private fun String.showToast() {
        Toast.makeText(this@MainActivity, this, Toast.LENGTH_SHORT).show()
    }


    private fun flashLightOn() {
        light.on()

    }

    private fun flashLightOff() {
        light.off()
    }

    override fun finish() {
        super.finish()
        light.finish()
    }
}