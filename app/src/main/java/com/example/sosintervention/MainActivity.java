package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    
    // lista kemla mahtouta fil memory w single adapter
    private ArrayList<Expert> tous = new ArrayList<>();
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // links li fil views
        CheckBox cbDispo = findViewById(R.id.cb_dispo_mym);
        ListView lvExperts = findViewById(R.id.lv_experts_mym);

        // load expets fil memory
        chargerExperts();

        // create adapter wahed barka
        adapter = new ExpertAdapter(this, new ArrayList<>(tous));
        lvExperts.setAdapter(adapter);

        // nupdatiw adapater mghir me na3mlou new version
        cbDispo.setOnCheckedChangeListener((bouton, coche) -> appliquerFiltre(coche));

        // wa9tli tnzl 3le click tt7al detailactivity m3a kol data w positions
        lvExperts.setOnItemClickListener((parent, vue, position, id) -> {
            Expert e = adapter.getItem(position);
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(Cles.NOM, e.getNom());
            intent.putExtra(Cles.SPECIALITE, e.getSpecialite());
            intent.putExtra(Cles.TARIF, e.getTarifHoraire());
            intent.putExtra(Cles.TEL, e.getTelephone());
            intent.putExtra(Cles.EMAIL, e.getEmail());
            intent.putExtra(Cles.LAT, e.getLatitude());
            intent.putExtra(Cles.LNG, e.getLongitude());
            intent.putExtra(Cles.DISPO, e.isEstDisponible());
            intent.putExtra(Cles.ICONE, e.getIconeResId());
            intent.putExtra(Cles.POSITION, position);
            intent.putExtra(Cles.TOTAL, adapter.getCount());
            startActivity(intent);
        });
    }
    // refresh list 3le nafs adapter (clear ba3d addall update screen)
    private void appliquerFiltre(boolean seulementDisponibles) {
        ArrayList<Expert> resultat = new ArrayList<>();
        for (Expert e : tous) {
            if (!seulementDisponibles || e.isEstDisponible()) {
                resultat.add(e);
            }
        }
        adapter.clear();
        adapter.addAll(resultat);
    }

    // loading 12 experts
    private void chargerExperts() {
        tous.add(new Expert("Ahmed Ben Salah", "Plombier", 45, "+21620123401",
                "ahmed.bensalah@sos.tn", 36.8065, 10.1815, true, R.drawable.ic_plombier));
        tous.add(new Expert("Karim Trabelsi", "Serrurier", 60, "+21620123402",
                "karim.trabelsi@sos.tn", 36.8190, 10.1658, false, R.drawable.ic_serrurier));
        tous.add(new Expert("Sami Gharbi", "Réparateur machine à café", 35, "+21620123403",
                "sami.gharbi@sos.tn", 36.8442, 10.2110, true, R.drawable.ic_cafe));
        tous.add(new Expert("Nour Jlassi", "Réparateur Telecom", 55, "+21620123404",
                "nour.jlassi@sos.tn", 36.7948, 10.1750, true, R.drawable.ic_telecom));
        tous.add(new Expert("Hichem Mejri", "Électricien", 70, "+21620123405",
                "hichem.mejri@sos.tn", 36.8523, 10.2032, false, R.drawable.ic_electricien));
        tous.add(new Expert("Walid Khelifi", "Climatisation", 50, "+21620123406",
                "walid.khelifi@sos.tn", 36.7860, 10.1930, false, R.drawable.ic_climatisation));
        tous.add(new Expert("Rim Saidi", "Plombier", 40, "+21620123407",
                "rim.saidi@sos.tn", 36.8301, 10.1520, false, R.drawable.ic_plombier));
        tous.add(new Expert("Mehdi Chaabane", "Serrurier", 30, "+21620123408",
                "mehdi.chaabane@sos.tn", 36.8120, 10.1700, true, R.drawable.ic_serrurier));
        tous.add(new Expert("Salma Ferchichi", "Réparateur machine à café", 65, "+21620123409",
                "salma.ferchichi@sos.tn", 36.8650, 10.1880, true, R.drawable.ic_cafe));
        tous.add(new Expert("Anis Belhadj", "Réparateur Telecom", 48, "+21620123410",
                "anis.belhadj@sos.tn", 36.8000, 10.1600, false, R.drawable.ic_telecom));
        tous.add(new Expert("Fares Dridi", "Électricien", 80, "+21620123411",
                "fares.dridi@sos.tn", 36.8400, 10.2200, true, R.drawable.ic_electricien));
        tous.add(new Expert("Amira Hamdi", "Climatisation", 90, "+21620123412",
                "amira.hamdi@sos.tn", 36.7750, 10.2050, false, R.drawable.ic_climatisation));
    }
}