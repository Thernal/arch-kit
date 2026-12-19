plugins {
    alias(libs.plugins.archkit.kmp.library)
    alias(libs.plugins.archkit.kmp.desktop)
}

kotlin {
    sourceSets {
        commonMain {
            dependencies {
                implementation(projects.core.event.api)
                implementation(libs.kotlinx.coroutines.core)
            }
        }
    }
}
