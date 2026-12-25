package com.pubslook;
import android.content.SharedPreferences;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
public class CommerceAdapter extends RecyclerView.Adapter<CommerceAdapter.VH> {
    List<Commerce> list; OnClick click;
    public interface OnClick { void onClick(Commerce c); }
    public CommerceAdapter(List<Commerce> list, OnClick click) { this.list = list; this.click = click; }
    public static class VH extends RecyclerView.ViewHolder {
        TextView txtEmoji, txtNom, txtVille, txtCat, txtNote, txtFav;
        public VH(View v) { super(v);
            txtEmoji = v.findViewById(R.id.txtEmoji);
            txtNom = v.findViewById(R.id.txtNom);
            txtVille = v.findViewById(R.id.txtVille);
            txtCat = v.findViewById(R.id.txtCat);
            txtNote = v.findViewById(R.id.txtNote);
            txtFav = v.findViewById(R.id.txtFav);
        }
    }
    @Override public VH onCreateViewHolder(ViewGroup p, int t) {
        return new VH(LayoutInflater.from(p.getContext()).inflate(R.layout.item_commerce, p, false));
    }
    @Override public void onBindViewHolder(VH h, int pos) {
        Commerce c = list.get(pos);
        // Charger favori depuis mémoire
        SharedPreferences prefs = h.itemView.getContext().getSharedPreferences("PubsLook", 0);
        Set<String> favs = prefs.getStringSet("favs", new HashSet<>());
        c.favori = favs.contains(c.nom);
        h.txtEmoji.setText(c.emoji);
        h.txtNom.setText(c.nom);
        h.txtVille.setText(c.ville + ", " + c.pays);
        h.txtCat.setText(c.categorie);
        h.txtNote.setText("★ " + c.note);
        h.txtFav.setText(c.favori ? "❤️" : "🤍");
        h.txtFav.setOnClickListener(v -> {
            Set<String> n = new HashSet<>(prefs.getStringSet("favs", new HashSet<>()));
            if (c.favori) n.remove(c.nom); else n.add(c.nom);
            prefs.edit().putStringSet("favs", n).apply();
            c.favori = !c.favori;
            notifyItemChanged(pos);
        });
        h.itemView.setOnClickListener(v -> click.onClick(c));
    }
    @Override public int getItemCount() { return list.size(); }
}
