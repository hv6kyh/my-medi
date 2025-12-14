dependencies {
    implementation(project(":dispensing-api-application"))
    implementation(project(":dispensing-api-infrastructure"))
    implementation(project(":dispensing-api-domain"))
    implementation(project(":common"))

    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.3")
}
