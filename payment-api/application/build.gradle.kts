dependencies {
    val springmockkVersion: String by project

    implementation(project(":payment-api-domain"))
    api(project(":common"))

    testImplementation("com.ninja-squad:springmockk:$springmockkVersion")
}
