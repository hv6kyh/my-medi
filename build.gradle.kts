import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    jacoco
    kotlin("jvm")
    id("io.gitlab.arturbosch.detekt")
    id("org.jlleitschuh.gradle.ktlint")
    id("org.jetbrains.kotlin.plugin.jpa")
    id("org.springframework.boot")
    id("org.jetbrains.kotlin.plugin.spring")
}

tasks {
    bootJar {
        enabled = false
    }
}

allprojects {
    group = "kr.mymedi"
    version = "1.0.0"

    repositories {
        mavenCentral()
    }
}

subprojects {
    val detektVersion: String by project
    val jacocoVersion: String by project

    apply(plugin = "jacoco")
    apply(plugin = "kotlin")
    apply(plugin = "org.jetbrains.kotlin.jvm")
    apply(plugin = "io.gitlab.arturbosch.detekt")
    apply(plugin = "org.jlleitschuh.gradle.ktlint")

    // Domain modules don't need Spring plugins
    val domainModules =
        listOf(
            "consultation-api-domain",
            "payment-api-domain",
            "dispensing-api-domain",
            "delivery-api-domain",
            "user-api-domain",
            "common",
        )

    // Infrastructure modules need JPA
    val infrastructureModules =
        listOf(
            "consultation-api-infrastructure",
            "payment-api-infrastructure",
            "dispensing-api-infrastructure",
            "delivery-api-infrastructure",
            "user-api-infrastructure",
        )

    when (project.name) {
        in domainModules -> {
            // Pure domain modules - no Spring dependencies
        }
        in infrastructureModules -> {
            // Infrastructure modules need JPA but not full Spring Boot
            apply(plugin = "org.jetbrains.kotlin.plugin.jpa")
            apply(plugin = "org.springframework.boot")
            apply(plugin = "org.jetbrains.kotlin.plugin.spring")

            allOpen {
                annotations(
                    "jakarta.persistence.Entity",
                )
            }
        }
        else -> {
            apply(plugin = "org.jetbrains.kotlin.plugin.jpa")
            apply(plugin = "org.springframework.boot")
            apply(plugin = "org.jetbrains.kotlin.plugin.spring")

            allOpen {
                annotations(
                    "jakarta.persistence.Entity",
                )
            }
        }
    }

    tasks {
        register("prepareKotlinBuildScriptModel") {}

        when (project.name) {
            in domainModules -> {
                // No bootJar for domain modules
            }
            in infrastructureModules -> {
                // No bootJar for infrastructure modules
                bootJar {
                    enabled = false
                }
            }
            else -> {
                bootJar {
                    enabled = false
                }
            }
        }

        // Enable localRun for interface modules
        val interfaceModules =
            listOf(
                "consultation-api-interface",
                "payment-api-interface",
                "dispensing-api-interface",
                "delivery-api-interface",
                "user-api-interface",
            )

        when (project.name) {
            in interfaceModules -> {
                register("localRun") {
                    group = "application"
                    doFirst {
                        val port = project.findProperty("port") ?: "8080"
                        bootRun.configure {
                            systemProperty("spring.profiles.active", "local")
                            systemProperty("server.port", port)
                        }
                    }
                    finalizedBy(bootRun)
                }
            }
        }

        withType<Test> {
            useJUnitPlatform()
            maxParallelForks = (Runtime.getRuntime().availableProcessors() / 2).coerceAtLeast(1)
            maxHeapSize = "1g"
        }

        getByName("test") {
            enabled = false
        }

        register<Test>("unitTest") {
            group = "verification"
            exclude("**/*IntegrationTest.*")
            exclude("**/ArchunitApplicationTests.*")

            finalizedBy("jacocoTestReport")
            finalizedBy("jacocoTestCoverageVerification")
        }

        register<Test>("integrationTest") {
            group = "verification"
            include("**/*IntegrationTest.*")
        }

        register<Test>("archunitTest") {
            group = "verification"
            include("**/ArchunitApplicationTests.*")
        }

        compileKotlin {
            compilerOptions {
                jvmTarget.set(JvmTarget.JVM_17)
            }
        }

        compileTestKotlin {
            compilerOptions {
                jvmTarget.set(JvmTarget.JVM_17)
            }
        }

        jar {
            enabled = true
        }

        clean {
            delete("out/")
        }

        check {
            dependsOn(getByName("ktlintCheck"))
            dependsOn(getByName("unitTest"))
        }

        detekt {
            toolVersion = detektVersion
            config.setFrom(files("${rootProject.projectDir}/detekt.yml"))
            reports {
                html.required.set(true)
            }
        }

        withType(org.jlleitschuh.gradle.ktlint.tasks.BaseKtLintCheckTask::class.java).configureEach {
            workerMaxHeapSize.set("2048m")
        }

        ktlint {
            verbose.set(true)
            filter {
                exclude {
                    projectDir.toURI().relativize(it.file.toURI()).path.contains("generated")
                        .or(projectDir.toURI().relativize(it.file.toURI()).path.contains("test"))
                }
            }
        }

        jacoco {
            toolVersion = jacocoVersion
        }

        val jacocoExcludes =
            listOf(
                "**/*RepositoryCustomImpl.class",
            )

        withType<JacocoReport> {
            executionData.setFrom("build/jacoco/unitTest.exec")
            reports {
                html.required.set(true)
            }
            afterEvaluate {
                classDirectories.setFrom(
                    files(
                        classDirectories.files.map {
                            fileTree("dir" to it, "excludes" to jacocoExcludes)
                        },
                    ),
                )
            }
        }

        withType<JacocoCoverageVerification> {
            violationRules {
                rule {
                    limit {
                        counter = "BRANCH"
                        value = "COVEREDRATIO"
                        minimum = 0.80.toBigDecimal()
                    }
                }
            }
            afterEvaluate {
                classDirectories.setFrom(
                    files(
                        classDirectories.files.map {
                            fileTree("dir" to it, "excludes" to jacocoExcludes)
                        },
                    ),
                )
            }
        }
    }

    dependencies {
        val archunitVersion: String by project

        testImplementation("com.tngtech.archunit:archunit-junit5:$archunitVersion")

        when (project.name) {
            in domainModules -> {
                // Domain modules have minimal dependencies
            }
            else -> {
                apply(from = "${project.rootDir}/build-configs/msa-dependencies.gradle.kts")
                val springBootVersion: String by project
                implementation(platform("org.springframework.boot:spring-boot-dependencies:$springBootVersion"))
            }
        }
    }
}
