plugins {
    id("no.nav.sykepenger.gradle-plugins.kotlin")
    id("no.nav.sykepenger.gradle-plugins.publishing")
}

dependencies {
    api(libs.tbd.libs.kafka)
    // Appen har RapidsConnection fra sin egen rapids-and-rivers. Med api eller implementation ville klassene ligget dobbelt på classpath.
    compileOnly(libs.tbd.libs.rapids.and.rivers.api)
    implementation(libs.sykepenger.libs.logging)

    testImplementation(kotlin("test"))
    testImplementation(libs.sykepenger.libs.kafka.test)
    testImplementation(libs.tbd.libs.rapids.and.rivers)
}
