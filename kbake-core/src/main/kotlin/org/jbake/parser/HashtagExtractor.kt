package org.jbake.parser

import org.jsoup.Jsoup
import java.text.Normalizer
import java.util.Locale

/**
 * Extract hashtag names from rendered document content, excluding code and non-visible script content.
 */
internal object HashtagExtractor {

    private val hashtagPattern = Regex("""(?<![\p{L}\p{M}\p{N}_/:])#([\p{L}\p{M}\p{N}_]+)""")

    fun extract(renderedBody: String): List<String> {
        if (renderedBody.isBlank()) return emptyList()

        val body = Jsoup.parseBodyFragment(renderedBody).body()
        body.select("pre, code, script, style, noscript").remove()

        return hashtagPattern.findAll(body.text())
            .map { match ->
                Normalizer.normalize(match.groupValues[1], Normalizer.Form.NFC)
                    .lowercase(Locale.ROOT)
            }
            .distinct()
            .toList()
    }
}
