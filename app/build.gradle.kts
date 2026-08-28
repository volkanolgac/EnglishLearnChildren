import java.security.KeyStore
import java.io.FileInputStream

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

val releaseKeystoreFile: File? = run {
    val envKeys = listOf(
        "KEYSTORE_PATH", "ANDROID_KEYSTORE_PATH", "RELEASE_KEYSTORE_PATH", 
        "STORE_FILE", "RELEASE_STORE_FILE", "PLAY_STORE_KEYSTORE_PATH",
        "BUILD_KEYSTORE_PATH", "KEYSTORE_FILE"
    )
    for (envKey in envKeys) {
        val path = System.getenv(envKey)
        if (!path.isNullOrBlank()) {
            val f = file(path)
            if (f.exists() && f.isFile && f.name != "debug.keystore") {
                return@run f
            }
        }
    }
    val tmpFiles = file("/tmp").listFiles { f ->
        f.isFile && (f.name.startsWith("keystore-") || f.name.endsWith(".jks") || f.name.endsWith(".keystore")) && f.name != "debug.keystore"
    }
    if (!tmpFiles.isNullOrEmpty()) {
        return@run tmpFiles.first()
    }
    null
}

val storePasswordEnv: String? = listOf(
    "KEYSTORE_PASSWORD", "STORE_PASSWORD", "RELEASE_STORE_PASSWORD",
    "ANDROID_KEYSTORE_PASSWORD", "KEYSTORE_PASS", "STORE_PASS"
).mapNotNull { System.getenv(it) }.firstOrNull { it.isNotBlank() }

val keyPasswordEnv: String? = listOf(
    "KEY_PASSWORD", "RELEASE_KEY_PASSWORD", "ANDROID_KEY_PASSWORD",
    "KEY_PASS"
).mapNotNull { System.getenv(it) }.firstOrNull { it.isNotBlank() } ?: storePasswordEnv

val explicitKeyAlias: String? = listOf(
    "KEY_ALIAS", "RELEASE_KEY_ALIAS", "ANDROID_KEY_ALIAS",
    "ALIAS", "KEY_NAME"
).mapNotNull { System.getenv(it) }.firstOrNull { it.isNotBlank() }

val resolvedKeyAlias: String? = run {
    if (explicitKeyAlias != null) return@run explicitKeyAlias
    if (releaseKeystoreFile == null) return@run null
    val pwd = (storePasswordEnv ?: "").toCharArray()
    val types = listOf(KeyStore.getDefaultType(), "PKCS12", "JKS")
    for (type in types) {
        try {
            val ks = KeyStore.getInstance(type)
            FileInputStream(releaseKeystoreFile).use { fis ->
                ks.load(fis, pwd)
            }
            val aliases = ks.aliases()
            while (aliases.hasMoreElements()) {
                val alias = aliases.nextElement()
                if (ks.isKeyEntry(alias)) {
                    return@run alias
                }
            }
        } catch (_: Exception) {}
    }
    null
}

android {
    namespace = "com.example.learnchildren"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.aistudio.applet.oawley"
        minSdk = 26
        targetSdk = 36
        versionCode = 2
        versionName = "2.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        getByName("debug") {
            storeFile = file("${rootDir}/debug.keystore")
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
        if (releaseKeystoreFile != null && resolvedKeyAlias != null) {
            create("release") {
                storeFile = releaseKeystoreFile
                storePassword = storePasswordEnv ?: ""
                keyAlias = resolvedKeyAlias
                keyPassword = keyPasswordEnv ?: storePasswordEnv ?: ""
            }
        }
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfigs.findByName("release")?.let {
                signingConfig = it
            }
        }
        debug {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    buildFeatures {
        compose = true
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.material.icons.extended)
    implementation(libs.androidx.navigation.compose)

    debugImplementation(libs.androidx.ui.tooling)
    debugImplementation(libs.androidx.ui.test.manifest)
}
