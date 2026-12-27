/*
 * Projet : CookMate
 * Fichier : DetailRecetteActivity.java
 * Description : Consultation détaillée d'une recette et test du cycle de vie
 * Responsable(s) :
 * - Haddad Hajar
 * - Ouchen Houda
 */
package com.emsi.cookmate;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class DetailRecetteActivity extends AppCompatActivity {

    private static final String TAG = "Lifecycle_Detail";
    private static final String KEY_CHECKED_STATES = "checked_states";

    private final ArrayList<CheckBox> checkBoxes = new ArrayList<>();
    private String titreRecette;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_recette);
        Log.d(TAG, "onCreate() appelé");

        Toolbar toolbar = findViewById(R.id.toolbarDetail);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        ImageView ivImage = findViewById(R.id.ivDetailImage);
        TextView tvBadge = findViewById(R.id.tvDetailBadgeDifficulte);
        TextView tvTitre = findViewById(R.id.tvDetailTitre);
        TextView tvCat = findViewById(R.id.tvDetailCategorie);
        TextView tvDiff = findViewById(R.id.tvDetailDifficulte);
        TextView tvEtapes = findViewById(R.id.tvDetailEtapes);
        CheckBox cbToutCocher = findViewById(R.id.cbToutCocher);
        LinearLayout llIngredients = findViewById(R.id.llIngredientsCheckboxes);
        Button btnCourses = findViewById(R.id.btnAjouterCoursesDetail);
        Button btnPlanifier = findViewById(R.id.btnPlanifierDetail);

        Intent intent = getIntent();
        titreRecette = intent.getStringExtra("titre");
        String categorie = intent.getStringExtra("categorie");
        String difficulte = intent.getStringExtra("difficulte");
        String ingredientsStr = intent.getStringExtra("ingredients");
        String etapes = intent.getStringExtra("etapes");
        int imageResId = intent.getIntExtra("imageResId", R.drawable.ic_recipe_default);

        ivImage.setImageResource(imageResId);
        tvTitre.setText(titreRecette);
        tvCat.setText(categorie);
        tvDiff.setText(difficulte);
        tvBadge.setText(difficulte);
        tvEtapes.setText(etapes);

        if (ingredientsStr != null && !ingredientsStr.isEmpty()) {
            String[] items = ingredientsStr.split(",");
            boolean[] savedStates = null;
            if (savedInstanceState != null) {
                savedStates = savedInstanceState.getBooleanArray(KEY_CHECKED_STATES);
                Toast.makeText(this, R.string.msg_rotation_restauree, Toast.LENGTH_SHORT).show();
            }

            for (int i = 0; i < items.length; i++) {
                CheckBox cb = new CheckBox(this);
                cb.setText(items[i].trim());
                if (savedStates != null && i < savedStates.length) {
                    cb.setChecked(savedStates[i]);
                }
                checkBoxes.add(cb);
                llIngredients.addView(cb);
            }
        }

        cbToutCocher.setOnCheckedChangeListener((buttonView, isChecked) -> {
            for (CheckBox cb : checkBoxes) {
                cb.setChecked(isChecked);
            }
        });

        btnCourses.setOnClickListener(v -> {
            ArrayList<String> coches = new ArrayList<>();
            for (CheckBox cb : checkBoxes) {
                if (cb.isChecked()) {
                    coches.add(cb.getText().toString());
                }
            }
            if (coches.isEmpty()) {
                Toast.makeText(this, R.string.msg_aucun_ingredient, Toast.LENGTH_SHORT).show();
                return;
            }
            Intent coursesIntent = new Intent(DetailRecetteActivity.this, ListeCoursesActivity.class);
            coursesIntent.putStringArrayListExtra("ingredients_coches", coches);
            coursesIntent.putExtra("source_recette", titreRecette);
            startActivity(coursesIntent);
        });

        btnPlanifier.setOnClickListener(v -> {
            Intent planifIntent = new Intent(DetailRecetteActivity.this, PlanificateurActivity.class);
            planifIntent.putExtra("nomRecette", titreRecette);
            startActivity(planifIntent);
        });
    }

    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        boolean[] states = new boolean[checkBoxes.size()];
        for (int i = 0; i < checkBoxes.size(); i++) {
            states[i] = checkBoxes.get(i).isChecked();
        }
        outState.putBooleanArray(KEY_CHECKED_STATES, states);
        Log.d(TAG, "onSaveInstanceState() - état sauvegardé");
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart() appelé");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume() appelé");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause() appelé");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop() appelé");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy() appelé");
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}