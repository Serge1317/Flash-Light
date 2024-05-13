package dev.vprogrammer.flashlight.notification

import android.content.Intent
import android.os.Build
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import androidx.annotation.RequiresApi
import dev.vprogrammer.flashlight.MainActivity


class NLService : NotificationListenerService() {

    @RequiresApi(Build.VERSION_CODES.M)
    override fun onNotificationRemoved(sbn: StatusBarNotification) {
        super.onNotificationRemoved(sbn)

        if (sbn.packageName == this.packageName) {
            val intent = Intent(this, MainActivity::class.java)
            intent.putExtra(REMOVE_ACTIVITY, true)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
        }
    }

    companion object{
        const val REMOVE_ACTIVITY = "REMOVE_ACTIVITY"
    }
}
