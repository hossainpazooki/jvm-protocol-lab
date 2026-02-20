plugins {
    java
}

dependencies {
    testImplementation(project(":protocol-core"))
    testImplementation(project(":sender"))
    testImplementation(project(":receiver"))
    testImplementation(project(":experiment-platform"))
    testImplementation("org.testcontainers:testcontainers:${property("testcontainersVersion")}")
    testImplementation("org.testcontainers:junit-jupiter:${property("testcontainersVersion")}")
    testImplementation("org.testcontainers:postgresql:${property("testcontainersVersion")}")
    testImplementation("org.springframework.boot:spring-boot-starter-test:${property("springBootVersion")}")
}
