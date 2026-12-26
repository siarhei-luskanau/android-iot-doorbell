plugins {
    id("multiplatformConvention")
}

kotlin {
    android.namespace = "siarhei.luskanau.iot.doorbell.koin.common"

    sourceSets {
        androidMain.dependencies {
            implementation(project(":common:common"))
            implementation(project(":data:dataDoorbellApi"))
            implementation(libs.koin.android)
            implementation(libs.timber)
        }
    }
}
