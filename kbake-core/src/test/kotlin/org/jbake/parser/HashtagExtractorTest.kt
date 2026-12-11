package org.jbake.parser

import io.kotest.core.spec.style.StringSpec
import io.kotest.matchers.shouldBe

class HashtagExtractorTest : StringSpec({

    "extracts Unicode hashtags from visible text and ignores code and URL fragments" {
        val html = """
            <p>#KBake and <a href="/tags/markdown">#Markdown</a>, #ČeskáPošta.</p>
            <p>C# and inline <code>#notATag</code> text.</p>
            <pre><code>#codeBlock</code></pre>
            <p><a href="https://example.test/post#fragment">a linked post</a></p>
            <script>const ignored = "#scriptTag";</script>
        """.trimIndent()

        HashtagExtractor.extract(html) shouldBe listOf("kbake", "markdown", "českápošta")
    }

    "deduplicates hashtags without regard to case" {
        HashtagExtractor.extract("<p>#KBake #kbake #KBAKE</p>") shouldBe listOf("kbake")
    }
})
