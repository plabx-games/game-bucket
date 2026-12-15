plugins { id("com.android.application") }

android {
    namespace = "com.example.shinebelow"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.example.shinebelow"
        minSdk = 30
        targetSdk = 36
        versionCode = 1
        versionName = "1.0.0"
    }
    // The game itself lives in ../web so it can also be played in a desktop browser.
    sourceSets["main"].assets.srcDirs("../../web")
}
