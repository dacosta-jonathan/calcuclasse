# CalcuClasse : du code au Google Play Store

Ce dossier contient tout ce qu'il faut pour publier la calculatrice.

```
calcuclasse/
├── android/                     ← le projet Android (Gradle)
│   └── app/src/main/assets/index.html   ← LA calculatrice (tout le code est ici)
├── .github/workflows/android.yml        ← compilation automatique et gratuite sur GitHub
├── docs/index.html              ← politique de confidentialité (à compléter puis mettre en ligne)
└── store/                       ← icône 512 px, image de présentation, 4 captures d'écran
```

## 0. Essayer la calculatrice tout de suite

Ouvrez `android/app/src/main/assets/index.html` dans Chrome, sur ordinateur ou sur téléphone.
C'est exactement ce qui s'affichera dans l'application. Le clavier de l'ordinateur marche aussi :
chiffres, `+ - * /`, `^`, `( )`, Entrée, Retour arrière et Échap.

## 1. Avant de commencer : le nom et l'identifiant

- **Ne mettez ni « TI », ni « Texas Instruments », ni « TI-30 » dans le nom, l'icône, la description ou les captures.**
  Ce sont des marques déposées, et Google supprime les applications qui imitent une marque
  (règle « usurpation d'identité / propriété intellectuelle »). Le nom « CalcuClasse » n'est qu'une proposition :
  remplacez-le si vous préférez, dans `res/values/strings.xml`, dans le titre de `index.html` et sur la fiche du Play Store.
- **Identifiant de l'application** : dans `android/app/build.gradle.kts`, remplacez `com.calcuclasse.app`
  (`namespace` **et** `applicationId`) par un identifiant à vous, par exemple `io.github.votrepseudo.calcuclasse`.
  Si vous changez `namespace`, déplacez aussi `MainActivity.java` dans le dossier correspondant et modifiez sa ligne `package`.
  ⚠️ Une fois l'application publiée, cet identifiant ne peut plus jamais changer.

## 2. Créer votre clé de signature (une seule fois)

Google exige que chaque envoi soit signé avec votre « clé d'importation ». Il faut Java installé
(il l'est avec Android Studio). Dans un terminal :

```bash
keytool -genkeypair -v -keystore upload.jks -alias upload -keyalg RSA -keysize 2048 -validity 10000
```

Choisissez un mot de passe et **notez-le**. **Sauvegardez `upload.jks` en lieu sûr** (clé USB et cloud) :
sans elle, vous ne pourrez plus mettre à jour l'application (Google peut la réinitialiser, mais c'est long).
Ne la mettez jamais dans le dépôt GitHub (le `.gitignore` l'exclut déjà).

## 3. Compiler gratuitement avec GitHub (sans rien installer)

1. Créez un compte sur github.com, puis un **nouveau dépôt privé** (par ex. `calcuclasse`).
2. Envoyez-y le contenu du dossier `calcuclasse/`. Le plus simple : bouton « uploading an existing file »,
   puis glissez les dossiers. Vérifiez que `.github/workflows/android.yml` est bien envoyé
   (les dossiers commençant par un point sont parfois masqués).
3. Dans le dépôt, allez dans **Settings → Secrets and variables → Actions → New repository secret** et créez :

   | Nom | Valeur |
   |---|---|
   | `KEYSTORE_BASE64` | le contenu de votre clé convertie en texte (voir ci-dessous) |
   | `KEYSTORE_PASSWORD` | le mot de passe choisi à l'étape 2 |
   | `KEY_ALIAS` | `upload` |
   | `KEY_PASSWORD` | le même mot de passe (sauf si vous en avez donné un autre pour la clé) |

   Convertir la clé en texte, sur macOS ou Linux :

   ```bash
   base64 -i upload.jks | tr -d '\n' > keystore-base64.txt
   ```

   Sous Windows (PowerShell) :

   ```bash
   [Convert]::ToBase64String([IO.File]::ReadAllBytes("upload.jks")) | Out-File keystore-base64.txt
   ```

   Copiez le contenu de `keystore-base64.txt` dans le secret `KEYSTORE_BASE64`, puis supprimez ce fichier.
4. Onglet **Actions → « Compiler l'application Android » → Run workflow**. Au bout de 3 à 5 minutes,
   en bas de la page du résultat, vous trouverez deux fichiers à télécharger :
   - `calcuclasse-apk-test` : un fichier `.apk` à installer directement sur votre téléphone pour l'essayer ;
   - `calcuclasse-aab-playstore` : le fichier `.aab` à envoyer sur le Play Store.

> Alternative : installez Android Studio, ouvrez le dossier `android/` et faites
> *Build → Generate Signed App Bundle*.

## 4. Mettre en ligne la politique de confidentialité

Google demande une adresse web. Complétez les `[…]` dans `docs/index.html`, puis dans GitHub :
**Settings → Pages → Branch : main, dossier /docs**. L'adresse sera du type
`https://votrepseudo.github.io/calcuclasse/`. Pour cela le dépôt doit être public : vous pouvez aussi
créer un second petit dépôt public qui ne contient que cette page.

## 5. Le compte développeur Google Play

1. Créez-le sur play.google.com/console : **25 $ une seule fois**, avec une vérification d'identité (pièce d'identité).
2. ⚠️ **Règle pour les nouveaux comptes personnels** : avant de pouvoir publier pour tout le monde, il faut un
   **test fermé avec au moins 12 testeurs inscrits pendant 14 jours d'affilée**. Prévoyez des proches qui
   acceptent d'installer l'application depuis le lien de test. Les règles changent souvent : vérifiez ce
   qu'affiche votre Console.

## 6. Remplir la fiche de l'application dans la Play Console

- **Créer l'application** : nom, langue par défaut français, application (pas jeu), gratuite.
- **Fiche Play Store** : utilisez les fichiers du dossier `store/` (icône 512×512, image de présentation
  1024×500, captures 1080×1920). Proposition de texte :
  - *Description courte* : « La calculatrice scientifique de l'école, comme avant : fractions, trigo, stats. »
  - *Description longue* : « CalcuClasse retrouve le plaisir des calculatrices scientifiques solaires de l'école :
    écran d'une ligne, saisie touche par touche, fractions avec a b/c, trigonométrie (degrés, radians, grades),
    fonctions hyperboliques, puissances et racines, log, ln, statistiques à une variable, constante K,
    3 mémoires, conversions DMS et polaires/rectangulaires. Sans publicité, sans Internet,
    sans collecte de données. »
- **Contenu de l'application** :
  - Politique de confidentialité : l'adresse de l'étape 4.
  - Publicités : non.
  - Sécurité des données : « aucune donnée collectée ni partagée ».
  - Classification du contenu : questionnaire, tout « non », ce qui donne « Tout public ».
  - Public cible : si vous incluez les moins de 13 ans, l'application doit respecter le programme « Familles ».
    Elle s'y prête (pas de pub, pas de données), mais il y a quelques questions en plus.
- **Tests → Test fermé** : créez une version, envoyez le `.aab`, ajoutez vos 12 testeurs (adresses e-mail),
  puis attendez 14 jours. Ensuite, **Production → Demander l'accès**, puis créez la version de production.

## 7. Publier une mise à jour

1. Modifiez `index.html` (ou autre chose).
2. Dans `android/app/build.gradle.kts`, augmentez `versionCode` de 1 (2, 3, 4…) et `versionName` (« 1.1 »…).
3. Envoyez les modifications sur GitHub, récupérez le nouveau `.aab` dans Actions et envoyez-le dans la Play Console.

## Ce que fait la calculatrice

Elle reprend la disposition des touches et la logique des calculatrices scolaires solaires
des années 90-2000 (écran d'une ligne, saisie touche par touche, priorités des opérations) :

- `2 + 3 × 4 =` donne `14.`, `3 0 SIN` donne `0.5` (la fonction s'applique au nombre affiché).
- **Fractions** : `3 a b/c 1 a b/c 4` saisit 3 ¼ (affiché `3⌟1⌟4`). Le résultat reste une fraction.
  Après un résultat, `a b/c` bascule entre fraction et décimal, `2nd d/c` affiche la fraction impropre.
- **Constante** : `3 + 2 2nd K =` donne 5, puis `7 =` donne 9.
- **3 mémoires** : `STO 1`, `RCL 2`, `2nd SUM 3` (ajouter), `2nd EXC 1` (échanger).
- **Statistiques** : `2nd CSR` pour effacer, puis valeur `Σ+` (ou valeur `2nd FRQ` effectif `Σ+`),
  puis `2nd x̄`, `2nd σxn-1`, `2nd σxn`, `2nd n`, `2nd Σx` et `2nd Σx²`.
- **Affichage** : `2nd FIX` puis un chiffre pour fixer les décimales (`2nd FIX .` pour annuler),
  `2nd SCI`, `2nd ENG` et `2nd FLO` (retour normal).
- **Angles** : `DRG` choisit DEG, RAD ou GRAD, `2nd DRG▸` convertit la valeur affichée,
  `2nd DMS▸DD` et `2nd DD▸DMS` passent des degrés-minutes-secondes aux degrés décimaux et inversement.
- **Coordonnées** : r `2nd x↔y` θ `2nd P▸R` donne x, puis `2nd x↔y` donne y. R▸P fonctionne de la même façon.
- `HYP` pour les fonctions hyperboliques, `CE/C` efface la saisie (deux fois : tout le calcul),
  `←` efface le dernier chiffre tapé.

Les mémoires, les statistiques et les réglages sont conservés après fermeture de l'application.
