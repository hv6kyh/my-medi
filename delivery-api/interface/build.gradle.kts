dependencies {
    implementation(project(":delivery-api-application"))
    implementation(project(":delivery-api-infrastructure"))
    implementation(project(":delivery-api-domain"))
    implementation(project(":common"))

    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.3")
}
