import BuildConstants.projectTitle

plugins {
    `kotlin-project-script`
    `mod-build-script`
    `mod-upload-script`
}

dependencies {
    BuildConstants.uploadModules.forEach {
        implementation(include(project(":${rootProject.name}-${it}"))!!)
    }
}

val modName by extra("$projectTitle (All modules)")
val isModParent by extra(true)

dependencies {
    testImplementation("net.fabricmc:fabric-loader-junit:${BuildConstants.fabricLoaderVersion}")
    testImplementation(platform("org.junit:junit-bom:5.13.4"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
    systemProperty("mixin.debug.countInjections", "true")
    testLogging {
        events("passed", "failed")
        showStandardStreams = true
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}
