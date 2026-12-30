plugins {
    kotlin("jvm") version "2.2.21"
}

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(21)
}

// The real, published library the generated code targets.
val componentsVersion = "0.3.0"

dependencies {
    implementation("com.genovich.components:action:$componentsVersion")
    implementation("com.genovich.components:annotations:$componentsVersion")
    implementation("com.genovich.components:uistate:$componentsVersion")
    implementation("com.genovich.components:combine:$componentsVersion")
    implementation("com.genovich.components:update-loop:$componentsVersion")
    implementation("com.genovich.components:one-of:$componentsVersion")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.9.0")

    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}
