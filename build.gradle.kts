plugins {
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.ktlint) apply false
    alias(libs.plugins.quarkus) apply false
    alias(libs.plugins.kotlin.allopen) apply false
    alias(libs.plugins.kotlin.noarg) apply false
    base
    `maven-publish`
    alias(libs.plugins.jreleaser)
}

allprojects {
    group = "com.revethq.core"
    version = "0.3.1"

    repositories {
        mavenCentral()
    }
}

subprojects {
    apply(plugin = "org.jetbrains.kotlin.jvm")
    apply(plugin = "java-library")
    apply(plugin = "maven-publish")
    apply(plugin = "org.jlleitschuh.gradle.ktlint")

    configure<JavaPluginExtension> {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(27))
        }
        withJavadocJar()
        withSourcesJar()
    }

    tasks.withType<GenerateModuleMetadata> {
        suppressedValidationErrors.add("enforced-platform")
    }

    configure<PublishingExtension> {
        publications {
            create<MavenPublication>("maven") {
                artifactId = "revet-core-${project.name}"
                from(components["java"])

                pom {
                    name.set("Revet Core - ${project.name}")
                    description.set("Revet Core ${project.name} module")
                    url.set("https://github.com/revethq/core")
                    inceptionYear.set("2025")

                    licenses {
                        license {
                            name.set("The Apache License, Version 2.0")
                            url.set("https://www.apache.org/licenses/LICENSE-2.0.txt")
                        }
                    }

                    developers {
                        developer {
                            id.set("your-id")
                            name.set("Your Name")
                        }
                    }

                    scm {
                        url.set("https://github.com/revethq/core")
                        connection.set("scm:git:git://github.com/revethq/core.git")
                        developerConnection.set("scm:git:ssh://git@github.com/revethq/core.git")
                    }
                }
            }
        }

        repositories {
            maven {
                url = uri(layout.buildDirectory.dir("staging-deploy"))
            }
        }
    }
}

jreleaser {
    project {
        links {
            homepage.set("https://github.com/revethq/core")
        }
    }

    release {
        github {
            overwrite.set(true)
        }
    }

    signing {
        active.set(org.jreleaser.model.Active.ALWAYS)
        armored.set(true)
    }

    deploy {
        maven {
            mavenCentral {
                create("sonatype") {
                    active.set(org.jreleaser.model.Active.ALWAYS)
                    url.set("https://central.sonatype.com/api/v1/publisher")
                    stagingRepository("core/build/staging-deploy")
                    stagingRepository("persistence-runtime/build/staging-deploy")
                    stagingRepository("web/build/staging-deploy")
                }
            }
        }
    }
}
