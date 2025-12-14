dependencies {
    val springmockkVersion: String by project

    implementation(project(":dispensing-api-domain"))
    api(project(":common"))

    testImplementation("com.ninja-squad:springmockk:$springmockkVersion")
}
