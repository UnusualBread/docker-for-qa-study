plugins {
    java
    id("com.gradleup.shadow") version "9.3.0"
    application
}

group = "com.unusualbread"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.seleniumhq.selenium:selenium-java:4.40.0")
    implementation("org.slf4j:slf4j-simple:2.0.17")
    testImplementation("org.junit.jupiter:junit-jupiter:6.0.3")
}

application {
    mainClass.set("com.unusualbread.App")
}

tasks.test {
    useJUnitPlatform()
}