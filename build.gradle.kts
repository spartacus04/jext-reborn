import groovy.json.JsonSlurper
import proguard.gradle.ProGuardTask
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import xyz.jpenilla.runtask.task.AbstractRun
import java.net.URI

plugins {
    java
    kotlin("jvm") version "2.5.0"
    id("com.gradleup.shadow") version "9.6.1"
    id("org.jetbrains.dokka") version "2.3.1"

    `maven-publish`
    id("io.papermc.hangar-publish-plugin") version "0.1.4"
    id("com.modrinth.minotaur") version "2.10.0"
    id("xyz.jpenilla.run-paper") version "3.2.0"
}

buildscript {
    repositories {
        mavenCentral()
    }
    dependencies {
        classpath("org.jetbrains.dokka:dokka-base:2.3.1")
        classpath("com.guardsquare:proguard-gradle:7.10.0") {
            exclude("com.android.tools.build")
        }
    }
}

repositories {
    mavenLocal()
    mavenCentral()
    maven("https://hub.spigotmc.org/nexus/content/repositories/snapshots/")
    maven("https://repo.codemc.io/repository/maven-public/")
    maven("https://maven.enginehub.org/repo/")
    maven("https://repo.xenondevs.xyz/releases/")
    maven("https://jitpack.io")
    maven("https://repo.opencollab.dev/main/")
}

dependencies {
    compileOnly("org.spigotmc:spigot-api:26.4-R0.1-SNAPSHOT")
    compileOnly("com.github.retrooper:packetevents-spigot:2.15.1")
    compileOnly("com.sk89q.worldguard:worldguard-bukkit:7.0.3")
    compileOnly("org.scala-lang:scala-library:3.10.1")
    compileOnly("com.github.techFortress:GriefPrevention:18.0.0")
    compileOnly("com.github.koca2000:NoteBlockAPI:1.7.0")
    compileOnly("org.geysermc.geyser:api:2.11.2-SNAPSHOT") {
        attributes {
            attribute(TargetJvmVersion.TARGET_JVM_VERSION_ATTRIBUTE, 21)
        }
    }

    implementation("org.bstats:bstats-bukkit:3.2.1")
    implementation("io.github.bananapuncher714:nbteditor:8.0.3")
    implementation("com.github.spartacus04:colosseum:1.2.9")

    implementation("org.jetbrains.kotlin:kotlin-stdlib")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.11.0")
}

group = "me.spartacus04.jext"

version = System.getenv("jextVersion") ?: "dev"

description = "jukebox-extended-reborn"
java.targetCompatibility = JavaVersion.VERSION_1_8
java.sourceCompatibility = JavaVersion.VERSION_1_8

tasks {
    shadowJar {
        archiveFileName.set("${rootProject.name}_${project.version}-shadowed.jar")
        val dependencyPackage = "${rootProject.group}.dependencies"
        from(subprojects.map { it.sourceSets.main.get().output })

        relocate("kotlin", "${dependencyPackage}.kotlin")
        relocate("com/google/gson", "${dependencyPackage}.gson")
        relocate("org/intellij/lang", "${dependencyPackage}.lang")
        relocate("org/jetbrains/annotations", "${dependencyPackage}.annotations")
        relocate("org/bstats", "${dependencyPackage}.bstats")
        relocate("io/github/bananapuncher714/nbteditor", "${dependencyPackage}.nbteditor")
        relocate("me/spartacus04/colosseum", "${dependencyPackage}.colosseum")
        relocate("com/google/errorprone", "${dependencyPackage}.errorprone")
        relocate("_COROUTINE", "${dependencyPackage}._COROUTINE")

        exclude("colors.bin")
        exclude("ScopeJVMKt.class")
        exclude("DebugProbesKt.bin")
        exclude("META-INF/**")

        minimize()
    }
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_1_8)
    }
}

artifacts.archives(tasks.shadowJar)

tasks.register<ProGuardTask>("proguardJar") {
    description = "Builds a obfuscated and minimised jar"
    outputs.upToDateWhen { false }
    dependsOn("clean")
    dependsOn("shadowJar")

    injars(tasks.shadowJar.flatMap { it.archiveFile })

    val compileFiles = configurations.getByName("compileClasspath").files
    val runtimeFiles = configurations.getByName("runtimeClasspath").files
    val libFiles = (compileFiles + runtimeFiles).toSet() // dedupe identical files

    libFiles.forEach { libraryjars(it) }

    // Add JRE classes: prefer rt.jar (Java 8), fallback to jmods (Java 9+)
    val javaHome = System.getProperty("java.home")
    val rtJar = file("$javaHome/lib/rt.jar")
    if (rtJar.exists()) {
        libraryjars(rtJar)
    } else {
        val jmods = file("$javaHome/jmods")
        if (jmods.exists()) {
            libraryjars(fileTree(jmods).matching { include("**/*.jmod") })
        } else {
            doFirst {
                throw GradleException(
                    "No rt.jar or jmods found in $javaHome. " +
                        "On Java 24+, Temurin no longer bundles jmods by default; " +
                        "install the JDK with jmods (e.g. java-package: jdk+jmods in actions/setup-java)."
                )
            }
        }
    }

    configuration("proguard-rules.pro")

    outjars("build/libs/${rootProject.name}_${project.version}.jar")
}

