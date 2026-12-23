package no.nav.sykepenger.libs.logging

import org.slf4j.LoggerFactory
import org.slf4j.event.Level
import java.time.Instant

/**
 * Sender oppslagslogg i CEF-format til ArcSight gjennom loggeren `oppslagslogg`.
 * Appenderen settes opp med `logback-oppslagslogg.xml`. Se logging/README.md.
 */
class Oppslagslogger(
    private val deviceProduct: String,
    private val name: String,
) {
    enum class Severity(
        internal val level: Level,
    ) {
        INFO(Level.INFO),
        WARN(Level.WARN),
    }

    /** Sender linja til oppslagsloggen og returnerer den. */
    fun logg(
        eventClassId: String,
        suid: String,
        duid: String?,
        vararg ekstra: Pair<String, String>,
        severity: Severity = Severity.INFO,
        end: Instant = Instant.now(),
    ): String {
        val linje = cefLinje(eventClassId, severity, end, suid, duid, ekstra.toList())
        logger
            .atLevel(severity.level)
            .addMarker(NOT_NAV_LOGS_MARKER)
            .addMarker(NOT_TEAM_LOGS_MARKER)
            .log(linje)
        return linje
    }

    private fun cefLinje(
        eventClassId: String,
        severity: Severity,
        end: Instant,
        suid: String,
        duid: String?,
        ekstra: List<Pair<String, String>>,
    ): String {
        val header =
            listOf("Vedtaksløsning for sykepenger", deviceProduct, "1.0", eventClassId, name, severity.name)
                .joinToString("|") { escapeHeaderfelt(it) }
        val extension =
            (listOfNotNull("end" to end.toEpochMilli().toString(), "suid" to suid, duid?.let { "duid" to it }) + ekstra)
                .joinToString(" ") { (nøkkel, verdi) -> "$nøkkel=${escapeExtensionverdi(verdi)}" }
        return "CEF:0|$header|$extension"
    }

    private companion object {
        private val logger = LoggerFactory.getLogger("oppslagslogg")

        private fun escapeHeaderfelt(felt: String) = felt.replace("\\", "\\\\").replace("|", "\\|")

        private fun escapeExtensionverdi(verdi: String) = verdi.replace("\\", "\\\\").replace("=", "\\=").replace("\n", "\\n")
    }
}
