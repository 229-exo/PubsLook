package com.pubslook;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        RecyclerView recycler = findViewById(R.id.recyclerCommerces);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        List<Commerce> liste = new ArrayList<>();
        liste.add(new Commerce("Luxe Paris Fashion", "Paris • France", "Boutique", "⭐ 4,8 (124 avis)", "Mode haut de gamme à Paris"));
        liste.add(new Commerce("Lagos Tech Hub", "Lagos • Nigeria", "Entreprise", "⭐ 4,6 (98 avis)", "Téléphones et accessoires"));
        liste.add(new Commerce("Chic Mode Bénin", "Abomey-Calavi • Bénin", "Boutique", "⭐ 4,8 (124 avis)", "Tenues chic pour femmes et hommes"));
        liste.add(new Commerce("New York Sneakers", "New York • USA", "Boutique", "⭐ 4,9 (210 avis)", "Sneakers originales"));
        liste.add(new Commerce("Abidjan Food Market", "Abidjan • Côte d'Ivoire", "Restaurant", "⭐ 4,7 (156 avis)", "Plats locaux et rapides"));
        liste.add(new Commerce("Dubaï Gold Shop", "Dubaï • UAE", "Boutique", "⭐ 4,9 (320 avis)", "Bijoux et or"));
        liste.add(new Commerce("Dakar Style", "Dakar • Sénégal", "Commerçant", "⭐ 4,5 (87 avis)", "Tissus et couture"));
        liste.add(new Commerce("Yaoundé Phone Store", "Yaoundé • Cameroun", "Entreprise", "⭐ 4,4 (65 avis)", "Téléphones neufs"));
        liste.add(new Commerce("Accra Beauty", "Accra • Ghana", "Service", "⭐ 4,7 (110 avis)", "Salon de beauté"));
        liste.add(new Commerce("Lomé Fashion", "Lomé • Togo", "Boutique", "⭐ 4,6 (74 avis)", "Mode et accessoires"));
        CommerceAdapter adapter = new CommerceAdapter(liste, c -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("nom", c.nom);
            intent.putExtra("ville", c.villePays);
            intent.putExtra("desc", c.description);
            startActivity(intent);
        });
        recycler.setAdapter(adapter);
        LinearLayout btnProfil = findViewById(R.id.btnProfil);
        btnProfil.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, ProfilActivity.class));
        });
    }
}
