package com.pubslook;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        EditText edtNom = findViewById(R.id.edtNomReg);
        EditText edtEmail = findViewById(R.id.edtEmailReg);
        EditText edtPass = findViewById(R.id.edtPassReg);
        Spinner spinnerPays = findViewById(R.id.spinnerPaysReg);
        Button btnRegister = findViewById(R.id.btnRegister);
        String[] pays = {"Bénin", "Nigeria", "Togo", "Ghana", "Côte d'Ivoire", "Sénégal", "Cameroun", "France", "USA", "Canada", "Autre pays..."};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, pays);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerPays.setAdapter(adapter);
        btnRegister.setOnClickListener(v -> {
            String nom = edtNom.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String pass = edtPass.getText().toString().trim();
            if (nom.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this, "Remplis tout Bro !", Toast.LENGTH_SHORT).show();
                return;
            }
            if (pass.length() < 6) {
                Toast.makeText(this, "Mot de passe 6 caractères minimum", Toast.LENGTH_SHORT).show();
                return;
            }
            getSharedPreferences("PubsLook", MODE_PRIVATE).edit().putString("pass_" + email, pass).putString("nom_" + email, nom).apply();
            Toast.makeText(this, "Compte créé ! Connecte-toi maintenant", Toast.LENGTH_LONG).show();
            finish();
        });
    }
}