tasks.processResources {
    filesMatching("plugin.yml") {
        expand("version" to project.rootProject.version)
    }

    filesMatching("extension.yml") {
        expand("version" to project.rootProject.version)
    }
}

// Test

tasks.withType(AbstractRun::class) {
    javaLauncher = javaToolchains.launcherFor {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

val lastSupportedVersion = "${property("minecraft_versions")}".split(",").last()

tasks.runServer {
    minecraftVersion(lastSupportedVersion)

    downloadPlugins {
        // temp solution while runServer adds support for downloading latest
        @Suppress("UNCHECKED_CAST")
        val packetEventsVersions = JsonSlurper()
            .parse(URI.create("https://api.modrinth.com/v2/project/packetevents/version").toURL()) as List<Map<String, Any?>>

        val packetEventsSpigotVersion = packetEventsVersions.firstOrNull { version ->
            val loaders = (version["loaders"] as? List<*>)?.filterIsInstance<String>().orEmpty()
            val gameVersions = (version["game_versions"] as? List<*>)?.filterIsInstance<String>().orEmpty()

            "spigot" in loaders && lastSupportedVersion in gameVersions
        }?.get("version_number") as? String

        if(packetEventsSpigotVersion != null) {
            modrinth("packetevents", packetEventsSpigotVersion)
        }

        @Suppress("UNCHECKED_CAST")
        val noteBlockAPIVersions = JsonSlurper()
            .parse(URI.create("https://api.modrinth.com/v2/project/noteblockapi/version").toURL()) as List<Map<String, Any?>>

        modrinth("noteblockapi",
            noteBlockAPIVersions.firstOrNull()?.get("version_number") as? String ?: throw IllegalStateException("version_number is not defined")
        )
    }
}

// publish

dokka {
    pluginsConfiguration.html {
        customStyleSheets.from(file("docsAssets/logo-styles.css"))
        customAssets.from(file("icon.png"))
        footerMessage =
            "Jukebox Extended Reborn is licensed under the <a href=\"https://github.com/spartacus04/jext-reborn/blob/master/LICENSE.MD\">MIT</a> License."
    }
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            groupId = rootProject.group.toString()
            artifactId = rootProject.name.lowercase()
            version = "${rootProject.version}"

            from(components["java"])
        }
    }
}

hangarPublish {
    val hangarApiKey = System.getenv("hangarApiKey")
    val hangarChangelog = System.getenv("hangarChangelog")

    publications.register("plugin") {
        version.set("${project.version}")
        id.set("${property("hangar_slug")}")
        channel.set("${property("hangar_channel")}")
        changelog.set(hangarChangelog)

        apiKey.set(hangarApiKey)

        platforms {
            paper {
                url.set("${property("modrinth_url")}")
                platformVersions.set("${property("minecraft_versions")}".split(","))

                dependencies {
                    this.url("PacketEvents", "https://modrinth.com/plugin/packetevents") {
                        required.set(true)
                    }
                    this.url("NoteBlockAPI", "https://modrinth.com/plugin/noteblockapi") {
                        required.set(false)
                    }
                }
            }
        }
    }
}

modrinth {
    val modrinthApiKey = System.getenv("modrinthApiKey")
    val modrinthChangelog = System.getenv("modrinthChangelog")

    token.set(modrinthApiKey)
    projectId.set("${property("modrinth_projectId")}")
    versionNumber.set(rootProject.version.toString())
    versionType.set("${property("modrinth_channel")}")
    uploadFile.set(tasks.getByName("proguardJar").outputs.files.singleFile)
    gameVersions.set("${property("minecraft_versions")}".split(","))
    loaders.set("${property("modrinth_loaders")}".split(","))

    dependencies {
        optional.project("noteblockapi")
        required.project("packetevents")
    }

    changelog.set(modrinthChangelog)

    syncBodyFrom.set(rootProject.file("README.md").readText())
}
