package com.pubslook;
import java.io.Serializable;
public class Commerce implements Serializable {
    public String nom, ville, pays, categorie, phone, desc, emoji;
    public double note;
    public boolean favori = false;
    public Commerce(String nom, String ville, String pays, String categorie, String phone, String desc, String emoji, double note) {
        this.nom = nom; this.ville = ville; this.pays = pays; this.categorie = categorie;
        this.phone = phone; this.desc = desc; this.emoji = emoji; this.note = note;
    }
}
