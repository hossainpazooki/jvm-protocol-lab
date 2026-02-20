plugins {
    java
    application
}

application {
    mainClass.set("com.hossain.cli.ExperimentCli")
}

dependencies {
    implementation(project(":protocol-core"))
    implementation("info.picocli:picocli:${property("picocliVersion")}")
    annotationProcessor("info.picocli:picocli-codegen:${property("picocliVersion")}")
    implementation("org.springframework:spring-web:6.2.1")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.18.2")
}
