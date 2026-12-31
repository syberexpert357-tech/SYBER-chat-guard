package com.syber.chatguard
import android.content.Context
import androidx.room.*
@Entity(tableName="messages")
data class ChatMessage(@PrimaryKey(autoGenerate=true) val id:Long=0,val appPackage:String,val sender:String,val body:String,val time:Long,val deleted:Boolean=false)
@Dao interface MessageDao{
@Insert suspend fun insert(m:ChatMessage):Long
@Query("SELECT * FROM messages ORDER BY time DESC LIMIT 500") suspend fun all():List<ChatMessage>
@Query("UPDATE messages SET deleted=1 WHERE appPackage=:pkg AND sender=:sender AND deleted=0") suspend fun markDeleted(pkg:String,sender:String)
}
@Database(entities=[ChatMessage::class],version=1,exportSchema=false)
abstract class AppDatabase:RoomDatabase(){abstract fun dao():MessageDao
companion object{@Volatile private var I:AppDatabase?=null
fun get(c:Context)=I?:synchronized(this){I?:Room.databaseBuilder(c.applicationContext,AppDatabase::class.java,"chatguard.db").build().also{I=it}}}}
