plugins {
    id("com.android.application")
}

// Les informations de signature sont lues dans des variables d'environnement
// (secrets GitHub) : elles ne doivent JAMAIS être écrites dans ce fichier.
val keystorePath: String? = System.getenv("KEYSTORE_FILE")

android {
    // namespace = nom interne du code Java (ne pas toucher)
    namespace = "com.calcuclasse.app"
    compileSdk = 36

    defaultConfig {
        // Identifiant public de l'application sur Google Play : il ne pourra plus jamais changer.
        applicationId = "io.github.dacostajonathan.calcuclasse"
        minSdk = 26
        targetSdk = 36
        // À augmenter de 1 à chaque nouvelle version envoyée sur le Play Store
        versionCode = 1
        versionName = "1.0"
    }

    signingConfigs {
        if (keystorePath != null) {
            create("release") {
                storeFile = file(keystorePath)
                storePassword = System.getenv("KEYSTORE_PASSWORD")
                keyAlias = System.getenv("KEY_ALIAS")
                keyPassword = System.getenv("KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"))
            if (keystorePath != null) signingConfig = signingConfigs.getByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

dependencies {
    implementation("androidx.webkit:webkit:1.14.0")
}
