package com.pubslook;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ProfilActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profil);
        EditText edtNom = findViewById(R.id.edtNom);
        EditText edtVille = findViewById(R.id.edtVille);
        EditText edtPhone = findViewById(R.id.edtPhone);
        EditText edtDesc = findViewById(R.id.edtDesc);
        Spinner spinnerPays = findViewById(R.id.spinnerPays);
        Spinner spinnerCategorie = findViewById(R.id.spinnerCategorie);
        Button btnCreer = findViewById(R.id.btnCreer);
        String[] pays = {"Bénin", "Nigeria", "Togo", "Ghana", "Côte d'Ivoire", "Sénégal", "Cameroun", "France", "USA", "Canada", "Belgique", "Autre pays..."};
        ArrayAdapter<String> adapterPays = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, pays);
        adapterPays.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPays.setAdapter(adapterPays);
        String[] categories = {"Boutique", "Entreprise", "Commerçant", "Service", "Restaurant", "Autre"};
        ArrayAdapter<String> adapterCat = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, categories);
        adapterCat.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategorie.setAdapter(adapterCat);
        btnCreer.setOnClickListener(v -> {
            String nom = edtNom.getText().toString().trim();
            String ville = edtVille.getText().toString().trim();
            String phone = edtPhone.getText().toString().trim();
            if (nom.isEmpty() || ville.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Remplis Nom, Ville et Téléphone Bro !", Toast.LENGTH_SHORT).show();
                return;
            }
            String paysChoisi = spinnerPays.getSelectedItem().toString();
            String cat = spinnerCategorie.getSelectedItem().toString();
            Toast.makeText(this, "Félicitations ! " + nom + " créé à " + ville + " (" + paysChoisi + ") - " + cat, Toast.LENGTH_LONG).show();
            finish();
        });
    }
}
