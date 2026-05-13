package com.example.maitomvvm.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import com.example.maitomvvm.data.model.MaitoNote;
import java.util.List;

@Dao
public interface MaitoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insertNote(MaitoNote note);

    @Delete
    void deleteNote(MaitoNote note);

    @Query("DELETE FROM table_maito_notes")
    void clearAllMaitoNotes();

    @Query("SELECT * FROM table_maito_notes ORDER BY creationDate DESC")
    LiveData<List<MaitoNote>> fetchAllNotes();
}