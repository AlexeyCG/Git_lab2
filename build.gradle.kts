allprojects {
    repositories {
        mavenCentral()
    }
}
subprojects {
    apply(plugin = "java")
    configure<JavaPluginExtension> {
        toolchain {
            languageVersion.set(JavaLanguageVersion.of(25))
        }
    }
    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
    }
}
