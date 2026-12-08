/*
 * Projet : CookMate
 * Fichier : CookMateData.java
 * Description : Initialisation et gestion en mémoire des données fictives
 * Responsable(s) :
 * - Haddad Hajar
 * - Ouchen Houda
 * - Drissi Abdellah
 * - El Azzouzi Fatima Ezzahra
 */
package com.emsi.cookmate;

import java.util.ArrayList;

public class CookMateData {
    public static final String[] CATEGORIES = {"Toutes", "Entrée", "Plat principal", "Dessert"};
    public static final String[] CATEGORIES_AJOUT = {"Entrée", "Plat principal", "Dessert"};

    public static final ArrayList<Recette> listeRecettes = new ArrayList<>();
    public static final ArrayList<String> listeCourses = new ArrayList<>();
    public static final ArrayList<String> listePlanning = new ArrayList<>();

    private static boolean initialized = false;

    public static void initData() {
        if (initialized) return;
        initialized = true;

        listeRecettes.add(new Recette(
                "Tajine Poulet Citron",
                "Plat principal",
                "Moyen",
                "Poulet, Citrons confits, Olives vertes, Oignons, Ail, Gingembre, Curcuma, Huile d'olive",
                "1. Faire revenir les oignons et l'ail dans l'huile d'olive.\n2. Ajouter le poulet et les épices.\n3. Couvrir d'eau et laisser mijoter 35 min.\n4. Ajouter citrons confits et olives en fin de cuisson.",
                R.drawable.ic_recipe_default
        ));

        listeRecettes.add(new Recette(
                "Salade Marocaine Fraîche",
                "Entrée",
                "Facile",
                "Tomates, Concombres, Oignon rouge, Persil, Coriandre, Huile d'olive, Jus de citron, Sel",
                "1. Couper les tomates, concombres et oignons en petits dés.\n2. Ciseler le persil et la coriandre.\n3. Assaisonner avec l'huile, le citron et le sel.\n4. Servir bien frais.",
                R.drawable.ic_entree
        ));

        listeRecettes.add(new Recette(
                "Couscous Royal",
                "Plat principal",
                "Difficile",
                "Semoule de blé, Viande d'agneau, Carottes, Courgettes, Navets, Pois chiches, Tomates, Épices",
                "1. Préparer le bouillon avec la viande et les épices.\n2. Ajouter les légumes par ordre de cuisson.\n3. Cuire la semoule à la vapeur en trois passes dans le couscoussier.\n4. Dresser la semoule avec les légumes et arroser de bouillon.",
                R.drawable.ic_recipe_default
        ));

        listeRecettes.add(new Recette(
                "Crêpes au Miel et Amandes",
                "Dessert",
                "Facile",
                "Farine, Oeufs, Lait, Sucre vanillé, Beurre fondu, Miel, Amandes effilées",
                "1. Mélanger la farine, les oeufs, le sucre et le lait.\n2. Ajouter le beurre fondu et laisser reposer 15 min.\n3. Cuire les crêpes dans une poêle chaude.\n4. Garnir de miel et d'amandes grillées.",
                R.drawable.ic_dessert
        ));

        listeCourses.add("Huile d'olive");
        listeCourses.add("Tomates (1 kg)");
        listeCourses.add("Miel naturel");

        listePlanning.add("Tajine Poulet Citron — 06/12/2026 à 13:00");
    }

    public static ArrayList<String> getNomsRecettes() {
        ArrayList<String> noms = new ArrayList<>();
        for (Recette r : listeRecettes) {
            noms.add(r.getTitre());
        }
        return noms;
    }
}