pluginManagement {
    val kotlinVersion: String by settings
    val springBootVersion: String by settings
    val kotlinJvmPluginVersion: String by settings
    val ktLintPluginVersion: String by settings
    val detektPluginVersion: String by settings

    repositories {
        mavenCentral()
        gradlePluginPortal()
    }

    plugins {
        jacoco
        kotlin("jvm") version kotlinJvmPluginVersion
        id("io.gitlab.arturbosch.detekt") version detektPluginVersion
        id("org.jlleitschuh.gradle.ktlint") version ktLintPluginVersion
        id("org.jetbrains.kotlin.plugin.jpa") version kotlinVersion
        id("org.springframework.boot") version springBootVersion
        id("org.jetbrains.kotlin.plugin.spring") version kotlinVersion
    }
}

plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
}

rootProject.name = "my-medi"

// Common module
include(":common")
project(":common").projectDir = file("common/module")

// Consultation API
include(":consultation-api-domain")
include(":consultation-api-application")
include(":consultation-api-infrastructure")
include(":consultation-api-interface")
project(":consultation-api-domain").projectDir = file("consultation-api/domain")
project(":consultation-api-application").projectDir = file("consultation-api/application")
project(":consultation-api-infrastructure").projectDir = file("consultation-api/infrastructure")
project(":consultation-api-interface").projectDir = file("consultation-api/interface")

// Payment API
include(":payment-api-domain")
include(":payment-api-application")
include(":payment-api-infrastructure")
include(":payment-api-interface")
project(":payment-api-domain").projectDir = file("payment-api/domain")
project(":payment-api-application").projectDir = file("payment-api/application")
project(":payment-api-infrastructure").projectDir = file("payment-api/infrastructure")
project(":payment-api-interface").projectDir = file("payment-api/interface")

// Dispensing API
include(":dispensing-api-domain")
include(":dispensing-api-application")
include(":dispensing-api-infrastructure")
include(":dispensing-api-interface")
project(":dispensing-api-domain").projectDir = file("dispensing-api/domain")
project(":dispensing-api-application").projectDir = file("dispensing-api/application")
project(":dispensing-api-infrastructure").projectDir = file("dispensing-api/infrastructure")
project(":dispensing-api-interface").projectDir = file("dispensing-api/interface")

// Delivery API
include(":delivery-api-domain")
include(":delivery-api-application")
include(":delivery-api-infrastructure")
include(":delivery-api-interface")
project(":delivery-api-domain").projectDir = file("delivery-api/domain")
project(":delivery-api-application").projectDir = file("delivery-api/application")
project(":delivery-api-infrastructure").projectDir = file("delivery-api/infrastructure")
project(":delivery-api-interface").projectDir = file("delivery-api/interface")

// User API
include(":user-api-domain")
include(":user-api-application")
include(":user-api-infrastructure")
include(":user-api-interface")
project(":user-api-domain").projectDir = file("user-api/domain")
project(":user-api-application").projectDir = file("user-api/application")
project(":user-api-infrastructure").projectDir = file("user-api/infrastructure")
project(":user-api-interface").projectDir = file("user-api/interface")
