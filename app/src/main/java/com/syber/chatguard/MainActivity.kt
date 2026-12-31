package com.syber.chatguard
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
class MainActivity:AppCompatActivity(){
private lateinit var list:TextView
override fun onCreate(b:Bundle?){super.onCreate(b)
val root=LinearLayout(this).apply{orientation=LinearLayout.VERTICAL;setPadding(40,60,40,40)}
root.addView(TextView(this).apply{text="🛡️ SYBER Chat Guard";textSize=26f})
root.addView(TextView(this).apply{text="Anti-Delete • Ghost Read • Status Saver\n100% offline, data sirf aap ke phone par."})
root.addView(Button(this).apply{text="Notification Access On Karo";setOnClickListener{startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))}})
val phone=EditText(this).apply{hint="Direct Chat: number (92300...)"}
root.addView(phone)
root.addView(Button(this).apply{text="Direct Chat (number save kiye baghair)";setOnClickListener{
val n=phone.text.toString().filter{it.isDigit()}
if(n.isNotEmpty())startActivity(Intent(Intent.ACTION_VIEW,Uri.parse("https://wa.me/$n")))}})
root.addView(Button(this).apply{text="Refresh Saved Messages";setOnClickListener{load()}})
root.addView(TextView(this).apply{text="Privacy: Ye app koi data server par nahi bhejti. Sab messages local database mein rehte hain. Notification access sirf deleted messages save karne ke liye hai."})
val scroll=ScrollView(this);list=TextView(this);scroll.addView(list);root.addView(scroll)
setContentView(root);load()}
private fun load(){lifecycleScope.launch{
val msgs=AppDatabase.get(this@MainActivity).dao().all()
list.text=if(msgs.isEmpty())"Abhi koi message save nahi. Notification access on karke kisi chat app se message aane dein."
else msgs.joinToString("\n\n"){m->"${if(m.deleted)"🗑️ DELETED " else ""}${m.sender}\n${m.body}"}}}}
