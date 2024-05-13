package dev.vprogrammer.flashlight

import android.annotation.SuppressLint
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.support.v4.media.session.MediaSessionCompat
import android.support.v4.media.session.PlaybackStateCompat
import android.text.TextUtils
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat
import androidx.media.VolumeProviderCompat
import dev.vprogrammer.flashlight.databinding.ActivityMainBinding
import dev.vprogrammer.flashlight.light_api.ILight

@RequiresApi(Build.VERSION_CODES.M)
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding;

    private val currentApi = Build.VERSION.SDK_INT
    private var isLight = false;

    private lateinit var mediaSessionCompat: MediaSessionCompat
    private lateinit var light: ILight
    private lateinit var notification: AppNotification

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater).also {
            setContentView(it.root)
        }

        notification = AppNotification(this)
        light = AppFlashLight.getLight(this, currentApi)
        light.init()

        initOnOffButton()
        updateUi()
        useVolumeKeys()
        notification.show()

        if (!isNotificationServiceEnabled()) {
            startActivity(Intent("android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"))
        }
    }
    private fun isNotificationServiceEnabled(): Boolean {
        val packageName = packageName
        val flat = Settings.Secure.getString(contentResolver, "enabled_notification_listeners")
        return flat?.contains(packageName) ?: false
    }

    override fun onResume() {
        super.onResume()
        val closeActivity = intent.getBooleanExtra(NLService.REMOVE_ACTIVITY, false)
        println("close activity *********** $closeActivity")
        if(closeActivity){
            println("close activity ***********")
        }
    }

    /**
     * use volume key as a light toggle
     */
    private fun useVolumeKeys() {
        mediaSessionCompat = MediaSessionCompat(this, "MediaSessionCompat")
        mediaSessionCompat.setPlaybackState(
            PlaybackStateCompat.Builder()
                .setState(PlaybackStateCompat.STATE_PLAYING, 0, 0F)
                .build()
        )

        // api21+ https://issuetracker.google.com/issues/37121736
        val volumeProvider = object : VolumeProviderCompat(VOLUME_CONTROL_RELATIVE, 0, 0) {
            override fun onAdjustVolume(direction: Int) {
                super.onAdjustVolume(direction)
                // -1 volume down, 1 volume up, 0 volume released
                if (direction == -1) {
                    toggleLight()
                }
            }
        }
        mediaSessionCompat.setPlaybackToRemote(volumeProvider)
        mediaSessionCompat.isActive = true;
    }

    private fun initOnOffButton() {
        binding.toggleFlashlight.setOnClickListener {
            toggleLight()
        }
    }

    private fun toggleLight() {
        if (isLight)
            flashLightOff()
        else
            flashLightOn()
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    private fun updateUi() {
        if (isLight) {
            binding.toggleFlashlight
                .setImageDrawable(resources.getDrawable(R.drawable.ic_on, null))
        } else {
            binding.toggleFlashlight
                .setImageDrawable(resources.getDrawable(R.drawable.ic_off, null))
        }
    }

    private fun flashLightOn() {
        light.on()
        isLight = true;
        updateUi()
    }

    private fun flashLightOff() {
        light.off()
        isLight = false;
        updateUi()
    }

    override fun onDestroy() {
        super.onDestroy()
        mediaSessionCompat.release()
        light.finish()
        notification.close()
    }


    inner class NLServiceReceiver : BroadcastReceiver() {

        override fun onReceive(context: Context, intent: Intent) {


        }
    }
}
