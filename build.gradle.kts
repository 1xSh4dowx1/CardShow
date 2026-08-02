plugins {
    kotlin("jvm") version "2.2.21"
    id("org.jetbrains.compose") version "1.8.0"
    id("org.jetbrains.kotlin.plugin.compose") version "2.2.21"
}

group = "com.github.iselgt"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    maven("https://maven.pkg.jetbrains.space/public/p/compose/dev")
    google()
}

sourceSets {
    main {
        kotlin {
            srcDir("model")
        }
    }
}

dependencies {
    implementation(compose.desktop.currentOs)
    implementation(compose.material3)
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(23)
}

compose.desktop {
    application {
        mainClass = "com.github.iselgt.MainKt"
    }
}

tasks.test {
    useJUnitPlatform()
}
