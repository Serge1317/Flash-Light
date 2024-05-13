package dev.vprogrammer.flashlight

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.IBinder
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification


class NLService : NotificationListenerService() {

    //private lateinit var _receiver: NLServiceReceiver

//    override  fun onCreate() {
//        super.onCreate();
//        //_receiver = MainActivity.NLServiceReceiver()
//
//        val filter = IntentFilter();
//        filter.addAction(LISTENER_INTENT_ACTION);
//        //registerReceiver(_receiver, filter);
//        println("service is active ********************")
//    }
//
//    override fun onDestroy() {
//        super.onDestroy();
//        //unregisterReceiver(_receiver)
//    }

    override fun onBind(intent: Intent?): IBinder? {
        return super.onBind(intent)
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification) {
        val intent = Intent(LISTENER_INTENT_ACTION)
        intent.putExtra(REMOVE_ACTIVITY, true)
        //sendBroadcast(intent)
        startActivity(intent)
        println("send intent ********************")
    }

    companion object{
        const val REMOVE_ACTIVITY = "REMOVE_ACTIVITY"
        const val LISTENER_INTENT_ACTION = "dev.vprogrammer.flashlight.NOTIFICATION_LISTENER"
    }
}


//class NLServiceReceiver : BroadcastReceiver() {
//
//    override fun onReceive(context: Context, intent: Intent) {
//
//
////        if (intent.getStringExtra("command") == "clearall") {
////            this@NLService.cancelAllNotifications()
////        } else if (intent.getStringExtra("command") == "list") {
////            val notificationIntent = Intent("ru.alexanderklimov.NOTIFICATION_LISTENER_EXAMPLE")
////            notificationIntent.putExtra("notification_event", "=======")
////            sendBroadcast(notificationIntent)
////            var i = 1
////            for (sbn in this@NLService.getActiveNotifications()) {
////                val infoIntent = Intent("ru.alexanderklimov.NOTIFICATION_LISTENER_EXAMPLE")
////                infoIntent.putExtra(
////                    "notification_event",
////                    i.toString() + " " + sbn.packageName + "\\n"
////                )
////                sendBroadcast(infoIntent)
////                i++
////            }
////            val listIntent = Intent("ru.alexanderklimov.NOTIFICATION_LISTENER_EXAMPLE")
////            listIntent.putExtra("notification_event", "Notification List")
////            sendBroadcast(listIntent)
////        }
//    }
//}