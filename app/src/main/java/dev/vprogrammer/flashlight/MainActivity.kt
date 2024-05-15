package dev.vprogrammer.flashlight

import android.annotation.SuppressLint
import android.content.BroadcastReceiver
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.content.IntentFilter
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.support.v4.media.session.MediaSessionCompat
import android.support.v4.media.session.PlaybackStateCompat
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.media.VolumeProviderCompat
import dev.vprogrammer.flashlight.databinding.ActivityMainBinding
import dev.vprogrammer.flashlight.light_api.ILight
import dev.vprogrammer.flashlight.notification.AppNotification
import dev.vprogrammer.flashlight.notification.NLService

@RequiresApi(Build.VERSION_CODES.M)
class MainActivity : AppCompatActivity() {

    private val NOTIFICATION_SETTINGS = "android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"
    private val ENABLE_NOTIFICATION_LISTENERS = "enabled_notification_listeners"

    private lateinit var binding: ActivityMainBinding;

    private val currentApi = Build.VERSION.SDK_INT
    private var isLight = false;

    private lateinit var mediaSessionCompat: MediaSessionCompat
    private lateinit var light: ILight
    private lateinit var notification: AppNotification

    private val removeActivityReceiver = object: BroadcastReceiver(){
       override fun onReceive(context: Context?, intent: Intent?) {
           if(intent?.action == NLService.REMOVE_ACTIVITY_ACTION){
               this@MainActivity.finish()
           }
       }
   }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater).also {
            setContentView(it.root)
        }
        val intentFilter = IntentFilter(NLService.REMOVE_ACTIVITY_ACTION)
        registerReceiver(removeActivityReceiver, intentFilter)

        notification = AppNotification(this)
        light = AppFlashLight.getLight(this, currentApi)
        light.init()

        initOnOffButton()
        updateUi()
        listenVolumeKeys()
        notification.show()
    }

    override fun onResume() {
        super.onResume()
        checkNotificationServiceEnabled()
    }

    private fun checkNotificationServiceEnabled(){
        if (!isNotificationServiceEnabled()) {
            showDialog()
        }
    }

    private fun isNotificationServiceEnabled(): Boolean {
        val packageName = packageName
        val flat = Settings.Secure.getString(contentResolver, ENABLE_NOTIFICATION_LISTENERS)
        return flat?.contains(packageName) ?: false
    }

    private fun showDialog(){
        val listener = DialogInterface.OnClickListener(){_, which ->
                when(which){
                    DialogInterface.BUTTON_POSITIVE -> {
                        startActivity(Intent(NOTIFICATION_SETTINGS))
                    }
                    DialogInterface.BUTTON_NEGATIVE -> {
                        this@MainActivity.finish()
                    }
                }
        }
        val dialog = AlertDialog.Builder(this)
            .setTitle(getString(R.string.allow_notifications))
            .setMessage(getString(R.string.allow_notification_massage))
            .setPositiveButton(getString(R.string.yes), listener)
            .setNegativeButton(getString(R.string.no), listener)
            .setOnCancelListener{
                this@MainActivity.finish()
            }.create()
        dialog.show()
    }

    /**
     * use volume key as a light toggle
     */
    private fun listenVolumeKeys() {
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
        unregisterReceiver(removeActivityReceiver)
    }

}
