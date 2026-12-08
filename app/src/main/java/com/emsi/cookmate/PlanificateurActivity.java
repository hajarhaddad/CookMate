/*
 * Projet : CookMate
 * Fichier : PlanificateurActivity.java
 * Description : Planification des repas via DatePickerDialog et TimePickerDialog
 * Responsable(s) :
 * - El Azzouzi Fatima Ezzahra
 * - Drissi Abdellah
 */
package com.emsi.cookmate;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class PlanificateurActivity extends AppCompatActivity {

    private String dateSelectionnee = "";
    private String heureSelectionnee = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_planificateur);

        CookMateData.initData();

        Toolbar toolbar = findViewById(R.id.toolbarPlanificateur);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        Spinner spinnerRecette = findViewById(R.id.spinnerPlanifRecette);
        Button btnDate = findViewById(R.id.btnChoisirDate);
        Button btnHeure = findViewById(R.id.btnChoisirHeure);
        TextView tvDate = findViewById(R.id.tvDateChoisie);
        TextView tvHeure = findViewById(R.id.tvHeureChoisie);
        Button btnValider = findViewById(R.id.btnValiderPlanning);
        ListView lvPlanning = findViewById(R.id.lvPlanning);

        ArrayList<String> nomsRecettes = CookMateData.getNomsRecettes();
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, nomsRecettes);
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerRecette.setAdapter(spinnerAdapter);

        String nomRecette = getIntent().getStringExtra("nomRecette");
        if (nomRecette != null) {
            int pos = nomsRecettes.indexOf(nomRecette);
            if (pos >= 0) {
                spinnerRecette.setSelection(pos);
            }
        }

        ArrayAdapter<String> planningAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, CookMateData.listePlanning);
        lvPlanning.setAdapter(planningAdapter);

        btnDate.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            DatePickerDialog dialog = new DatePickerDialog(this,
                    (view, year, month, dayOfMonth) -> {
                        dateSelectionnee = String.format(Locale.getDefault(), "%02d/%02d/%04d",
                                dayOfMonth, month + 1, year);
                        tvDate.setText(dateSelectionnee);
                    },
                    cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH));
            dialog.show();
        });

        btnHeure.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            TimePickerDialog dialog = new TimePickerDialog(this,
                    (view, hourOfDay, minute) -> {
                        heureSelectionnee = String.format(Locale.getDefault(), "%02d:%02d",
                                hourOfDay, minute);
                        tvHeure.setText(heureSelectionnee);
                    },
                    cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true);
            dialog.show();
        });

        btnValider.setOnClickListener(v -> {
            if (dateSelectionnee.isEmpty() || heureSelectionnee.isEmpty()) {
                Toast.makeText(this, R.string.msg_selection_date_heure, Toast.LENGTH_SHORT).show();
                return;
            }
            String recetteChoisie = spinnerRecette.getSelectedItem().toString();
            String entree = recetteChoisie + " — " + dateSelectionnee + " à " + heureSelectionnee;
            CookMateData.listePlanning.add(entree);
            planningAdapter.notifyDataSetChanged();
            Toast.makeText(this, R.string.msg_repas_planifie, Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}