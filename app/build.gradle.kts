plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

val sourceRevision = providers.environmentVariable("GITHUB_SHA").orNull
    ?.takeIf { it.matches(Regex("[0-9a-fA-F]{40}")) }?.take(7) ?: "local"

android {
    buildFeatures { buildConfig = true }
    namespace = "vn.tkey"
    compileSdk = 35

    defaultConfig {
        applicationId = "vn.tkey"
        minSdk = 21
        targetSdk = 35
        // Cach danh so nhu TKey: 1.0.N co versionCode 100000 + N * 10 (1.0.42 -> 100420).
        versionName = "1.0.5"
        versionCode = 100050
        buildConfigField("String", "SOURCE_REVISION", "\"$sourceRevision\"")
    }

    signingConfigs {
        create("release") {
            val keystorePath = System.getenv("KEYSTORE_FILE")
            if (keystorePath != null) {
                storeFile = file(keystorePath)
                storePassword = System.getenv("KEYSTORE_PASSWORD")
                keyAlias = System.getenv("KEY_ALIAS")
                keyPassword = System.getenv("KEY_PASSWORD")
                storeType = "pkcs12"
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            if (System.getenv("KEYSTORE_FILE") != null) {
                signingConfig = signingConfigs.getByName("release")
            }
        }
    }

    lint {
        // Cac ngon ngu giao dien duoc dich dan: khoa chua dich dung ban tieng Anh.
        disable += "MissingTranslation"
        abortOnError = false
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }
}

dependencies {
    testImplementation("junit:junit:4.13.2")
    testImplementation(kotlin("test"))
}


// Show expected/actual values in CI logs when a unit test fails.
tasks.withType<Test>().configureEach {
    testLogging {
        events("failed")
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}
