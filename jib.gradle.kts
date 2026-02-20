// Shared Jib container configuration for modules that produce images
// Applied via: apply(from = rootProject.file("jib.gradle.kts"))

configure<com.google.cloud.tools.jib.gradle.JibExtension> {
    from {
        image = "eclipse-temurin:21-jre-alpine"
    }
    to {
        image = "ghcr.io/hossainpazooki/${project.name}"
        tags = setOf("latest", project.version.toString())
    }
    container {
        jvmFlags = listOf("-XX:+UseZGC", "-XX:+ZGenerational")
        ports = listOf("8080")
    }
}
