package dev.vprogrammer.flashlight

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.BitmapFactory
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationCompat


@RequiresApi(Build.VERSION_CODES.M)
class AppNotification(private val context: Context) {

    private lateinit var notificationManager: NotificationManager
    private var notification: Notification

    init {
        notification = initNotification()
    }

    private fun initNotification(): Notification {
        notificationManager =
            context.getSystemService(AppCompatActivity.NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                PRIMARY_CHANNEL_ID,
                "Messages",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            notificationManager.createNotificationChannel(channel)
        }
//
//        val intentRemove = Intent(context, MainActivity::class.java).apply {
//            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP
//            putExtra(REMOVE_ACTIVITY, true)
//        }
//        val pendingIntentRemove = PendingIntent.getActivity(
//            context,
//            0,
//            intentRemove,
//            PendingIntent.FLAG_CANCEL_CURRENT or PendingIntent.FLAG_IMMUTABLE
//        )
        val notificationBuilder = NotificationCompat.Builder(context, ID_CHANNEL)
            .setSmallIcon(R.drawable.ic_flash_light)
            .setLargeIcon(BitmapFactory.decodeResource(context.resources, R.drawable.ic_off))
            .setContentTitle(context.getString(R.string.notification_title))
            .setContentText(context.getString(R.string.notification_description))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(false)
            .setChannelId(PRIMARY_CHANNEL_ID)
//            .setDeleteIntent(pendingIntentRemove)

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_CANCEL_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        notificationBuilder.setContentIntent(pendingIntent)
        val notification = notificationBuilder.build()
        return notification
    }

    fun show() {
        notificationManager.notify(ID_NOTIFICATION, notification)
    }

    fun close() {
        notificationManager.cancel(ID_NOTIFICATION)
    }

    companion object {
        private const val ID_CHANNEL = "id_channel"
        private const val ID_NOTIFICATION = 127 // just a random number
        private const val PRIMARY_CHANNEL_ID = "dev.vprogrammer.flashlight"
        const val REMOVE_ACTIVITY = "remove_activity_app_notification"
    }
}