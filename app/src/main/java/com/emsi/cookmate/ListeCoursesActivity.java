/*
 * Projet : CookMate
 * Fichier : ListeCoursesActivity.java
 * Description : Gestion de la liste de courses avec PopupMenu et AlertDialog
 * Responsable(s) :
 * - Drissi Abdellah
 * - Ouchen Houda
 */
package com.emsi.cookmate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.util.ArrayList;

public class ListeCoursesActivity extends AppCompatActivity {

    private ArrayAdapter<String> coursesAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_courses);

        CookMateData.initData();

        Toolbar toolbar = findViewById(R.id.toolbarCourses);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        Intent intent = getIntent();
        ArrayList<String> nouveaux = intent.getStringArrayListExtra("ingredients_coches");
        String source = intent.getStringExtra("source_recette");
        if (nouveaux != null && !nouveaux.isEmpty()) {
            for (String item : nouveaux) {
                String libelle = (source != null) ? item + " (" + source + ")" : item;
                if (!CookMateData.listeCourses.contains(libelle)) {
                    CookMateData.listeCourses.add(libelle);
                }
            }
            Toast.makeText(this, R.string.msg_ingredients_ajoutes, Toast.LENGTH_SHORT).show();
        }

        EditText etArticle = findViewById(R.id.etNouvelArticle);
        Button btnAjouter = findViewById(R.id.btnAjouterArticle);
        ListView lvCourses = findViewById(R.id.lvCourses);

        coursesAdapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, CookMateData.listeCourses);
        lvCourses.setAdapter(coursesAdapter);

        btnAjouter.setOnClickListener(v -> {
            String article = etArticle.getText().toString().trim();
            if (!article.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      isEmpty()) {
                CookMateData.listeCourses.add(article);
                coursesAdapter.notifyDataSetChanged();
                etArticle.setText("");
            }
        });

        lvCourses.setOnItemClickListener((parent, view, position, id) -> {
            PopupMenu popup = new PopupMenu(ListeCoursesActivity.this, view);
            popup.getMenuInflater().inflate(R.menu.menu_popup_course, popup.getMenu());
            popup.setOnMenuItemClickListener(menuItem -> {
                int itemId = menuItem.getItemId();
                if (itemId == R.id.popup_action_acheter) {
                    String current = CookMateData.listeCourses.get(position);
                    String tagAchete = " " + getString(R.string.label_achete);
                    if (!current.endsWith(tagAchete)) {
                        CookMateData.listeCourses.set(position, current + tagAchete);
                        coursesAdapter.notifyDataSetChanged();
                    }
                    return true;
                } else if (itemId == R.id.popup_action_supprimer) {
                    new AlertDialog.Builder(ListeCoursesActivity.this)
                            .setTitle(R.string.dialog_suppr_titre)
                            .setMessage(R.string.dialog_suppr_msg)
                            .setPositiveButton(R.string.btn_oui, (dialog, which) -> {
                                CookMateData.listeCourses.remove(position);
                                coursesAdapter.notifyDataSetChanged();
                            })
                            .setNegativeButton(R.string.btn_non, null)
                            .show();
                    return true;
                }
                return false;
            });
            popup.show();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}