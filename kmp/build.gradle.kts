plugins { kotlin("multiplatform") version "2.5.0" }

kotlin {
    jvm()
    js(IR) {
        nodejs()
        browser {
            commonWebpackConfig { outputFileName = "engine.js" }
            testTask { enabled = false }
        }
        binaries.executable()
    }
    sourceSets {
        commonTest.dependencies { implementation(kotlin("test")) }
    }
}

tasks.register<JavaExec>("jvmVectors") {
    group = "verification"
    val compilation = kotlin.jvm().compilations.getByName("main")
    dependsOn(compilation.compileTaskProvider)
    classpath = files(compilation.output.allOutputs, compilation.runtimeDependencyFiles)
    mainClass.set("JvmMainKt")
}
