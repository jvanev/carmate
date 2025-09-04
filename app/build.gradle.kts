import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.android.hilt)
    alias(libs.plugins.android.ksp)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.jvanev.android.carmate"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.jvanev.android.carmate"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        rootProject.file("local.properties").let { file ->
            val localProperties = Properties()

            if (file.exists()) {
                localProperties.load(file.inputStream())
            }

            val fineApiUrl = localProperties.getProperty("FINE_API_URL")
            val inspectionApiRul = localProperties.getProperty("INSPECTION_API_URL")
            val insuranceApiRul = localProperties.getProperty("INSURANCE_API_URL")
            val vignetteApiUrl = localProperties.getProperty("VIGNETTE_API_URL")
            val debugEnabled = localProperties.getProperty("DEBUG_ENABLED", "False")

            buildConfigField("String", "FINE_API_URL", "\"$fineApiUrl\"")
            buildConfigField("String", "INSPECTION_API_URL", "\"$inspectionApiRul\"")
            buildConfigField("String", "INSURANCE_API_URL", "\"$insuranceApiRul\"")
            buildConfigField("String", "VIGNETTE_API_URL", "\"$vignetteApiUrl\"")
            buildConfigField("Boolean", "DEBUG_ENABLED", debugEnabled.lowercase())
        }
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
    buildTypes {
        release {
            isMinifyEnabled = true

            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro",
                "retrofit2.pro",
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
    kotlinOptions {
        jvmTarget = "21"
    }
}

dependencies {
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.ui.test.junit4)
    debugImplementation(libs.androidx.ui.test.manifest)
    debugImplementation(libs.androidx.ui.tooling)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.core)
    implementation(libs.androidx.lifecycle.runtime)
    implementation(libs.androidx.lifecycle.viewmodel)
    implementation(libs.androidx.material.icons)
    implementation(libs.androidx.material3)
    implementation(libs.androidx.navigation)
    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.ui.tooling.preview)
    implementation(libs.hilt.android)
    implementation(libs.hilt.navigation)
    implementation(libs.jsoup)
    implementation(libs.retrofit)
    implementation(libs.retrofit.converter)
    implementation(libs.room)
    implementation(libs.room.runtime)
    ksp(libs.hilt.compiler)
    ksp(libs.room.compiler)
    testImplementation(libs.junit)
}
