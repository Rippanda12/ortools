plugins {
    id("net.fabricmc.fabric-loom") version "1.19-SNAPSHOT"
}

val ortools = property("ortools_version") as String
version = "$ortools+${property("mod_revision")}"
val platforms = (property("ortools_platforms") as String).split(",").map { it.trim() }
// One platform (-Portools_platforms=linux-x86-64) gives a slim jar named after it.
base.archivesName = if (platforms.size == 1) "ortools-fabric-${platforms[0]}" else "ortools-fabric"

repositories {
    mavenCentral()
}

dependencies {
    minecraft("com.mojang:minecraft:${property("minecraft_version")}")
    implementation("net.fabricmc:fabric-loader:${property("loader_version")}")

    // Library mod: no code of its own, just OR-Tools nested for other mods to use.
    include("com.google.ortools:ortools-java:$ortools")
    include("com.google.protobuf:protobuf-java:4.33.1")
    for (platform in platforms) include("com.google.ortools:ortools-$platform:$ortools")
}

java {
    toolchain { languageVersion = JavaLanguageVersion.of(25) }
}

tasks.processResources {
    val props = mapOf("version" to project.version.toString(), "ortools" to ortools)
    inputs.properties(props)
    filesMatching("fabric.mod.json") { expand(props) }
    from("LICENSE") { rename { "LICENSE_ortools" } }
    from("LICENSE-protobuf") { rename { "LICENSE_protobuf" } }
}
