package com.spbalkan.simplychat.utils

object Constants {
    // Firestore database keys
    const val DB_UID = "uid"
    const val DB_USERNAMES_COLLECTION = "usernames"
    const val DB_FCM_TOKEN = "fcm_token"
    const val DB_CHATS_COLLECTION = "chats"
    const val DB_MESSAGES_COLLECTION = "messages"
    const val DB_USERNAME = "username"
    const val DB_SENDER_ID = "senderId"
    const val DB_RECIPIENT_ID = "recipientId"
    const val DB_TEXT = "text"
    const val DB_TIMESTAMP = "timestamp"
    const val DB_DELIVERED_AT = "deliveredAt"
    const val DB_PUSH_SENT = "pushSent"
    const val DB_LAST_UPDATED = "lastUpdated"
    const val DB_LAST_MESSAGE_TEXT = "lastMessageText"
    const val DB_LAST_MESSAGE_SENDER_ID = "lastMessageSenderId"
    const val DB_PARTICIPANTS = "participants"

    // WorkManager
    const val WM_CHECK_MESSAGES = "PeriodicMessageCheck"
    const val EXTRA_CHAT_ID = "extra_chat_id"
    const val EXTRA_MESSAGE_ID = "extra_message_id"
}