plugins {
    id("no.nav.sykepenger.gradle-plugins.kotlin")
    id("no.nav.sykepenger.gradle-plugins.publishing")
}

dependencies {
    api(libs.sp.libs.leader.election)
    api(libs.tbd.libs.rapids.and.rivers.api)
    implementation(libs.sp.libs.logging)

    testImplementation(kotlin("test"))
    testImplementation(testFixtures(libs.sp.libs.postgres))
    testImplementation(libs.sp.libs.testing)
    testImplementation(libs.tbd.libs.rapids.and.rivers.test)
}
