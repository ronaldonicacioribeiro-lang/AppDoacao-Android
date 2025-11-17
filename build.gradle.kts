// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    // Usando os apelidos definidos no catálogo de versões (libs.versions.toml)
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.googleServices) apply false
}
