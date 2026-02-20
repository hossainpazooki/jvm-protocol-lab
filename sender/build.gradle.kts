plugins {
    java
    application
}

application {
    mainClass.set("com.hossain.sender.SenderApp")
}

dependencies {
    implementation(project(":protocol-core"))
    implementation("info.picocli:picocli:${property("picocliVersion")}")
    annotationProcessor("info.picocli:picocli-codegen:${property("picocliVersion")}")
}
