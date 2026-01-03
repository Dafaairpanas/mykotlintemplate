plugins {
    kotlin("multiplatform") version "2.2.20"
    id("com.android.application") version "8.7.3"
}

kotlin {
    // Target Windows (64-bit)
    mingwX64("windows") {
        binaries {
            executable {
                entryPoint = "main"
            }
        }
    }

    // Target Android
    androidTarget {
        compilerOptions {
            jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
        }
    }
    
    sourceSets {
        val commonMain by getting {
            dependencies {
                // Shared logic dependencies
            }
        }
        val windowsMain by getting
        val androidMain by getting {
            dependencies {
                implementation("androidx.appcompat:appcompat:1.7.0")
                implementation("androidx.constraintlayout:constraintlayout:2.2.0")
            }
        }
    }
}

android {
    namespace = "com.example.kotlinnative"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.kotlinnative"
        minSdk = 24
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinNativeCompile>().configureEach {
    // Optional: add compile options if needed
}
