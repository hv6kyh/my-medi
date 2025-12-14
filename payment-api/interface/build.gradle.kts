dependencies {
    implementation(project(":payment-api-application"))
    implementation(project(":payment-api-infrastructure"))
    implementation(project(":payment-api-domain"))
    implementation(project(":common"))

    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.3")
}
