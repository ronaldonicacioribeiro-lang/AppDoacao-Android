pluginManagement {
    repositories {
        // ✅ CORREÇÃO DEFINITIVA: Removida a filtragem de conteúdo restritiva.
        // O Gradle agora pode encontrar todos os plugins do Google, incluindo o 'com.google.gms.google-services'.
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Doacao"
include(":app")
