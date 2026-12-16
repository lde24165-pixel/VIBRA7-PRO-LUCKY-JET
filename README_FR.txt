VIBRA7 PRO AUTO SCANNER — PROTOTYPE ANDROID

Ce dossier contient le code source d’un prototype Android natif, pas un APK déjà compilé.

Fonctions du prototype :
- demande l’autorisation officielle Android MediaProjection ;
- capture l’écran lorsque l’utilisateur autorise explicitement le partage ;
- utilise ML Kit OCR pour lire du texte visible ;
- repère dans le texte reconnu les chaînes ressemblant à des multiplicateurs (ex. 1.45x) ;
- écrit les détections dans Logcat sous le tag VIBRA7_OCR.

Limites :
- ce prototype ne prédit pas le prochain résultat et ne recommande pas de miser ;
- il ne se connecte pas à 1win, ne contourne aucune protection et ne clique pas dans le jeu ;
- la détection OCR peut manquer des résultats ou lire incorrectement l’interface ;
- les résultats OCR ne sont pas encore affichés dans un historique intégré : cette étape nécessite de valider l’apparence réelle du jeu et les zones à lire.

Compilation :
1. Sur un ordinateur, installer Android Studio récent.
2. Ouvrir ce dossier dans Android Studio.
3. Laisser Gradle synchroniser les dépendances.
4. Build > Build APK(s).
5. Installer l’APK sur Android 13 et accepter la capture d’écran uniquement quand tu démarres le scanner.

Le projet utilise Android Gradle Plugin 8.7.3, Kotlin 2.0.21, compileSdk 35 et ML Kit Text Recognition.
