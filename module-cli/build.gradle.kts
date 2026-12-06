plugins {
    application
}
dependencies {
    implementation(project(":module-core"))
    implementation("org.fusesource.jansi:jansi:2.4.2")
}
application {
    mainClass.set("org.example.cli.App")
}
tasks.named<JavaExec>("run") {
    jvmArgs("-Dfile.encoding=UTF-8", "-Dsun.stdout.encoding=UTF-8", "-Dsun.stderr.encoding=UTF-8")
}
