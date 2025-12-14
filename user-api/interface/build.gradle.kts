dependencies {
    implementation(project(":user-api-application"))
    implementation(project(":user-api-infrastructure"))
    implementation(project(":user-api-domain"))
    implementation(project(":common"))

    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.3")
}
