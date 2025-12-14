dependencies {
    val springmockkVersion: String by project

    implementation(project(":delivery-api-domain"))
    api(project(":common"))

    testImplementation("com.ninja-squad:springmockk:$springmockkVersion")
}
