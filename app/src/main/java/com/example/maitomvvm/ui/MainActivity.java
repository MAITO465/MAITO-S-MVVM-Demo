package com.example.maitomvvm.ui;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.maitomvvm.R;
import com.example.maitomvvm.data.model.MaitoNote;
import com.example.maitomvvm.viewmodel.MaitoViewModel;

public class MainActivity extends AppCompatActivity {

    private MaitoViewModel mvm;
    private EditText inputH, inputB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inputH = findViewById(R.id.etTitle); // Adapte les IDs selon ton XML
        inputB = findViewById(R.id.etDescription);

        RecyclerView rv = findViewById(R.id.recyclerView);
        rv.setLayoutManager(new LinearLayoutManager(this));
        final MaitoAdapter adapter = new MaitoAdapter();
        rv.setAdapter(adapter);

        mvm = new ViewModelProvider(this).get(MaitoViewModel.class);
        mvm.getMaitoData().observe(this, adapter::updateList);

        findViewById(R.id.btnAdd).setOnClickListener(v -> {
            String h = inputH.getText().toString().trim();
            String b = inputB.getText().toString().trim();
            if(!h.isEmpty()) {
                mvm.pushNote(new MaitoNote(h, b, System.currentTimeMillis()));
                inputH.setText(""); inputB.setText("");
            }
        });

        adapter.setOnMaitoLongClick(note -> {
            mvm.popNote(note);
            Toast.makeText(this, "Supprimé !", Toast.LENGTH_SHORT).show();
        });
    }
}