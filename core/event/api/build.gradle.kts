plugins {
    alias(libs.plugins.archkit.kmp.library)
    alias(libs.plugins.archkit.kmp.desktop)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                implementation(libs.kotlinx.coroutines.core)
            }
        }
    }
}
