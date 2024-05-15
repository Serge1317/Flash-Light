package dev.vprogrammer.flashlight.notification

import android.content.Intent
import android.os.Build
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import androidx.annotation.RequiresApi


class NLService : NotificationListenerService() {

    @RequiresApi(Build.VERSION_CODES.M)
    override fun onNotificationRemoved(sbn: StatusBarNotification) {
        super.onNotificationRemoved(sbn)
        if (sbn.packageName == this.packageName) {
            val intent = Intent(REMOVE_ACTIVITY_ACTION)
            sendBroadcast(intent)
        }
    }

    companion object{
        const val REMOVE_ACTIVITY_ACTION = "dev.vprogrammer.flashlight.notification.REMOVE_ACTIVITY_ACTION"
    }
}
