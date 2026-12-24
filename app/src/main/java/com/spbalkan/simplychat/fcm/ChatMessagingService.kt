package com.spbalkan.simplychat.fcm

import android.Manifest
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.spbalkan.simplychat.App.Companion.CHANNEL_ID
import com.spbalkan.simplychat.MainActivity
import com.spbalkan.simplychat.R
import com.spbalkan.simplychat.utils.Constants

class ChatMessagingService : FirebaseMessagingService() {
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        // val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return
        // Launch coroutine / WorkManager to call syncFcmToken(..., explicitToken = token)
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)

        val messageId = message.data["messageId"] ?: return
        val chatId = message.data["chatId"] ?: return
        val text = message.data["text"] ?: return

        Log.d("zzChatMessagingService", "onMessageReceived: msg: $text")

        // Skip if this process already saw the message via Firestore or an earlier FCM delivery
//        if (!seenMessageTracker.markIfNew(messageId)) return

        // Skip alert if user is currently viewing this chat
//        if (activeChatTracker.currentChatId == chatId) return

        showNotification(messageId = messageId, chatId = chatId, text = text)
    }

    private fun showNotification(
        messageId: String,
        chatId: String,
        text: String
    ) {
        // Android 13+ runtime permission guard
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
            != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        val openChatIntent = Intent(this, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
            putExtra(Constants.EXTRA_CHAT_ID, chatId)
            putExtra(Constants.EXTRA_MESSAGE_ID, messageId)
        }

        val requestCode = "$chatId:$messageId".hashCode()
        val pendingIntent = PendingIntent.getActivity(
            this,
            requestCode,
            openChatIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(this.applicationContext, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_send_24) // monochrome vector/drawable
            .setContentTitle("New message")
            .setContentText(text)
            .setStyle(NotificationCompat.BigTextStyle().bigText(text))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setCategory(NotificationCompat.CATEGORY_MESSAGE)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)

        with(NotificationManagerCompat.from(this.applicationContext)) {
            // notificationId is a unique int for each notification that you must define.
            notify(CHANNEL_ID.toInt(), notification.build())
        }
    }

    companion object {
        const val MESSAGES_NOTIFICATION_ID = 1001
    }
}