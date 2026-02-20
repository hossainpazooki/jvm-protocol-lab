plugins {
    java
    id("com.google.cloud.tools.jib") version "3.4.4" apply false
    id("me.champeau.jmh") version "0.7.2" apply false
}

subprojects {
    apply(plugin = "java")

    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(21))
        }
    }

    repositories {
        mavenCentral()
    }

    dependencies {
        // Shared across all modules
        "implementation"("org.slf4j:slf4j-api:2.0.16")
        "testImplementation"(platform("org.junit:junit-bom:5.11.4"))
        "testImplementation"("org.junit.jupiter:junit-jupiter")
        "testImplementation"("org.mockito:mockito-core:5.14.2")
    }

    tasks.test {
        useJUnitPlatform()
    }
}
