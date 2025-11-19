plugins {
    id("java")
    id("application")
    id("com.gradleup.shadow") version "9.1.0"
}

group = "com.gmail.virustotalop"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val javetVersion = "5.0.1"
val rhinoVersion = "1.7.15"

dependencies {
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    //Javet
    implementation("com.caoccao.javet:javet:$javetVersion")
    implementation("com.caoccao.javet:javet-v8-windows-x86_64:$javetVersion")
    //Nashorn
    implementation("org.openjdk.nashorn:nashorn-core:15.7")
    //Rhino
    implementation("org.mozilla:rhino-runtime:$rhinoVersion")
    implementation("org.mozilla:rhino-engine:$rhinoVersion")
}

tasks {

    application {
        mainClass.set("com.gmail.virustotalop.benchmark.Main")
    }

    shadowJar {
        archiveClassifier.set("")
    }
}