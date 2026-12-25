package com.pubslook;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DetailActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        String nom = getIntent().getStringExtra("nom");
        String ville = getIntent().getStringExtra("ville");
        String desc = getIntent().getStringExtra("desc");
        if (nom == null) nom = "Commerce";
        if (ville == null) ville = "Dans le monde";
        if (desc == null) desc = "Bienvenue dans notre boutique.";
        TextView txtNom = findViewById(R.id.txtNom);
        TextView txtVille = findViewById(R.id.txtVille);
        TextView txtDesc = findViewById(R.id.txtDesc);
        txtNom.setText(nom);
        txtVille.setText(ville);
        txtDesc.setText(desc);
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnWhatsApp = findViewById(R.id.btnWhatsApp);
        Button btnItineraire = findViewById(R.id.btnItineraire);
        btnAppeler.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:+22997000000"));
            startActivity(intent);
        });
        btnWhatsApp.setOnClickListener(v -> {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("https://wa.me/22997000000?text=Bonjour, je viens de PubsLook"));
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "WhatsApp non installé", Toast.LENGTH_SHORT).show();
            }
        });
        btnItineraire.setOnClickListener(v -> {
            Uri uri = Uri.parse("geo:0,0?q=" + Uri.encode(nom + " " + ville));
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, uri);
            mapIntent.setPackage("com.google.android.apps.maps");
            startActivity(mapIntent);
        });
    }
}
