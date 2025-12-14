dependencies {
    val springmockkVersion: String by project

    implementation(project(":user-api-domain"))
    api(project(":common"))

    testImplementation("com.ninja-squad:springmockk:$springmockkVersion")
}
