
plugins {
    id 'net.fabricmc.fabric-loom' version "${loom_version}"
    id 'maven-publish'
}

version = project.mod_version
group = project.maven_group

base {
    archivesName = project.archives_base_name
}

repositories { }

dependencies {
    minecraft "com.mojang:minecraft:${project.minecraft_version}"
    implementation "net.fabricmc:fabric-loader:${project.loader_version}"
    implementation "net.fabricmc.fabric-api:fabric-api:${project.fabric_api_version}"
}

processResources {
    inputs.property 'version', project.version
    filesMatching('fabric.mod.json') {
        expand 'version': project.version
    }
}

tasks.withType(JavaCompile).configureEach {
    options.release = 25
}

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
    withSourcesJar()
}

org.gradle.jvmargs=-Xmx2G
org.gradle.parallel=true

minecraft_version=26.3
loader_version=0.20.1
loom_version=1.19-SNAPSHOT
fabric_api_version=0.168.0+26.3
mod_version=1.0.0
maven_group=com.mojide
archives_base_name=NoVoidDeath-26.3

# No Void Death — Minecraft Java 26.3 / Fabric

This mod cancels only `OUT_OF_WORLD` damage when the affected entity is a player in Creative mode. Survival and Adventure players are not protected. It does not teleport the player or change their position.

## Build

Requirements: Java 25 and Gradle 9.6.0 or newer.

From this directory, run:

```bash
gradle build
```

The mod jar will be created in `build/libs/NoVoidDeath-26.3-1.0.0.jar`.

## Install

Copy the built jar into the `mods` folder of the Minecraft 26.3 Fabric instance. Install Fabric API 26.3 as well.

This source project has not yet been compiled or tested in-game in this environment.

pluginManagement {
    repositories {
        maven { url = 'https://maven.fabricmc.net/' }
        gradlePluginPortal()
        mavenCentral()
    }
}
rootProject.name = 'NoVoidDeath-26.3'
