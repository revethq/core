plugins {
    kotlin("jvm") version "2.0.21"
    `java-library`
    `maven-publish`
    id("org.jreleaser") version "1.22.0"
}

group = "com.revethq"
version = "0.1.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

java {
    withJavadocJar()
    withSourcesJar()
}

tasks.test {
    useJUnitPlatform()
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            groupId = "com.revethq"
            artifactId = "revet-core"
            from(components["java"])

            pom {
                name.set("Revet Core")
                description.set("Core data models for Revet applications")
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

jreleaser {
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
                    stagingRepository("build/staging-deploy")
                }
            }
        }
    }
}
