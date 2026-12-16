import io.izzel.taboolib.gradle.*
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    java
    id("io.izzel.taboolib") version "3.0.4"
    kotlin("jvm") version "2.5.0"
}

taboolib {
    env {
        // 安装模块
        install(Basic,
            Bukkit,
            BukkitHook,
            BukkitUtil,
            BukkitNMSUtil,
            Database,
            Ptc
        )
    }
    version {
        taboolib = "6.5.0-3d05d45"
        kotlin = "2.5.0"
        coroutines = "1.8.1"
    }
}

repositories {
    mavenCentral()
    maven("https://repo.tabooproject.org/repository/releases/") {
        name = "TabooLib"
    }
}

dependencies {
    compileOnly("ink.ptms.core:v12104:12104-minimize:mapped@jar")
    compileOnly("ink.ptms.core:v12104:12104-minimize:universal@jar")
    compileOnly(kotlin("stdlib"))
    compileOnly(fileTree("libs"))
}

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
    compilerOptions {
        jvmTarget.set(JvmTarget.JVM_1_8)
        freeCompilerArgs.add("-jvm-default=no-compatibility")
    }
}
