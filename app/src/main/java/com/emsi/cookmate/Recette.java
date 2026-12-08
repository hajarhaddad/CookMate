/*
 * Projet : CookMate
 * Fichier : Recette.java
 * Description : Modèle de données représentant une recette culinaire
 * Responsable(s) :
 * - Haddad Hajar
 * - Ouchen Houda
 * - Drissi Abdellah
 * - El Azzouzi Fatima Ezzahra
 */
package com.emsi.cookmate;

public class Recette {
    private String titre;
    private String categorie;
    private String difficulte;
    private String ingredients;
    private String etapes;
    private int imageResId;

    public Recette(String titre, String categorie, String difficulte, String ingredients, String etapes, int imageResId) {
        this.titre = titre;
        this.categorie = categorie;
        this.difficulte = difficulte;
        this.ingredients = ingredients;
        this.etapes = etapes;
        this.imageResId = imageResId;
    }

    public String getTitre() { return titre; }
    public String getCategorie() { return categorie; }
    public String getDifficulte() { return difficulte; }
    public String getIngredients() { return ingredients; }
    public String getEtapes() { return etapes; }
    public int getImageResId() { return imageResId; }
}