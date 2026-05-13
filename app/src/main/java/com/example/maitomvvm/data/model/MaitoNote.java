package com.example.maitomvvm.data.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Le nom ici doit être EXACTEMENT le même que dans le DAO
@Entity(tableName = "table_maito_notes")
public class MaitoNote {

    @PrimaryKey(autoGenerate = true)
    private int noteUid;

    private String noteHeader;
    private String noteBody;

    // Cette variable doit exister pour que ORDER BY creationDate fonctionne
    private long creationDate;

    public MaitoNote(String noteHeader, String noteBody, long creationDate) {
        this.noteHeader = noteHeader;
        this.noteBody = noteBody;
        this.creationDate = creationDate;
    }

    // Getters et Setters indispensables pour Room
    public int getNoteUid() { return noteUid; }
    public void setNoteUid(int noteUid) { this.noteUid = noteUid; }
    public String getNoteHeader() { return noteHeader; }
    public String getNoteBody() { return noteBody; }
    public long getCreationDate() { return creationDate; }
    public void setCreationDate(long creationDate) { this.creationDate = creationDate; }
}