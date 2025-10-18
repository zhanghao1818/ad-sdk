plugins {
    alias(libs.plugins.android.library)
    `maven-publish`
}

group = "com.github.zhanghao1818"
version = "1.1.2"

android {
    namespace = "com.hzjianyuakeji.read"
    compileSdk = 36

    defaultConfig {
        minSdk = 24

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        consumerProguardFiles("consumer-rules.pro")
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    publishing {
        singleVariant("release") {
            withSourcesJar()
        }
    }
}

dependencies {
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
}

// This is the most robust and type-safe way to configure the publication.
// It uses `withType` to ensure the lambda parameter type is correctly inferred by the Kotlin DSL compiler.
publishing.publications.withType<org.gradle.api.publish.maven.MavenPublication>().whenObjectAdded { 
    if (name == "release") {
        groupId = project.group.toString()
        artifactId = "ad-sdk"
        version = project.version.toString()

        from(components.getByName("release"))
    }
}
