plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.dagger.hilt.android")
    id("com.google.devtools.ksp")
    id("com.google.android.libraries.mapsplatform.secrets-gradle-plugin") version "2.0.1"
}

android {
    namespace = "com.satyacheck.android"
    compileSdk = 34
    
    lint {
        baseline = file("lint-baseline.xml")
        abortOnError = false
        checkReleaseBuilds = false  // Skip lint checks for release builds
        disable += listOf("MissingTranslation", "ExtraTranslation")  // Ignore some lint checks
    }

    defaultConfig {
        applicationId = "com.satyacheck.android"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }
    }
    
    // Signing configuration for release APK
    signingConfigs {
        create("release") {
            // Using hardcoded values for hackathon demo purposes only
            // In a production app, these would come from secure environment variables
            storeFile = file("../satyacheck-keystore.jks") 
            storePassword = "satyacheck123"
            keyAlias = "satyacheck"
            keyPassword = "satyacheck123"
        }
    }
    
    buildTypes {
        val geminiApiKey = project.findProperty("GEMINI_API_KEY") as String? ?: ""
        val cloudNlApiKey = project.findProperty("CLOUD_NATURAL_LANGUAGE_API_KEY") as String? ?: ""
        
        debug {
            // Disable minification for debug builds to improve build speed
            isMinifyEnabled = false
            isShrinkResources = false
            // Remove debug suffix
            applicationIdSuffix = ""
            // Disable PNG crunching for debug builds
            aaptOptions.cruncherEnabled = false
            // Faster build times for debug
            isDebuggable = true
            
            // Add BuildConfig fields
            buildConfigField("String", "GEMINI_API_KEY", "\"$geminiApiKey\"")
            buildConfigField("String", "CLOUD_NATURAL_LANGUAGE_API_KEY", "\"$cloudNlApiKey\"")
        }
        
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            // Enable R8 full mode for better optimization
            signingConfig = signingConfigs.getByName("release")
            
            // Add API keys for release build
            buildConfigField("String", "GEMINI_API_KEY", "\"$geminiApiKey\"")
            buildConfigField("String", "CLOUD_NATURAL_LANGUAGE_API_KEY", "\"$cloudNlApiKey\"")
            enableUnitTestCoverage = false
            
            // Add BuildConfig fields
            buildConfigField("String", "GEMINI_API_KEY", "\"$geminiApiKey\"")
            buildConfigField("String", "CLOUD_NATURAL_LANGUAGE_API_KEY", "\"$cloudNlApiKey\"")
        }
        
        create("benchmark") {
            initWith(getByName("release"))
            matchingFallbacks.add("release")
            proguardFiles("benchmark-rules.pro")
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        // Enable incremental compilation
        isCoreLibraryDesugaringEnabled = true
    }
    
    kotlinOptions {
        jvmTarget = "17"
        // Optimize Kotlin compiler
        freeCompilerArgs = listOf("-opt-in=kotlin.RequiresOptIn", "-Xcontext-receivers")
    }
    
    buildFeatures {
        compose = true
        buildConfig = true
    }
    
    composeOptions {
        kotlinCompilerExtensionVersion = "1.5.1"
    }
    
    packaging {
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
            excludes += "/META-INF/LICENSE*"
            excludes += "/META-INF/NOTICE*"
            excludes += "/*.properties"
            excludes += "/*.txt"
            excludes += "/*.bin"
            excludes += "/mipmap-mdpi/ic_launcher.png"
            excludes += "/mipmap-mdpi/ic_launcher_round.png"
            excludes += "/mipmap-hdpi/ic_launcher.png"
            excludes += "/mipmap-hdpi/ic_launcher_round.png"
            excludes += "/mipmap-xhdpi/ic_launcher.png"
            excludes += "/mipmap-xhdpi/ic_launcher_round.png"
            excludes += "/mipmap-xxhdpi/ic_launcher.png"
            excludes += "/mipmap-xxhdpi/ic_launcher_round.png"
            excludes += "/mipmap-xxxhdpi/ic_launcher.png"
            excludes += "/mipmap-xxxhdpi/ic_launcher_round.png"
        }
        dex {
            useLegacyPackaging = false
        }
    }
    
    // Enable ViewBinding and Data Binding optimization
    buildFeatures {
        viewBinding = true
        dataBinding = false  // Only enable if absolutely needed
    }
}

