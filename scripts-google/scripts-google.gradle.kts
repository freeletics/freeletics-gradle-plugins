plugins {
    id("com.freeletics.gradle.multiplatform")
}

freeletics {
    enableOssPublishing()
    multiplatform {
        addJvmTarget()
    }
}

dependencies {
    "jvmMainApi"(libs.kotlin.stdlib)
    "jvmMainApi"(libs.clikt)
    "jvmMainApi"(libs.clikt.core)
    "jvmMainApi"(libs.google.play)
    "jvmMainApi"(libs.google.oauth)
    "jvmMainImplementation"(libs.google.sheets)
    "jvmMainImplementation"(libs.google.http)
    "jvmMainImplementation"(libs.google.http.gson)
    "jvmMainImplementation"(libs.google.credentials)
}
