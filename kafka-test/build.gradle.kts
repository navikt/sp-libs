plugins {
    id("no.nav.sykepenger.gradle-plugins.kotlin")
    id("no.nav.sykepenger.gradle-plugins.publishing")
}

dependencies {
    api(libs.testcontainers.kafka)
    implementation(libs.kafka.clients)

    testImplementation(kotlin("test"))
}
