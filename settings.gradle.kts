pluginManagement {
    repositories {
        mavenCentral()
        gradlePluginPortal()
        mavenLocal()
    }
}

rootProject.name = "revet-core"

include("core")
include("web")
include("persistence-runtime")
