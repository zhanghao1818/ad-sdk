plugins {
    alias(libs.plugins.android.library)
    `maven-publish`
}

group = "com.github.zhanghao1818"
version = "1.0.3"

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

// This is the most robust way to configure the publication.
// It sets up a listener that triggers *as soon as* any publication is added,
// completely avoiding the timing (race condition) issues of afterEvaluate.
publishing.publications.whenObjectAdded {
    if (name == "release") {
        this as MavenPublication
        groupId = project.group.toString()
        artifactId = "adsdk"
        version = project.version.toString()
    }
}