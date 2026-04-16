plugins {
    java
}

allprojects {
    group = "com.ilkinmehdiyev"
    version = "1.0-SNAPSHOT"

    repositories {
        mavenCentral()
    }
}

val javaVersion = libs.versions.java.get()

subprojects {
    apply(plugin = "java")

    java {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(javaVersion))
        }
    }

    dependencies {
        testImplementation(platform("org.junit:junit-bom:5.10.2"))
        testImplementation("org.junit.jupiter:junit-jupiter")
        testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    }

    tasks.test {
        useJUnitPlatform()
    }
}
