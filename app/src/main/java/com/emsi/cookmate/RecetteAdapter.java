/*
 * Projet : CookMate
 * Fichier : RecetteAdapter.java
 * Description : Adaptateur ArrayAdapter pour afficher la liste des recettes
 * Responsable(s) :
 * - Haddad Hajar
 */
package com.emsi.cookmate;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class RecetteAdapter extends ArrayAdapter<Recette> {

    public RecetteAdapter(@NonNull Context context, @NonNull List<Recette> recettes) {
        super(context, 0, recettes);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_recette, parent, false);
        }

        Recette recette = getItem(position);
        if (recette != null) {
            ImageView iv = convertView.findViewById(R.id.ivRecetteItem);
            TextView tvTitre = convertView.findViewById(R.id.tvTitreItem);
            TextView tvCat = convertView.findViewById(R.id.tvCategorieItem);
            TextView tvDiff = convertView.findViewById(R.id.tvDifficulteItem);

            iv.setImageResource(recette.getImageResId());
            tvTitre.setText(recette.getTitre());
            tvCat.setText(recette.getCategorie());
            tvDiff.setText(recette.getDifficulte());
        }
        return convertView;
    }
}