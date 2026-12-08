package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import java.util.List;

public class ExpertAdapter extends ArrayAdapter<Expert> {


    // passiw list to arrayadapter
    public ExpertAdapter(Context context, List<Expert> experts) {
        super(context, 0, experts);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        // n3awdou nst3mlou row view ken availble snn infalte item_expert
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_expert, parent, false);
        }

        // get expert
        Expert expert = getItem(position);

        //  norbtou elements
        View ligne = convertView.findViewById(R.id.ll_item_mym);
        ImageView imgIcone = convertView.findViewById(R.id.img_icone_mym);
        TextView tvNom = convertView.findViewById(R.id.tv_nom_mym);
        TextView tvSpecialite = convertView.findViewById(R.id.tv_specialite_mym);
        TextView tvTarif = convertView.findViewById(R.id.tv_tarif_mym);
        View pastille = convertView.findViewById(R.id.v_pastille_mym);

        // n3abiw data
        imgIcone.setImageResource(expert.getIconeResId());
        tvNom.setText(expert.getNom());
        tvSpecialite.setText(expert.getSpecialite());
        tvTarif.setText(formaterTarif(expert.getTarifHoraire()));

        // status: green ken available, red ken unavailable
        if (expert.isEstDisponible()) {
            pastille.setBackgroundResource(R.drawable.pastille_verte);
        } else {
            pastille.setBackgroundResource(R.drawable.pastille_rouge);
        }

        // 9a3da (unavailable ken rate > 50 twli background gray w ta3rifa 7amra
        if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
            ligne.setBackgroundColor(Color.parseColor("#E0E0E0"));
            tvTarif.setTextColor(Color.RED);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // resetiw ll default style khater listview i3awd rows
            ligne.setBackgroundColor(Color.TRANSPARENT);
            tvTarif.setTextColor(Color.BLACK);
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }

    // tarif 45DT/h
    private String formaterTarif(double tarif) {
        if (tarif == (int) tarif) {
            return ((int) tarif) + " DT/h";
        }
        return tarif + " DT/h";
    }
}