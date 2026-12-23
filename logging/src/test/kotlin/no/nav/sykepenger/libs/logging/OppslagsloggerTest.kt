package no.nav.sykepenger.libs.logging

import no.nav.sykepenger.libs.testing.testdata.lagIdentitetsnummer
import java.time.Instant
import kotlin.test.Test
import kotlin.test.assertEquals

class OppslagsloggerTest {
    private val duid = lagIdentitetsnummer()

    @Test
    fun `bygger CEF-linja med fast vendor, headeren og extension-feltene`() {
        val linje =
            Oppslagslogger(deviceProduct = "Spøkelse", name = "personoppslag").cefLinje(
                eventClassId = "audit:access",
                severity = Oppslagslogger.Severity.INFO,
                end = Instant.ofEpochMilli(1797937201123),
                suid = "X123456",
                duid = duid,
                ekstra = emptyList(),
            )

        assertEquals(
            "CEF:0|Vedtaksløsning for sykepenger|Spøkelse|1.0|audit:access|personoppslag|INFO|end=1797937201123 suid=X123456 duid=$duid",
            linje,
        )
    }

    @Test
    fun `utelater duid når personen ikke er kjent`() {
        val linje = lagCefLinje(duid = null)

        assertEquals(
            "CEF:0|Vedtaksløsning for sykepenger|Spanner|1.0|audit:access|Sporingslogg|INFO|end=1797937201123 suid=X123456",
            linje,
        )
    }

    @Test
    fun `legger ekstra felt etter duid i rekkefølgen de er gitt, med WARN som severity`() {
        val linje =
            lagCefLinje(
                severity = Oppslagslogger.Severity.WARN,
                ekstra = listOf("flexString1" to "Deny", "flexString1Label" to "Decision"),
            )

        assertEquals(
            "CEF:0|Vedtaksløsning for sykepenger|Spanner|1.0|audit:access|Sporingslogg|WARN|end=1797937201123 suid=X123456 duid=$duid flexString1=Deny flexString1Label=Decision",
            linje,
        )
    }

    @Test
    fun `escaper backslash, likhetstegn og linjeskift i extension-verdiene`() {
        val linje = lagCefLinje(ekstra = listOf("msg" to "a\\b=c\nd"))

        assertEquals(
            "CEF:0|Vedtaksløsning for sykepenger|Spanner|1.0|audit:access|Sporingslogg|INFO|end=1797937201123 suid=X123456 duid=$duid msg=a\\\\b\\=c\\nd",
            linje,
        )
    }

    @Test
    fun `escaper backslash og loddrett strek i headerfeltene`() {
        val linje = lagCefLinje(deviceProduct = "a|b", name = "c\\d")

        assertEquals(
            "CEF:0|Vedtaksløsning for sykepenger|a\\|b|1.0|audit:access|c\\\\d|INFO|end=1797937201123 suid=X123456 duid=$duid",
            linje,
        )
    }

    private fun lagCefLinje(
        deviceProduct: String = "Spanner",
        name: String = "Sporingslogg",
        severity: Oppslagslogger.Severity = Oppslagslogger.Severity.INFO,
        duid: String? = this.duid,
        ekstra: List<Pair<String, String>> = emptyList(),
    ) = Oppslagslogger(deviceProduct, name).cefLinje(
        eventClassId = "audit:access",
        severity = severity,
        end = Instant.ofEpochMilli(1797937201123),
        suid = "X123456",
        duid = duid,
        ekstra = ekstra,
    )
}
