dependencies {
    implementation(project(":consultation-api-application"))
    implementation(project(":consultation-api-infrastructure"))
    implementation(project(":consultation-api-domain"))
    implementation(project(":common"))

    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.3")
}