dependencies {
    // Core Android dependencies with optimized versions
    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
    implementation("androidx.lifecycle:lifecycle-process:2.6.2")
    implementation("androidx.activity:activity-compose:1.8.2")
    implementation("androidx.core:core-splashscreen:1.0.1")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.localbroadcastmanager:localbroadcastmanager:1.1.0")
    
    // Compose dependencies - use BOM to manage version conflicts
    implementation(platform("androidx.compose:compose-bom:2023.10.01"))
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.ui:ui-graphics")
    implementation("androidx.compose.ui:ui-tooling-preview")
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.material:material-icons-extended")
    implementation("androidx.navigation:navigation-compose:2.7.6")
    
    // Logging
    implementation("com.jakewharton.timber:timber:5.0.1")
    
    // NanoHTTPD for embedded server
    implementation("org.nanohttpd:nanohttpd:2.3.1")
    
    // Hilt for dependency injection
    implementation("com.google.dagger:hilt-android:2.48")
    ksp("com.google.dagger:hilt-android-compiler:2.48")
    implementation("androidx.hilt:hilt-navigation-compose:1.1.0")

    // Room for database - use only what's needed
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    ksp("androidx.room:room-compiler:2.6.1")
    
    // CameraX for camera functionality - use only required modules
    implementation("androidx.camera:camera-camera2:1.3.1")
    implementation("androidx.camera:camera-lifecycle:1.3.1")
    implementation("androidx.camera:camera-view:1.3.1")
    
    // Media3 for audio processing - use only required modules
    implementation("androidx.media3:media3-exoplayer:1.2.1")
    implementation("androidx.media3:media3-ui:1.2.1")
    
    // ML Kit for on-device ML - use only required modules
    implementation("com.google.mlkit:text-recognition:16.0.0")
    implementation("com.google.mlkit:language-id:17.0.4")
    
    // Gemini API for AI capabilities
    implementation("com.google.ai.client.generativeai:generativeai:0.1.2")
    
    // Coil for image loading with memory caching
    implementation("io.coil-kt:coil-compose:2.5.0")
    
    // DataStore for preferences
    implementation("androidx.datastore:datastore-preferences:1.0.0")
    
    // Network stack with optimized configuration
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation("com.squareup.retrofit2:converter-moshi:2.9.0")
    
    // OkHttp with optimized configuration
    implementation(platform("com.squareup.okhttp3:okhttp-bom:4.12.0"))
    implementation("com.squareup.okhttp3:okhttp")
    implementation("com.squareup.okhttp3:logging-interceptor")
    
    // JSON parsers
    implementation("com.google.code.gson:gson:2.10.1")
    // Moshi for JSON parsing with Kotlin support
    implementation("com.squareup.moshi:moshi:1.15.0")
    implementation("com.squareup.moshi:moshi-kotlin:1.15.0") 
    ksp("com.squareup.moshi:moshi-kotlin-codegen:1.15.0")
    
    // Work Manager for background tasks
    implementation("androidx.work:work-runtime-ktx:2.9.0")
    
    // Google Auth
    implementation("com.google.android.gms:play-services-auth:20.7.0")
    
    // LeakCanary for memory leak detection - debug only
    debugImplementation("com.squareup.leakcanary:leakcanary-android:2.12")
    
    // Coroutines with optimized configuration
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    
    // Desugaring for using newer Java APIs on older Android versions
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.3")
    
    // Testing dependencies - debug and test only
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    androidTestImplementation(platform("androidx.compose:compose-bom:2023.10.01"))
    androidTestImplementation("androidx.compose.ui:ui-test-junit4")
    
    // Debug utilities - only included in debug builds
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
}
