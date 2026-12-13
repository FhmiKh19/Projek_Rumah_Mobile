// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    // Pertemuan 12: plugin KSP untuk Room (versi KSP2, cocok dengan AGP 9 + Kotlin bawaan)
    id("com.google.devtools.ksp") version "2.3.14" apply false
}
