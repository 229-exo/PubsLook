package com.pubslook;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
public class DetailActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_detail);
        Commerce c = (Commerce) getIntent().getSerializableExtra("commerce");
        if (c == null) { finish(); return; }
        ((TextView) findViewById(R.id.txtEmojiDetail)).setText(c.emoji);
        ((TextView) findViewById(R.id.txtNomDetail)).setText(c.nom);
        ((TextView) findViewById(R.id.txtVilleDetail)).setText(c.ville + ", " + c.pays + " • " + c.categorie + " • ★ " + c.note);
        ((TextView) findViewById(R.id.txtDescDetail)).setText(c.desc);
        ((TextView) findViewById(R.id.txtPhoneDetail)).setText("📞 " + c.phone);
        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnWhats = findViewById(R.id.btnWhats);
        Button btnMsg = findViewById(R.id.btnMessage);
        Button btnMaps = findViewById(R.id.btnMaps);
        btnAppeler.setOnClickListener(v -> { try { startActivity(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + c.phone))); } catch (Exception e) { Toast.makeText(this, "Pas d'appel", Toast.LENGTH_SHORT).show(); } });
        btnWhats.setOnClickListener(v -> { try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/" + c.phone.replace("+", "").replace(" ", "")))); } catch (Exception e) { Toast.makeText(this, "WhatsApp non installé", Toast.LENGTH_SHORT).show(); } });
        btnMsg.setOnClickListener(v -> { Intent i = new Intent(this, ChatActivity.class); i.putExtra("commerce", c); startActivity(i); });
        btnMaps.setOnClickListener(v -> { try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("geo:0,0?q=" + Uri.encode(c.ville + " " + c.pays)))); } catch (Exception e) {} });
    }
}
