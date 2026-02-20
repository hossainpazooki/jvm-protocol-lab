plugins {
    java
    id("me.champeau.jmh")
}

dependencies {
    implementation(project(":protocol-core"))
    jmh("org.openjdk.jmh:jmh-core:${property("jmhVersion")}")
    jmh("org.openjdk.jmh:jmh-generator-annprocess:${property("jmhVersion")}")
}

jmh {
    warmupIterations.set(3)
    iterations.set(5)
    fork.set(2)
    resultFormat.set("JSON")
}
