package com.syber.chatguard
import android.app.Notification
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import kotlinx.coroutines.*
class ChatNotificationListener:NotificationListenerService(){
private val scope=CoroutineScope(Dispatchers.IO)
private val whitelist=setOf("com.whatsapp","com.whatsapp.w4b","org.telegram.messenger","com.facebook.orca","com.instagram.android")
override fun onNotificationPosted(sbn:StatusBarNotification){
if(sbn.packageName !in whitelist)return
val ex=sbn.notification.extras
val title=ex.getCharSequence(Notification.EXTRA_TITLE)?.toString()?:return
val text=ex.getCharSequence(Notification.EXTRA_TEXT)?.toString()?:return
if(text.isBlank())return
scope.launch{AppDatabase.get(this@ChatNotificationListener).dao().insert(ChatMessage(appPackage=sbn.packageName,sender=title,body=text,time=sbn.postTime))}}
override fun onNotificationRemoved(sbn:StatusBarNotification){
if(sbn.packageName !in whitelist)return
val title=sbn.notification.extras.getCharSequence(Notification.EXTRA_TITLE)?.toString()?:return
scope.launch{AppDatabase.get(this@ChatNotificationListener).dao().markDeleted(sbn.packageName,title)}}}
