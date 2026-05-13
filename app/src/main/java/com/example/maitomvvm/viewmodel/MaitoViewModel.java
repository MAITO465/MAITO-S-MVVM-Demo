package com.example.maitomvvm.viewmodel;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.example.maitomvvm.data.MaitoRepository;
import com.example.maitomvvm.data.model.MaitoNote;
import java.util.List;

public class MaitoViewModel extends AndroidViewModel {
    private final MaitoRepository maitoRepo;
    private final LiveData<List<MaitoNote>> maitoData;

    public MaitoViewModel(@NonNull Application application) {
        super(application);
        // Initialisation avec le bon package corrigé
        maitoRepo = new MaitoRepository(application);
        maitoData = maitoRepo.getAllNotes();
    }

    public void pushNote(MaitoNote note) {
        maitoRepo.add(note);
    }

    public void popNote(MaitoNote note) {
        maitoRepo.remove(note);
    }

    public void clearData() {
        maitoRepo.nukeTable();
    }

    public LiveData<List<MaitoNote>> getMaitoData() {
        return maitoData;
    }
}