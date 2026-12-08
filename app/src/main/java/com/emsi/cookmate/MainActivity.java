/*
 * Projet : CookMate
 * Fichier : MainActivity.java
 * Description : Interface d'accueil, catalogue de recettes, filtres et menu d'options
 * Responsable(s) :
 * - Haddad Hajar
 * - Ouchen Houda
 * - Drissi Abdellah
 * - El Azzouzi Fatima Ezzahra
 */
package com.emsi.cookmate;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerCategorie;
    private ListView lvRecettes;

    private final ArrayList<Recette> recettesAffichees = new ArrayList<>();
    private RecetteAdapter recetteAdapter;

    private String categorieSelectionnee = "Toutes";
    private String difficulteSelectionnee = "Tous";

    private ActivityResultLauncher<Intent> ajoutLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        CookMateData.initData();

        Toolbar toolbar = findViewById(R.id.toolbarMain);
        setSupportActionBar(toolbar);

        spinnerCategorie = findViewById(R.id.spinnerCategorieFiltre);
        RadioGroup rgDifficulte = findViewById(R.id.rgDifficulteFiltre);
        lvRecettes = findViewById(R.id.lvRecettes);
        Button btnAjouterRecette = findViewById(R.id.btnAjouterRecetteMain);

        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, CookMateData.CATEGORIES);
        catAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategorie.setAdapter(catAdapter);

        recetteAdapter = new RecetteAdapter(this, recettesAffichees);
        lvRecettes.setAdapter(recetteAdapter);
        filtrerRecettes();

        ajoutLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();
                        String titre = data.getStringExtra("titre");
                        String categorie = data.getStringExtra("categorie");
                        String difficulte = data.getStringExtra("difficulte");
                        String ingredients = data.getStringExtra("ingredients");
                        String etapes = data.getStringExtra("etapes");

                        int imgRes = R.drawable.ic_recipe_default;
                        if ("Dessert".equals(categorie)) imgRes = R.drawable.ic_dessert;
                        else if ("Entrée".equals(categorie)) imgRes = R.drawable.ic_entree;

                        CookMateData.listeRecettes.add(
                                new Recette(titre, categorie, difficulte, ingredients, etapes, imgRes));
                        filtrerRecettes();
                    }
                }
        );

        spinnerCategorie.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                categorieSelectionnee = CookMateData.CATEGORIES[position];
                filtrerRecettes();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        rgDifficulte.setOnCheckedChangeListener((group, checkedId) -> {
            RadioButton rb = findViewById(checkedId);
            if (rb != null) {
                difficulteSelectionnee = rb.getText().toString();
                filtrerRecettes();
            }
        });

        lvRecettes.setOnItemClickListener((parent, view, position, id) -> {
            Recette recette = recettesAffichees.get(position);
            Intent intent = new Intent(MainActivity.this, DetailRecetteActivity.class);
            intent.putExtra("titre", recette.getTitre());
            intent.putExtra("categorie", recette.getCategorie());
            intent.putExtra("difficulte", recette.getDifficulte());
            intent.putExtra("ingredients", recette.getIngredients());
            intent.putExtra("etapes", recette.getEtapes());
            intent.putExtra("imageResId", recette.getImageResId());
            startActivity(intent);
        });

        btnAjouterRecette.setOnClickListener(v -> ouvrirAjoutRecette());
    }

    private void filtrerRecettes() {
        recettesAffichees.clear();
        for (Recette r : CookMateData.listeRecettes) {
            boolean matchCat = categorieSelectionnee.equals("Toutes")
                    || r.getCategorie().equalsIgnoreCase(categorieSelectionnee);
            boolean matchDiff = difficulteSelectionnee.equals("Tous")
                    || r.getDifficulte().equalsIgnoreCase(difficulteSelectionnee);

            if (matchCat && matchDiff) {
                recettesAffichees.add(r);
            }
        }
        recetteAdapter.notifyDataSetChanged();
    }

    private void ouvrirAjoutRecette() {
        Intent intent = new Intent(this, AjoutRecetteActivity.class);
        if (!"Toutes".equals(categorieSelectionnee)) {
            intent.putExtra("categorie_defaut", categorieSelectionnee);
        }
        ajoutLauncher.launch(intent);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.action_ajouter) {
            ouvrirAjoutRecette();
            return true;
        } else if (id == R.id.action_courses) {
            startActivity(new Intent(this, ListeCoursesActivity.class));
            return true;
        } else if (id == R.id.action_planifier) {
            startActivity(new Intent(this, PlanificateurActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}