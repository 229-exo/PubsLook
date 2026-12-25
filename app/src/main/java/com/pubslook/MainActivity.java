package com.pubslook;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;
public class MainActivity extends AppCompatActivity {
    List<Commerce> tous = new ArrayList<>();
    List<Commerce> affiches = new ArrayList<>();
    CommerceAdapter adapter;
    boolean onlyFav = false;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tous.add(new Commerce("Ma Boutique Paris", "Paris", "France", "Boutique", "+33123456789", "Boutique chic à Paris, vêtements et accessoires.", "🛍️", 4.8));
        tous.add(new Commerce("Afro Food Lagos", "Lagos", "Nigeria", "Restaurant", "+2348012345678", "Meilleur Jollof Rice et Suya de Lagos.", "🍲", 4.9));
        tous.add(new Commerce("Tech Cotonou", "Cotonou", "Bénin", "Entreprise", "+22996000000", "Vente téléphones, ordinateurs, réparation.", "📱", 4.7));
        tous.add(new Commerce("Accra Fashion", "Accra", "Ghana", "Boutique", "+233201234567", "Wax, robes, mode africaine moderne.", "👗", 4.6));
        tous.add(new Commerce("Abidjan Grill", "Abidjan", "Côte d'Ivoire", "Restaurant", "+22507000000", "Attiéké, poulet braisé, poisson.", "🔥", 4.8));
        tous.add(new Commerce("Dakar Beauty", "Dakar", "Sénégal", "Service", "+221770000000", "Coiffure, maquillage, soins.", "💄", 4.9));
        tous.add(new Commerce("Douala Market", "Douala", "Cameroun", "Commerçant", "+237690000000", "Tout pour la maison, pas cher.", "🛒", 4.5));
        tous.add(new Commerce("Lomé Style", "Lomé", "Togo", "Boutique", "+22890000000", "Chaussures, sacs, style togolais.", "👟", 4.7));
        tous.add(new Commerce("NY Pizza", "New York", "USA", "Restaurant", "+12120000000", "Pizza New York, livraison rapide.", "🍕", 4.6));
        tous.add(new Commerce("Toronto Tech", "Toronto", "Canada", "Service", "+14160000000", "Réparation PC, création site web.", "💻", 4.8));
        affiches.addAll(tous);
        RecyclerView rv = findViewById(R.id.recycler);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new CommerceAdapter(affiches, c -> {
            Intent i = new Intent(this, DetailActivity.class);
            i.putExtra("commerce", c);
            startActivity(i);
        });
        rv.setAdapter(adapter);
        EditText edtSearch = findViewById(R.id.edtSearch);
        edtSearch.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            public void onTextChanged(CharSequence s, int st, int b, int c) { filtrer(s.toString()); }
            public void afterTextChanged(Editable s) {}
        });
        BottomNavigationView nav = findViewById(R.id.bottomNav);
        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_fav) { onlyFav = true; filtrer(edtSearch.getText().toString()); return true; }
            if (id == R.id.nav_home) { onlyFav = false; filtrer(edtSearch.getText().toString()); return true; }
            if (id == R.id.nav_profil) { startActivity(new Intent(this, ProfilActivity.class)); return true; }
            return true;
        });
    }
    void filtrer(String q) {
        affiches.clear();
        for (Commerce c : tous) {
            boolean match = c.nom.toLowerCase().contains(q.toLowerCase()) || c.ville.toLowerCase().contains(q.toLowerCase()) || c.pays.toLowerCase().contains(q.toLowerCase()) || c.categorie.toLowerCase().contains(q.toLowerCase());
            if (match && (!onlyFav || c.favori)) affiches.add(c);
        }
        adapter.notifyDataSetChanged();
    }
    @Override protected void onResume() { super.onResume(); filtrer(""); }
}
