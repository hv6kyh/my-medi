dependencies {
    val coroutinesVersion: String by project
    val mockitoKotlinVersion: String by project
    val kluentVersion: String by project
    val mockkVersion: String by project
    val junitJupiterVersion: String by project
    val kotestVersion: String by project

    api(project(":common"))

    testImplementation("org.mockito.kotlin:mockito-kotlin:$mockitoKotlinVersion")
    testImplementation("org.amshove.kluent:kluent:$kluentVersion")
    testImplementation("io.mockk:mockk:$mockkVersion")
    testImplementation("io.kotest:kotest-assertions-core:$kotestVersion")
    testImplementation("org.junit.jupiter:junit-jupiter:$junitJupiterVersion")
    testImplementation("org.jetbrains.kotlinx:kotlinx-coroutines-test:$coroutinesVersion")
}
