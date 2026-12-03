import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.ktlint)
    `java-library`
    `maven-publish`
}

group = "com.anypayx"
version = "0.0.0"
description = "Kotlin client for the Anypay API and its com.anypayx CloudEvents"

repositories {
    mavenCentral()
}

kotlin {
    explicitApi()
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_17)
        allWarningsAsErrors.set(true)
        freeCompilerArgs.add("-Xjdk-release=17")
    }
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
    withSourcesJar()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
    testLogging {
        events("passed", "skipped", "failed")
    }
}

// Version lives in Gradle; the code reads it from a generated constant.
val generateVersion =
    tasks.register("generateVersion") {
        val out = layout.buildDirectory.dir("generated/version/kotlin")
        val ver = project.version.toString()
        inputs.property("version", ver)
        outputs.dir(out)
        doLast {
            val file = out.get().file("com/anypayx/anypay/Version.kt").asFile
            file.parentFile.mkdirs()
            file.writeText(
                "package com.anypayx.anypay\n\ninternal const val SDK_VERSION: String = \"$ver\"\n",
            )
        }
    }
kotlin.sourceSets["main"].kotlin.srcDir(generateVersion)

ktlint {
    filter {
        exclude { it.file.path.contains("/build/") }
    }
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            artifactId = "anypay-kotlin"
            pom {
                name.set("anypay-kotlin")
                description.set(project.description)
                url.set("https://github.com/anypay/anypay-kotlin")
                licenses {
                    license {
                        name.set("MIT")
                        url.set("https://opensource.org/licenses/MIT")
                    }
                }
                scm {
                    url.set("https://github.com/anypay/anypay-kotlin")
                }
            }
        }
    }
}
