dependencies {
    val postgresVersion: String by project
    val jdslVersion: String by project

    implementation(project(":consultation-api-domain"))
    implementation(project(":consultation-api-application"))
    api(project(":common"))

    // JPA
    api("org.springframework.boot:spring-boot-starter-data-jpa")

    // Kotlin JDSL
    implementation("com.linecorp.kotlin-jdsl:jpql-dsl:$jdslVersion")
    implementation("com.linecorp.kotlin-jdsl:jpql-render:$jdslVersion")
    implementation("com.linecorp.kotlin-jdsl:spring-data-jpa-support:$jdslVersion")

    // Database
    runtimeOnly("org.postgresql:postgresql:$postgresVersion")
}
