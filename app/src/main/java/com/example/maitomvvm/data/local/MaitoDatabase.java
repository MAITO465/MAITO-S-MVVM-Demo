package com.example.maitomvvm.data.local;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.example.maitomvvm.data.model.MaitoNote;

@Database(entities = {MaitoNote.class}, version = 1, exportSchema = false)
public abstract class MaitoDatabase extends RoomDatabase {

    public abstract MaitoDao maitoDao();
    private static volatile MaitoDatabase maitoInstance;

    public static MaitoDatabase getDatabase(final Context context) {
        if (maitoInstance == null) {
            synchronized (MaitoDatabase.class) {
                if (maitoInstance == null) {
                    maitoInstance = Room.databaseBuilder(context.getApplicationContext(),
                                    MaitoDatabase.class, "maito_secure_db")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return maitoInstance;
    }
}