package com.pubslook;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class CommerceAdapter extends RecyclerView.Adapter<CommerceAdapter.ViewHolder> {
    List<Commerce> liste;
    OnClick onClick;
    public interface OnClick { void onCommerceClick(Commerce c); }
    public CommerceAdapter(List<Commerce> liste, OnClick onClick) {
        this.liste = liste;
        this.onClick = onClick;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_commerce, parent, false);
        return new ViewHolder(v);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Commerce c = liste.get(position);
        holder.txtNom.setText(c.nom + " ✓");
        holder.txtVille.setText(c.villePays + " • " + c.categorie);
        holder.txtNote.setText(c.note);
        holder.txtDesc.setText(c.description);
        holder.card.setOnClickListener(v -> onClick.onCommerceClick(c));
    }
    @Override
    public int getItemCount() { return liste.size(); }
    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtNom, txtVille, txtNote, txtDesc;
        CardView card;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtNom = itemView.findViewById(R.id.txtNomItem);
            txtVille = itemView.findViewById(R.id.txtVilleItem);
            txtNote = itemView.findViewById(R.id.txtNoteItem);
            txtDesc = itemView.findViewById(R.id.txtDescItem);
            card = itemView.findViewById(R.id.cardItem);
        }
    }
}
