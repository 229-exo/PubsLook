package com.pubslook;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
public class ChatActivity extends AppCompatActivity {
    TextView txtChat; SharedPreferences prefs; String key; Commerce c;
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_chat);
        c = (Commerce) getIntent().getSerializableExtra("commerce");
        key = "chat_" + c.nom;
        prefs = getSharedPreferences("PubsLook", MODE_PRIVATE);
        ((TextView) findViewById(R.id.txtChatNom)).setText("💬 " + c.emoji + " " + c.nom);
        txtChat = findViewById(R.id.txtChat);
        EditText edt = findViewById(R.id.edtMsg);
        Button btn = findViewById(R.id.btnSend);
        afficher();
        btn.setOnClickListener(v -> {
            String msg = edt.getText().toString().trim();
            if (msg.isEmpty()) return;
            String old = prefs.getString(key, "");
            String me = prefs.getString("current_user", "Moi");
            prefs.edit().putString(key, old + me + ": " + msg + "\n" + c.nom + ": Merci ! On vous répond vite 🙏\n").apply();
            edt.setText("");
            afficher();
        });
    }
    void afficher() {
        String msgs = prefs.getString(key, "Bonjour ! Bienvenue chez " + c.nom + " 🌍\nPose ta question ici.\n");
        txtChat.setText(msgs);
    }
}
