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

rootProject.name = "gainly"

include(":app")

include(":feature:auth")
include(":feature:home")
include(":core:util")
include(":core:domain")
include(":core:data")
include(":feature:onboarding")
include(":core:designsystem")
include(":feature:profile")
include(":feature:friends")
include(":feature:workout")
include(":feature:history")
include(":core:model")
include(":core:database")
include(":core:network")
include(":core:datastore")
