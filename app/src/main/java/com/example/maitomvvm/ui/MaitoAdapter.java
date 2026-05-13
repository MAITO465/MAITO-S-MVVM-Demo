package com.example.maitomvvm.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

// Correction des imports vers le bon package com.example.maitomvvm
import com.example.maitomvvm.R;
import com.example.maitomvvm.data.model.MaitoNote;

import java.util.ArrayList;
import java.util.List;

public class MaitoAdapter extends RecyclerView.Adapter<MaitoAdapter.MaitoViewHolder> {

    private List<MaitoNote> notes = new ArrayList<>();
    private OnMaitoLongClick longClickListener;

    public interface OnMaitoLongClick {
        void onAction(MaitoNote note);
    }

    public void updateList(List<MaitoNote> newList) {
        this.notes = newList;
        notifyDataSetChanged();
    }

    public void setOnMaitoLongClick(OnMaitoLongClick listener) {
        this.longClickListener = listener;
    }

    @NonNull
    @Override
    public MaitoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // R est maintenant résolu grâce au bon import
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_maito_note, parent, false);
        return new MaitoViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MaitoViewHolder holder, int position) {
        MaitoNote current = notes.get(position);
        holder.h.setText(current.getNoteHeader());
        holder.b.setText(current.getNoteBody());
    }

    @Override
    public int getItemCount() {
        return notes.size();
    }

    class MaitoViewHolder extends RecyclerView.ViewHolder {
        TextView h, b;
        MaitoViewHolder(View v) {
            super(v);
            h = v.findViewById(R.id.txtMaitoHeader);
            b = v.findViewById(R.id.txtMaitoBody);

            v.setOnLongClickListener(view -> {
                int pos = getAdapterPosition();
                if (longClickListener != null && pos != RecyclerView.NO_POSITION) {
                    longClickListener.onAction(notes.get(pos));
                }
                return true;
            });
        }
    }
}