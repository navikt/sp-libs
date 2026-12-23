plugins {
    id("no.nav.sykepenger.gradle-plugins.kotlin")
    id("no.nav.sykepenger.gradle-plugins.publishing")
}

dependencies {
    implementation(libs.kotlinx.coroutines.slf4j)
    api(libs.slf4jApi)
    api(libs.logback.classic)
    api(libs.logstash.logback.encoder)

    testImplementation(kotlin("test"))
    testImplementation(libs.sp.libs.testing)
    testImplementation(platform(libs.jackson3.bom))
    testImplementation("tools.jackson.module:jackson-module-kotlin")
}
