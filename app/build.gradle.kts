plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.example.v26cheer"
    compileSdk = 34
    defaultConfig {
        applicationId = "com.example.v26cheer"
        minSdk = 30
        targetSdk = 34
        // 빌드할 때마다 숫자가 커지게 (GitHub 실행 번호). 업데이트 설치에 필요해요.
        versionCode = (System.getenv("GITHUB_RUN_NUMBER") ?: "1").toInt()
        versionName = "1.0"
    }
    // 서명 키를 고정: 매번 같은 키로 서명해야 기존 앱 위에 업데이트로 설치되고 설정이 유지돼요.
    signingConfigs {
        getByName("debug") {
            storeFile = file("debug.keystore")
            storeType = "pkcs12"
            storePassword = "android"
            keyAlias = "androiddebugkey"
            keyPassword = "android"
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.activity:activity-ktx:1.9.0")
    // 한글 OCR (모델이 앱에 포함되는 온디바이스 버전)
    implementation("com.google.mlkit:text-recognition-korean:16.0.1")
}
