pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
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

rootProject.name = "seq-remake"
include(":app")
include(":common:vibration")
//include(":common:utils")
include(":core:data")
include(":core:domain")
include(":source:network:api")
include(":source:network:impl")
include(":feature:movie_list:api")
include(":core:ui")
include(":feature:movie_list:impl")
include(":feature:movie_detail:impl")
include(":feature:movie_detail:api")
include(":common:logger")
//include(":core:navigation")
