/*
 * Projet : CookMate
 * Fichier : AjoutRecetteActivity.java
 * Description : Ajout d'une nouvelle recette avec confirmation via AlertDialog
 * Responsable(s) :
 * - Ouchen Houda
 * - Haddad Hajar
 */
package com.emsi.cookmate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class AjoutRecetteActivity extends AppCompatActivity {

    private EditText etNom, etIngredients, etEtapes;
    private Spinner spinnerCategorie;
    private RadioGroup rgDifficulte;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ajout_recette);

        Toolbar toolbar = findViewById(R.id.toolbarAjout);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        etNom = findViewById(R.id.etAjoutNom);
        etIngredients = findViewById(R.id.etAjoutIngredients);
        etEtapes = findViewById(R.id.etAjoutEtapes);
        spinnerCategorie = findViewById(R.id.spinnerAjoutCategorie);
        rgDifficulte = findViewById(R.id.rgAjoutDifficulte);
        Button btnEnregistrer = findViewById(R.id.btnEnregistrerRecette);

        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, CookMateData.CATEGORIES_AJOUT);
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategorie.setAdapter(catAdapter);

        String catDefaut = getIntent().getStringExtra("categorie_defaut");
        if (catDefaut != null) {
            for (int i = 0; i < CookMateData.CATEGORIES_AJOUT.length; i++) {
                if (CookMateData.CATEGORIES_AJOUT[i].equalsIgnoreCase(catDefaut)) {
                    spinnerCategorie.setSelection(i);
                    break;
                }
            }
        }

        btnEnregistrer.setOnClickListener(v -> {
            String nom = etNom.getText().toString().trim();
            String ingredients = etIngredients.getText().toString().trim();
            String etapes = etEtapes.getText().toString().trim();

            if (nom.isEmpty() || ingredients.isEmpty() || etapes.isEmpty()) {
                Toast.makeText(this, R.string.msg_champs_requis, Toast.LENGTH_SHORT).show();
                return;
            }

            new AlertDialog.Builder(this)
                    .setTitle(R.string.dialog_confirm_ajout_titre)
                    .setMessage(R.string.dialog_confirm_ajout_msg)
                    .setPositiveButton(R.string.btn_oui, (dialog, which) -> {
                        String categorie = spinnerCategorie.getSelectedItem().toString();
                        int selectedDiffId = rgDifficulte.getCheckedRadioButtonId();
                        RadioButton rb = findViewById(selectedDiffId);
                        String difficulte = (rb != null) ? rb.getText().toString() : getString(R.string.diff_facile);

                        Intent resultIntent = new Intent();
                        resultIntent.putExtra("titre", nom);
                        resultIntent.putExtra("categorie", categorie);
                        resultIntent.putExtra("difficulte", difficulte);
                        resultIntent.putExtra("ingredients", ingredients);
                        resultIntent.putExtra("etapes", etapes);
                        setResult(RESULT_OK, resultIntent);
                        finish();
                    })
                    .setNegativeButton(R.string.btn_non, null)
                    .show();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}