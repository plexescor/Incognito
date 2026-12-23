plugins {
    java
}

group = "com.plexescor.incognito"
version = "1.0.0"

java {
    toolchain.languageVersion.set(JavaLanguageVersion.of(27))
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(25)
}

repositories {
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.4.1.build.+")
    compileOnly("org.apache.logging.log4j:log4j-core:2.24.3")
}
