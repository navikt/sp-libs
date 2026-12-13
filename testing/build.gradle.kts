plugins {
    id("no.nav.sykepenger.gradle-plugins.kotlin")
    id("no.nav.sykepenger.gradle-plugins.publishing")
}

dependencies {
    api(kotlin("test"))
    api(platform(libs.jackson3.bom))
    api("tools.jackson.module:jackson-module-kotlin")
}
