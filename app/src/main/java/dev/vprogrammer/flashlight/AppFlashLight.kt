package dev.vprogrammer.flashlight

import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi
import dev.vprogrammer.flashlight.light_api.FlashLight
import dev.vprogrammer.flashlight.light_api.FlashLight23
import dev.vprogrammer.flashlight.light_api.ILight

const val API_23: Int = Build.VERSION_CODES.M

class AppFlashLight {

    companion object {
        @RequiresApi(Build.VERSION_CODES.M)
        fun getLight(context: Context, currentApi: Int): ILight {
            return if (currentApi >= API_23)
                FlashLight23(context)
            else
                FlashLight()
        }
    }
}