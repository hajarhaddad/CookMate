Salut l'équipe ! Le projet de base CookMate est en ligne sur GitHub ✅
🔗 Lien : https://github.com/hajarhaddad/CookMate.git
Je vous ai ajoutés en collaborateurs (acceptez l'invitation reçue par email).
Pour récupérer le projet dans Android Studio :
Menu File → New → Project from Version Control (ou Get from VCS).
Collez le lien https://github.com/hajarhaddad/CookMate.git et cliquez sur Clone.
Vos activités et layouts de base sont déjà créés dans com.emsi.cookmate et res/layout — chacun travaille sur ses fichiers assignés (avec les en-têtes obligatoires en haut de chaque fichier Java et XML).
Avant de pousser votre code : faites toujours Git → Pull (Ctrl+T), puis Commit & Push (Ctrl+Shift+K).
On vise samedi soir pour tout assembler et tester ensemble ! 
La deadline finale pour les Parties 2 & 3 du TP1 (CookMate) est ce dimanche 06/12/2026. Pour éviter tout blocage de dernière minute, on doit tout boucler pour samedi soir max, afin de tester et générer l'APK dimanche matin.
J'ai préparé l'architecture complète du projet (package com.emsi.cookmate, Template Empty Views Activity, Java/XML). Voici la répartition des tâches :
🔹 Initialisation (ce soir / demain matin) : Je crée le projet Android Studio + le dépôt GitHub (qu'on mettra en Public) avec la structure de base (MainActivity, Recette, CookMateData, themes, colors, strings).
🔹 Répartition des écrans & ressources :

Hajar : RecetteAdapter.java + item_recette.xml + bg_card_rounded.xml + partie DetailRecetteActivity (affichage + CheckBox + cycle de vie)
Houda : AjoutRecetteActivity.java + activity_ajout_recette.xml + bg_badge_shape.xml + validation avec AlertDialog
Abdellah : ListeCoursesActivity.java + activity_liste_courses.xml + PopupMenu + AlertDialog de suppression
Fatima Ezzahra : PlanificateurActivity.java + activity_planificateur.xml + DatePickerDialog / TimePickerDialog + menu_main.xml + bg_input_rounded.xml

⚠️ 3 règles OBLIGATOIRES à respecter dans vos fichiers :
Mettre le commentaire d'en-tête officiel (Nom du projet, Fichier, Description, Responsable(s)) tout en haut de chaque fichier Java et XML.
Centraliser tous les textes dans strings.xml et les couleurs dans colors.xml (pas de texte en dur si possible).
Tester que votre écran ne crash pas et que le bouton retour de la Toolbar fonctionne.
📅 Notre planning :
Vendredi soir : Chacun pousse/envoie ses fichiers.
Samedi après-midi : Assemblage final + test complet sur émulateur/téléphone (navigation, rotation d'écran sur DetailRecetteActivity, Logcat du cycle de vie).
Dimanche matin : Génération de l'APK, vérification du repo GitHub en Public, et envoi du Google Form.
Dites-moi dès que vous voyez le message pour qu'on se lance ! 💪
