rootProject.name = "SylphraLatinoExtensions"

val disabled = listOf<String>()

File(rootDir, ".").listFiles()
    ?.filter { it.isDirectory && it.name !in disabled && File(it, "build.gradle.kts").exists() }
    ?.forEach { include(it.name) }
