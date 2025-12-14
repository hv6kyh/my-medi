dependencies {
    val springmockkVersion: String by project

    implementation(project(":consultation-api-domain"))
    api(project(":common"))

    testImplementation("com.ninja-squad:springmockk:$springmockkVersion")
}
