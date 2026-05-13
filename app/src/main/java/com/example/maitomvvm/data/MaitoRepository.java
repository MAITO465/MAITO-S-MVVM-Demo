package com.example.maitomvvm.data;

import android.app.Application;
import androidx.lifecycle.LiveData;
import com.example.maitomvvm.data.local.MaitoDao;
import com.example.maitomvvm.data.local.MaitoDatabase;
import com.example.maitomvvm.data.model.MaitoNote;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class MaitoRepository {
    private final MaitoDao maitoDao;
    private final LiveData<List<MaitoNote>> allNotes;
    // Utilisation d'un pool de 2 threads pour ne pas bloquer l'UI
    private final ExecutorService maitoExecutor = Executors.newFixedThreadPool(2);

    public MaitoRepository(Application application) {
        MaitoDatabase db = MaitoDatabase.getDatabase(application);
        maitoDao = db.maitoDao();
        allNotes = maitoDao.fetchAllNotes();
    }

    public void add(MaitoNote note) {
        maitoExecutor.execute(() -> maitoDao.insertNote(note));
    }

    public void remove(MaitoNote note) {
        maitoExecutor.execute(() -> maitoDao.deleteNote(note));
    }

    public void nukeTable() {
        maitoExecutor.execute(maitoDao::clearAllMaitoNotes);
    }

    public LiveData<List<MaitoNote>> getAllNotes() {
        return allNotes;
    }
}