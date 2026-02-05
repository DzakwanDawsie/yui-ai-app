package com.zackone.yuiai.data.source.local.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.zackone.yuiai.data.source.local.entity.HistoryChatEntity
import net.sqlcipher.database.SQLiteDatabase
import net.sqlcipher.database.SupportFactory

@Database(entities = [HistoryChatEntity::class], version = 1, exportSchema = false)
abstract class HistoryChatRoom: RoomDatabase() {
    abstract fun historyChatDao(): HistoryChatDao

    companion object {
        @Volatile
        private var INSTANCE: HistoryChatRoom? = null

        @JvmStatic
        fun getDatabase(context: Context): HistoryChatRoom {
            if (INSTANCE == null) {
                synchronized(HistoryChatRoom::class.java) {
                    val passphrase: ByteArray = SQLiteDatabase.getBytes("zackone.yuiai".toCharArray())
                    val factory = SupportFactory(passphrase)

                    INSTANCE = Room.databaseBuilder(
                        context.applicationContext,
                        HistoryChatRoom::class.java,
                        "HistoryChat.db"
                    ).fallbackToDestructiveMigration()
                        .openHelperFactory(factory)
                        .build()
                }
            }

            return INSTANCE as HistoryChatRoom
        }
    }
}