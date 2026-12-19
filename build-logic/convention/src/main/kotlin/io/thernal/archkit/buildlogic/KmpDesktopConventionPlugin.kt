package io.thernal.archkit.buildlogic

import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.configure
import org.jetbrains.kotlin.gradle.dsl.KotlinMultiplatformExtension

/**
 * The desktop, a JVM target named `jvm` (`jvmMain`, `jvmTest`), on top of `kmp.library`: for a module a Compose
 * Desktop application runs. A module takes it by name, as it takes Compose, so a kit whose module has Android or iOS
 * code (an SDK of theirs, an `expect` with only their `actual`s) adds it once that module has a desktop `actual`.
 * `commonTest` runs on it too. The same plugin as build-kit's `kmp.desktop`, so a kit's module builds in an app.
 */
class KmpDesktopConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) = with(target) {
        pluginManager.apply("io.thernal.archkit.kmp.library")
        extensions.configure<KotlinMultiplatformExtension> {
            jvm()
        }
    }
}
