plugins {
    id("java")
    id("com.gradleup.shadow") version "9.0.0-beta17"
}

group = "dev.fenfon.combatlogplus"
version = "1.1"

repositories {
    mavenLocal()
    mavenCentral()
    maven("https://hub.spigotmc.org/nexus/content/repositories/snapshots/")
    maven("https://oss.sonatype.org/content/repositories/snapshots")
    maven("https://oss.sonatype.org/content/repositories/central")

}
val apiVersion = providers.gradleProperty("apiVersion")
    .orElse("1.21.1")
    .get()
dependencies {
    compileOnly("org.spigotmc:spigot-api:$apiVersion-R0.1-SNAPSHOT")
}

val targetJavaVersion = 21
java {
    val javaVersion = JavaVersion.toVersion(targetJavaVersion)
    sourceCompatibility = javaVersion
    targetCompatibility = javaVersion
    if (JavaVersion.current() < javaVersion) {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(targetJavaVersion))
        }
    }
}

tasks.shadowJar {
    exclude("META-INF/*.RSA", "META-INF/*.SF", "META-INF/*.DSA")
    archiveClassifier.set("")
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    destinationDirectory = project.rootProject.properties["outputDir"]?.let { file(it) }?.let { file(it) }
    archiveFileName.set("CombatLogPlus-${project.version}.jar")
}