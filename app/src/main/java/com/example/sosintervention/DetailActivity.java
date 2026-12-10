package com.example.sosintervention;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    private static final String SIGNATURE = "Prénom Nom";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_detail);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageView imgIcone = findViewById(R.id.img_icone_detail_mym);
        TextView tvRang = findViewById(R.id.tv_rang_mym);
        TextView tvNom = findViewById(R.id.tv_nom_detail_mym);
        TextView tvSpecialite = findViewById(R.id.tv_specialite_detail_mym);
        TextView tvDispo = findViewById(R.id.tv_dispo_mym);
        TextView tvTarif = findViewById(R.id.tv_tarif_detail_mym);
        TextView tvTel = findViewById(R.id.tv_tel_mym);
        TextView tvEmail = findViewById(R.id.tv_email_mym);
        TextView tvCoord = findViewById(R.id.tv_coord_mym);
        Button btnAppeler = findViewById(R.id.btn_appeler_mym);
        Button btnLocaliser = findViewById(R.id.btn_localiser_mym);
        Button btnDevis = findViewById(R.id.btn_devis_mym);

        Intent in = getIntent();
        String nom = in.getStringExtra(Cles.NOM);
        String specialite = in.getStringExtra(Cles.SPECIALITE);
        double tarif = in.getDoubleExtra(Cles.TARIF, 0);
        String tel = in.getStringExtra(Cles.TEL);
        String email = in.getStringExtra(Cles.EMAIL);
        double lat = in.getDoubleExtra(Cles.LAT, 0);
        double lng = in.getDoubleExtra(Cles.LNG, 0);
        boolean dispo = in.getBooleanExtra(Cles.DISPO, false);
        int icone = in.getIntExtra(Cles.ICONE, 0);
        int position = in.getIntExtra(Cles.POSITION, 0);
        int total = in.getIntExtra(Cles.TOTAL, 0);


        if (icone != 0) {
            imgIcone.setImageResource(icone);
        }
        tvRang.setText("Intervenant n°" + (position + 1) + " sur " + total);
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        tvTarif.setText("Tarif : " + formaterTarif(tarif));
        tvTel.setText("Téléphone : " + tel);
        tvEmail.setText("Email : " + email);
        tvCoord.setText("GPS : " + lat + ", " + lng);
        if (dispo) {
            tvDispo.setText("Disponible");
            tvDispo.setTextColor(Color.parseColor("#2ECC71"));
        } else {
            tvDispo.setText("Indisponible");
            tvDispo.setTextColor(Color.parseColor("#E74C3C"));
        }

        btnAppeler.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + tel));
            lancerSiPossible(intent, "Impossible de passer l'appel : aucune application de téléphone.");
        });

        btnLocaliser.setOnClickListener(v -> {
            Uri geo = Uri.parse("geo:" + lat + "," + lng + "?q=" + lat + "," + lng
                    + "(" + Uri.encode(nom) + ")");
            Intent intent = new Intent(Intent.ACTION_VIEW, geo);
            lancerSiPossible(intent, "Impossible d'ouvrir la carte : aucune application de cartographie.");
        });

        btnDevis.setOnClickListener(v -> {
            String sujet = "Demande de devis - " + specialite;
            String corps = "Bonjour " + nom + ",\n\n"
                    + "Je souhaiterais obtenir un devis pour une intervention de type "
                    + specialite + ".\n\n"
                    + "Cordialement,\n"
                    + SIGNATURE;
            Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
            intent.putExtra(Intent.EXTRA_SUBJECT, sujet);
            intent.putExtra(Intent.EXTRA_TEXT, corps);
            lancerSiPossible(intent, "Impossible d'envoyer le message : aucune application de messagerie.");
        });
    }

    private void lancerSiPossible(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }

    private String formaterTarif(double tarif) {
        if (tarif == (int) tarif) {
            return ((int) tarif) + " DT/h";
        }
        return tarif + " DT/h";
    }
}