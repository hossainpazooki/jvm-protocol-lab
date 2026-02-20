plugins {
    java
}

dependencies {
    implementation("io.netty:netty-transport:${property("nettyVersion")}")
    implementation("io.netty:netty-buffer:${property("nettyVersion")}")
    implementation("io.netty:netty-codec:${property("nettyVersion")}")
    implementation("io.netty:netty-handler:${property("nettyVersion")}")
    implementation("com.google.inject:guice:${property("guiceVersion")}")
    implementation("io.micrometer:micrometer-core:${property("micrometerVersion")}")
    implementation("com.typesafe:config:${property("typesafeConfigVersion")}")
}
