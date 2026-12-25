package com.pubslook;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
public class LoginActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        SharedPreferences prefs = getSharedPreferences("PubsLook", MODE_PRIVATE);
        // Si déjà connecté, on va direct à l'accueil
        if (prefs.getBoolean("is_logged", false)) {
            startActivity(new Intent(this, MainActivity.class));
            finish(); return;
        }
        setContentView(R.layout.activity_login);
        EditText edtEmail = findViewById(R.id.edtEmailLogin);
        EditText edtPass = findViewById(R.id.edtPassLogin);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView txtGoRegister = findViewById(R.id.txtGoRegister);
        TextView txtSkip = findViewById(R.id.txtSkip);
        btnLogin.setOnClickListener(v -> {
            String email = edtEmail.getText().toString().trim();
            String pass = edtPass.getText().toString().trim();
            if (email.isEmpty() || pass.isEmpty()) { Toast.makeText(this, "Remplis email et mot de passe", Toast.LENGTH_SHORT).show(); return; }
            String savedPass = prefs.getString("pass_" + email, "");
            if (savedPass.equals(pass)) {
                // SAUVEGARDE LA SESSION EN MEMOIRE
                prefs.edit().putBoolean("is_logged", true).putString("current_user", prefs.getString("nom_" + email, email)).putString("current_email", email).apply();
                Toast.makeText(this, "Bienvenue " + prefs.getString("nom_" + email, email), Toast.LENGTH_SHORT).show();
                startActivity(new Intent(this, MainActivity.class));
                finish();
            } else { Toast.makeText(this, "Email ou mot de passe incorrect. Crée un compte !", Toast.LENGTH_LONG).show(); }
        });
        txtGoRegister.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
        txtSkip.setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
    }
}
