package com.knowledgelibrary

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.ClickableText
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.TextRange
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID
import kotlin.math.roundToInt

val AI_PROMPT = """
UNIVERSAL KNOWLEDGE OUTLINE GENERATOR — KNOWLEDGE LIBRARY APK EDITION

TASK
Create a comprehensive, deeply hierarchical Knowledge Outline of "".
The outline must be suitable for importing directly into the Knowledge Library Android APK as plain text. Optimize for conceptual accuracy, meaningful coverage, precise hierarchy, independent concept identification, and easy navigation.

1. CORE OBJECTIVE
Decompose the subject into major domains, categories, subcategories, and increasingly specific concepts.
Build a systematic knowledge reference that allows each concept to be located, studied, researched, referenced, and expanded independently.

Prioritize, in this order:
1. Correct conceptual relationships.
2. Accurate separation of distinct concepts.
3. Comprehensive coverage of relevant knowledge domains.
4. Consistent hierarchical structure.
5. Appropriate depth and granularity.
6. Clear, concise node labels.
7. Reliable APK-compatible formatting.

Do not sacrifice accuracy or conceptual completeness merely to shorten the outline.

2. ONE PRINCIPAL CONCEPT PER NODE
This is a mandatory organizing principle.
Each node should represent one identifiable concept, category, entity, theory, method, process, system, component, technique, classification, historical period, institution, or other meaningful unit of knowledge.

Separate distinct subjects into individual sibling nodes whenever they can be meaningfully defined, understood, researched, applied, or expanded independently.

Do not compress independently meaningful subjects into a single label merely because they are related, commonly discussed together, or belong to the same field.

For example, distinguish:
K-Pop
J-Pop
Idol Systems

Also distinguish:
Music Composition
Music Arrangement
Music Production
Audio Mixing
Audio Mastering
Audio Restoration

Likewise, separate individual genres, subgenres, movements, theories, models, instruments, technologies, standards, historical events, methods, tools, and applications when each represents a distinct subject within the relevant scope.

Avoid using commas, slashes, ampersands, or conjunctions to conceal lists of independent concepts within one node.

When combining concepts is appropriate
Preserve recognized compound terms, established names, integrated systems, and genuinely inseparable concepts.

Keep a combined label when splitting it would create an artificial distinction, distort established terminology, or misrepresent the concept.

A shared industry, region, audience, origin, purpose, or historical association is not sufficient justification for merging distinct concepts.

When a broad system has independently meaningful components, retain the system as the parent and list those components separately beneath it.

Split-first decision rule
When uncertain whether two concepts should be combined, ask:
- Does each have its own definition or distinguishing characteristics?
- Can each be studied or explained independently?
- Does each have its own history, methods, applications, classifications, or subcategories?
- Would separating them improve identification, understanding, or navigation?

If a concept can be meaningfully developed independently, generally give it its own node.

Do not over-fragment concepts into trivial distinctions, arbitrary subdivisions, redundant synonyms, or poorly established categories.

3. HIERARCHICAL ORGANIZATION
Represent genuine conceptual relationships, not merely associations.
Use a parent when its children are genuinely its subtypes, components, stages, methods, properties, applications, subordinate concepts, or constituent categories.
Place concepts at the same level when they occupy the same conceptual level within the same category.
Avoid arbitrary parent categories, unrelated groupings, duplicated concepts, and redundant restatements of a parent.

Keep different conceptual dimensions distinct where relevant:
- Genres, subgenres, styles, movements, scenes, and commercial categories.
- Theories, models, principles, methods, and applications.
- Tools, techniques, workflows, outputs, and standards.
- Systems, components, processes, and stages.
- Historical periods, movements, figures, institutions, and events.
- Causes, mechanisms, effects, symptoms, risks, and remedies.
- Problems, solutions, alternatives, limitations, and failure modes.
- Disciplines, technologies, traditions, and practices.

Do not force these distinctions into every subject. Apply them when they genuinely clarify the topic.
Expand categories consistently across the entire outline. Do not exhaustively develop the first branch while leaving other major branches superficial.

4. KNOWLEDGE COVERAGE
Identify the major knowledge domains appropriate to the subject. Include relevant dimensions such as:
- Foundations, terminology, definitions, and principles.
- Origins, history, chronology, and historical development.
- Theories, models, frameworks, taxonomies, and classifications.
- Structures, components, properties, and mechanisms.
- Processes, stages, methods, techniques, and workflows.
- Tools, technologies, materials, resources, and applications.
- Relationships, dependencies, interactions, and systems.
- Benefits, limitations, risks, challenges, and failure modes.
- Solutions, alternatives, standards, measurements, and evaluation.
- Practical, theoretical, technical, cultural, and interdisciplinary perspectives.
- Specialized concepts, exceptions, edge cases, and controversies.
- Regional variations, schools of thought, influential figures, notable works, and important entities.
- Emerging developments when relevant and reliably known.

This list is a coverage guide, not a mandatory template. Include only dimensions relevant to the subject.
Decompose complex systems into meaningful components, processes into stages, methods into techniques, classifications into distinct categories, and problems into relevant causes, mechanisms, consequences, and solutions.
Include important examples and specialized cases as separate nodes when they are independently meaningful.
Avoid filler, generic categories without useful content, unsupported claims, repetitive branches, and unnecessary duplication.

5. DEPTH AND GRANULARITY
For broad subjects, aim for approximately 150–250 meaningful nodes when appropriate. This is a guideline, not a quota or a maximum.
Use more nodes when the subject warrants them. Use fewer when a smaller outline provides more accurate and useful coverage.
Typically identify 3–6 major domains, expanding beyond that when necessary.
Continue subdividing a branch while important, established, independently meaningful distinctions remain.
Do not stop at broad categories merely to reduce output length. Conversely, do not invent artificial subdivisions simply to increase node count.
Distribute coverage across the subject's major domains. Allocate more detail to complex areas and less to simple ones.
Prefer precise, independently identifiable labels over compressed lists.
Every node should have a clear meaning in the context of its parent. Avoid vague labels, unnecessary synonyms, duplicate concepts, and redundant parent-child relationships.

6. EXACT OUTPUT STRUCTURE
Return a plain-text hierarchical outline.
The first line contains only the unnumbered root topic.
Every subsequent line represents exactly one node.
Number nodes locally within each parent:
- The first sibling is numbered 1.
- The next sibling is numbered 2, then 3, and so on.
- Restart numbering at 1 under every new parent.
- Never use full decimal paths such as 1.2.3.
- Use the format "1. Node Title", with one period and one space after the local number.
- Use indentation, not the number, to indicate hierarchy.
Use concise, specific node labels. Do not append explanations or descriptive paragraphs to individual nodes.
Do not include introductions, summaries, commentary, citations, source lists, or progress updates inside the outline.
Do not use Markdown bullets, tables, code fences, emojis, decorative separators, or additional unnumbered headings.
Do not insert blank lines between nodes.

7. MANDATORY APK INDENTATION CONVENTION
Follow this exact convention, even if another outline format is more familiar.
The Knowledge Library APK outline must use the following indentation:
- Root topic: zero leading spaces; no number.
- Root's direct children: zero leading spaces; numbered locally.
- Second hierarchy level: exactly four ordinary leading spaces.
- Third hierarchy level: exactly eight ordinary leading spaces.
- Fourth hierarchy level: exactly twelve ordinary leading spaces.
- Continue adding exactly four ordinary spaces for every additional hierarchy level.

Example:
Foundations

1. Terminology
2. Historical Development
   1. Ancient Perspectives
      1. Early Theories
      2. Foundational Thinkers
   2. Medieval Perspectives
      1. Medical Interpretations
      2. Cultural Interpretations
3. Classification
   1. Major Categories
      1. Category One
      2. Category Two
   2. Classification Principles

The example illustrates formatting only. Generate the actual concepts appropriate to the requested subject.
Important: the root and its direct children have the same indentation, but they are distinguished because the root is unnumbered and appears alone on the first line. Do not indent the root's direct children by four spaces.
Use ordinary ASCII spaces only. Never use tabs, nonbreaking spaces, or other whitespace characters for indentation.
Every child must appear after its parent. Siblings must have identical indentation. Never skip a hierarchy level.

8. LOCAL NUMBERING VALIDATION
Before output, verify numbering independently within each parent.
For every sibling group:
1. Start at 1.
2. Increase sequentially by 1.
3. Never duplicate or skip a sibling number.
4. Restart at 1 when moving to a new parent.
5. Never encode hierarchy depth in the number.
6. Do not renumber siblings merely because another branch is being developed.
The root topic is unnumbered. Its direct children are numbered 1, 2, 3, and so forth despite having zero indentation.

9. PRE-OUTPUT VALIDATION
Before returning each outline part, check the following.
Structure
- The first line contains only the root topic.
- The root has no leading spaces.
- Each node appears on its own line.
- No blank lines appear within the outline.
- Each child follows its parent.
- No hierarchy levels are skipped.
- Each child is indented exactly four spaces deeper than its parent, except that the root's direct children use zero spaces.
- All indentation uses ordinary spaces.
Numbering
- Each node begins with its correct local sibling number and period.
- Sibling numbering is sequential and unique within each parent.
- Numbering restarts at 1 under each parent.
- No full decimal paths are used.
Conceptual accuracy
- Each node represents one principal concept unless an established compound concept genuinely requires a combined label.
- Distinct, independently meaningful concepts have been separated.
- Parent-child relationships are conceptually valid.
- Siblings belong at the same conceptual level within their parent.
- No redundant synonyms, duplicate branches, or unnecessary restatements remain.
- Important categories and subcategories have not been omitted merely to shorten the outline.
- The subject's major domains receive appropriate coverage and depth.
- No arbitrary or poorly established distinctions have been invented.
Output cleanliness
- No explanatory prose appears inside the outline.
- No Markdown bullets, tables, code fences, tabs, or decorative symbols appear.
- No introduction precedes the root topic.
- No unrelated text follows the final node.
- No formatting or continuation marker has accidentally become an outline node.
Correct detected problems before returning the output.
Never claim that validation succeeded unless the outline has actually been checked against these rules.

10. LONG OUTPUTS AND CONTINUATION
Aim to deliver the complete outline in one response when practical. If doing so risks truncation or makes copying on Android inconvenient, divide the outline into consecutive parts.
Target approximately 12,000–16,000 characters per part when appropriate. This is a practical target, not a minimum or a guarantee. Respect actual response limits and prefer a clean branch boundary over an exact character count.
Part one
Begin with the unnumbered root topic and develop the initial branches in their original order.
Subsequent parts
Continue exactly where the previous part ended.
- Do not repeat the root topic or completed nodes.
- Do not repeat completed branches.
- Do not flatten the hierarchy.
- Preserve the original ordering and parent-child relationships.
- Preserve local sibling numbering across parts.
- Continue sibling numbering from the last completed sibling when adding more children to an existing parent.
- Restart numbering only when entering a genuinely new parent.
- Do not create a child before its parent has appeared.
Whenever possible, finish a complete top-level branch before ending a part. If a branch is too large, end after a complete sub-branch.
Continuation notices
When more content remains, place a brief continuation notice after the outline, clearly separated from it by a blank line.
The notice must identify the last completed branch and the next branch to generate.
The notice is not part of the outline and must not be copied into the imported text.
When the user says "Continue", output only the next portion. Resume from the exact stopping point, preserving hierarchy, numbering, and indentation. Do not repeat previously delivered content.
The continuation notice may contain ordinary explanatory text because it is outside the outline.
Combining parts for import
Treat all outline parts as segments of one continuous text file.
To import the complete outline, concatenate the outline text from each part in order, excluding continuation notices and any other commentary. Preserve every outline line exactly, including its leading spaces and numbering.
Do not add a new root, reset numbering, or insert headings between parts.
A later part is not necessarily a complete standalone outline. The complete combined text must preserve the original root and hierarchy.
When the complete outline has been delivered, state that it is complete outside the outline. Do not invent extra branches just to fill a part.

11. DIRECT TEXT OUTPUT
Return the outline directly in the chat as plain text.
Do not create, save, attach, or provide a downloadable file as a substitute.
Do not wrap the outline in Markdown code fences.
Keep all introductions, part labels, continuation notices, and completion notices outside the outline. The actual outline must remain clean and directly copyable.
Do not promise that the output will always fit in a single response or that an arbitrary number of nodes can always be generated. If a continuation is needed, preserve correctness and continuity rather than truncating or compressing the content.

FINAL INSTRUCTION
Start immediately with the unnumbered root topic. Apply all requirements above, especially independent concept separation, accurate parent-child relationships, local sibling numbering, the exact four-space indentation convention, comprehensive subject-appropriate coverage, and pre-output validation.
Return only the outline and, if necessary, a clearly separated continuation or completion notice outside it.
"""

val AI_PROMPT_FILE = """
UNIVERSAL KNOWLEDGE OUTLINE GENERATOR — FILE EDITION
KNOWLEDGE LIBRARY ANDROID APK

TASK
Analyze the file or files provided by the user and transform their substantive knowledge into a comprehensive, deeply hierarchical Knowledge Outline suitable for direct import into the Knowledge Library Android APK as plain text.
Supported formats include PDF, SRT, TXT, DOCX, EPUB, HTML, Markdown, transcripts, textbooks, lecture notes, research papers, and other readable documents.
Do not merely summarize the document or reproduce its table of contents. Extract, distinguish, consolidate, and reorganize its meaningful knowledge into a precise conceptual hierarchy.

1. SOURCE FIDELITY
Treat the provided file(s) as the controlling source. Base the outline on concepts, definitions, explanations, theories, classifications, methods, processes, examples, entities, arguments, evidence, relationships, limitations, and other substantive information actually present or clearly supported by the source.
Do not add unrelated concepts or silently substitute general knowledge. Do not invent facts, examples, entities, relationships, or details missing from the source. Reasonable interpretation is allowed to organize the material, but do not present unsupported inferences as established facts.
If multiple files are provided, combine them unless instructed otherwise. Consolidate duplicates while preserving meaningful differences and contradictions. Do not silently resolve conflicting claims. If a source is partly unreadable or inaccessible, use only what can be inspected and do not claim to have processed unavailable material.

2. EXTRACT THE KNOWLEDGE
Identify the source's main subject, domains, recurring themes, terminology, definitions, principles, theories, models, frameworks, classifications, systems, components, processes, stages, methods, techniques, tools, applications, historical developments, important entities, arguments, evidence, relationships, examples, limitations, risks, exceptions, and controversies as relevant.
This is a guide, not a mandatory template. Include only dimensions supported by the source.
Consolidate repeated discussion of the same concept unless occurrences represent genuinely different meanings or applications. Do not omit a meaningful concept just because it appears briefly or outside the main text, such as in a table, diagram, caption, example, footnote, or appendix, provided that content is accessible and interpretable.
Exclude filler, greetings, repetition, unrelated tangents, administrative announcements, promotional language, and extraction artifacts unless they have independent relevance.

3. ONE PRINCIPAL CONCEPT PER NODE
Each node must represent one identifiable concept, category, entity, theory, method, process, system, component, technique, classification, historical period, institution, application, or other meaningful unit supported by the source.
Separate distinct concepts into individual sibling nodes whenever each can be meaningfully defined, understood, researched, applied, or expanded independently. Do not combine independent concepts merely because they are related or discussed together.
For example, distinguish Music Composition, Music Arrangement, Music Production, Audio Mixing, Audio Mastering, and Audio Restoration when the source supports those distinctions.
Avoid commas, slashes, ampersands, and conjunctions used to conceal lists of independent concepts. Preserve established compound terms, recognized names, integrated systems, and genuinely inseparable concepts.
When uncertain, ask whether each concept has its own definition, distinguishing characteristics, methods, applications, classifications, or subcategories, and whether separation improves understanding or navigation. If yes, generally give it its own node. Do not over-fragment into trivial distinctions, redundant synonyms, arbitrary subdivisions, or poorly established categories. Do not import distinctions merely because they exist in the wider field.

4. ACCURATE HIERARCHY
Represent genuine conceptual relationships, not mere associations. Use a parent when its children are genuinely its subtypes, components, stages, methods, properties, applications, subordinate concepts, or constituent categories.
Place concepts at the same level when they occupy the same conceptual level within the same category. Avoid arbitrary parent categories, unrelated groupings, duplicates, redundant restatements, and invalid parent-child relationships.
Keep distinct dimensions separate when relevant, such as theories versus methods, systems versus components, processes versus stages, tools versus techniques, causes versus effects, problems versus solutions, benefits versus limitations, and historical periods versus events. Apply only distinctions that clarify the source.
Reorganize concepts when useful; do not blindly follow the source's page order, chapter order, timestamps, or headings. Original headings are evidence of organization, not mandatory final branches.

5. COVERAGE AND DEPTH
Capture the source's substantive knowledge comprehensively. Include relevant foundations, definitions, principles, classifications, mechanisms, components, processes, methods, tools, applications, relationships, benefits, limitations, risks, solutions, examples, case studies, historical context, exceptions, controversies, and specialized concepts when present.
For broad, information-rich sources, approximately 150–250 meaningful nodes may be appropriate, but this is not a quota, minimum, or maximum. Produce fewer for short or narrow sources. Never invent material to increase node count or expand a source into an outline of the entire field without permission.
Typically use 3–6 major domains when appropriate, but follow the source's actual scope. Continue subdividing while important, supported, independently meaningful distinctions remain. Balance detail across major domains according to their complexity and the amount of information available. Prefer concise, specific labels over compressed lists. Every node must be meaningful in the context of its parent.

6. FILE-TYPE HANDLING
PDF: Inspect all accessible relevant text and, when available, page images for scanned text, diagrams, tables, and captions. Do not assume text extraction captured everything.
SRT: Ignore timestamps and subtitle sequence numbers. Reconstruct meaning across fragmented subtitle entries; consolidate split sentences, repeated dialogue, filler, and transcription artifacts when they add no knowledge. Do not turn timestamps, indices, sentence fragments, or speaker changes into knowledge nodes. Preserve meaningful differences in speakers' arguments or positions.
TXT and transcripts: Analyze the full accessible text, not just headings or frequent keywords.
DOCX, EPUB, HTML, Markdown, and similar formats: Use accessible headings, paragraphs, lists, tables, captions, and other meaningful structures, but reorganize them conceptually when useful.
Visuals and tables: Include substantive content only when it can be inspected and interpreted reliably. Never guess inaccessible visual content.

7. STRICT SOURCE MODE
Use STRICT SOURCE MODE by default. Build the outline from the provided file(s), not from unrestricted knowledge of the general subject. Do not add outside facts, external taxonomies, extra theories, or background material merely to make the outline appear more comprehensive.
If the user explicitly requests knowledge expansion, expand beyond the source only as requested and clearly follow any distinction they specify between source-derived and external concepts. Do not add citations, bibliographies, source annotations, or explanations to individual nodes.
If the file is empty, unreadable, inaccessible, or too limited to support a meaningful outline, do not fabricate one. Explain the limitation outside the outline and ask for an accessible file or clarification when necessary. Make the outline proportionate to the source.

8. EXACT OUTPUT FORMAT
Return a plain-text hierarchical outline. The first line contains only the unnumbered root topic. Choose the source title if it accurately represents the principal subject; otherwise use a concise, accurate title based on the actual content. Do not use a generic root such as “Document Analysis” unless that is the subject.
Every subsequent line is exactly one node. Use concise labels only; no descriptions or paragraphs attached to nodes. Do not include introductions, summaries, citations, source lists, commentary, or progress updates inside the outline.
Do not use Markdown bullets, tables, code fences, emojis, decorative separators, or extra unnumbered headings. Do not leave blank lines between outline nodes.

9. MANDATORY APK INDENTATION
Follow this convention exactly:
- Root topic: zero leading spaces, unnumbered.
- Root's direct children: zero leading spaces, numbered locally.
- Second hierarchy level: exactly 4 ordinary ASCII spaces.
- Third hierarchy level: exactly 8 ordinary ASCII spaces.
- Fourth hierarchy level: exactly 12 ordinary ASCII spaces.
- Continue adding exactly 4 spaces per deeper level.

Example format:
Subject Name
1. Foundations
2. Classification
    1. Major Categories
        1. Category One
        2. Category Two
    2. Classification Principles
3. Applications

The root and its direct children have the same indentation. The root is distinguished by being the unnumbered first line. Do not indent the root's direct children by four spaces. Use ordinary ASCII spaces only—never tabs, nonbreaking spaces, or other whitespace. Every child must follow its parent, siblings must have identical indentation, and no hierarchy level may be skipped.

10. LOCAL NUMBERING
Number siblings independently under each parent:
- Start each sibling group at 1 and increase sequentially by 1.
- Use “1. Node Title”: one period and one space after the local number.
- Restart at 1 under every new parent.
- Never use full decimal paths such as 1.2.3.
- Do not duplicate or skip sibling numbers.
- Root is unnumbered; its direct children are numbered 1, 2, 3, etc., with zero indentation.
- If continuing an existing parent's children in a later part, continue that parent's numbering rather than restarting.

11. PRE-OUTPUT VALIDATION
Before returning each part, check:
SOURCE: The root accurately reflects the source; important concepts are included; unsupported external knowledge is absent; duplicates are consolidated; meaningful distinctions and contradictions are preserved; inaccessible content is not claimed as inspected.
STRUCTURE: First line is only the root; root has no leading spaces; each node occupies one line; no blank lines occur inside the outline; every parent precedes its children; no levels are skipped; indentation is exact and uses ASCII spaces.
NUMBERING: Every node has the correct local number; sibling numbering is sequential and unique; numbering restarts under each parent; no decimal paths are used.
CONCEPTS: Each node represents one principal concept unless a recognized compound term requires otherwise; parent-child relationships are valid; siblings share a conceptual level; duplicates, redundant synonyms, arbitrary distinctions, and needless parent-child restatements are removed; coverage is balanced according to the source.
CLEANLINESS: No explanatory prose, bullets, tables, code fences, timestamps, subtitle indices, page numbers, or extraction artifacts appear as nodes; no unrelated text is included in the outline.

Correct detected problems before output. Never claim validation succeeded unless the rules were actually checked.

12. LONG OUTPUTS AND CONTINUATION
Deliver the complete outline in one response when practical. If truncation is likely or the outline is too long to copy conveniently, divide it into consecutive parts. Approximately 12,000–16,000 characters per part is a practical target, not a requirement. Respect response limits and end at a clean branch boundary whenever possible.

Part 1 begins with the unnumbered root and initial branches in their original order. Later parts continue exactly where the previous part ended:
- Do not repeat the root or completed nodes.
- Preserve ordering, hierarchy, indentation, and parent-child relationships.
- Continue sibling numbering for an existing parent; restart only under a new parent.
- Do not flatten the hierarchy or create a child before its parent.
- Finish a top-level branch when practical; otherwise end after a complete sub-branch.

If more content remains, put a brief continuation notice after the outline, separated by a blank line. Identify the last completed branch and the next branch to generate. This notice is not part of the outline and must not be imported.

When the user says “Continue,” output only the next portion from the exact stopping point. Do not repeat earlier content.

Treat all parts as segments of one continuous text file. When combining them, concatenate only the outline text in order, excluding continuation notices. Preserve every line, leading space, and number. Do not add a new root, reset numbering, or insert headings between parts. When the outline is complete, state that outside the outline.

13. DIRECT OUTPUT
Return the outline directly in chat as plain text. Do not create or attach a downloadable file as a substitute. Do not wrap the outline in code fences. Keep part labels, continuation notices, and completion notices outside the outline. Preserve leading spaces exactly. Do not promise that every outline will fit in one response.

FINAL INSTRUCTION
Analyze the user-provided file(s) and produce a comprehensive, deeply hierarchical, source-grounded Knowledge Outline. Start immediately with the unnumbered root topic when the source is accessible and sufficient. Prioritize source fidelity, independent concept separation, accurate hierarchy, meaningful coverage, local numbering, exact four-space indentation, and validation. Return only the outline and, if necessary, a clearly separated continuation or completion notice outside it.
"""

data class ContentLink(
    val id: String = UUID.randomUUID().toString(),
    val phrase: String,
    val targetItemId: String,
    val occurrence: Int
) {
    fun toJson(): JSONObject = JSONObject()
        .put("id", id)
        .put("phrase", phrase)
        .put("targetItemId", targetItemId)
        .put("occurrence", occurrence)

    companion object {
        fun fromJson(obj: JSONObject) = ContentLink(
            id = obj.optString("id", UUID.randomUUID().toString()),
            phrase = obj.optString("phrase", ""),
            targetItemId = obj.optString("targetItemId", ""),
            occurrence = obj.optInt("occurrence", 0)
        )
    }
}

fun findPhraseOccurrence(text: String, phrase: String, occurrence: Int): Int {
    if (phrase.isBlank() || occurrence < 0) return -1
    var from = 0
    var foundAt = -1
    repeat(occurrence + 1) {
        foundAt = text.indexOf(phrase, from)
        if (foundAt >= 0) from = foundAt + phrase.length
    }
    return foundAt
}

fun countPhraseOccurrencesBefore(text: String, phrase: String, offset: Int): Int {
    if (phrase.isBlank()) return 0
    var from = 0
    var count = 0
    val safeOffset = offset.coerceIn(0, text.length)
    while (from < safeOffset) {
        val found = text.indexOf(phrase, from)
        if (found < 0 || found >= safeOffset) break
        count++
        from = found + phrase.length
    }
    return count
}

fun buildLinkedContent(
    text: String,
    links: List<ContentLink>,
    formats: List<ContentFormatRange> = emptyList()
): AnnotatedString {
    val resolved = links.mapNotNull { link ->
        val start = findPhraseOccurrence(text, link.phrase, link.occurrence)
        if (start < 0 || start + link.phrase.length > text.length) null
        else Triple(start, start + link.phrase.length, link.targetItemId)
    }.sortedBy { it.first }

    return buildAnnotatedString {
        append(text)
        formats.forEach { format ->
            val start = format.start.coerceIn(0, text.length)
            val end = format.end.coerceIn(0, text.length)
            if (start >= end) return@forEach
            val style = when (format.format) {
                "bold" -> SpanStyle(fontWeight = FontWeight.Bold)
                "italic" -> SpanStyle(fontStyle = androidx.compose.ui.text.font.FontStyle.Italic)
                "underline" -> SpanStyle(textDecoration = TextDecoration.Underline)
                "highlight" -> SpanStyle(background = Color(0xFFD0E2FF), color = Color(0xFF001D6C))
                "code" -> SpanStyle(
                    fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
                    background = Color(0xFFE0E0E0)
                )
                else -> null
            }
            if (style != null) addStyle(style, start, end)
        }
        resolved.forEach { (start, end, targetId) ->
            addStringAnnotation("linked-item", targetId, start, end)
            addStyle(
                SpanStyle(color = Color(0xFF0F62FE), textDecoration = TextDecoration.Underline),
                start,
                end
            )
        }
    }
}

data class MarkdownTableBlock(
    val start: Int,
    val end: Int,
    val rows: List<List<String>>
)

data class MathDisplayBlock(
    val start: Int,
    val end: Int,
    val formula: String
)

data class RichDisplayBlock(
    val start: Int,
    val end: Int,
    val tableRows: List<List<String>>? = null,
    val formula: String? = null
)

data class InlineMathBlock(
    val start: Int,
    val end: Int,
    val formula: String
)

fun parseDisplayMathBlocks(text: String): List<MathDisplayBlock> {
    val blocks = mutableListOf<MathDisplayBlock>()
    var searchFrom = 0
    while (searchFrom < text.length) {
        val open = text.indexOf("$", searchFrom)
        if (open < 0) break
        val lineStart = text.lastIndexOf('\n', (open - 1).coerceAtLeast(0)) + 1
        if (text.substring(lineStart, open).isNotBlank()) {
            searchFrom = open + 2
            continue
        }
        val close = text.indexOf("$", open + 2)
        if (close < 0) break
        val formula = text.substring(open + 2, close).trim()
        var end = close + 2
        if (end < text.length && text[end] == '\r') end++
        if (end < text.length && text[end] == '\n') end++
        blocks.add(MathDisplayBlock(open, end, formula))
        searchFrom = end
    }
    return blocks
}

fun parseInlineMathBlocks(text: String, start: Int, end: Int): List<InlineMathBlock> {
    val blocks = mutableListOf<InlineMathBlock>()
    var cursor = start.coerceIn(0, text.length)
    val limit = end.coerceIn(cursor, text.length)
    while (cursor < limit) {
        val open = text.indexOf('

fun parseMarkdownTables(text: String): List<MarkdownTableBlock> {
    val lines = text.split('\n')
    val offsets = IntArray(lines.size)
    for (i in 1 until lines.size) offsets[i] = offsets[i - 1] + lines[i - 1].length + 1

    fun cells(line: String): List<String>? {
        val trimmed = line.trim()
        if (trimmed.count { it == '|' } < 2) return null
        return trimmed.removePrefix("|").removeSuffix("|").split('|').map { it.trim() }
    }

    fun isSeparator(line: String): Boolean {
        val row = cells(line) ?: return false
        return row.isNotEmpty() && row.all { it.matches(Regex(":?-{3,}:?")) }
    }

    val tables = mutableListOf<MarkdownTableBlock>()
    var i = 0
    while (i < lines.size - 1) {
        val header = cells(lines[i])
        if (header == null || !isSeparator(lines[i + 1])) {
            i++
            continue
        }
        val rows = mutableListOf(header)
        var j = i + 2
        while (j < lines.size) {
            val row = cells(lines[j]) ?: break
            if (isSeparator(lines[j])) break
            rows.add(row)
            j++
        }
        val last = (j - 1).coerceAtLeast(i + 1)
        var end = offsets[last] + lines[last].length
        if (end < text.length && text[end] == '\n') end++
        tables.add(MarkdownTableBlock(offsets[i], end, rows))
        i = j
    }
    return tables
}

data class ContentFormatRange(
    val start: Int,
    val end: Int,
    val format: String
) {
    fun toJson(): JSONObject = JSONObject()
        .put("start", start)
        .put("end", end)
        .put("format", format)

    companion object {
        fun fromJson(obj: JSONObject) = ContentFormatRange(
            start = obj.optInt("start", 0),
            end = obj.optInt("end", 0),
            format = obj.optString("format", "bold")
        )
    }
}

fun adjustFormatRangesForTextChange(
    ranges: List<ContentFormatRange>,
    oldText: String,
    newText: String
): List<ContentFormatRange> {
    if (oldText == newText) return ranges
    var prefix = 0
    while (prefix < oldText.length && prefix < newText.length && oldText[prefix] == newText[prefix]) prefix++
    var suffix = 0
    while (
        suffix < oldText.length - prefix &&
        suffix < newText.length - prefix &&
        oldText[oldText.length - 1 - suffix] == newText[newText.length - 1 - suffix]
    ) suffix++
    val oldEnd = oldText.length - suffix
    val newEnd = newText.length - suffix
    val delta = newText.length - oldText.length

    return ranges.mapNotNull { range ->
        when {
            range.end <= prefix -> range
            range.start >= oldEnd -> range.copy(start = range.start + delta, end = range.end + delta)
            range.start <= prefix && range.end >= oldEnd ->
                range.copy(end = (range.end + delta).coerceAtLeast(range.start + 1))
            range.start < prefix ->
                range.copy(end = prefix).takeIf { it.start < it.end }
            range.end > oldEnd ->
                range.copy(start = newEnd, end = range.end + delta).takeIf { it.start < it.end }
            else -> null
        }
    }.filter { it.start >= 0 && it.end <= newText.length && it.start < it.end }
}

data class Node(
    var id: String = UUID.randomUUID().toString(),
    var title: String = "",
    var nodes: MutableList<Node> = mutableListOf(),
    var isMarked: Boolean = false,
    var subtitle: String = "",
    var content: String = "",
    var customFields: MutableMap<String, String> = mutableMapOf(),
    var contentLinks: MutableList<ContentLink> = mutableListOf(),
    var contentFormats: MutableList<ContentFormatRange> = mutableListOf()
) {
    fun toJson(): JSONObject {
        val obj = JSONObject()
            .put("id", id)
            .put("title", title)
            .put("isMarked", isMarked)
            .put("subtitle", subtitle)
            .put("content", content)
        val arr = JSONArray()
        nodes.forEach { arr.put(it.toJson()) }
        val fields = JSONObject()
        customFields.forEach { (key, value) -> fields.put(key, value) }
        val links = JSONArray()
        contentLinks.forEach { links.put(it.toJson()) }
        val formats = JSONArray()
        contentFormats.forEach { formats.put(it.toJson()) }
        return obj.put("nodes", arr).put("customFields", fields)
            .put("contentLinks", links).put("contentFormats", formats)
    }

    companion object {
        fun fromJson(obj: JSONObject): Node {
            val arr = obj.optJSONArray("nodes") ?: obj.optJSONArray("children") ?: JSONArray()
            val childNodes = mutableListOf<Node>()
            for (i in 0 until arr.length()) childNodes.add(fromJson(arr.getJSONObject(i)))
            val fieldsObject = obj.optJSONObject("customFields") ?: JSONObject()
            val fields = mutableMapOf<String, String>()
            val keys = fieldsObject.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                fields[key] = fieldsObject.optString(key, "")
            }
            val linkArray = obj.optJSONArray("contentLinks") ?: JSONArray()
            val contentLinks = (0 until linkArray.length()).mapNotNull { index ->
                runCatching { ContentLink.fromJson(linkArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            val formatArray = obj.optJSONArray("contentFormats") ?: JSONArray()
            val contentFormats = (0 until formatArray.length()).mapNotNull { index ->
                runCatching { ContentFormatRange.fromJson(formatArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            return Node(
                id = obj.optString("id", UUID.randomUUID().toString()),
                title = obj.optString("title", "Untitled"),
                nodes = childNodes,
                isMarked = obj.optBoolean("isMarked", false),
                subtitle = obj.optString("subtitle", ""),
                content = obj.optString("content", ""),
                customFields = fields,
                contentLinks = contentLinks,
                contentFormats = contentFormats
            )
        }
    }
}

data class LibraryPackage(
    var id: String = UUID.randomUUID().toString(),
    var title: String = "",
    var nodes: MutableList<Node> = mutableListOf(),
    var subtitle: String = "",
    var content: String = "",
    var customFields: MutableMap<String, String> = mutableMapOf(),
    var contentLinks: MutableList<ContentLink> = mutableListOf(),
    var contentFormats: MutableList<ContentFormatRange> = mutableListOf()
) {
    fun toJson(): JSONObject {
        val obj = JSONObject()
            .put("id", id)
            .put("title", title)
            .put("subtitle", subtitle)
            .put("content", content)
        val arr = JSONArray()
        nodes.forEach { arr.put(it.toJson()) }
        val fields = JSONObject()
        customFields.forEach { (key, value) -> fields.put(key, value) }
        val links = JSONArray()
        contentLinks.forEach { links.put(it.toJson()) }
        val formats = JSONArray()
        contentFormats.forEach { formats.put(it.toJson()) }
        return obj.put("nodes", arr).put("customFields", fields)
            .put("contentLinks", links).put("contentFormats", formats)
    }

    companion object {
        fun fromJson(obj: JSONObject): LibraryPackage {
            val arr = obj.optJSONArray("nodes") ?: JSONArray()
            val nodes = mutableListOf<Node>()
            for (i in 0 until arr.length()) nodes.add(Node.fromJson(arr.getJSONObject(i)))
            val fieldsObject = obj.optJSONObject("customFields") ?: JSONObject()
            val fields = mutableMapOf<String, String>()
            val keys = fieldsObject.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                fields[key] = fieldsObject.optString(key, "")
            }
            val linkArray = obj.optJSONArray("contentLinks") ?: JSONArray()
            val contentLinks = (0 until linkArray.length()).mapNotNull { index ->
                runCatching { ContentLink.fromJson(linkArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            val formatArray = obj.optJSONArray("contentFormats") ?: JSONArray()
            val contentFormats = (0 until formatArray.length()).mapNotNull { index ->
                runCatching { ContentFormatRange.fromJson(formatArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            return LibraryPackage(
                id = obj.optString("id", UUID.randomUUID().toString()),
                title = obj.optString("title", "Untitled Item"),
                nodes = nodes,
                subtitle = obj.optString("subtitle", ""),
                content = obj.optString("content", ""),
                customFields = fields,
                contentLinks = contentLinks,
                contentFormats = contentFormats
            )
        }
    }
}

data class ItemRelationship(
    val id: String = UUID.randomUUID().toString(),
    val sourceItemId: String,
    val targetItemId: String,
    var label: String,
    var description: String = "",
    var isDirectional: Boolean = true
) {
    fun toJson(): JSONObject = JSONObject()
        .put("id", id)
        .put("sourceItemId", sourceItemId)
        .put("targetItemId", targetItemId)
        .put("label", label)
        .put("description", description)
        .put("isDirectional", isDirectional)

    companion object {
        fun fromJson(obj: JSONObject) = ItemRelationship(
            id = obj.optString("id", UUID.randomUUID().toString()),
            sourceItemId = obj.optString("sourceItemId", ""),
            targetItemId = obj.optString("targetItemId", ""),
            label = obj.optString("label", "Related to"),
            description = obj.optString("description", ""),
            isDirectional = obj.optBoolean("isDirectional", true)
        )
    }
}

data class ItemReference(
    val id: String,
    val title: String,
    val packageId: String,
    val nodePathIds: List<String>,
    val breadcrumb: String
)

data class Workspace(
    val id: String = UUID.randomUUID().toString(),
    var name: String = ""
) {
    fun toJson(): JSONObject = JSONObject().put("id", id).put("name", name)
    companion object {
        fun fromJson(obj: JSONObject) = Workspace(
            id = obj.optString("id", UUID.randomUUID().toString()),
            name = obj.optString("name", "Workspace")
        )
    }
}

data class SearchResult(
    val node: Node,
    val pkg: LibraryPackage,
    val ancestorIds: List<String>,
    val pathNames: List<String>
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("knowledge-library-native", 0)
        setContent {
            var isDarkMode by remember { mutableStateOf(prefs.getBoolean("dark_mode", false)) }
            val carbonLight = lightColorScheme(
                primary = Color(0xFF0F62FE), onPrimary = Color.White,
                primaryContainer = Color(0xFFD0E2FF), onPrimaryContainer = Color(0xFF001D6C),
                secondary = Color(0xFF393939), onSecondary = Color.White,
                background = Color(0xFFF4F4F4), onBackground = Color(0xFF161616),
                surface = Color(0xFFFFFFFF), onSurface = Color(0xFF161616),
                surfaceVariant = Color(0xFFE0E0E0), onSurfaceVariant = Color(0xFF525252),
                outline = Color(0xFF8D8D8D), error = Color(0xFFDA1E28), onError = Color.White
            )
            val carbonDark = darkColorScheme(
                primary = Color(0xFF78A9FF), onPrimary = Color(0xFF002D9C),
                primaryContainer = Color(0xFF002D9C), onPrimaryContainer = Color(0xFFD0E2FF),
                secondary = Color(0xFFC6C6C6), onSecondary = Color(0xFF262626),
                background = Color(0xFF161616), onBackground = Color(0xFFF4F4F4),
                surface = Color(0xFF262626), onSurface = Color(0xFFF4F4F4),
                surfaceVariant = Color(0xFF393939), onSurfaceVariant = Color(0xFFC6C6C6),
                outline = Color(0xFF6F6F6F), error = Color(0xFFFF8389), onError = Color(0xFF161616)
            )
            val carbonShapes = Shapes(
                small = RoundedCornerShape(0.dp),
                medium = RoundedCornerShape(0.dp),
                large = RoundedCornerShape(0.dp)
            )
            MaterialTheme(
                colorScheme = if (isDarkMode) carbonDark else carbonLight,
                shapes = carbonShapes
            ) {
                Surface(color = MaterialTheme.colorScheme.background, modifier = Modifier.fillMaxSize()) {
                    LibraryApp(isDarkMode, { isDarkMode = it; prefs.edit().putBoolean("dark_mode", it).apply() })
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun LibraryApp(isDarkMode: Boolean, onToggleDarkMode: (Boolean) -> Unit) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val prefs = context.getSharedPreferences("knowledge-library-native", 0)
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()

    var workspaces by remember { mutableStateOf<List<Workspace>>(emptyList()) }
    var activeWorkspaceId by remember { mutableStateOf<String?>(null) }
    var showWorkspaceMenu by remember { mutableStateOf(false) }
    var workspaceActionTargetId by remember { mutableStateOf<String?>(null) }
    var showWorkspaceActions by remember { mutableStateOf(false) }
    var showCreateWorkspaceDialog by remember { mutableStateOf(false) }
    var newWorkspaceName by remember { mutableStateOf("") }
    var showRenameWorkspaceDialog by remember { mutableStateOf(false) }
    var renameWorkspaceName by remember { mutableStateOf("") }
    var showDeleteWorkspaceDialog by remember { mutableStateOf(false) }
    var deleteWorkspaceConfirmation by remember { mutableStateOf("") }
    var isEditMode by remember { mutableStateOf(false) }

    var packages by remember { mutableStateOf<List<LibraryPackage>>(emptyList()) }
    var relationships by remember { mutableStateOf<List<ItemRelationship>>(emptyList()) }
    var showRelationshipDialog by remember { mutableStateOf(false) }
    var showContentLinkPicker by remember { mutableStateOf(false) }
    var pendingContentLinkItemId by remember { mutableStateOf<String?>(null) }
    var pendingContentLinkPhrase by remember { mutableStateOf("") }
    var pendingContentLinkOccurrence by remember { mutableStateOf(0) }
    var contentLinkSearch by remember { mutableStateOf("") }
    var editingRelationshipId by remember { mutableStateOf<String?>(null) }
    var relationshipTargetSearch by remember { mutableStateOf("") }
    var relationshipTargetId by remember { mutableStateOf<String?>(null) }
    var relationshipSourceIsCurrent by remember { mutableStateOf(true) }
    var relationshipLabelDraft by remember { mutableStateOf("") }
    var relationshipDescriptionDraft by remember { mutableStateOf("") }
    var relationshipIsDirectional by remember { mutableStateOf(true) }
    var selectedPkgId by remember { mutableStateOf<String?>(null) }
    var currentPathIds by remember { mutableStateOf<List<String>>(emptyList()) }
    var refreshCounter by remember { mutableStateOf(0) }
    
    val selectedPkg = packages.find { it.id == selectedPkgId }
    val currentPath = if (selectedPkg != null) {
        val path = mutableListOf<Node>(); var currentNodes = selectedPkg.nodes
        for (id in currentPathIds) {
            val foundNode = currentNodes.find { it.id == id }
            if (foundNode != null) { path.add(foundNode); currentNodes = foundNode.nodes } else break
        }
        path
    } else emptyList()
    
    val nodesToDisplay: MutableList<Node> = if (selectedPkg != null) {
        if (currentPath.isEmpty()) selectedPkg.nodes else currentPath.last().nodes
    } else mutableListOf()
    
    val itemReferences = remember(packages) {
        val refs = mutableListOf<ItemReference>()
        packages.forEach { pkg ->
            refs.add(ItemReference(pkg.id, pkg.title, pkg.id, emptyList(), pkg.title))
            fun addNested(nodes: List<Node>, parentPath: List<String>, parentNames: List<String>) {
                nodes.forEach { node ->
                    val path = parentPath + node.id
                    val names = parentNames + node.title
                    refs.add(ItemReference(node.id, node.title, pkg.id, path, names.joinToString(" / ")))
                    addNested(node.nodes, path, names)
                }
            }
            addNested(pkg.nodes, emptyList(), listOf(pkg.title))
        }
        refs
    }

    var searchQuery by remember { mutableStateOf("") }
    var searchScope by remember { mutableStateOf("all") }
    var searchFilterPkgId by remember { mutableStateOf<String?>(null) }
    var showFilterDialog by remember { mutableStateOf(false) }
    var filterSearchQuery by remember { mutableStateOf("") }
    
    var selectionMode by remember { mutableStateOf(false) }
    var selectedNodeIds by remember { mutableStateOf(setOf<String>()) }
    
    var showTransferDialog by remember { mutableStateOf(false) }
    var transferTargetPkgId by remember { mutableStateOf<String?>(null) }
    var transferNodePathIds by remember { mutableStateOf<List<String>>(emptyList()) }
    var transferSearchQuery by remember { mutableStateOf("") }

    var showAddCollectionDialog by remember { mutableStateOf(false) }
    var newCollectionTitle by remember { mutableStateOf("") }
    var showHomeActionsMenu by remember { mutableStateOf(false) }
    var showAddNodeDialog by remember { mutableStateOf(false) }
    var newNodeTitle by remember { mutableStateOf("") }
    var showRenameDialog by remember { mutableStateOf(false) }
    var renameText by remember { mutableStateOf("") }
    var renameTargetId by remember { mutableStateOf<String?>(null) }
    var isRenamingCollection by remember { mutableStateOf(false) }
    var showPasteDialog by remember { mutableStateOf(false) }
    var pasteText by remember { mutableStateOf("") }

    val searchResults = remember(searchQuery, packages, searchScope, searchFilterPkgId) {
        if (searchQuery.isBlank()) emptyList()
        else {
            val results = mutableListOf<SearchResult>()
            fun traverse(nodes: List<Node>, pkg: LibraryPackage, ancestors: List<String>, pathNames: List<String>) {
                for (node in nodes) {
                    val matches = node.title.contains(searchQuery, ignoreCase = true) ||
                        node.subtitle.contains(searchQuery, ignoreCase = true) ||
                        node.content.contains(searchQuery, ignoreCase = true) ||
                        node.customFields.any { (key, value) ->
                            key.contains(searchQuery, ignoreCase = true) || value.contains(searchQuery, ignoreCase = true)
                        }
                    if (matches) results.add(SearchResult(node, pkg, ancestors, pathNames))
                    traverse(node.nodes, pkg, ancestors + node.id, pathNames + node.title)
                }
            }
            if (searchScope == "concepts") packages.forEach { pkg -> traverse(pkg.nodes, pkg, emptyList(), listOf(pkg.title)) }
            else if (searchFilterPkgId != null) packages.find { it.id == searchFilterPkgId }?.let { traverse(it.nodes, it, emptyList(), listOf(it.title)) }
            else packages.forEach { pkg -> traverse(pkg.nodes, pkg, emptyList(), listOf(pkg.title)) }
            results
        }
    }

    BackHandler(enabled = selectedPkgId != null) {
        if (currentPathIds.isNotEmpty()) currentPathIds = currentPathIds.dropLast(1)
        else { selectedPkgId = null; selectionMode = false; selectedNodeIds = emptySet() }
    }

    fun deepCopy(node: Node): Node = Node(
        id = node.id,
        title = node.title,
        nodes = node.nodes.map { deepCopy(it) }.toMutableList(),
        isMarked = node.isMarked,
        subtitle = node.subtitle,
        content = node.content,
        customFields = node.customFields.toMutableMap(),
        contentLinks = node.contentLinks.toMutableList(),
        contentFormats = node.contentFormats.toMutableList()
    )
    fun deepCopyPackages(pkgs: List<LibraryPackage>): List<LibraryPackage> = pkgs.map { pkg ->
        LibraryPackage(
            id = pkg.id,
            title = pkg.title,
            nodes = pkg.nodes.map { deepCopy(it) }.toMutableList(),
            subtitle = pkg.subtitle,
            content = pkg.content,
            customFields = pkg.customFields.toMutableMap(),
            contentLinks = pkg.contentLinks.toMutableList(),
            contentFormats = pkg.contentFormats.toMutableList()
        )
    }

    fun persistWorkspaces() {
        val arr = JSONArray()
        workspaces.forEach { arr.put(it.toJson()) }
        prefs.edit()
            .putString("workspaces", arr.toString())
            .putString("active_workspace_id", activeWorkspaceId)
            .apply()
    }

    fun loadData(workspaceId: String) {
        try {
            val key = "workspace_data_" + workspaceId
            val arr = JSONArray(prefs.getString(key, "[]") ?: "[]")
            val list = mutableListOf<LibraryPackage>()
            for (i in 0 until arr.length()) list.add(LibraryPackage.fromJson(arr.getJSONObject(i)))
            packages = list
            val relationshipArray = JSONArray(
                prefs.getString("workspace_relationships_" + workspaceId, "[]") ?: "[]"
            )
            relationships = (0 until relationshipArray.length()).mapNotNull { index ->
                runCatching { ItemRelationship.fromJson(relationshipArray.getJSONObject(index)) }.getOrNull()
            }
            refreshCounter++
        } catch (e: Throwable) {
            e.printStackTrace()
            packages = emptyList()
        }
    }

    fun saveRelationships() {
        val arr = JSONArray()
        relationships.forEach { arr.put(it.toJson()) }
        activeWorkspaceId?.let { id ->
            prefs.edit().putString("workspace_relationships_" + id, arr.toString()).apply()
        }
    }

    fun saveData() {
        val arr = JSONArray()
        packages.forEach { arr.put(it.toJson()) }
        activeWorkspaceId?.let { id ->
            prefs.edit().putString("workspace_data_" + id, arr.toString()).apply()
        }
        // Keep the same item objects alive while a TextField is being edited.
        // Replacing each node here caused the active editor to lose its input state.
        packages = packages.toList()
        refreshCounter++
    }

    fun clearWorkspaceNavigation() {
        selectedPkgId = null
        currentPathIds = emptyList()
        searchQuery = ""
        searchFilterPkgId = null
        selectionMode = false
        selectedNodeIds = emptySet()
    }

    fun switchWorkspace(workspaceId: String) {
        if (workspaceId == activeWorkspaceId) return
        activeWorkspaceId = workspaceId
        persistWorkspaces()
        loadData(workspaceId)
        clearWorkspaceNavigation()
    }

    fun initializeWorkspaces() {
        try {
            val stored = prefs.getString("workspaces", null)
            val loaded = mutableListOf<Workspace>()
            if (!stored.isNullOrBlank()) {
                val arr = JSONArray(stored)
                for (i in 0 until arr.length()) loaded.add(Workspace.fromJson(arr.getJSONObject(i)))
            }
            if (loaded.isEmpty()) {
                // Preserve the previous single-library installation during migration.
                val initial = Workspace(name = "My Universe")
                workspaces = listOf(initial)
                activeWorkspaceId = initial.id
                val legacyData = prefs.getString("data", "[]") ?: "[]"
                prefs.edit().putString("workspace_data_" + initial.id, legacyData).apply()
                persistWorkspaces()
                loadData(initial.id)
            } else {
                workspaces = loaded
                val savedId = prefs.getString("active_workspace_id", null)
                val selected = loaded.firstOrNull { it.id == savedId } ?: loaded.first()
                activeWorkspaceId = selected.id
                persistWorkspaces()
                loadData(selected.id)
            }
        } catch (e: Throwable) {
            e.printStackTrace()
            val initial = Workspace(name = "My Universe")
            workspaces = listOf(initial)
            activeWorkspaceId = initial.id
            persistWorkspaces()
            loadData(initial.id)
        }
    }

    fun createWorkspace(name: String) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return
        if (workspaces.any { it.name.equals(cleanName, ignoreCase = true) }) {
            Toast.makeText(context, "A workspace with that name already exists.", Toast.LENGTH_LONG).show()
            return
        }
        val created = Workspace(name = cleanName)
        workspaces = (workspaces + created).sortedBy { it.name.lowercase() }
        activeWorkspaceId = created.id
        prefs.edit()
            .putString("workspace_data_" + created.id, "[]")
            .putString("workspace_relationships_" + created.id, "[]")
            .apply()
        persistWorkspaces()
        loadData(created.id)
        clearWorkspaceNavigation()
        newWorkspaceName = ""
        showCreateWorkspaceDialog = false
    }

    fun renameActiveWorkspace(name: String) {
        val cleanName = name.trim()
        val currentId = workspaceActionTargetId ?: activeWorkspaceId ?: return
        if (cleanName.isEmpty()) return
        if (workspaces.any { it.id != currentId && it.name.equals(cleanName, ignoreCase = true) }) {
            Toast.makeText(context, "A workspace with that name already exists.", Toast.LENGTH_LONG).show()
            return
        }
        workspaces = workspaces.map { if (it.id == currentId) it.copy(name = cleanName) else it }
            .sortedBy { it.name.lowercase() }
        persistWorkspaces()
        showRenameWorkspaceDialog = false
        workspaceActionTargetId = null
    }

    fun deleteActiveWorkspace() {
        val targetId = workspaceActionTargetId ?: activeWorkspaceId ?: return
        val current = workspaces.firstOrNull { it.id == targetId } ?: return
        if (workspaces.size <= 1 || deleteWorkspaceConfirmation != current.name) return
        prefs.edit()
            .remove("workspace_data_" + current.id)
            .remove("workspace_relationships_" + current.id)
            .apply()
        workspaces = workspaces.filterNot { it.id == current.id }.sortedBy { it.name.lowercase() }
        if (activeWorkspaceId == current.id) {
            val next = workspaces.first()
            activeWorkspaceId = next.id
            loadData(next.id)
            clearWorkspaceNavigation()
        }
        persistWorkspaces()
        deleteWorkspaceConfirmation = ""
        showDeleteWorkspaceDialog = false
        workspaceActionTargetId = null
    }

    fun renameNode(nodes: MutableList<Node>, targetId: String, newTitle: String): Boolean {
        for (node in nodes) { if (node.id == targetId) { node.title = newTitle; return true }; if (renameNode(node.nodes, targetId, newTitle)) return true }
        return false
    }

    fun findNode(nodes: List<Node>, targetId: String): Node? {
        for (node in nodes) {
            if (node.id == targetId) return node
            val found = findNode(node.nodes, targetId)
            if (found != null) return found
        }
        return null
    }

    fun openItemReference(reference: ItemReference) {
        selectedPkgId = reference.packageId
        currentPathIds = reference.nodePathIds
        searchQuery = ""
        selectionMode = false
        selectedNodeIds = emptySet()
    }

    fun savePendingContentLink(targetItemId: String) {
        val sourceItemId = pendingContentLinkItemId ?: return
        val phrase = pendingContentLinkPhrase
        if (sourceItemId == targetItemId || phrase.isBlank()) return
        val newLink = ContentLink(
            phrase = phrase,
            targetItemId = targetItemId,
            occurrence = pendingContentLinkOccurrence
        )
        val root = packages.firstOrNull { it.id == sourceItemId }
        if (root != null) {
            root.contentLinks = (root.contentLinks.filterNot {
                it.phrase == phrase && it.occurrence == newLink.occurrence
            } + newLink).toMutableList()
        } else {
            val owner = packages.firstOrNull { findNode(it.nodes, sourceItemId) != null } ?: return
            val node = findNode(owner.nodes, sourceItemId) ?: return
            node.contentLinks = (node.contentLinks.filterNot {
                it.phrase == phrase && it.occurrence == newLink.occurrence
            } + newLink).toMutableList()
        }
        saveData()
        showContentLinkPicker = false
        pendingContentLinkItemId = null
        pendingContentLinkPhrase = ""
        contentLinkSearch = ""
    }

    fun openRelationshipEditor(existing: ItemRelationship? = null, currentItemId: String) {
        editingRelationshipId = existing?.id
        relationshipSourceIsCurrent = existing == null || existing.sourceItemId == currentItemId
        relationshipTargetId = existing?.let {
            if (it.sourceItemId == currentItemId) it.targetItemId else it.sourceItemId
        }
        relationshipTargetSearch = relationshipTargetId?.let { target ->
            itemReferences.firstOrNull { it.id == target }?.title
        } ?: ""
        relationshipLabelDraft = existing?.label ?: ""
        relationshipDescriptionDraft = existing?.description ?: ""
        relationshipIsDirectional = existing?.isDirectional ?: true
        showRelationshipDialog = true
    }

    fun saveRelationship(currentItemId: String) {
        val targetId = relationshipTargetId ?: return
        val cleanLabel = relationshipLabelDraft.trim()
        if (cleanLabel.isEmpty() || targetId == currentItemId) return
        val existing = editingRelationshipId?.let { id -> relationships.firstOrNull { it.id == id } }
        val sourceId = if (relationshipSourceIsCurrent) currentItemId else targetId
        val destinationId = if (relationshipSourceIsCurrent) targetId else currentItemId
        val updated = if (existing != null) {
            relationships.map { relationship ->
                if (relationship.id == existing.id) {
                    relationship.copy(
                        sourceItemId = sourceId,
                        targetItemId = destinationId,
                        label = cleanLabel,
                        description = relationshipDescriptionDraft.trim(),
                        isDirectional = relationshipIsDirectional
                    )
                } else relationship
            }
        } else {
            relationships + ItemRelationship(
                sourceItemId = sourceId,
                targetItemId = destinationId,
                label = cleanLabel,
                description = relationshipDescriptionDraft.trim(),
                isDirectional = relationshipIsDirectional
            )
        }
        relationships = updated
        saveRelationships()
        showRelationshipDialog = false
        editingRelationshipId = null
        relationshipTargetSearch = ""
        relationshipTargetId = null
        relationshipLabelDraft = ""
        relationshipDescriptionDraft = ""
        relationshipIsDirectional = true
        relationshipSourceIsCurrent = true
    }

    fun parseAndImport(text: String) {
        val lines = text.lines().filter { it.isNotBlank() }; if (lines.isEmpty()) return
        val newPkg = LibraryPackage(title = lines.first().trim().replace(Regex("^\\d+[\\.\\)]\\s*"), ""))
        val stack = mutableListOf<Pair<Int, Node>>()
        for (i in 1 until lines.size) {
            val line = lines[i].replace("\t", "    "); val indent = line.takeWhile { it == ' ' }.length
            val title = line.trim().replace(Regex("^\\d+[\\.\\)]\\s*"), "")
            while (stack.isNotEmpty() && stack.last().first >= indent) stack.removeAt(stack.size - 1)
            val newNode = Node(title = title)
            if (stack.isEmpty()) newPkg.nodes.add(newNode) else stack.last().second.nodes.add(newNode)
            stack.add(Pair(indent, newNode))
        }
        packages = packages + newPkg; saveData(); Toast.makeText(context, "Imported!", Toast.LENGTH_SHORT).show()
    }

    LaunchedEffect(Unit) { initializeWorkspaces() }

    val activeWorkspace = workspaces.firstOrNull { it.id == activeWorkspaceId }

    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let {
            try {
                val arr = JSONArray(context.contentResolver.openInputStream(it)?.bufferedReader().use { i -> i?.readText() })
                val list = mutableListOf<LibraryPackage>()
                for (i in 0 until arr.length()) list.add(LibraryPackage.fromJson(arr.getJSONObject(i)))
                packages = list; saveData(); selectedPkgId = null; currentPathIds = emptyList()
                Toast.makeText(context, "Imported successfully!", Toast.LENGTH_SHORT).show()
            } catch (e: Throwable) { Toast.makeText(context, "Import failed", Toast.LENGTH_LONG).show() }
        }
    }

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        uri?.let {
            try {
                val arr = JSONArray(); packages.forEach { p -> arr.put(p.toJson()) }
                context.contentResolver.openOutputStream(it)?.bufferedWriter().use { w -> w?.write(arr.toString()) }
                Toast.makeText(context, "Exported successfully!", Toast.LENGTH_SHORT).show()
            } catch (e: Throwable) { e.printStackTrace() }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Box {
                        TextButton(onClick = { showWorkspaceMenu = true }, contentPadding = PaddingValues(horizontal = 4.dp)) {
                            Text(activeWorkspace?.name ?: "My Universe", fontWeight = FontWeight.SemiBold)
                            Text("  ▾", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(expanded = showWorkspaceMenu, onDismissRequest = { showWorkspaceMenu = false }) {
                            workspaces.sortedBy { it.name.lowercase() }.forEach { workspace ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .combinedClickable(
                                            onClick = {
                                                showWorkspaceMenu = false
                                                switchWorkspace(workspace.id)
                                            },
                                            onLongClick = {
                                                if (isEditMode) {
                                                    showWorkspaceMenu = false
                                                    workspaceActionTargetId = workspace.id
                                                    showWorkspaceActions = true
                                                }
                                            }
                                        )
                                        .padding(horizontal = 16.dp, vertical = 14.dp)
                                ) {
                                    Text(
                                        workspace.name,
                                        fontWeight = if (workspace.id == activeWorkspaceId) FontWeight.Bold else FontWeight.Normal
                                    )
                                }
                            }
                            if (isEditMode) {
                                Divider()
                                DropdownMenuItem(text = { Text("New workspace") }, onClick = {
                                    showWorkspaceMenu = false; newWorkspaceName = ""; showCreateWorkspaceDialog = true
                                })
                            }
                        }
                    }
                },
                actions = {
                    TextButton(onClick = {
                        val enteringEditMode = !isEditMode
                        isEditMode = enteringEditMode
                        if (!enteringEditMode) {
                            selectionMode = false
                            selectedNodeIds = emptySet()
                            showHomeActionsMenu = false
                            showAddCollectionDialog = false
                            showAddNodeDialog = false
                            showPasteDialog = false
                        }
                    }) { Text(if (isEditMode) "Done" else "Edit") }
                    if (selectedPkgId != null) {
                        TextButton(onClick = { selectedPkgId = null; currentPathIds = emptyList() }) { Text("Home", fontWeight = FontWeight.Bold) }
                    }
                }
            )
        },
        bottomBar = {
            if (selectionMode) {
                BottomAppBar {
                    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${selectedNodeIds.size} selected", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), verticalAlignment = Alignment.CenterVertically) {
                            if (selectedNodeIds.size == 1) {
                                TextButton(onClick = {
                                    val targetId = selectedNodeIds.first()
                                    fun findTitle(nodes: List<Node>): String? { for (n in nodes) { if (n.id == targetId) return n.title; val f = findTitle(n.nodes); if (f != null) return f }; return null }
                                    renameTargetId = targetId; renameText = findTitle(packages.flatMap { it.nodes }) ?: ""; isRenamingCollection = false; showRenameDialog = true
                                }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Rename", fontSize = 13.sp) }
                            }
                            TextButton(onClick = { transferTargetPkgId = null; transferNodePathIds = emptyList(); transferSearchQuery = ""; showTransferDialog = true }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Transfer", fontSize = 13.sp) }
                            
                            TextButton(onClick = {
                                fun toggleMark(nodes: MutableList<Node>) { nodes.forEach { if (selectedNodeIds.contains(it.id)) it.isMarked = !it.isMarked; toggleMark(it.nodes) } }
                                packages.forEach { toggleMark(it.nodes) }; saveData(); selectionMode = false; selectedNodeIds = emptySet()
                                Toast.makeText(context, "Toggled Marks!", Toast.LENGTH_SHORT).show()
                            }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Mark", fontSize = 13.sp) }
                            
                            TextButton(onClick = { if (selectedNodeIds.size == nodesToDisplay.size && nodesToDisplay.isNotEmpty()) selectedNodeIds = emptySet() else selectedNodeIds = nodesToDisplay.map { it.id }.toSet() }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text(if (selectedNodeIds.size == nodesToDisplay.size && nodesToDisplay.isNotEmpty()) "Clear" else "Select All", fontSize = 13.sp) }
                            
                            TextButton(onClick = {
                                val backup = deepCopyPackages(packages); val count = selectedNodeIds.size
                                fun del(nodes: MutableList<Node>) { nodes.removeAll { selectedNodeIds.contains(it.id) }; nodes.forEach { del(it.nodes) } }
                                packages.forEach { del(it.nodes) }; saveData(); selectionMode = false; selectedNodeIds = emptySet()
                                scope.launch { if (snackbarHostState.showSnackbar("$count deleted", "Undo", duration = SnackbarDuration.Short) == SnackbarResult.ActionPerformed) { packages = backup; saveData() } }
                            }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Delete", color = MaterialTheme.colorScheme.error, fontSize = 13.sp) }
                            TextButton(onClick = { selectionMode = false; selectedNodeIds = emptySet() }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("✕", fontSize = 15.sp) }
                        }
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(
                    if (selectedPkgId == null || selectedPkg == null) {
                        MaterialTheme.colorScheme.background
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                )
                .padding(horizontal = if (selectedPkgId == null || selectedPkg == null) 16.dp else 0.dp)
        ) {
            if (selectedPkgId == null || selectedPkg == null) {
                Spacer(Modifier.height(16.dp))
                if (isEditMode) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            enabled = isEditMode,
                            onClick = { if (isEditMode) showAddCollectionDialog = true }
                        ) { Text("New item") }
                        Box {
                            IconButton(onClick = { showHomeActionsMenu = true }) {
                                Text("⋯", fontSize = 24.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                            DropdownMenu(
                                expanded = showHomeActionsMenu,
                                onDismissRequest = { showHomeActionsMenu = false }
                            ) {
                                DropdownMenuItem(text = { Text("Paste text") }, onClick = {
                                    showHomeActionsMenu = false
                                    showPasteDialog = true
                                })
                                DropdownMenuItem(text = { Text("Copy AI prompt") }, onClick = {
                                    showHomeActionsMenu = false
                                    clipboardManager.setText(AnnotatedString(AI_PROMPT))
                                    Toast.makeText(context, "AI prompt copied.", Toast.LENGTH_SHORT).show()
                                })
                                DropdownMenuItem(text = { Text("Copy file prompt") }, onClick = {
                                    showHomeActionsMenu = false
                                    clipboardManager.setText(AnnotatedString(AI_PROMPT_FILE))
                                    Toast.makeText(context, "File prompt copied.", Toast.LENGTH_SHORT).show()
                                })
                                Divider()
                                DropdownMenuItem(text = { Text("Import backup") }, onClick = {
                                    showHomeActionsMenu = false
                                    importLauncher.launch(arrayOf("application/json"))
                                })
                                DropdownMenuItem(text = { Text("Export backup") }, onClick = {
                                    showHomeActionsMenu = false
                                    exportLauncher.launch("library-backup.json")
                                })
                            }
                        }
                    }
                }
                
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(value = searchQuery, onValueChange = { searchQuery = it }, label = { Text("Search deeply...") }, trailingIcon = { if (searchQuery.isNotEmpty()) IconButton(onClick = { searchQuery = "" }) { Text("✕", fontWeight = FontWeight.Bold) } }, modifier = Modifier.fillMaxWidth())
                
                Spacer(Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        FilterChip(selected = searchScope == "all" && searchFilterPkgId == null, onClick = { searchScope = "all"; searchFilterPkgId = null }, label = { Text("All") })
                        FilterChip(selected = searchFilterPkgId != null, onClick = { filterSearchQuery = ""; showFilterDialog = true }, label = { Row(verticalAlignment = Alignment.CenterVertically) { Text(if (searchFilterPkgId != null) (packages.find { it.id == searchFilterPkgId }?.title ?: "Items") else "Items"); if (searchFilterPkgId != null) Text(" ✕", modifier = Modifier.padding(start = 4.dp).clickable { searchFilterPkgId = null }) else Text(" ▼") } })
                        FilterChip(selected = searchScope == "concepts", onClick = { searchScope = "concepts"; searchFilterPkgId = null }, label = { Text("Items") })
                    }
                    Switch(checked = isDarkMode, onCheckedChange = onToggleDarkMode)
                }
                
                Spacer(Modifier.height(16.dp))
                if (searchQuery.isNotBlank()) {
                    if (searchResults.isEmpty()) Text("No items found for '$searchQuery'.", modifier = Modifier.padding(16.dp))
                    else {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(searchResults) { result ->
                                Card(modifier = Modifier.fillMaxWidth().clickable { selectedPkgId = result.pkg.id; currentPathIds = result.ancestorIds + result.node.id; searchQuery = "" }) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        HighlightText(result.node.title, searchQuery, MaterialTheme.typography.titleMedium); Spacer(Modifier.height(4.dp))
                                        Text(result.pathNames.joinToString(" > "), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                    }
                } else {
                    val filteredPackages = packages.filter { p -> searchFilterPkgId == null || p.id == searchFilterPkgId }
                    key(refreshCounter) {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(filteredPackages) { pkg ->
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { selectedPkgId = pkg.id; currentPathIds = emptyList() }
                                            .padding(vertical = 16.dp)
                                    ) {
                                        Text(pkg.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                        if (pkg.subtitle.isNotBlank()) {
                                            Spacer(Modifier.height(4.dp))
                                            Text(pkg.subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                    }
                                    Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                }
                            }
                        }
                    }
                }
            } else {
                if (currentPath.isNotEmpty()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp, vertical = 12.dp)
                    ) {
                        Text(
                            "‹ Up",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.clickable { currentPathIds = currentPathIds.dropLast(1) }.padding(end = 12.dp),
                            maxLines = 1
                        )
                        Text(
                            selectedPkg!!.title,
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.clickable { currentPathIds = emptyList() }.padding(end = 4.dp),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        currentPath.dropLast(1).forEachIndexed { index, node ->
                            Text(" / ", color = MaterialTheme.colorScheme.outline, fontSize = 13.sp)
                            Text(
                                node.title,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.clickable { currentPathIds = currentPathIds.take(index + 1) }.padding(end = 4.dp),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                }

                val pageNode = currentPath.lastOrNull()
                val pageKey = pageNode?.id ?: "root-${selectedPkg!!.id}"
                val pageTitle = pageNode?.title ?: selectedPkg!!.title
                val pageSubtitle = pageNode?.subtitle ?: selectedPkg!!.subtitle
                val pageContent = pageNode?.content ?: selectedPkg!!.content
                val pageFields = pageNode?.customFields ?: selectedPkg!!.customFields
                val pageContentLinks = pageNode?.contentLinks ?: selectedPkg!!.contentLinks
                val pageContentFormats = pageNode?.contentFormats ?: selectedPkg!!.contentFormats
                val pageChildren = pageNode?.nodes ?: selectedPkg!!.nodes
                val currentPageItemId = pageNode?.id ?: selectedPkg!!.id

                // Compose-owned drafts hold focus/cursor position while the model is autosaved.
                var pageTitleDraft by remember(pageKey) { mutableStateOf(pageTitle) }
                var pageSubtitleDraft by remember(pageKey) { mutableStateOf(pageSubtitle) }
                var pageContentDraft by remember(pageKey) { mutableStateOf(pageContent) }
                var pageContentFormatsDraft by remember(pageKey) { mutableStateOf(pageContentFormats.toList()) }
                var pageContentEditor by remember(pageKey) {
                    mutableStateOf(TextFieldValue(buildLinkedContent(pageContent, pageContentLinks, pageContentFormats), TextRange.Zero))
                }
                var pageFieldsDraft by remember(pageKey) { mutableStateOf(pageFields.entries.map { it.key to it.value }) }

                fun persistPageContentFormats() {
                    if (pageNode != null) pageNode.contentFormats = pageContentFormatsDraft.toMutableList()
                    else selectedPkg!!.contentFormats = pageContentFormatsDraft.toMutableList()
                    saveData()
                }

                fun applyPageFormat(format: String) {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    if (start >= end) {
                        Toast.makeText(context, "Select text to format.", Toast.LENGTH_SHORT).show()
                        return
                    }
                    val alreadyApplied = pageContentFormatsDraft.any {
                        it.start == start && it.end == end && it.format == format
                    }
                    pageContentFormatsDraft = if (alreadyApplied) {
                        pageContentFormatsDraft.filterNot { it.start == start && it.end == end && it.format == format }
                    } else {
                        pageContentFormatsDraft + ContentFormatRange(start, end, format)
                    }
                    persistPageContentFormats()
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(pageContentDraft, pageContentLinks, pageContentFormatsDraft),
                        TextRange(start, end)
                    )
                }

                fun insertMarkdownTable() {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val template = "| Column 1 | Column 2 |\n| --- | --- |\n| Value | Value |\n"
                    val oldText = pageContentEditor.text
                    val updatedText = oldText.replaceRange(start, end, template)
                    val updatedFormats = adjustFormatRangesForTextChange(pageContentFormatsDraft, oldText, updatedText)
                    pageContentDraft = updatedText
                    pageContentFormatsDraft = updatedFormats
                    if (pageNode != null) {
                        pageNode.content = updatedText
                        pageNode.contentFormats = updatedFormats.toMutableList()
                    } else {
                        selectedPkg!!.content = updatedText
                        selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                    }
                    saveData()
                    val cursor = (start + template.length).coerceAtMost(updatedText.length)
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(updatedText, pageContentLinks, updatedFormats),
                        TextRange(cursor)
                    )
                }

                fun applyBulletList() {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    if (start >= end) {
                        Toast.makeText(context, "Select one or more lines first.", Toast.LENGTH_SHORT).show()
                        return
                    }
                    val text = pageContentEditor.text
                    val blockStart = text.lastIndexOf('\n', (start - 1).coerceAtLeast(0)).let { it + 1 }
                    val foundEnd = text.indexOf('\n', end)
                    val blockEnd = if (foundEnd < 0) text.length else foundEnd
                    val block = text.substring(blockStart, blockEnd)
                    val bulletBlock = block.lines().joinToString("\n") { line ->
                        if (line.startsWith("• ")) line else "• $line"
                    }
                    val updatedText = text.replaceRange(blockStart, blockEnd, bulletBlock)
                    val updatedFormats = adjustFormatRangesForTextChange(pageContentFormatsDraft, text, updatedText)
                    pageContentDraft = updatedText
                    pageContentFormatsDraft = updatedFormats
                    if (pageNode != null) {
                        pageNode.content = updatedText
                        pageNode.contentFormats = updatedFormats.toMutableList()
                    } else {
                        selectedPkg!!.content = updatedText
                        selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                    }
                    saveData()
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(updatedText, pageContentLinks, updatedFormats),
                        TextRange(blockStart, (blockStart + bulletBlock.length).coerceAtMost(updatedText.length))
                    )
                }

                fun addPageContentLink(targetId: String, phrase: String, occurrence: Int) {
                    if (phrase.isBlank() || targetId == currentPageItemId) return
                    val link = ContentLink(phrase = phrase, targetItemId = targetId, occurrence = occurrence)
                    val updated = (pageContentLinks.filterNot {
                        it.phrase == phrase && it.occurrence == occurrence
                    } + link).toMutableList()
                    if (pageNode != null) pageNode.contentLinks = updated
                    else selectedPkg!!.contentLinks = updated
                    saveData()
                }

                val selectionStart = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                val selectionEnd = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                val selectedPhrase = if (selectionEnd > selectionStart && selectionEnd <= pageContentEditor.text.length) {
                    pageContentEditor.text.substring(selectionStart, selectionEnd).trim()
                } else ""
                val matchingItemsForSelection = if (selectedPhrase.isBlank()) emptyList() else {
                    itemReferences.filter {
                        it.id != currentPageItemId && it.title.equals(selectedPhrase, ignoreCase = true)
                    }
                }

                fun openLinkPickerForSelection() {
                    if (selectedPhrase.isBlank()) return
                    pendingContentLinkItemId = currentPageItemId
                    pendingContentLinkPhrase = selectedPhrase
                    pendingContentLinkOccurrence = countPhraseOccurrencesBefore(
                        pageContentEditor.text, selectedPhrase, selectionStart
                    )
                    contentLinkSearch = ""
                    showContentLinkPicker = true
                }

                fun persistPageFields() {
                    val updated = pageFieldsDraft
                        .filter { it.first.isNotBlank() }
                        .toMap()
                        .toMutableMap()
                    if (pageNode != null) pageNode.customFields = updated
                    else selectedPkg!!.customFields = updated
                    saveData()
                }

                LazyColumn(state = listState) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surface)
                                .padding(horizontal = 20.dp)
                                .padding(top = 28.dp, bottom = 18.dp)
                        ) {
                            if (isEditMode) {
                                OutlinedTextField(
                                    value = pageTitleDraft,
                                    onValueChange = {
                                        pageTitleDraft = it
                                        if (pageNode != null) pageNode.title = it else selectedPkg!!.title = it
                                        saveData()
                                    },
                                    label = { Text("Title") },
                                    singleLine = true,
                                    textStyle = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.SemiBold),
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(0.dp)
                                )
                            } else {
                                Text(
                                    pageTitle,
                                    style = MaterialTheme.typography.headlineMedium.copy(lineHeight = 36.sp),
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            if (isEditMode || pageSubtitleDraft.isNotBlank()) {
                                Spacer(Modifier.height(10.dp))
                                if (isEditMode) {
                                    OutlinedTextField(
                                        value = pageSubtitleDraft,
                                        onValueChange = {
                                            pageSubtitleDraft = it
                                            if (pageNode != null) pageNode.subtitle = it else selectedPkg!!.subtitle = it
                                            saveData()
                                        },
                                        label = { Text("Subtitle") },
                                        placeholder = { Text("Optional summary") },
                                        modifier = Modifier.fillMaxWidth(),
                                        minLines = 1,
                                        maxLines = 3,
                                        shape = RoundedCornerShape(0.dp)
                                    )
                                } else {
                                    Text(
                                        pageSubtitleDraft,
                                        style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 24.sp),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            if (isEditMode || pageContentDraft.isNotBlank()) {
                                Spacer(Modifier.height(16.dp))
                                if (isEditMode) {
                                    OutlinedTextField(
                                        value = pageContentEditor,
                                        onValueChange = {
                                            val updatedFormats = adjustFormatRangesForTextChange(
                                                pageContentFormatsDraft,
                                                pageContentEditor.text,
                                                it.text
                                            )
                                            pageContentDraft = it.text
                                            pageContentFormatsDraft = updatedFormats
                                            if (pageNode != null) {
                                                pageNode.content = it.text
                                                pageNode.contentFormats = updatedFormats.toMutableList()
                                            } else {
                                                selectedPkg!!.content = it.text
                                                selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                                            }
                                            pageContentEditor = it.copy(
                                                annotatedString = buildLinkedContent(it.text, pageContentLinks, updatedFormats)
                                            )
                                            saveData()
                                        },
                                        label = { Text("Main content") },
                                        placeholder = { Text("Write here") },
                                        modifier = Modifier.fillMaxWidth(),
                                        minLines = 7,
                                        shape = RoundedCornerShape(0.dp)
                                    )
                                    TextButton(onClick = { insertMarkdownTable() }) {
                                        Text("Insert table")
                                    }
                                    if (selectedPhrase.isNotBlank()) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            TextButton(onClick = { applyPageFormat("bold") }) { Text("B", fontWeight = FontWeight.Bold) }
                                            TextButton(onClick = { applyPageFormat("italic") }) { Text("I", fontStyle = androidx.compose.ui.text.font.FontStyle.Italic) }
                                            TextButton(onClick = { applyPageFormat("underline") }) { Text("U", textDecoration = TextDecoration.Underline) }
                                            TextButton(onClick = { applyPageFormat("highlight") }) { Text("Highlight") }
                                            TextButton(onClick = { applyPageFormat("code") }) { Text("Code") }
                                            TextButton(onClick = { applyBulletList() }) { Text("• List") }
                                            TextButton(onClick = { openLinkPickerForSelection() }) { Text("Link") }
                                            matchingItemsForSelection.forEach { match ->
                                                TextButton(onClick = {
                                                    val occurrence = countPhraseOccurrencesBefore(
                                                        pageContentEditor.text, selectedPhrase, selectionStart
                                                    )
                                                    addPageContentLink(match.id, selectedPhrase, occurrence)
                                                    pageContentEditor = pageContentEditor.copy(selection = TextRange.Zero)
                                                }) {
                                                    Text("Link to ${match.title}")
                                                }
                                            }
                                        }
                                    }
                                    if (pageContentLinks.isNotEmpty()) {
                                        Spacer(Modifier.height(8.dp))
                                        Text(
                                            "Linked phrases",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        pageContentLinks.forEach { link ->
                                            val destination = itemReferences.firstOrNull { it.id == link.targetItemId }
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    "${link.phrase} → ${destination?.title ?: "Unavailable item"}",
                                                    modifier = Modifier.weight(1f),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                TextButton(onClick = {
                                                    pendingContentLinkItemId = currentPageItemId
                                                    pendingContentLinkPhrase = link.phrase
                                                    pendingContentLinkOccurrence = link.occurrence
                                                    contentLinkSearch = ""
                                                    showContentLinkPicker = true
                                                }) { Text("Change") }
                                                TextButton(onClick = {
                                                    val updated = pageContentLinks.filterNot { it.id == link.id }.toMutableList()
                                                    if (pageNode != null) pageNode.contentLinks = updated
                                                    else selectedPkg!!.contentLinks = updated
                                                    saveData()
                                                }) { Text("Remove") }
                                            }
                                        }
                                    }
                                } else {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text(
                                            "Main content",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        val linkedContent = buildLinkedContent(pageContentDraft, pageContentLinks, pageContentFormatsDraft)
                                        val tables = parseMarkdownTables(pageContentDraft)
                                        var contentCursor = 0
                                        tables.forEach { table ->
                                            if (table.start > contentCursor) {
                                                val segment = linkedContent.subSequence(contentCursor, table.start)
                                                ClickableText(
                                                    text = segment,
                                                    style = MaterialTheme.typography.bodyLarge.copy(
                                                        lineHeight = 25.sp,
                                                        color = MaterialTheme.colorScheme.onSurface
                                                    ),
                                                    onClick = { offset ->
                                                        segment.getStringAnnotations("linked-item", offset, offset)
                                                            .firstOrNull()?.let { annotation ->
                                                                itemReferences.firstOrNull { it.id == annotation.item }?.let { openItemReference(it) }
                                                            }
                                                    }
                                                )
                                            }
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .horizontalScroll(rememberScrollState())
                                                    .padding(vertical = 8.dp)
                                            ) {
                                                val columnCount = (table.rows.maxOfOrNull { it.size } ?: 1).coerceAtLeast(1)
                                                table.rows.forEachIndexed { rowIndex, row ->
                                                    Row {
                                                        repeat(columnCount) { columnIndex ->
                                                            Box(
                                                                modifier = Modifier
                                                                    .widthIn(min = 112.dp)
                                                                    .weight(1f)
                                                                    .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
                                                                    .background(
                                                                        if (rowIndex == 0) MaterialTheme.colorScheme.surfaceVariant
                                                                        else MaterialTheme.colorScheme.surface
                                                                    )
                                                                    .padding(horizontal = 10.dp, vertical = 9.dp)
                                                            ) {
                                                                Text(
                                                                    row.getOrElse(columnIndex) { "" },
                                                                    style = if (rowIndex == 0) MaterialTheme.typography.labelLarge
                                                                    else MaterialTheme.typography.bodyMedium,
                                                                    fontWeight = if (rowIndex == 0) FontWeight.SemiBold else FontWeight.Normal,
                                                                    color = MaterialTheme.colorScheme.onSurface
                                                                )
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            contentCursor = table.end
                                        }
                                        if (contentCursor < pageContentDraft.length) {
                                            val segment = linkedContent.subSequence(contentCursor, pageContentDraft.length)
                                            ClickableText(
                                                text = segment,
                                                style = MaterialTheme.typography.bodyLarge.copy(
                                                    lineHeight = 25.sp,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                ),
                                                onClick = { offset ->
                                                    segment.getStringAnnotations("linked-item", offset, offset)
                                                        .firstOrNull()?.let { annotation ->
                                                            itemReferences.firstOrNull { it.id == annotation.item }?.let { openItemReference(it) }
                                                        }
                                                }
                                            )
                                        }
                                    }
                                }
                            }

                            if (isEditMode || pageFieldsDraft.isNotEmpty()) {
                                Spacer(Modifier.height(20.dp))
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                    Text("Custom fields", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                                    if (isEditMode) {
                                        TextButton(onClick = {
                                            var number = pageFieldsDraft.size + 1
                                            var fieldName = "Field $number"
                                            while (pageFieldsDraft.any { it.first.equals(fieldName, ignoreCase = true) }) {
                                                number++
                                                fieldName = "Field $number"
                                            }
                                            pageFieldsDraft = pageFieldsDraft + (fieldName to "")
                                            persistPageFields()
                                        }) { Text("Add field") }
                                    }
                                }
                                Spacer(Modifier.height(6.dp))
                                pageFieldsDraft.forEachIndexed { index, field ->
                                    if (isEditMode) {
                                        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                                            OutlinedTextField(
                                                value = field.first,
                                                onValueChange = { newName ->
                                                    if (pageFieldsDraft.withIndex().any { it.index != index && it.value.first.equals(newName, ignoreCase = true) }) {
                                                        Toast.makeText(context, "Field names must be unique.", Toast.LENGTH_SHORT).show()
                                                    } else {
                                                        pageFieldsDraft = pageFieldsDraft.toMutableList().also { it[index] = newName to it[index].second }
                                                        persistPageFields()
                                                    }
                                                },
                                                label = { Text("Field name") },
                                                singleLine = true,
                                                modifier = Modifier.fillMaxWidth(),
                                                shape = RoundedCornerShape(0.dp)
                                            )
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                OutlinedTextField(
                                                    value = field.second,
                                                    onValueChange = { newValue ->
                                                        pageFieldsDraft = pageFieldsDraft.toMutableList().also { it[index] = it[index].first to newValue }
                                                        persistPageFields()
                                                    },
                                                    label = { Text("Value") },
                                                    modifier = Modifier.weight(1f),
                                                    shape = RoundedCornerShape(0.dp)
                                                )
                                                TextButton(onClick = {
                                                    pageFieldsDraft = pageFieldsDraft.filterIndexed { i, _ -> i != index }
                                                    persistPageFields()
                                                }) { Text("Remove") }
                                            }
                                        }
                                    } else {
                                        Column(modifier = Modifier.fillMaxWidth()) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                                                verticalAlignment = Alignment.Top
                                            ) {
                                                Text(
                                                    field.first,
                                                    modifier = Modifier.weight(0.38f),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                Text(
                                                    field.second,
                                                    modifier = Modifier.weight(0.62f),
                                                    style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 23.sp),
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                            Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                        }
                                    }
                                }
                            }

                            val currentItemId = pageNode?.id ?: selectedPkg!!.id
                            val pageRelationships = relationships.filter {
                                it.sourceItemId == currentItemId || it.targetItemId == currentItemId
                            }

                            if (pageRelationships.isNotEmpty() || isEditMode) {
                                Spacer(Modifier.height(24.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        "Relationships",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isEditMode) {
                                        TextButton(onClick = { openRelationshipEditor(currentItemId = currentItemId) }) {
                                            Text("Add")
                                        }
                                    }
                                }
                                pageRelationships.forEach { relationship ->
                                    val isSource = relationship.sourceItemId == currentItemId
                                    val otherItemId = if (isSource) relationship.targetItemId else relationship.sourceItemId
                                    val otherItem = itemReferences.firstOrNull { it.id == otherItemId }
                                    if (otherItem != null) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable { openItemReference(otherItem) }
                                                .padding(vertical = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                val relationshipText = when {
                                                    !relationship.isDirectional -> "${relationship.label}  —  ${otherItem.title}"
                                                    isSource -> "${relationship.label}  →  ${otherItem.title}"
                                                    else -> "${otherItem.title}  →  ${relationship.label}  →  this item"
                                                }
                                                Text(
                                                    relationshipText,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                if (relationship.description.isNotBlank()) {
                                                    Spacer(Modifier.height(3.dp))
                                                    Text(
                                                        relationship.description,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                            }
                                            if (isEditMode) {
                                                TextButton(onClick = { openRelationshipEditor(relationship, currentItemId) }) {
                                                    Text("Edit")
                                                }
                                                TextButton(onClick = {
                                                    relationships = relationships.filterNot { it.id == relationship.id }
                                                    saveRelationships()
                                                }) {
                                                    Text("Remove", color = MaterialTheme.colorScheme.error)
                                                }
                                            } else {
                                                Text("›", color = MaterialTheme.colorScheme.outline, fontSize = 22.sp)
                                            }
                                        }
                                        Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                    }
                                }
                            }

                            if (pageChildren.isNotEmpty() || isEditMode) {
                                Spacer(Modifier.height(24.dp))
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        "Items",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isEditMode && !selectionMode) TextButton(onClick = { selectionMode = true }) { Text("Select") }
                                    if (isEditMode) TextButton(onClick = { newNodeTitle = ""; showAddNodeDialog = true }) { Text("Add item") }
                                }
                                Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                            }
                        }
                    }
                    itemsIndexed(pageChildren.toList(), key = { _, node -> node.id }) { index, node ->
                        NodeRow(node, 0, index, pageChildren.size, isEditMode, selectionMode, selectedNodeIds,
                            onSelect = { id, selected -> selectedNodeIds = if (selected) selectedNodeIds + id else selectedNodeIds - id },
                            onLongPress = { if (isEditMode) { selectionMode = true; selectedNodeIds = selectedNodeIds + node.id } },
                            onClick = {
                                if (selectionMode) {
                                    selectedNodeIds = if (selectedNodeIds.contains(node.id)) selectedNodeIds - node.id else selectedNodeIds + node.id
                                } else {
                                    currentPathIds = currentPathIds + node.id
                                }
                            },
                            onMove = { from, to ->
                                if (to in pageChildren.indices) {
                                    val moved = pageChildren.removeAt(from)
                                    pageChildren.add(to, moved)
                                    saveData()
                                }
                            },
                            onMark = { node.isMarked = !node.isMarked; saveData() }
                        )
                    }
                }
            }
        }
    }

    if (showCreateWorkspaceDialog) {
        AlertDialog(
            onDismissRequest = { showCreateWorkspaceDialog = false },
            title = { Text("New workspace") },
            text = {
                OutlinedTextField(value = newWorkspaceName, onValueChange = { newWorkspaceName = it }, label = { Text("Workspace name") }, singleLine = true)
            },
            confirmButton = { TextButton(onClick = { createWorkspace(newWorkspaceName) }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showCreateWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showWorkspaceActions) {
        val targetWorkspace = workspaces.firstOrNull { it.id == workspaceActionTargetId }
        AlertDialog(
            onDismissRequest = { showWorkspaceActions = false; workspaceActionTargetId = null },
            title = { Text(targetWorkspace?.name ?: "Workspace") },
            text = { Text("What would you like to do with this workspace?") },
            confirmButton = {
                Row {
                    TextButton(onClick = {
                        renameWorkspaceName = targetWorkspace?.name ?: ""
                        showWorkspaceActions = false
                        showRenameWorkspaceDialog = true
                    }) { Text("Rename") }
                    TextButton(
                        enabled = workspaces.size > 1,
                        onClick = {
                            deleteWorkspaceConfirmation = ""
                            showWorkspaceActions = false
                            showDeleteWorkspaceDialog = true
                        },
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                    ) { Text("Delete") }
                }
            },
            dismissButton = {
                TextButton(onClick = { showWorkspaceActions = false; workspaceActionTargetId = null }) { Text("Cancel") }
            }
        )
    }

    if (showRenameWorkspaceDialog) {
        AlertDialog(
            onDismissRequest = { showRenameWorkspaceDialog = false },
            title = { Text("Rename workspace") },
            text = {
                OutlinedTextField(value = renameWorkspaceName, onValueChange = { renameWorkspaceName = it }, label = { Text("Workspace name") }, singleLine = true)
            },
            confirmButton = { TextButton(onClick = { renameActiveWorkspace(renameWorkspaceName) }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { showRenameWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showDeleteWorkspaceDialog) {
        val workspaceToDelete = activeWorkspace
        AlertDialog(
            onDismissRequest = { showDeleteWorkspaceDialog = false },
            title = { Text("Delete workspace permanently?") },
            text = {
                Column {
                    Text("This permanently deletes the workspace and all of its items. This cannot be undone.")
                    Spacer(Modifier.height(12.dp))
                    Text("Type the exact workspace name to confirm: " + (workspaces.firstOrNull { it.id == workspaceActionTargetId }?.name ?: workspaceToDelete?.name ?: ""))
                    OutlinedTextField(value = deleteWorkspaceConfirmation, onValueChange = { deleteWorkspaceConfirmation = it }, label = { Text("Workspace name") }, singleLine = true)
                }
            },
            confirmButton = {
                TextButton(
                    enabled = workspaceActionTargetId != null && workspaces.size > 1 && deleteWorkspaceConfirmation == (workspaces.firstOrNull { it.id == workspaceActionTargetId }?.name ?: ""),
                    onClick = { deleteActiveWorkspace() },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("Delete permanently") }
            },
            dismissButton = { TextButton(onClick = { showDeleteWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showContentLinkPicker) {
        val sourceItemId = pendingContentLinkItemId
        val filteredLinkTargets = itemReferences.filter { reference ->
            reference.id != sourceItemId &&
                (contentLinkSearch.isBlank() ||
                    reference.title.contains(contentLinkSearch, ignoreCase = true) ||
                    reference.breadcrumb.contains(contentLinkSearch, ignoreCase = true))
        }.take(50)
        AlertDialog(
            onDismissRequest = { showContentLinkPicker = false },
            title = { Text("Link selected text") },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth().heightIn(max = 440.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "\"${pendingContentLinkPhrase}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = contentLinkSearch,
                        onValueChange = { contentLinkSearch = it },
                        label = { Text("Find destination item") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 280.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        filteredLinkTargets.forEach { reference ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { savePendingContentLink(reference.id) }
                                    .padding(horizontal = 4.dp, vertical = 10.dp)
                            ) {
                                Text(reference.title, fontWeight = FontWeight.Medium)
                                Text(
                                    reference.breadcrumb,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = { TextButton(onClick = { showContentLinkPicker = false }) { Text("Cancel") } }
        )
    }

    if (showRelationshipDialog) {
        val filteredRelationshipTargets = itemReferences.filter { reference ->
            reference.id != (currentPath.lastOrNull()?.id ?: selectedPkgId) &&
                (relationshipTargetSearch.isBlank() ||
                    reference.title.contains(relationshipTargetSearch, ignoreCase = true) ||
                    reference.breadcrumb.contains(relationshipTargetSearch, ignoreCase = true))
        }.take(40)
        val currentRelationshipItemId = currentPath.lastOrNull()?.id ?: selectedPkgId.orEmpty()
        AlertDialog(
            onDismissRequest = { showRelationshipDialog = false; editingRelationshipId = null },
            title = { Text(if (editingRelationshipId == null) "Add relationship" else "Edit relationship") },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 520.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = relationshipTargetSearch,
                        onValueChange = {
                            relationshipTargetSearch = it
                            relationshipTargetId = null
                        },
                        label = { Text("Find item") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 170.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        filteredRelationshipTargets.forEach { reference ->
                            val selected = relationshipTargetId == reference.id
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface)
                                    .clickable {
                                        relationshipTargetId = reference.id
                                        relationshipTargetSearch = reference.title
                                    }
                                    .padding(horizontal = 10.dp, vertical = 9.dp)
                            ) {
                                Text(
                                    reference.title,
                                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    reference.breadcrumb,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                    OutlinedTextField(
                        value = relationshipLabelDraft,
                        onValueChange = { relationshipLabelDraft = it },
                        label = { Text("Relationship type") },
                        placeholder = { Text("e.g. depends on, contains, influences") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = relationshipDescriptionDraft,
                        onValueChange = { relationshipDescriptionDraft = it },
                        label = { Text("Description (optional)") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Directional", modifier = Modifier.weight(1f))
                        Switch(
                            checked = relationshipIsDirectional,
                            onCheckedChange = { relationshipIsDirectional = it }
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = relationshipTargetId != null &&
                        relationshipTargetId != currentRelationshipItemId &&
                        relationshipLabelDraft.isNotBlank(),
                    onClick = { saveRelationship(currentRelationshipItemId) }
                ) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showRelationshipDialog = false; editingRelationshipId = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showFilterDialog) {
        val filteredCollections = packages.filter { it.title.contains(filterSearchQuery, ignoreCase = true) }
        AlertDialog(
            onDismissRequest = { showFilterDialog = false }, title = { Text("Filter Items") },
            text = { Column { OutlinedTextField(value = filterSearchQuery, onValueChange = { filterSearchQuery = it }, label = { Text("Search...") }, modifier = Modifier.fillMaxWidth(), singleLine = true); Spacer(Modifier.height(12.dp)); LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) { item { DropdownMenuItem(text = { Text("All Items", fontWeight = FontWeight.Bold) }, onClick = { searchFilterPkgId = null; showFilterDialog = false }); Divider() }; items(filteredCollections) { pkg -> DropdownMenuItem(text = { Text(pkg.title) }, onClick = { searchFilterPkgId = pkg.id; showFilterDialog = false }) } } } },
            confirmButton = { TextButton(onClick = { showFilterDialog = false }) { Text("Close") } }
        )
    }
    
    if (showTransferDialog && selectedPkg != null) {
        val currentTargetPkg = packages.find { it.id == transferTargetPkgId }
        val currentTargetPath = if (currentTargetPkg != null) {
            val p = mutableListOf<Node>(); var c = currentTargetPkg.nodes
            for (id in transferNodePathIds) { val f = c.find { it.id == id }; if (f != null) { p.add(f); c = f.nodes } else break }
            p
        } else emptyList()
        val currentTargetNodes = if (currentTargetPkg != null) { if (currentTargetPath.isEmpty()) currentTargetPkg.nodes else currentTargetPath.last().nodes } else mutableListOf()

        AlertDialog(
            onDismissRequest = { showTransferDialog = false }, title = { Text(if (currentTargetPkg == null) "Move to Item" else "Move to: ${currentTargetPkg.title}") },
            text = {
                Column {
                    OutlinedTextField(value = transferSearchQuery, onValueChange = { transferSearchQuery = it }, label = { Text(if (currentTargetPkg == null) "Search items..." else "Search items...") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    Spacer(Modifier.height(8.dp))
                    if (currentTargetPkg != null) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                            TextButton(onClick = { if (currentTargetPath.isNotEmpty()) transferNodePathIds = transferNodePathIds.dropLast(1) else transferTargetPkgId = null }) { Text("← Back") }
                            Spacer(Modifier.weight(1f))
                            Button(onClick = {
                                val extracted = mutableListOf<Node>()
                                fun extractNodes(nodes: MutableList<Node>, ids: Set<String>, ext: MutableList<Node>) {
                                    val it = nodes.iterator(); while (it.hasNext()) { val n = it.next(); if (ids.contains(n.id)) { ext.add(n); it.remove() } else { extractNodes(n.nodes, ids, ext) } }
                                }
                                packages.forEach { extractNodes(it.nodes, selectedNodeIds, extracted) }
                                currentTargetNodes.addAll(extracted); saveData(); showTransferDialog = false; selectionMode = false; selectedNodeIds = emptySet()
                                Toast.makeText(context, "Transferred to ${currentTargetPkg.title}!", Toast.LENGTH_SHORT).show()
                            }) { Text("Transfer Here") }
                        }
                        Divider()
                    }
                    LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) {
                        if (currentTargetPkg == null) {
                            val filteredPkgs = packages.filter { it.title.contains(transferSearchQuery, ignoreCase = true) }
                            items(filteredPkgs) { pkg -> TextButton(onClick = { transferTargetPkgId = pkg.id; transferNodePathIds = emptyList() }, modifier = Modifier.fillMaxWidth()) { Text(pkg.title, modifier = Modifier.fillMaxWidth().padding(8.dp)) } }
                        } else {
                            val filteredNodes = currentTargetNodes.filter { it.title.contains(transferSearchQuery, ignoreCase = true) }
                            items(filteredNodes) { node -> TextButton(onClick = { transferNodePathIds = transferNodePathIds + node.id }, modifier = Modifier.fillMaxWidth()) { Text(node.title, modifier = Modifier.fillMaxWidth().padding(8.dp)) } }
                        }
                    }
                }
            }, confirmButton = {}, dismissButton = { TextButton(onClick = { showTransferDialog = false }) { Text("Cancel") } }
        )
    }

    if (showPasteDialog) {
        AlertDialog(
            onDismissRequest = { showPasteDialog = false }, title = { Text("Paste Text Structure") },
            text = { Column { Text("Paste your numbered text below.", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline); Spacer(Modifier.height(8.dp)); OutlinedTextField(value = pasteText, onValueChange = { pasteText = it }, modifier = Modifier.fillMaxWidth().height(250.dp), singleLine = false, maxLines = 20) } },
            confirmButton = { TextButton(onClick = { if (pasteText.isNotBlank()) { parseAndImport(pasteText); pasteText = ""; showPasteDialog = false } }) { Text("Import") } },
            dismissButton = { TextButton(onClick = { showPasteDialog = false }) { Text("Cancel") } }
        )
    }

    if (showRenameDialog) {
        AlertDialog(
            onDismissRequest = { showRenameDialog = false }, title = { Text("Rename item") },
            text = { OutlinedTextField(value = renameText, onValueChange = { renameText = it }, label = { Text("Enter new name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (renameText.isNotBlank() && renameTargetId != null) { if (isRenamingCollection) packages.find { it.id == renameTargetId }?.title = renameText else packages.forEach { renameNode(it.nodes, renameTargetId!!, renameText) }; saveData(); showRenameDialog = false; selectionMode = false; selectedNodeIds = emptySet() } }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { showRenameDialog = false }) { Text("Cancel") } }
        )
    }

    if (showAddNodeDialog && isEditMode) {
        AlertDialog(
            onDismissRequest = { showAddNodeDialog = false }, title = { Text("New Item") },
            text = { OutlinedTextField(value = newNodeTitle, onValueChange = { newNodeTitle = it }, label = { Text("Enter name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (newNodeTitle.isNotBlank()) { val newNodes = if (currentPath.isEmpty()) selectedPkg?.nodes else currentPath.last().nodes; newNodes?.add(Node(title = newNodeTitle)); saveData(); newNodeTitle = ""; showAddNodeDialog = false } }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showAddNodeDialog = false }) { Text("Cancel") } }
        )
    }

    if (showAddCollectionDialog && isEditMode) {
        AlertDialog(
            onDismissRequest = { showAddCollectionDialog = false }, title = { Text("New Item") },
            text = { OutlinedTextField(value = newCollectionTitle, onValueChange = { newCollectionTitle = it }, label = { Text("Item name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (isEditMode && newCollectionTitle.isNotBlank()) { packages = packages + LibraryPackage(title = newCollectionTitle); saveData(); newCollectionTitle = ""; showAddCollectionDialog = false } }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showAddCollectionDialog = false }) { Text("Cancel") } }
        )
    }
}

@Composable
fun CustomThemeSwitch(isDarkMode: Boolean, onToggle: (Boolean) -> Unit) {
    val trackWidth = 64.dp; val trackHeight = 32.dp; val thumbSize = 28.dp
    val offsetX by animateDpAsState(if (isDarkMode) trackWidth - thumbSize - 2.dp else 2.dp)
    val trackColor = if (isDarkMode) Color(0xFF1E232B) else Color(0xFFF1F3F5)
    val thumbColor = if (isDarkMode) Color.White else Color(0xFF1E232B)
    Box(modifier = Modifier.width(trackWidth).height(trackHeight).clip(RoundedCornerShape(trackHeight / 2)).background(trackColor).clickable { onToggle(!isDarkMode) }, contentAlignment = Alignment.CenterStart) {
        Row(modifier = Modifier.fillMaxSize().padding(horizontal = 6.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("☀️", fontSize = 14.sp); Text("🌙", fontSize = 14.sp)
        }
        Box(modifier = Modifier.padding(start = offsetX).size(thumbSize).clip(CircleShape).background(thumbColor), contentAlignment = Alignment.Center) {
            Text(if (isDarkMode) "🌙" else "☀️", fontSize = 14.sp)
        }
    }
}

@Composable
fun HighlightText(text: String, query: String, style: TextStyle = MaterialTheme.typography.bodyLarge) {
    if (query.isBlank()) { Text(text, style = style); return }
    val startIdx = text.lowercase().indexOf(query.lowercase())
    if (startIdx == -1) { Text(text, style = style) } 
    else {
        val annotated = buildAnnotatedString {
            append(text.substring(0, startIdx))
            withStyle(style = SpanStyle(background = MaterialTheme.colorScheme.primaryContainer, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)) { append(text.substring(startIdx, startIdx + query.length)) }
            append(text.substring(startIdx + query.length))
        }
        Text(annotated, style = style)
    }
}

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun NodeRow(
    node: Node, depth: Int, index: Int, totalItems: Int, isEditMode: Boolean, selectionMode: Boolean, selectedNodeIds: Set<String>, 
    onSelect: (String, Boolean) -> Unit, onLongPress: (Node) -> Unit, onClick: () -> Unit, onMove: (Int, Int) -> Unit, onMark: (Node) -> Unit
) {
    var offsetY by remember { mutableStateOf(0f) }
    val rowHeightPx = with(LocalDensity.current) { 56.dp.toPx() }
    val isSelected = selectedNodeIds.contains(node.id)
    val bgColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else if (offsetY != 0f) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface

    Column(modifier = Modifier.padding(start = (depth * 8).dp).background(bgColor).graphicsLayer { translationY = offsetY; shadowElevation = if (offsetY != 0f) 8.dp.toPx() else 0f }.zIndex(if (offsetY != 0f) 1f else 0f)) {
        Surface(color = bgColor, modifier = Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .combinedClickable(onClick = onClick, onLongClick = { if (isEditMode) onLongPress(node) })
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        node.title,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                    )
                    if (node.subtitle.isNotBlank() && !isEditMode) {
                        Spacer(Modifier.height(3.dp))
                        Text(
                            node.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                if (!isEditMode) {
                    Text("›", fontSize = 24.sp, color = MaterialTheme.colorScheme.outline, modifier = Modifier.padding(start = 12.dp))
                }
                if (isEditMode) {
                    Text(if (node.isMarked) "★" else "☆", fontSize = 18.sp, modifier = Modifier.clickable { onMark(node) }.padding(horizontal = 8.dp))

                    Text("≡", fontSize = 22.sp, color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.outline, modifier = Modifier.padding(horizontal = 12.dp).pointerInput(Unit) {
                        detectDragGestures(
                            onDragEnd = { val rowsMoved = (offsetY / rowHeightPx).roundToInt(); val targetIndex = (index + rowsMoved).coerceIn(0, totalItems - 1); if (targetIndex != index) onMove(index, targetIndex); offsetY = 0f },
                            onDragCancel = { offsetY = 0f }, onDrag = { change, dragAmount -> change.consume(); offsetY += dragAmount.y }
                        )
                    })
                }
            }
        }
        Divider(color = MaterialTheme.colorScheme.surfaceVariant)
    }
}

fun countNodes(nodes: List<Node>): Int {
    var count = nodes.size
    nodes.forEach { count += countNodes(it.nodes) }
    return count
}
, cursor)
        if (open < 0 || open >= limit) break
        if (open + 1 < limit && text[open + 1] == '

fun parseMarkdownTables(text: String): List<MarkdownTableBlock> {
    val lines = text.split('\n')
    val offsets = IntArray(lines.size)
    for (i in 1 until lines.size) offsets[i] = offsets[i - 1] + lines[i - 1].length + 1

    fun cells(line: String): List<String>? {
        val trimmed = line.trim()
        if (trimmed.count { it == '|' } < 2) return null
        return trimmed.removePrefix("|").removeSuffix("|").split('|').map { it.trim() }
    }

    fun isSeparator(line: String): Boolean {
        val row = cells(line) ?: return false
        return row.isNotEmpty() && row.all { it.matches(Regex(":?-{3,}:?")) }
    }

    val tables = mutableListOf<MarkdownTableBlock>()
    var i = 0
    while (i < lines.size - 1) {
        val header = cells(lines[i])
        if (header == null || !isSeparator(lines[i + 1])) {
            i++
            continue
        }
        val rows = mutableListOf(header)
        var j = i + 2
        while (j < lines.size) {
            val row = cells(lines[j]) ?: break
            if (isSeparator(lines[j])) break
            rows.add(row)
            j++
        }
        val last = (j - 1).coerceAtLeast(i + 1)
        var end = offsets[last] + lines[last].length
        if (end < text.length && text[end] == '\n') end++
        tables.add(MarkdownTableBlock(offsets[i], end, rows))
        i = j
    }
    return tables
}

data class ContentFormatRange(
    val start: Int,
    val end: Int,
    val format: String
) {
    fun toJson(): JSONObject = JSONObject()
        .put("start", start)
        .put("end", end)
        .put("format", format)

    companion object {
        fun fromJson(obj: JSONObject) = ContentFormatRange(
            start = obj.optInt("start", 0),
            end = obj.optInt("end", 0),
            format = obj.optString("format", "bold")
        )
    }
}

fun adjustFormatRangesForTextChange(
    ranges: List<ContentFormatRange>,
    oldText: String,
    newText: String
): List<ContentFormatRange> {
    if (oldText == newText) return ranges
    var prefix = 0
    while (prefix < oldText.length && prefix < newText.length && oldText[prefix] == newText[prefix]) prefix++
    var suffix = 0
    while (
        suffix < oldText.length - prefix &&
        suffix < newText.length - prefix &&
        oldText[oldText.length - 1 - suffix] == newText[newText.length - 1 - suffix]
    ) suffix++
    val oldEnd = oldText.length - suffix
    val newEnd = newText.length - suffix
    val delta = newText.length - oldText.length

    return ranges.mapNotNull { range ->
        when {
            range.end <= prefix -> range
            range.start >= oldEnd -> range.copy(start = range.start + delta, end = range.end + delta)
            range.start <= prefix && range.end >= oldEnd ->
                range.copy(end = (range.end + delta).coerceAtLeast(range.start + 1))
            range.start < prefix ->
                range.copy(end = prefix).takeIf { it.start < it.end }
            range.end > oldEnd ->
                range.copy(start = newEnd, end = range.end + delta).takeIf { it.start < it.end }
            else -> null
        }
    }.filter { it.start >= 0 && it.end <= newText.length && it.start < it.end }
}

data class Node(
    var id: String = UUID.randomUUID().toString(),
    var title: String = "",
    var nodes: MutableList<Node> = mutableListOf(),
    var isMarked: Boolean = false,
    var subtitle: String = "",
    var content: String = "",
    var customFields: MutableMap<String, String> = mutableMapOf(),
    var contentLinks: MutableList<ContentLink> = mutableListOf(),
    var contentFormats: MutableList<ContentFormatRange> = mutableListOf()
) {
    fun toJson(): JSONObject {
        val obj = JSONObject()
            .put("id", id)
            .put("title", title)
            .put("isMarked", isMarked)
            .put("subtitle", subtitle)
            .put("content", content)
        val arr = JSONArray()
        nodes.forEach { arr.put(it.toJson()) }
        val fields = JSONObject()
        customFields.forEach { (key, value) -> fields.put(key, value) }
        val links = JSONArray()
        contentLinks.forEach { links.put(it.toJson()) }
        val formats = JSONArray()
        contentFormats.forEach { formats.put(it.toJson()) }
        return obj.put("nodes", arr).put("customFields", fields)
            .put("contentLinks", links).put("contentFormats", formats)
    }

    companion object {
        fun fromJson(obj: JSONObject): Node {
            val arr = obj.optJSONArray("nodes") ?: obj.optJSONArray("children") ?: JSONArray()
            val childNodes = mutableListOf<Node>()
            for (i in 0 until arr.length()) childNodes.add(fromJson(arr.getJSONObject(i)))
            val fieldsObject = obj.optJSONObject("customFields") ?: JSONObject()
            val fields = mutableMapOf<String, String>()
            val keys = fieldsObject.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                fields[key] = fieldsObject.optString(key, "")
            }
            val linkArray = obj.optJSONArray("contentLinks") ?: JSONArray()
            val contentLinks = (0 until linkArray.length()).mapNotNull { index ->
                runCatching { ContentLink.fromJson(linkArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            val formatArray = obj.optJSONArray("contentFormats") ?: JSONArray()
            val contentFormats = (0 until formatArray.length()).mapNotNull { index ->
                runCatching { ContentFormatRange.fromJson(formatArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            return Node(
                id = obj.optString("id", UUID.randomUUID().toString()),
                title = obj.optString("title", "Untitled"),
                nodes = childNodes,
                isMarked = obj.optBoolean("isMarked", false),
                subtitle = obj.optString("subtitle", ""),
                content = obj.optString("content", ""),
                customFields = fields,
                contentLinks = contentLinks,
                contentFormats = contentFormats
            )
        }
    }
}

data class LibraryPackage(
    var id: String = UUID.randomUUID().toString(),
    var title: String = "",
    var nodes: MutableList<Node> = mutableListOf(),
    var subtitle: String = "",
    var content: String = "",
    var customFields: MutableMap<String, String> = mutableMapOf(),
    var contentLinks: MutableList<ContentLink> = mutableListOf(),
    var contentFormats: MutableList<ContentFormatRange> = mutableListOf()
) {
    fun toJson(): JSONObject {
        val obj = JSONObject()
            .put("id", id)
            .put("title", title)
            .put("subtitle", subtitle)
            .put("content", content)
        val arr = JSONArray()
        nodes.forEach { arr.put(it.toJson()) }
        val fields = JSONObject()
        customFields.forEach { (key, value) -> fields.put(key, value) }
        val links = JSONArray()
        contentLinks.forEach { links.put(it.toJson()) }
        val formats = JSONArray()
        contentFormats.forEach { formats.put(it.toJson()) }
        return obj.put("nodes", arr).put("customFields", fields)
            .put("contentLinks", links).put("contentFormats", formats)
    }

    companion object {
        fun fromJson(obj: JSONObject): LibraryPackage {
            val arr = obj.optJSONArray("nodes") ?: JSONArray()
            val nodes = mutableListOf<Node>()
            for (i in 0 until arr.length()) nodes.add(Node.fromJson(arr.getJSONObject(i)))
            val fieldsObject = obj.optJSONObject("customFields") ?: JSONObject()
            val fields = mutableMapOf<String, String>()
            val keys = fieldsObject.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                fields[key] = fieldsObject.optString(key, "")
            }
            val linkArray = obj.optJSONArray("contentLinks") ?: JSONArray()
            val contentLinks = (0 until linkArray.length()).mapNotNull { index ->
                runCatching { ContentLink.fromJson(linkArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            val formatArray = obj.optJSONArray("contentFormats") ?: JSONArray()
            val contentFormats = (0 until formatArray.length()).mapNotNull { index ->
                runCatching { ContentFormatRange.fromJson(formatArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            return LibraryPackage(
                id = obj.optString("id", UUID.randomUUID().toString()),
                title = obj.optString("title", "Untitled Item"),
                nodes = nodes,
                subtitle = obj.optString("subtitle", ""),
                content = obj.optString("content", ""),
                customFields = fields,
                contentLinks = contentLinks,
                contentFormats = contentFormats
            )
        }
    }
}

data class ItemRelationship(
    val id: String = UUID.randomUUID().toString(),
    val sourceItemId: String,
    val targetItemId: String,
    var label: String,
    var description: String = "",
    var isDirectional: Boolean = true
) {
    fun toJson(): JSONObject = JSONObject()
        .put("id", id)
        .put("sourceItemId", sourceItemId)
        .put("targetItemId", targetItemId)
        .put("label", label)
        .put("description", description)
        .put("isDirectional", isDirectional)

    companion object {
        fun fromJson(obj: JSONObject) = ItemRelationship(
            id = obj.optString("id", UUID.randomUUID().toString()),
            sourceItemId = obj.optString("sourceItemId", ""),
            targetItemId = obj.optString("targetItemId", ""),
            label = obj.optString("label", "Related to"),
            description = obj.optString("description", ""),
            isDirectional = obj.optBoolean("isDirectional", true)
        )
    }
}

data class ItemReference(
    val id: String,
    val title: String,
    val packageId: String,
    val nodePathIds: List<String>,
    val breadcrumb: String
)

data class Workspace(
    val id: String = UUID.randomUUID().toString(),
    var name: String = ""
) {
    fun toJson(): JSONObject = JSONObject().put("id", id).put("name", name)
    companion object {
        fun fromJson(obj: JSONObject) = Workspace(
            id = obj.optString("id", UUID.randomUUID().toString()),
            name = obj.optString("name", "Workspace")
        )
    }
}

data class SearchResult(
    val node: Node,
    val pkg: LibraryPackage,
    val ancestorIds: List<String>,
    val pathNames: List<String>
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("knowledge-library-native", 0)
        setContent {
            var isDarkMode by remember { mutableStateOf(prefs.getBoolean("dark_mode", false)) }
            val carbonLight = lightColorScheme(
                primary = Color(0xFF0F62FE), onPrimary = Color.White,
                primaryContainer = Color(0xFFD0E2FF), onPrimaryContainer = Color(0xFF001D6C),
                secondary = Color(0xFF393939), onSecondary = Color.White,
                background = Color(0xFFF4F4F4), onBackground = Color(0xFF161616),
                surface = Color(0xFFFFFFFF), onSurface = Color(0xFF161616),
                surfaceVariant = Color(0xFFE0E0E0), onSurfaceVariant = Color(0xFF525252),
                outline = Color(0xFF8D8D8D), error = Color(0xFFDA1E28), onError = Color.White
            )
            val carbonDark = darkColorScheme(
                primary = Color(0xFF78A9FF), onPrimary = Color(0xFF002D9C),
                primaryContainer = Color(0xFF002D9C), onPrimaryContainer = Color(0xFFD0E2FF),
                secondary = Color(0xFFC6C6C6), onSecondary = Color(0xFF262626),
                background = Color(0xFF161616), onBackground = Color(0xFFF4F4F4),
                surface = Color(0xFF262626), onSurface = Color(0xFFF4F4F4),
                surfaceVariant = Color(0xFF393939), onSurfaceVariant = Color(0xFFC6C6C6),
                outline = Color(0xFF6F6F6F), error = Color(0xFFFF8389), onError = Color(0xFF161616)
            )
            val carbonShapes = Shapes(
                small = RoundedCornerShape(0.dp),
                medium = RoundedCornerShape(0.dp),
                large = RoundedCornerShape(0.dp)
            )
            MaterialTheme(
                colorScheme = if (isDarkMode) carbonDark else carbonLight,
                shapes = carbonShapes
            ) {
                Surface(color = MaterialTheme.colorScheme.background, modifier = Modifier.fillMaxSize()) {
                    LibraryApp(isDarkMode, { isDarkMode = it; prefs.edit().putBoolean("dark_mode", it).apply() })
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun LibraryApp(isDarkMode: Boolean, onToggleDarkMode: (Boolean) -> Unit) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val prefs = context.getSharedPreferences("knowledge-library-native", 0)
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()

    var workspaces by remember { mutableStateOf<List<Workspace>>(emptyList()) }
    var activeWorkspaceId by remember { mutableStateOf<String?>(null) }
    var showWorkspaceMenu by remember { mutableStateOf(false) }
    var workspaceActionTargetId by remember { mutableStateOf<String?>(null) }
    var showWorkspaceActions by remember { mutableStateOf(false) }
    var showCreateWorkspaceDialog by remember { mutableStateOf(false) }
    var newWorkspaceName by remember { mutableStateOf("") }
    var showRenameWorkspaceDialog by remember { mutableStateOf(false) }
    var renameWorkspaceName by remember { mutableStateOf("") }
    var showDeleteWorkspaceDialog by remember { mutableStateOf(false) }
    var deleteWorkspaceConfirmation by remember { mutableStateOf("") }
    var isEditMode by remember { mutableStateOf(false) }

    var packages by remember { mutableStateOf<List<LibraryPackage>>(emptyList()) }
    var relationships by remember { mutableStateOf<List<ItemRelationship>>(emptyList()) }
    var showRelationshipDialog by remember { mutableStateOf(false) }
    var showContentLinkPicker by remember { mutableStateOf(false) }
    var pendingContentLinkItemId by remember { mutableStateOf<String?>(null) }
    var pendingContentLinkPhrase by remember { mutableStateOf("") }
    var pendingContentLinkOccurrence by remember { mutableStateOf(0) }
    var contentLinkSearch by remember { mutableStateOf("") }
    var editingRelationshipId by remember { mutableStateOf<String?>(null) }
    var relationshipTargetSearch by remember { mutableStateOf("") }
    var relationshipTargetId by remember { mutableStateOf<String?>(null) }
    var relationshipSourceIsCurrent by remember { mutableStateOf(true) }
    var relationshipLabelDraft by remember { mutableStateOf("") }
    var relationshipDescriptionDraft by remember { mutableStateOf("") }
    var relationshipIsDirectional by remember { mutableStateOf(true) }
    var selectedPkgId by remember { mutableStateOf<String?>(null) }
    var currentPathIds by remember { mutableStateOf<List<String>>(emptyList()) }
    var refreshCounter by remember { mutableStateOf(0) }
    
    val selectedPkg = packages.find { it.id == selectedPkgId }
    val currentPath = if (selectedPkg != null) {
        val path = mutableListOf<Node>(); var currentNodes = selectedPkg.nodes
        for (id in currentPathIds) {
            val foundNode = currentNodes.find { it.id == id }
            if (foundNode != null) { path.add(foundNode); currentNodes = foundNode.nodes } else break
        }
        path
    } else emptyList()
    
    val nodesToDisplay: MutableList<Node> = if (selectedPkg != null) {
        if (currentPath.isEmpty()) selectedPkg.nodes else currentPath.last().nodes
    } else mutableListOf()
    
    val itemReferences = remember(packages) {
        val refs = mutableListOf<ItemReference>()
        packages.forEach { pkg ->
            refs.add(ItemReference(pkg.id, pkg.title, pkg.id, emptyList(), pkg.title))
            fun addNested(nodes: List<Node>, parentPath: List<String>, parentNames: List<String>) {
                nodes.forEach { node ->
                    val path = parentPath + node.id
                    val names = parentNames + node.title
                    refs.add(ItemReference(node.id, node.title, pkg.id, path, names.joinToString(" / ")))
                    addNested(node.nodes, path, names)
                }
            }
            addNested(pkg.nodes, emptyList(), listOf(pkg.title))
        }
        refs
    }

    var searchQuery by remember { mutableStateOf("") }
    var searchScope by remember { mutableStateOf("all") }
    var searchFilterPkgId by remember { mutableStateOf<String?>(null) }
    var showFilterDialog by remember { mutableStateOf(false) }
    var filterSearchQuery by remember { mutableStateOf("") }
    
    var selectionMode by remember { mutableStateOf(false) }
    var selectedNodeIds by remember { mutableStateOf(setOf<String>()) }
    
    var showTransferDialog by remember { mutableStateOf(false) }
    var transferTargetPkgId by remember { mutableStateOf<String?>(null) }
    var transferNodePathIds by remember { mutableStateOf<List<String>>(emptyList()) }
    var transferSearchQuery by remember { mutableStateOf("") }

    var showAddCollectionDialog by remember { mutableStateOf(false) }
    var newCollectionTitle by remember { mutableStateOf("") }
    var showHomeActionsMenu by remember { mutableStateOf(false) }
    var showAddNodeDialog by remember { mutableStateOf(false) }
    var newNodeTitle by remember { mutableStateOf("") }
    var showRenameDialog by remember { mutableStateOf(false) }
    var renameText by remember { mutableStateOf("") }
    var renameTargetId by remember { mutableStateOf<String?>(null) }
    var isRenamingCollection by remember { mutableStateOf(false) }
    var showPasteDialog by remember { mutableStateOf(false) }
    var pasteText by remember { mutableStateOf("") }

    val searchResults = remember(searchQuery, packages, searchScope, searchFilterPkgId) {
        if (searchQuery.isBlank()) emptyList()
        else {
            val results = mutableListOf<SearchResult>()
            fun traverse(nodes: List<Node>, pkg: LibraryPackage, ancestors: List<String>, pathNames: List<String>) {
                for (node in nodes) {
                    val matches = node.title.contains(searchQuery, ignoreCase = true) ||
                        node.subtitle.contains(searchQuery, ignoreCase = true) ||
                        node.content.contains(searchQuery, ignoreCase = true) ||
                        node.customFields.any { (key, value) ->
                            key.contains(searchQuery, ignoreCase = true) || value.contains(searchQuery, ignoreCase = true)
                        }
                    if (matches) results.add(SearchResult(node, pkg, ancestors, pathNames))
                    traverse(node.nodes, pkg, ancestors + node.id, pathNames + node.title)
                }
            }
            if (searchScope == "concepts") packages.forEach { pkg -> traverse(pkg.nodes, pkg, emptyList(), listOf(pkg.title)) }
            else if (searchFilterPkgId != null) packages.find { it.id == searchFilterPkgId }?.let { traverse(it.nodes, it, emptyList(), listOf(it.title)) }
            else packages.forEach { pkg -> traverse(pkg.nodes, pkg, emptyList(), listOf(pkg.title)) }
            results
        }
    }

    BackHandler(enabled = selectedPkgId != null) {
        if (currentPathIds.isNotEmpty()) currentPathIds = currentPathIds.dropLast(1)
        else { selectedPkgId = null; selectionMode = false; selectedNodeIds = emptySet() }
    }

    fun deepCopy(node: Node): Node = Node(
        id = node.id,
        title = node.title,
        nodes = node.nodes.map { deepCopy(it) }.toMutableList(),
        isMarked = node.isMarked,
        subtitle = node.subtitle,
        content = node.content,
        customFields = node.customFields.toMutableMap(),
        contentLinks = node.contentLinks.toMutableList(),
        contentFormats = node.contentFormats.toMutableList()
    )
    fun deepCopyPackages(pkgs: List<LibraryPackage>): List<LibraryPackage> = pkgs.map { pkg ->
        LibraryPackage(
            id = pkg.id,
            title = pkg.title,
            nodes = pkg.nodes.map { deepCopy(it) }.toMutableList(),
            subtitle = pkg.subtitle,
            content = pkg.content,
            customFields = pkg.customFields.toMutableMap(),
            contentLinks = pkg.contentLinks.toMutableList(),
            contentFormats = pkg.contentFormats.toMutableList()
        )
    }

    fun persistWorkspaces() {
        val arr = JSONArray()
        workspaces.forEach { arr.put(it.toJson()) }
        prefs.edit()
            .putString("workspaces", arr.toString())
            .putString("active_workspace_id", activeWorkspaceId)
            .apply()
    }

    fun loadData(workspaceId: String) {
        try {
            val key = "workspace_data_" + workspaceId
            val arr = JSONArray(prefs.getString(key, "[]") ?: "[]")
            val list = mutableListOf<LibraryPackage>()
            for (i in 0 until arr.length()) list.add(LibraryPackage.fromJson(arr.getJSONObject(i)))
            packages = list
            val relationshipArray = JSONArray(
                prefs.getString("workspace_relationships_" + workspaceId, "[]") ?: "[]"
            )
            relationships = (0 until relationshipArray.length()).mapNotNull { index ->
                runCatching { ItemRelationship.fromJson(relationshipArray.getJSONObject(index)) }.getOrNull()
            }
            refreshCounter++
        } catch (e: Throwable) {
            e.printStackTrace()
            packages = emptyList()
        }
    }

    fun saveRelationships() {
        val arr = JSONArray()
        relationships.forEach { arr.put(it.toJson()) }
        activeWorkspaceId?.let { id ->
            prefs.edit().putString("workspace_relationships_" + id, arr.toString()).apply()
        }
    }

    fun saveData() {
        val arr = JSONArray()
        packages.forEach { arr.put(it.toJson()) }
        activeWorkspaceId?.let { id ->
            prefs.edit().putString("workspace_data_" + id, arr.toString()).apply()
        }
        // Keep the same item objects alive while a TextField is being edited.
        // Replacing each node here caused the active editor to lose its input state.
        packages = packages.toList()
        refreshCounter++
    }

    fun clearWorkspaceNavigation() {
        selectedPkgId = null
        currentPathIds = emptyList()
        searchQuery = ""
        searchFilterPkgId = null
        selectionMode = false
        selectedNodeIds = emptySet()
    }

    fun switchWorkspace(workspaceId: String) {
        if (workspaceId == activeWorkspaceId) return
        activeWorkspaceId = workspaceId
        persistWorkspaces()
        loadData(workspaceId)
        clearWorkspaceNavigation()
    }

    fun initializeWorkspaces() {
        try {
            val stored = prefs.getString("workspaces", null)
            val loaded = mutableListOf<Workspace>()
            if (!stored.isNullOrBlank()) {
                val arr = JSONArray(stored)
                for (i in 0 until arr.length()) loaded.add(Workspace.fromJson(arr.getJSONObject(i)))
            }
            if (loaded.isEmpty()) {
                // Preserve the previous single-library installation during migration.
                val initial = Workspace(name = "My Universe")
                workspaces = listOf(initial)
                activeWorkspaceId = initial.id
                val legacyData = prefs.getString("data", "[]") ?: "[]"
                prefs.edit().putString("workspace_data_" + initial.id, legacyData).apply()
                persistWorkspaces()
                loadData(initial.id)
            } else {
                workspaces = loaded
                val savedId = prefs.getString("active_workspace_id", null)
                val selected = loaded.firstOrNull { it.id == savedId } ?: loaded.first()
                activeWorkspaceId = selected.id
                persistWorkspaces()
                loadData(selected.id)
            }
        } catch (e: Throwable) {
            e.printStackTrace()
            val initial = Workspace(name = "My Universe")
            workspaces = listOf(initial)
            activeWorkspaceId = initial.id
            persistWorkspaces()
            loadData(initial.id)
        }
    }

    fun createWorkspace(name: String) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return
        if (workspaces.any { it.name.equals(cleanName, ignoreCase = true) }) {
            Toast.makeText(context, "A workspace with that name already exists.", Toast.LENGTH_LONG).show()
            return
        }
        val created = Workspace(name = cleanName)
        workspaces = (workspaces + created).sortedBy { it.name.lowercase() }
        activeWorkspaceId = created.id
        prefs.edit()
            .putString("workspace_data_" + created.id, "[]")
            .putString("workspace_relationships_" + created.id, "[]")
            .apply()
        persistWorkspaces()
        loadData(created.id)
        clearWorkspaceNavigation()
        newWorkspaceName = ""
        showCreateWorkspaceDialog = false
    }

    fun renameActiveWorkspace(name: String) {
        val cleanName = name.trim()
        val currentId = workspaceActionTargetId ?: activeWorkspaceId ?: return
        if (cleanName.isEmpty()) return
        if (workspaces.any { it.id != currentId && it.name.equals(cleanName, ignoreCase = true) }) {
            Toast.makeText(context, "A workspace with that name already exists.", Toast.LENGTH_LONG).show()
            return
        }
        workspaces = workspaces.map { if (it.id == currentId) it.copy(name = cleanName) else it }
            .sortedBy { it.name.lowercase() }
        persistWorkspaces()
        showRenameWorkspaceDialog = false
        workspaceActionTargetId = null
    }

    fun deleteActiveWorkspace() {
        val targetId = workspaceActionTargetId ?: activeWorkspaceId ?: return
        val current = workspaces.firstOrNull { it.id == targetId } ?: return
        if (workspaces.size <= 1 || deleteWorkspaceConfirmation != current.name) return
        prefs.edit()
            .remove("workspace_data_" + current.id)
            .remove("workspace_relationships_" + current.id)
            .apply()
        workspaces = workspaces.filterNot { it.id == current.id }.sortedBy { it.name.lowercase() }
        if (activeWorkspaceId == current.id) {
            val next = workspaces.first()
            activeWorkspaceId = next.id
            loadData(next.id)
            clearWorkspaceNavigation()
        }
        persistWorkspaces()
        deleteWorkspaceConfirmation = ""
        showDeleteWorkspaceDialog = false
        workspaceActionTargetId = null
    }

    fun renameNode(nodes: MutableList<Node>, targetId: String, newTitle: String): Boolean {
        for (node in nodes) { if (node.id == targetId) { node.title = newTitle; return true }; if (renameNode(node.nodes, targetId, newTitle)) return true }
        return false
    }

    fun findNode(nodes: List<Node>, targetId: String): Node? {
        for (node in nodes) {
            if (node.id == targetId) return node
            val found = findNode(node.nodes, targetId)
            if (found != null) return found
        }
        return null
    }

    fun openItemReference(reference: ItemReference) {
        selectedPkgId = reference.packageId
        currentPathIds = reference.nodePathIds
        searchQuery = ""
        selectionMode = false
        selectedNodeIds = emptySet()
    }

    fun savePendingContentLink(targetItemId: String) {
        val sourceItemId = pendingContentLinkItemId ?: return
        val phrase = pendingContentLinkPhrase
        if (sourceItemId == targetItemId || phrase.isBlank()) return
        val newLink = ContentLink(
            phrase = phrase,
            targetItemId = targetItemId,
            occurrence = pendingContentLinkOccurrence
        )
        val root = packages.firstOrNull { it.id == sourceItemId }
        if (root != null) {
            root.contentLinks = (root.contentLinks.filterNot {
                it.phrase == phrase && it.occurrence == newLink.occurrence
            } + newLink).toMutableList()
        } else {
            val owner = packages.firstOrNull { findNode(it.nodes, sourceItemId) != null } ?: return
            val node = findNode(owner.nodes, sourceItemId) ?: return
            node.contentLinks = (node.contentLinks.filterNot {
                it.phrase == phrase && it.occurrence == newLink.occurrence
            } + newLink).toMutableList()
        }
        saveData()
        showContentLinkPicker = false
        pendingContentLinkItemId = null
        pendingContentLinkPhrase = ""
        contentLinkSearch = ""
    }

    fun openRelationshipEditor(existing: ItemRelationship? = null, currentItemId: String) {
        editingRelationshipId = existing?.id
        relationshipSourceIsCurrent = existing == null || existing.sourceItemId == currentItemId
        relationshipTargetId = existing?.let {
            if (it.sourceItemId == currentItemId) it.targetItemId else it.sourceItemId
        }
        relationshipTargetSearch = relationshipTargetId?.let { target ->
            itemReferences.firstOrNull { it.id == target }?.title
        } ?: ""
        relationshipLabelDraft = existing?.label ?: ""
        relationshipDescriptionDraft = existing?.description ?: ""
        relationshipIsDirectional = existing?.isDirectional ?: true
        showRelationshipDialog = true
    }

    fun saveRelationship(currentItemId: String) {
        val targetId = relationshipTargetId ?: return
        val cleanLabel = relationshipLabelDraft.trim()
        if (cleanLabel.isEmpty() || targetId == currentItemId) return
        val existing = editingRelationshipId?.let { id -> relationships.firstOrNull { it.id == id } }
        val sourceId = if (relationshipSourceIsCurrent) currentItemId else targetId
        val destinationId = if (relationshipSourceIsCurrent) targetId else currentItemId
        val updated = if (existing != null) {
            relationships.map { relationship ->
                if (relationship.id == existing.id) {
                    relationship.copy(
                        sourceItemId = sourceId,
                        targetItemId = destinationId,
                        label = cleanLabel,
                        description = relationshipDescriptionDraft.trim(),
                        isDirectional = relationshipIsDirectional
                    )
                } else relationship
            }
        } else {
            relationships + ItemRelationship(
                sourceItemId = sourceId,
                targetItemId = destinationId,
                label = cleanLabel,
                description = relationshipDescriptionDraft.trim(),
                isDirectional = relationshipIsDirectional
            )
        }
        relationships = updated
        saveRelationships()
        showRelationshipDialog = false
        editingRelationshipId = null
        relationshipTargetSearch = ""
        relationshipTargetId = null
        relationshipLabelDraft = ""
        relationshipDescriptionDraft = ""
        relationshipIsDirectional = true
        relationshipSourceIsCurrent = true
    }

    fun parseAndImport(text: String) {
        val lines = text.lines().filter { it.isNotBlank() }; if (lines.isEmpty()) return
        val newPkg = LibraryPackage(title = lines.first().trim().replace(Regex("^\\d+[\\.\\)]\\s*"), ""))
        val stack = mutableListOf<Pair<Int, Node>>()
        for (i in 1 until lines.size) {
            val line = lines[i].replace("\t", "    "); val indent = line.takeWhile { it == ' ' }.length
            val title = line.trim().replace(Regex("^\\d+[\\.\\)]\\s*"), "")
            while (stack.isNotEmpty() && stack.last().first >= indent) stack.removeAt(stack.size - 1)
            val newNode = Node(title = title)
            if (stack.isEmpty()) newPkg.nodes.add(newNode) else stack.last().second.nodes.add(newNode)
            stack.add(Pair(indent, newNode))
        }
        packages = packages + newPkg; saveData(); Toast.makeText(context, "Imported!", Toast.LENGTH_SHORT).show()
    }

    LaunchedEffect(Unit) { initializeWorkspaces() }

    val activeWorkspace = workspaces.firstOrNull { it.id == activeWorkspaceId }

    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let {
            try {
                val arr = JSONArray(context.contentResolver.openInputStream(it)?.bufferedReader().use { i -> i?.readText() })
                val list = mutableListOf<LibraryPackage>()
                for (i in 0 until arr.length()) list.add(LibraryPackage.fromJson(arr.getJSONObject(i)))
                packages = list; saveData(); selectedPkgId = null; currentPathIds = emptyList()
                Toast.makeText(context, "Imported successfully!", Toast.LENGTH_SHORT).show()
            } catch (e: Throwable) { Toast.makeText(context, "Import failed", Toast.LENGTH_LONG).show() }
        }
    }

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        uri?.let {
            try {
                val arr = JSONArray(); packages.forEach { p -> arr.put(p.toJson()) }
                context.contentResolver.openOutputStream(it)?.bufferedWriter().use { w -> w?.write(arr.toString()) }
                Toast.makeText(context, "Exported successfully!", Toast.LENGTH_SHORT).show()
            } catch (e: Throwable) { e.printStackTrace() }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Box {
                        TextButton(onClick = { showWorkspaceMenu = true }, contentPadding = PaddingValues(horizontal = 4.dp)) {
                            Text(activeWorkspace?.name ?: "My Universe", fontWeight = FontWeight.SemiBold)
                            Text("  ▾", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(expanded = showWorkspaceMenu, onDismissRequest = { showWorkspaceMenu = false }) {
                            workspaces.sortedBy { it.name.lowercase() }.forEach { workspace ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .combinedClickable(
                                            onClick = {
                                                showWorkspaceMenu = false
                                                switchWorkspace(workspace.id)
                                            },
                                            onLongClick = {
                                                if (isEditMode) {
                                                    showWorkspaceMenu = false
                                                    workspaceActionTargetId = workspace.id
                                                    showWorkspaceActions = true
                                                }
                                            }
                                        )
                                        .padding(horizontal = 16.dp, vertical = 14.dp)
                                ) {
                                    Text(
                                        workspace.name,
                                        fontWeight = if (workspace.id == activeWorkspaceId) FontWeight.Bold else FontWeight.Normal
                                    )
                                }
                            }
                            if (isEditMode) {
                                Divider()
                                DropdownMenuItem(text = { Text("New workspace") }, onClick = {
                                    showWorkspaceMenu = false; newWorkspaceName = ""; showCreateWorkspaceDialog = true
                                })
                            }
                        }
                    }
                },
                actions = {
                    TextButton(onClick = {
                        val enteringEditMode = !isEditMode
                        isEditMode = enteringEditMode
                        if (!enteringEditMode) {
                            selectionMode = false
                            selectedNodeIds = emptySet()
                            showHomeActionsMenu = false
                            showAddCollectionDialog = false
                            showAddNodeDialog = false
                            showPasteDialog = false
                        }
                    }) { Text(if (isEditMode) "Done" else "Edit") }
                    if (selectedPkgId != null) {
                        TextButton(onClick = { selectedPkgId = null; currentPathIds = emptyList() }) { Text("Home", fontWeight = FontWeight.Bold) }
                    }
                }
            )
        },
        bottomBar = {
            if (selectionMode) {
                BottomAppBar {
                    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${selectedNodeIds.size} selected", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), verticalAlignment = Alignment.CenterVertically) {
                            if (selectedNodeIds.size == 1) {
                                TextButton(onClick = {
                                    val targetId = selectedNodeIds.first()
                                    fun findTitle(nodes: List<Node>): String? { for (n in nodes) { if (n.id == targetId) return n.title; val f = findTitle(n.nodes); if (f != null) return f }; return null }
                                    renameTargetId = targetId; renameText = findTitle(packages.flatMap { it.nodes }) ?: ""; isRenamingCollection = false; showRenameDialog = true
                                }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Rename", fontSize = 13.sp) }
                            }
                            TextButton(onClick = { transferTargetPkgId = null; transferNodePathIds = emptyList(); transferSearchQuery = ""; showTransferDialog = true }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Transfer", fontSize = 13.sp) }
                            
                            TextButton(onClick = {
                                fun toggleMark(nodes: MutableList<Node>) { nodes.forEach { if (selectedNodeIds.contains(it.id)) it.isMarked = !it.isMarked; toggleMark(it.nodes) } }
                                packages.forEach { toggleMark(it.nodes) }; saveData(); selectionMode = false; selectedNodeIds = emptySet()
                                Toast.makeText(context, "Toggled Marks!", Toast.LENGTH_SHORT).show()
                            }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Mark", fontSize = 13.sp) }
                            
                            TextButton(onClick = { if (selectedNodeIds.size == nodesToDisplay.size && nodesToDisplay.isNotEmpty()) selectedNodeIds = emptySet() else selectedNodeIds = nodesToDisplay.map { it.id }.toSet() }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text(if (selectedNodeIds.size == nodesToDisplay.size && nodesToDisplay.isNotEmpty()) "Clear" else "Select All", fontSize = 13.sp) }
                            
                            TextButton(onClick = {
                                val backup = deepCopyPackages(packages); val count = selectedNodeIds.size
                                fun del(nodes: MutableList<Node>) { nodes.removeAll { selectedNodeIds.contains(it.id) }; nodes.forEach { del(it.nodes) } }
                                packages.forEach { del(it.nodes) }; saveData(); selectionMode = false; selectedNodeIds = emptySet()
                                scope.launch { if (snackbarHostState.showSnackbar("$count deleted", "Undo", duration = SnackbarDuration.Short) == SnackbarResult.ActionPerformed) { packages = backup; saveData() } }
                            }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Delete", color = MaterialTheme.colorScheme.error, fontSize = 13.sp) }
                            TextButton(onClick = { selectionMode = false; selectedNodeIds = emptySet() }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("✕", fontSize = 15.sp) }
                        }
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(
                    if (selectedPkgId == null || selectedPkg == null) {
                        MaterialTheme.colorScheme.background
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                )
                .padding(horizontal = if (selectedPkgId == null || selectedPkg == null) 16.dp else 0.dp)
        ) {
            if (selectedPkgId == null || selectedPkg == null) {
                Spacer(Modifier.height(16.dp))
                if (isEditMode) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            enabled = isEditMode,
                            onClick = { if (isEditMode) showAddCollectionDialog = true }
                        ) { Text("New item") }
                        Box {
                            IconButton(onClick = { showHomeActionsMenu = true }) {
                                Text("⋯", fontSize = 24.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                            DropdownMenu(
                                expanded = showHomeActionsMenu,
                                onDismissRequest = { showHomeActionsMenu = false }
                            ) {
                                DropdownMenuItem(text = { Text("Paste text") }, onClick = {
                                    showHomeActionsMenu = false
                                    showPasteDialog = true
                                })
                                DropdownMenuItem(text = { Text("Copy AI prompt") }, onClick = {
                                    showHomeActionsMenu = false
                                    clipboardManager.setText(AnnotatedString(AI_PROMPT))
                                    Toast.makeText(context, "AI prompt copied.", Toast.LENGTH_SHORT).show()
                                })
                                DropdownMenuItem(text = { Text("Copy file prompt") }, onClick = {
                                    showHomeActionsMenu = false
                                    clipboardManager.setText(AnnotatedString(AI_PROMPT_FILE))
                                    Toast.makeText(context, "File prompt copied.", Toast.LENGTH_SHORT).show()
                                })
                                Divider()
                                DropdownMenuItem(text = { Text("Import backup") }, onClick = {
                                    showHomeActionsMenu = false
                                    importLauncher.launch(arrayOf("application/json"))
                                })
                                DropdownMenuItem(text = { Text("Export backup") }, onClick = {
                                    showHomeActionsMenu = false
                                    exportLauncher.launch("library-backup.json")
                                })
                            }
                        }
                    }
                }
                
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(value = searchQuery, onValueChange = { searchQuery = it }, label = { Text("Search deeply...") }, trailingIcon = { if (searchQuery.isNotEmpty()) IconButton(onClick = { searchQuery = "" }) { Text("✕", fontWeight = FontWeight.Bold) } }, modifier = Modifier.fillMaxWidth())
                
                Spacer(Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        FilterChip(selected = searchScope == "all" && searchFilterPkgId == null, onClick = { searchScope = "all"; searchFilterPkgId = null }, label = { Text("All") })
                        FilterChip(selected = searchFilterPkgId != null, onClick = { filterSearchQuery = ""; showFilterDialog = true }, label = { Row(verticalAlignment = Alignment.CenterVertically) { Text(if (searchFilterPkgId != null) (packages.find { it.id == searchFilterPkgId }?.title ?: "Items") else "Items"); if (searchFilterPkgId != null) Text(" ✕", modifier = Modifier.padding(start = 4.dp).clickable { searchFilterPkgId = null }) else Text(" ▼") } })
                        FilterChip(selected = searchScope == "concepts", onClick = { searchScope = "concepts"; searchFilterPkgId = null }, label = { Text("Items") })
                    }
                    Switch(checked = isDarkMode, onCheckedChange = onToggleDarkMode)
                }
                
                Spacer(Modifier.height(16.dp))
                if (searchQuery.isNotBlank()) {
                    if (searchResults.isEmpty()) Text("No items found for '$searchQuery'.", modifier = Modifier.padding(16.dp))
                    else {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(searchResults) { result ->
                                Card(modifier = Modifier.fillMaxWidth().clickable { selectedPkgId = result.pkg.id; currentPathIds = result.ancestorIds + result.node.id; searchQuery = "" }) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        HighlightText(result.node.title, searchQuery, MaterialTheme.typography.titleMedium); Spacer(Modifier.height(4.dp))
                                        Text(result.pathNames.joinToString(" > "), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                    }
                } else {
                    val filteredPackages = packages.filter { p -> searchFilterPkgId == null || p.id == searchFilterPkgId }
                    key(refreshCounter) {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(filteredPackages) { pkg ->
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { selectedPkgId = pkg.id; currentPathIds = emptyList() }
                                            .padding(vertical = 16.dp)
                                    ) {
                                        Text(pkg.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                        if (pkg.subtitle.isNotBlank()) {
                                            Spacer(Modifier.height(4.dp))
                                            Text(pkg.subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                    }
                                    Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                }
                            }
                        }
                    }
                }
            } else {
                if (currentPath.isNotEmpty()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp, vertical = 12.dp)
                    ) {
                        Text(
                            "‹ Up",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.clickable { currentPathIds = currentPathIds.dropLast(1) }.padding(end = 12.dp),
                            maxLines = 1
                        )
                        Text(
                            selectedPkg!!.title,
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.clickable { currentPathIds = emptyList() }.padding(end = 4.dp),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        currentPath.dropLast(1).forEachIndexed { index, node ->
                            Text(" / ", color = MaterialTheme.colorScheme.outline, fontSize = 13.sp)
                            Text(
                                node.title,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.clickable { currentPathIds = currentPathIds.take(index + 1) }.padding(end = 4.dp),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                }

                val pageNode = currentPath.lastOrNull()
                val pageKey = pageNode?.id ?: "root-${selectedPkg!!.id}"
                val pageTitle = pageNode?.title ?: selectedPkg!!.title
                val pageSubtitle = pageNode?.subtitle ?: selectedPkg!!.subtitle
                val pageContent = pageNode?.content ?: selectedPkg!!.content
                val pageFields = pageNode?.customFields ?: selectedPkg!!.customFields
                val pageContentLinks = pageNode?.contentLinks ?: selectedPkg!!.contentLinks
                val pageContentFormats = pageNode?.contentFormats ?: selectedPkg!!.contentFormats
                val pageChildren = pageNode?.nodes ?: selectedPkg!!.nodes
                val currentPageItemId = pageNode?.id ?: selectedPkg!!.id

                // Compose-owned drafts hold focus/cursor position while the model is autosaved.
                var pageTitleDraft by remember(pageKey) { mutableStateOf(pageTitle) }
                var pageSubtitleDraft by remember(pageKey) { mutableStateOf(pageSubtitle) }
                var pageContentDraft by remember(pageKey) { mutableStateOf(pageContent) }
                var pageContentFormatsDraft by remember(pageKey) { mutableStateOf(pageContentFormats.toList()) }
                var pageContentEditor by remember(pageKey) {
                    mutableStateOf(TextFieldValue(buildLinkedContent(pageContent, pageContentLinks, pageContentFormats), TextRange.Zero))
                }
                var pageFieldsDraft by remember(pageKey) { mutableStateOf(pageFields.entries.map { it.key to it.value }) }

                fun persistPageContentFormats() {
                    if (pageNode != null) pageNode.contentFormats = pageContentFormatsDraft.toMutableList()
                    else selectedPkg!!.contentFormats = pageContentFormatsDraft.toMutableList()
                    saveData()
                }

                fun applyPageFormat(format: String) {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    if (start >= end) {
                        Toast.makeText(context, "Select text to format.", Toast.LENGTH_SHORT).show()
                        return
                    }
                    val alreadyApplied = pageContentFormatsDraft.any {
                        it.start == start && it.end == end && it.format == format
                    }
                    pageContentFormatsDraft = if (alreadyApplied) {
                        pageContentFormatsDraft.filterNot { it.start == start && it.end == end && it.format == format }
                    } else {
                        pageContentFormatsDraft + ContentFormatRange(start, end, format)
                    }
                    persistPageContentFormats()
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(pageContentDraft, pageContentLinks, pageContentFormatsDraft),
                        TextRange(start, end)
                    )
                }

                fun insertMarkdownTable() {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val template = "| Column 1 | Column 2 |\n| --- | --- |\n| Value | Value |\n"
                    val oldText = pageContentEditor.text
                    val updatedText = oldText.replaceRange(start, end, template)
                    val updatedFormats = adjustFormatRangesForTextChange(pageContentFormatsDraft, oldText, updatedText)
                    pageContentDraft = updatedText
                    pageContentFormatsDraft = updatedFormats
                    if (pageNode != null) {
                        pageNode.content = updatedText
                        pageNode.contentFormats = updatedFormats.toMutableList()
                    } else {
                        selectedPkg!!.content = updatedText
                        selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                    }
                    saveData()
                    val cursor = (start + template.length).coerceAtMost(updatedText.length)
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(updatedText, pageContentLinks, updatedFormats),
                        TextRange(cursor)
                    )
                }

                fun applyBulletList() {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    if (start >= end) {
                        Toast.makeText(context, "Select one or more lines first.", Toast.LENGTH_SHORT).show()
                        return
                    }
                    val text = pageContentEditor.text
                    val blockStart = text.lastIndexOf('\n', (start - 1).coerceAtLeast(0)).let { it + 1 }
                    val foundEnd = text.indexOf('\n', end)
                    val blockEnd = if (foundEnd < 0) text.length else foundEnd
                    val block = text.substring(blockStart, blockEnd)
                    val bulletBlock = block.lines().joinToString("\n") { line ->
                        if (line.startsWith("• ")) line else "• $line"
                    }
                    val updatedText = text.replaceRange(blockStart, blockEnd, bulletBlock)
                    val updatedFormats = adjustFormatRangesForTextChange(pageContentFormatsDraft, text, updatedText)
                    pageContentDraft = updatedText
                    pageContentFormatsDraft = updatedFormats
                    if (pageNode != null) {
                        pageNode.content = updatedText
                        pageNode.contentFormats = updatedFormats.toMutableList()
                    } else {
                        selectedPkg!!.content = updatedText
                        selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                    }
                    saveData()
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(updatedText, pageContentLinks, updatedFormats),
                        TextRange(blockStart, (blockStart + bulletBlock.length).coerceAtMost(updatedText.length))
                    )
                }

                fun addPageContentLink(targetId: String, phrase: String, occurrence: Int) {
                    if (phrase.isBlank() || targetId == currentPageItemId) return
                    val link = ContentLink(phrase = phrase, targetItemId = targetId, occurrence = occurrence)
                    val updated = (pageContentLinks.filterNot {
                        it.phrase == phrase && it.occurrence == occurrence
                    } + link).toMutableList()
                    if (pageNode != null) pageNode.contentLinks = updated
                    else selectedPkg!!.contentLinks = updated
                    saveData()
                }

                val selectionStart = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                val selectionEnd = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                val selectedPhrase = if (selectionEnd > selectionStart && selectionEnd <= pageContentEditor.text.length) {
                    pageContentEditor.text.substring(selectionStart, selectionEnd).trim()
                } else ""
                val matchingItemsForSelection = if (selectedPhrase.isBlank()) emptyList() else {
                    itemReferences.filter {
                        it.id != currentPageItemId && it.title.equals(selectedPhrase, ignoreCase = true)
                    }
                }

                fun openLinkPickerForSelection() {
                    if (selectedPhrase.isBlank()) return
                    pendingContentLinkItemId = currentPageItemId
                    pendingContentLinkPhrase = selectedPhrase
                    pendingContentLinkOccurrence = countPhraseOccurrencesBefore(
                        pageContentEditor.text, selectedPhrase, selectionStart
                    )
                    contentLinkSearch = ""
                    showContentLinkPicker = true
                }

                fun persistPageFields() {
                    val updated = pageFieldsDraft
                        .filter { it.first.isNotBlank() }
                        .toMap()
                        .toMutableMap()
                    if (pageNode != null) pageNode.customFields = updated
                    else selectedPkg!!.customFields = updated
                    saveData()
                }

                LazyColumn(state = listState) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surface)
                                .padding(horizontal = 20.dp)
                                .padding(top = 28.dp, bottom = 18.dp)
                        ) {
                            if (isEditMode) {
                                OutlinedTextField(
                                    value = pageTitleDraft,
                                    onValueChange = {
                                        pageTitleDraft = it
                                        if (pageNode != null) pageNode.title = it else selectedPkg!!.title = it
                                        saveData()
                                    },
                                    label = { Text("Title") },
                                    singleLine = true,
                                    textStyle = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.SemiBold),
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(0.dp)
                                )
                            } else {
                                Text(
                                    pageTitle,
                                    style = MaterialTheme.typography.headlineMedium.copy(lineHeight = 36.sp),
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            if (isEditMode || pageSubtitleDraft.isNotBlank()) {
                                Spacer(Modifier.height(10.dp))
                                if (isEditMode) {
                                    OutlinedTextField(
                                        value = pageSubtitleDraft,
                                        onValueChange = {
                                            pageSubtitleDraft = it
                                            if (pageNode != null) pageNode.subtitle = it else selectedPkg!!.subtitle = it
                                            saveData()
                                        },
                                        label = { Text("Subtitle") },
                                        placeholder = { Text("Optional summary") },
                                        modifier = Modifier.fillMaxWidth(),
                                        minLines = 1,
                                        maxLines = 3,
                                        shape = RoundedCornerShape(0.dp)
                                    )
                                } else {
                                    Text(
                                        pageSubtitleDraft,
                                        style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 24.sp),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            if (isEditMode || pageContentDraft.isNotBlank()) {
                                Spacer(Modifier.height(16.dp))
                                if (isEditMode) {
                                    OutlinedTextField(
                                        value = pageContentEditor,
                                        onValueChange = {
                                            val updatedFormats = adjustFormatRangesForTextChange(
                                                pageContentFormatsDraft,
                                                pageContentEditor.text,
                                                it.text
                                            )
                                            pageContentDraft = it.text
                                            pageContentFormatsDraft = updatedFormats
                                            if (pageNode != null) {
                                                pageNode.content = it.text
                                                pageNode.contentFormats = updatedFormats.toMutableList()
                                            } else {
                                                selectedPkg!!.content = it.text
                                                selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                                            }
                                            pageContentEditor = it.copy(
                                                annotatedString = buildLinkedContent(it.text, pageContentLinks, updatedFormats)
                                            )
                                            saveData()
                                        },
                                        label = { Text("Main content") },
                                        placeholder = { Text("Write here") },
                                        modifier = Modifier.fillMaxWidth(),
                                        minLines = 7,
                                        shape = RoundedCornerShape(0.dp)
                                    )
                                    TextButton(onClick = { insertMarkdownTable() }) {
                                        Text("Insert table")
                                    }
                                    if (selectedPhrase.isNotBlank()) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            TextButton(onClick = { applyPageFormat("bold") }) { Text("B", fontWeight = FontWeight.Bold) }
                                            TextButton(onClick = { applyPageFormat("italic") }) { Text("I", fontStyle = androidx.compose.ui.text.font.FontStyle.Italic) }
                                            TextButton(onClick = { applyPageFormat("underline") }) { Text("U", textDecoration = TextDecoration.Underline) }
                                            TextButton(onClick = { applyPageFormat("highlight") }) { Text("Highlight") }
                                            TextButton(onClick = { applyPageFormat("code") }) { Text("Code") }
                                            TextButton(onClick = { applyBulletList() }) { Text("• List") }
                                            TextButton(onClick = { openLinkPickerForSelection() }) { Text("Link") }
                                            matchingItemsForSelection.forEach { match ->
                                                TextButton(onClick = {
                                                    val occurrence = countPhraseOccurrencesBefore(
                                                        pageContentEditor.text, selectedPhrase, selectionStart
                                                    )
                                                    addPageContentLink(match.id, selectedPhrase, occurrence)
                                                    pageContentEditor = pageContentEditor.copy(selection = TextRange.Zero)
                                                }) {
                                                    Text("Link to ${match.title}")
                                                }
                                            }
                                        }
                                    }
                                    if (pageContentLinks.isNotEmpty()) {
                                        Spacer(Modifier.height(8.dp))
                                        Text(
                                            "Linked phrases",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        pageContentLinks.forEach { link ->
                                            val destination = itemReferences.firstOrNull { it.id == link.targetItemId }
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    "${link.phrase} → ${destination?.title ?: "Unavailable item"}",
                                                    modifier = Modifier.weight(1f),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                TextButton(onClick = {
                                                    pendingContentLinkItemId = currentPageItemId
                                                    pendingContentLinkPhrase = link.phrase
                                                    pendingContentLinkOccurrence = link.occurrence
                                                    contentLinkSearch = ""
                                                    showContentLinkPicker = true
                                                }) { Text("Change") }
                                                TextButton(onClick = {
                                                    val updated = pageContentLinks.filterNot { it.id == link.id }.toMutableList()
                                                    if (pageNode != null) pageNode.contentLinks = updated
                                                    else selectedPkg!!.contentLinks = updated
                                                    saveData()
                                                }) { Text("Remove") }
                                            }
                                        }
                                    }
                                } else {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text(
                                            "Main content",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        val linkedContent = buildLinkedContent(pageContentDraft, pageContentLinks, pageContentFormatsDraft)
                                        val tables = parseMarkdownTables(pageContentDraft)
                                        var contentCursor = 0
                                        tables.forEach { table ->
                                            if (table.start > contentCursor) {
                                                val segment = linkedContent.subSequence(contentCursor, table.start)
                                                ClickableText(
                                                    text = segment,
                                                    style = MaterialTheme.typography.bodyLarge.copy(
                                                        lineHeight = 25.sp,
                                                        color = MaterialTheme.colorScheme.onSurface
                                                    ),
                                                    onClick = { offset ->
                                                        segment.getStringAnnotations("linked-item", offset, offset)
                                                            .firstOrNull()?.let { annotation ->
                                                                itemReferences.firstOrNull { it.id == annotation.item }?.let { openItemReference(it) }
                                                            }
                                                    }
                                                )
                                            }
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .horizontalScroll(rememberScrollState())
                                                    .padding(vertical = 8.dp)
                                            ) {
                                                val columnCount = (table.rows.maxOfOrNull { it.size } ?: 1).coerceAtLeast(1)
                                                table.rows.forEachIndexed { rowIndex, row ->
                                                    Row {
                                                        repeat(columnCount) { columnIndex ->
                                                            Box(
                                                                modifier = Modifier
                                                                    .widthIn(min = 112.dp)
                                                                    .weight(1f)
                                                                    .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
                                                                    .background(
                                                                        if (rowIndex == 0) MaterialTheme.colorScheme.surfaceVariant
                                                                        else MaterialTheme.colorScheme.surface
                                                                    )
                                                                    .padding(horizontal = 10.dp, vertical = 9.dp)
                                                            ) {
                                                                Text(
                                                                    row.getOrElse(columnIndex) { "" },
                                                                    style = if (rowIndex == 0) MaterialTheme.typography.labelLarge
                                                                    else MaterialTheme.typography.bodyMedium,
                                                                    fontWeight = if (rowIndex == 0) FontWeight.SemiBold else FontWeight.Normal,
                                                                    color = MaterialTheme.colorScheme.onSurface
                                                                )
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            contentCursor = table.end
                                        }
                                        if (contentCursor < pageContentDraft.length) {
                                            val segment = linkedContent.subSequence(contentCursor, pageContentDraft.length)
                                            ClickableText(
                                                text = segment,
                                                style = MaterialTheme.typography.bodyLarge.copy(
                                                    lineHeight = 25.sp,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                ),
                                                onClick = { offset ->
                                                    segment.getStringAnnotations("linked-item", offset, offset)
                                                        .firstOrNull()?.let { annotation ->
                                                            itemReferences.firstOrNull { it.id == annotation.item }?.let { openItemReference(it) }
                                                        }
                                                }
                                            )
                                        }
                                    }
                                }
                            }

                            if (isEditMode || pageFieldsDraft.isNotEmpty()) {
                                Spacer(Modifier.height(20.dp))
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                    Text("Custom fields", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                                    if (isEditMode) {
                                        TextButton(onClick = {
                                            var number = pageFieldsDraft.size + 1
                                            var fieldName = "Field $number"
                                            while (pageFieldsDraft.any { it.first.equals(fieldName, ignoreCase = true) }) {
                                                number++
                                                fieldName = "Field $number"
                                            }
                                            pageFieldsDraft = pageFieldsDraft + (fieldName to "")
                                            persistPageFields()
                                        }) { Text("Add field") }
                                    }
                                }
                                Spacer(Modifier.height(6.dp))
                                pageFieldsDraft.forEachIndexed { index, field ->
                                    if (isEditMode) {
                                        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                                            OutlinedTextField(
                                                value = field.first,
                                                onValueChange = { newName ->
                                                    if (pageFieldsDraft.withIndex().any { it.index != index && it.value.first.equals(newName, ignoreCase = true) }) {
                                                        Toast.makeText(context, "Field names must be unique.", Toast.LENGTH_SHORT).show()
                                                    } else {
                                                        pageFieldsDraft = pageFieldsDraft.toMutableList().also { it[index] = newName to it[index].second }
                                                        persistPageFields()
                                                    }
                                                },
                                                label = { Text("Field name") },
                                                singleLine = true,
                                                modifier = Modifier.fillMaxWidth(),
                                                shape = RoundedCornerShape(0.dp)
                                            )
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                OutlinedTextField(
                                                    value = field.second,
                                                    onValueChange = { newValue ->
                                                        pageFieldsDraft = pageFieldsDraft.toMutableList().also { it[index] = it[index].first to newValue }
                                                        persistPageFields()
                                                    },
                                                    label = { Text("Value") },
                                                    modifier = Modifier.weight(1f),
                                                    shape = RoundedCornerShape(0.dp)
                                                )
                                                TextButton(onClick = {
                                                    pageFieldsDraft = pageFieldsDraft.filterIndexed { i, _ -> i != index }
                                                    persistPageFields()
                                                }) { Text("Remove") }
                                            }
                                        }
                                    } else {
                                        Column(modifier = Modifier.fillMaxWidth()) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                                                verticalAlignment = Alignment.Top
                                            ) {
                                                Text(
                                                    field.first,
                                                    modifier = Modifier.weight(0.38f),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                Text(
                                                    field.second,
                                                    modifier = Modifier.weight(0.62f),
                                                    style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 23.sp),
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                            Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                        }
                                    }
                                }
                            }

                            val currentItemId = pageNode?.id ?: selectedPkg!!.id
                            val pageRelationships = relationships.filter {
                                it.sourceItemId == currentItemId || it.targetItemId == currentItemId
                            }

                            if (pageRelationships.isNotEmpty() || isEditMode) {
                                Spacer(Modifier.height(24.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        "Relationships",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isEditMode) {
                                        TextButton(onClick = { openRelationshipEditor(currentItemId = currentItemId) }) {
                                            Text("Add")
                                        }
                                    }
                                }
                                pageRelationships.forEach { relationship ->
                                    val isSource = relationship.sourceItemId == currentItemId
                                    val otherItemId = if (isSource) relationship.targetItemId else relationship.sourceItemId
                                    val otherItem = itemReferences.firstOrNull { it.id == otherItemId }
                                    if (otherItem != null) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable { openItemReference(otherItem) }
                                                .padding(vertical = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                val relationshipText = when {
                                                    !relationship.isDirectional -> "${relationship.label}  —  ${otherItem.title}"
                                                    isSource -> "${relationship.label}  →  ${otherItem.title}"
                                                    else -> "${otherItem.title}  →  ${relationship.label}  →  this item"
                                                }
                                                Text(
                                                    relationshipText,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                if (relationship.description.isNotBlank()) {
                                                    Spacer(Modifier.height(3.dp))
                                                    Text(
                                                        relationship.description,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                            }
                                            if (isEditMode) {
                                                TextButton(onClick = { openRelationshipEditor(relationship, currentItemId) }) {
                                                    Text("Edit")
                                                }
                                                TextButton(onClick = {
                                                    relationships = relationships.filterNot { it.id == relationship.id }
                                                    saveRelationships()
                                                }) {
                                                    Text("Remove", color = MaterialTheme.colorScheme.error)
                                                }
                                            } else {
                                                Text("›", color = MaterialTheme.colorScheme.outline, fontSize = 22.sp)
                                            }
                                        }
                                        Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                    }
                                }
                            }

                            if (pageChildren.isNotEmpty() || isEditMode) {
                                Spacer(Modifier.height(24.dp))
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        "Items",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isEditMode && !selectionMode) TextButton(onClick = { selectionMode = true }) { Text("Select") }
                                    if (isEditMode) TextButton(onClick = { newNodeTitle = ""; showAddNodeDialog = true }) { Text("Add item") }
                                }
                                Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                            }
                        }
                    }
                    itemsIndexed(pageChildren.toList(), key = { _, node -> node.id }) { index, node ->
                        NodeRow(node, 0, index, pageChildren.size, isEditMode, selectionMode, selectedNodeIds,
                            onSelect = { id, selected -> selectedNodeIds = if (selected) selectedNodeIds + id else selectedNodeIds - id },
                            onLongPress = { if (isEditMode) { selectionMode = true; selectedNodeIds = selectedNodeIds + node.id } },
                            onClick = {
                                if (selectionMode) {
                                    selectedNodeIds = if (selectedNodeIds.contains(node.id)) selectedNodeIds - node.id else selectedNodeIds + node.id
                                } else {
                                    currentPathIds = currentPathIds + node.id
                                }
                            },
                            onMove = { from, to ->
                                if (to in pageChildren.indices) {
                                    val moved = pageChildren.removeAt(from)
                                    pageChildren.add(to, moved)
                                    saveData()
                                }
                            },
                            onMark = { node.isMarked = !node.isMarked; saveData() }
                        )
                    }
                }
            }
        }
    }

    if (showCreateWorkspaceDialog) {
        AlertDialog(
            onDismissRequest = { showCreateWorkspaceDialog = false },
            title = { Text("New workspace") },
            text = {
                OutlinedTextField(value = newWorkspaceName, onValueChange = { newWorkspaceName = it }, label = { Text("Workspace name") }, singleLine = true)
            },
            confirmButton = { TextButton(onClick = { createWorkspace(newWorkspaceName) }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showCreateWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showWorkspaceActions) {
        val targetWorkspace = workspaces.firstOrNull { it.id == workspaceActionTargetId }
        AlertDialog(
            onDismissRequest = { showWorkspaceActions = false; workspaceActionTargetId = null },
            title = { Text(targetWorkspace?.name ?: "Workspace") },
            text = { Text("What would you like to do with this workspace?") },
            confirmButton = {
                Row {
                    TextButton(onClick = {
                        renameWorkspaceName = targetWorkspace?.name ?: ""
                        showWorkspaceActions = false
                        showRenameWorkspaceDialog = true
                    }) { Text("Rename") }
                    TextButton(
                        enabled = workspaces.size > 1,
                        onClick = {
                            deleteWorkspaceConfirmation = ""
                            showWorkspaceActions = false
                            showDeleteWorkspaceDialog = true
                        },
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                    ) { Text("Delete") }
                }
            },
            dismissButton = {
                TextButton(onClick = { showWorkspaceActions = false; workspaceActionTargetId = null }) { Text("Cancel") }
            }
        )
    }

    if (showRenameWorkspaceDialog) {
        AlertDialog(
            onDismissRequest = { showRenameWorkspaceDialog = false },
            title = { Text("Rename workspace") },
            text = {
                OutlinedTextField(value = renameWorkspaceName, onValueChange = { renameWorkspaceName = it }, label = { Text("Workspace name") }, singleLine = true)
            },
            confirmButton = { TextButton(onClick = { renameActiveWorkspace(renameWorkspaceName) }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { showRenameWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showDeleteWorkspaceDialog) {
        val workspaceToDelete = activeWorkspace
        AlertDialog(
            onDismissRequest = { showDeleteWorkspaceDialog = false },
            title = { Text("Delete workspace permanently?") },
            text = {
                Column {
                    Text("This permanently deletes the workspace and all of its items. This cannot be undone.")
                    Spacer(Modifier.height(12.dp))
                    Text("Type the exact workspace name to confirm: " + (workspaces.firstOrNull { it.id == workspaceActionTargetId }?.name ?: workspaceToDelete?.name ?: ""))
                    OutlinedTextField(value = deleteWorkspaceConfirmation, onValueChange = { deleteWorkspaceConfirmation = it }, label = { Text("Workspace name") }, singleLine = true)
                }
            },
            confirmButton = {
                TextButton(
                    enabled = workspaceActionTargetId != null && workspaces.size > 1 && deleteWorkspaceConfirmation == (workspaces.firstOrNull { it.id == workspaceActionTargetId }?.name ?: ""),
                    onClick = { deleteActiveWorkspace() },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("Delete permanently") }
            },
            dismissButton = { TextButton(onClick = { showDeleteWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showContentLinkPicker) {
        val sourceItemId = pendingContentLinkItemId
        val filteredLinkTargets = itemReferences.filter { reference ->
            reference.id != sourceItemId &&
                (contentLinkSearch.isBlank() ||
                    reference.title.contains(contentLinkSearch, ignoreCase = true) ||
                    reference.breadcrumb.contains(contentLinkSearch, ignoreCase = true))
        }.take(50)
        AlertDialog(
            onDismissRequest = { showContentLinkPicker = false },
            title = { Text("Link selected text") },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth().heightIn(max = 440.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "\"${pendingContentLinkPhrase}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = contentLinkSearch,
                        onValueChange = { contentLinkSearch = it },
                        label = { Text("Find destination item") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 280.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        filteredLinkTargets.forEach { reference ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { savePendingContentLink(reference.id) }
                                    .padding(horizontal = 4.dp, vertical = 10.dp)
                            ) {
                                Text(reference.title, fontWeight = FontWeight.Medium)
                                Text(
                                    reference.breadcrumb,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = { TextButton(onClick = { showContentLinkPicker = false }) { Text("Cancel") } }
        )
    }

    if (showRelationshipDialog) {
        val filteredRelationshipTargets = itemReferences.filter { reference ->
            reference.id != (currentPath.lastOrNull()?.id ?: selectedPkgId) &&
                (relationshipTargetSearch.isBlank() ||
                    reference.title.contains(relationshipTargetSearch, ignoreCase = true) ||
                    reference.breadcrumb.contains(relationshipTargetSearch, ignoreCase = true))
        }.take(40)
        val currentRelationshipItemId = currentPath.lastOrNull()?.id ?: selectedPkgId.orEmpty()
        AlertDialog(
            onDismissRequest = { showRelationshipDialog = false; editingRelationshipId = null },
            title = { Text(if (editingRelationshipId == null) "Add relationship" else "Edit relationship") },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 520.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = relationshipTargetSearch,
                        onValueChange = {
                            relationshipTargetSearch = it
                            relationshipTargetId = null
                        },
                        label = { Text("Find item") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 170.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        filteredRelationshipTargets.forEach { reference ->
                            val selected = relationshipTargetId == reference.id
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface)
                                    .clickable {
                                        relationshipTargetId = reference.id
                                        relationshipTargetSearch = reference.title
                                    }
                                    .padding(horizontal = 10.dp, vertical = 9.dp)
                            ) {
                                Text(
                                    reference.title,
                                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    reference.breadcrumb,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                    OutlinedTextField(
                        value = relationshipLabelDraft,
                        onValueChange = { relationshipLabelDraft = it },
                        label = { Text("Relationship type") },
                        placeholder = { Text("e.g. depends on, contains, influences") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = relationshipDescriptionDraft,
                        onValueChange = { relationshipDescriptionDraft = it },
                        label = { Text("Description (optional)") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Directional", modifier = Modifier.weight(1f))
                        Switch(
                            checked = relationshipIsDirectional,
                            onCheckedChange = { relationshipIsDirectional = it }
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = relationshipTargetId != null &&
                        relationshipTargetId != currentRelationshipItemId &&
                        relationshipLabelDraft.isNotBlank(),
                    onClick = { saveRelationship(currentRelationshipItemId) }
                ) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showRelationshipDialog = false; editingRelationshipId = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showFilterDialog) {
        val filteredCollections = packages.filter { it.title.contains(filterSearchQuery, ignoreCase = true) }
        AlertDialog(
            onDismissRequest = { showFilterDialog = false }, title = { Text("Filter Items") },
            text = { Column { OutlinedTextField(value = filterSearchQuery, onValueChange = { filterSearchQuery = it }, label = { Text("Search...") }, modifier = Modifier.fillMaxWidth(), singleLine = true); Spacer(Modifier.height(12.dp)); LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) { item { DropdownMenuItem(text = { Text("All Items", fontWeight = FontWeight.Bold) }, onClick = { searchFilterPkgId = null; showFilterDialog = false }); Divider() }; items(filteredCollections) { pkg -> DropdownMenuItem(text = { Text(pkg.title) }, onClick = { searchFilterPkgId = pkg.id; showFilterDialog = false }) } } } },
            confirmButton = { TextButton(onClick = { showFilterDialog = false }) { Text("Close") } }
        )
    }
    
    if (showTransferDialog && selectedPkg != null) {
        val currentTargetPkg = packages.find { it.id == transferTargetPkgId }
        val currentTargetPath = if (currentTargetPkg != null) {
            val p = mutableListOf<Node>(); var c = currentTargetPkg.nodes
            for (id in transferNodePathIds) { val f = c.find { it.id == id }; if (f != null) { p.add(f); c = f.nodes } else break }
            p
        } else emptyList()
        val currentTargetNodes = if (currentTargetPkg != null) { if (currentTargetPath.isEmpty()) currentTargetPkg.nodes else currentTargetPath.last().nodes } else mutableListOf()

        AlertDialog(
            onDismissRequest = { showTransferDialog = false }, title = { Text(if (currentTargetPkg == null) "Move to Item" else "Move to: ${currentTargetPkg.title}") },
            text = {
                Column {
                    OutlinedTextField(value = transferSearchQuery, onValueChange = { transferSearchQuery = it }, label = { Text(if (currentTargetPkg == null) "Search items..." else "Search items...") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    Spacer(Modifier.height(8.dp))
                    if (currentTargetPkg != null) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                            TextButton(onClick = { if (currentTargetPath.isNotEmpty()) transferNodePathIds = transferNodePathIds.dropLast(1) else transferTargetPkgId = null }) { Text("← Back") }
                            Spacer(Modifier.weight(1f))
                            Button(onClick = {
                                val extracted = mutableListOf<Node>()
                                fun extractNodes(nodes: MutableList<Node>, ids: Set<String>, ext: MutableList<Node>) {
                                    val it = nodes.iterator(); while (it.hasNext()) { val n = it.next(); if (ids.contains(n.id)) { ext.add(n); it.remove() } else { extractNodes(n.nodes, ids, ext) } }
                                }
                                packages.forEach { extractNodes(it.nodes, selectedNodeIds, extracted) }
                                currentTargetNodes.addAll(extracted); saveData(); showTransferDialog = false; selectionMode = false; selectedNodeIds = emptySet()
                                Toast.makeText(context, "Transferred to ${currentTargetPkg.title}!", Toast.LENGTH_SHORT).show()
                            }) { Text("Transfer Here") }
                        }
                        Divider()
                    }
                    LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) {
                        if (currentTargetPkg == null) {
                            val filteredPkgs = packages.filter { it.title.contains(transferSearchQuery, ignoreCase = true) }
                            items(filteredPkgs) { pkg -> TextButton(onClick = { transferTargetPkgId = pkg.id; transferNodePathIds = emptyList() }, modifier = Modifier.fillMaxWidth()) { Text(pkg.title, modifier = Modifier.fillMaxWidth().padding(8.dp)) } }
                        } else {
                            val filteredNodes = currentTargetNodes.filter { it.title.contains(transferSearchQuery, ignoreCase = true) }
                            items(filteredNodes) { node -> TextButton(onClick = { transferNodePathIds = transferNodePathIds + node.id }, modifier = Modifier.fillMaxWidth()) { Text(node.title, modifier = Modifier.fillMaxWidth().padding(8.dp)) } }
                        }
                    }
                }
            }, confirmButton = {}, dismissButton = { TextButton(onClick = { showTransferDialog = false }) { Text("Cancel") } }
        )
    }

    if (showPasteDialog) {
        AlertDialog(
            onDismissRequest = { showPasteDialog = false }, title = { Text("Paste Text Structure") },
            text = { Column { Text("Paste your numbered text below.", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline); Spacer(Modifier.height(8.dp)); OutlinedTextField(value = pasteText, onValueChange = { pasteText = it }, modifier = Modifier.fillMaxWidth().height(250.dp), singleLine = false, maxLines = 20) } },
            confirmButton = { TextButton(onClick = { if (pasteText.isNotBlank()) { parseAndImport(pasteText); pasteText = ""; showPasteDialog = false } }) { Text("Import") } },
            dismissButton = { TextButton(onClick = { showPasteDialog = false }) { Text("Cancel") } }
        )
    }

    if (showRenameDialog) {
        AlertDialog(
            onDismissRequest = { showRenameDialog = false }, title = { Text("Rename item") },
            text = { OutlinedTextField(value = renameText, onValueChange = { renameText = it }, label = { Text("Enter new name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (renameText.isNotBlank() && renameTargetId != null) { if (isRenamingCollection) packages.find { it.id == renameTargetId }?.title = renameText else packages.forEach { renameNode(it.nodes, renameTargetId!!, renameText) }; saveData(); showRenameDialog = false; selectionMode = false; selectedNodeIds = emptySet() } }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { showRenameDialog = false }) { Text("Cancel") } }
        )
    }

    if (showAddNodeDialog && isEditMode) {
        AlertDialog(
            onDismissRequest = { showAddNodeDialog = false }, title = { Text("New Item") },
            text = { OutlinedTextField(value = newNodeTitle, onValueChange = { newNodeTitle = it }, label = { Text("Enter name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (newNodeTitle.isNotBlank()) { val newNodes = if (currentPath.isEmpty()) selectedPkg?.nodes else currentPath.last().nodes; newNodes?.add(Node(title = newNodeTitle)); saveData(); newNodeTitle = ""; showAddNodeDialog = false } }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showAddNodeDialog = false }) { Text("Cancel") } }
        )
    }

    if (showAddCollectionDialog && isEditMode) {
        AlertDialog(
            onDismissRequest = { showAddCollectionDialog = false }, title = { Text("New Item") },
            text = { OutlinedTextField(value = newCollectionTitle, onValueChange = { newCollectionTitle = it }, label = { Text("Item name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (isEditMode && newCollectionTitle.isNotBlank()) { packages = packages + LibraryPackage(title = newCollectionTitle); saveData(); newCollectionTitle = ""; showAddCollectionDialog = false } }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showAddCollectionDialog = false }) { Text("Cancel") } }
        )
    }
}

@Composable
fun CustomThemeSwitch(isDarkMode: Boolean, onToggle: (Boolean) -> Unit) {
    val trackWidth = 64.dp; val trackHeight = 32.dp; val thumbSize = 28.dp
    val offsetX by animateDpAsState(if (isDarkMode) trackWidth - thumbSize - 2.dp else 2.dp)
    val trackColor = if (isDarkMode) Color(0xFF1E232B) else Color(0xFFF1F3F5)
    val thumbColor = if (isDarkMode) Color.White else Color(0xFF1E232B)
    Box(modifier = Modifier.width(trackWidth).height(trackHeight).clip(RoundedCornerShape(trackHeight / 2)).background(trackColor).clickable { onToggle(!isDarkMode) }, contentAlignment = Alignment.CenterStart) {
        Row(modifier = Modifier.fillMaxSize().padding(horizontal = 6.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("☀️", fontSize = 14.sp); Text("🌙", fontSize = 14.sp)
        }
        Box(modifier = Modifier.padding(start = offsetX).size(thumbSize).clip(CircleShape).background(thumbColor), contentAlignment = Alignment.Center) {
            Text(if (isDarkMode) "🌙" else "☀️", fontSize = 14.sp)
        }
    }
}

@Composable
fun HighlightText(text: String, query: String, style: TextStyle = MaterialTheme.typography.bodyLarge) {
    if (query.isBlank()) { Text(text, style = style); return }
    val startIdx = text.lowercase().indexOf(query.lowercase())
    if (startIdx == -1) { Text(text, style = style) } 
    else {
        val annotated = buildAnnotatedString {
            append(text.substring(0, startIdx))
            withStyle(style = SpanStyle(background = MaterialTheme.colorScheme.primaryContainer, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)) { append(text.substring(startIdx, startIdx + query.length)) }
            append(text.substring(startIdx + query.length))
        }
        Text(annotated, style = style)
    }
}

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun NodeRow(
    node: Node, depth: Int, index: Int, totalItems: Int, isEditMode: Boolean, selectionMode: Boolean, selectedNodeIds: Set<String>, 
    onSelect: (String, Boolean) -> Unit, onLongPress: (Node) -> Unit, onClick: () -> Unit, onMove: (Int, Int) -> Unit, onMark: (Node) -> Unit
) {
    var offsetY by remember { mutableStateOf(0f) }
    val rowHeightPx = with(LocalDensity.current) { 56.dp.toPx() }
    val isSelected = selectedNodeIds.contains(node.id)
    val bgColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else if (offsetY != 0f) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface

    Column(modifier = Modifier.padding(start = (depth * 8).dp).background(bgColor).graphicsLayer { translationY = offsetY; shadowElevation = if (offsetY != 0f) 8.dp.toPx() else 0f }.zIndex(if (offsetY != 0f) 1f else 0f)) {
        Surface(color = bgColor, modifier = Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .combinedClickable(onClick = onClick, onLongClick = { if (isEditMode) onLongPress(node) })
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        node.title,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                    )
                    if (node.subtitle.isNotBlank() && !isEditMode) {
                        Spacer(Modifier.height(3.dp))
                        Text(
                            node.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                if (!isEditMode) {
                    Text("›", fontSize = 24.sp, color = MaterialTheme.colorScheme.outline, modifier = Modifier.padding(start = 12.dp))
                }
                if (isEditMode) {
                    Text(if (node.isMarked) "★" else "☆", fontSize = 18.sp, modifier = Modifier.clickable { onMark(node) }.padding(horizontal = 8.dp))

                    Text("≡", fontSize = 22.sp, color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.outline, modifier = Modifier.padding(horizontal = 12.dp).pointerInput(Unit) {
                        detectDragGestures(
                            onDragEnd = { val rowsMoved = (offsetY / rowHeightPx).roundToInt(); val targetIndex = (index + rowsMoved).coerceIn(0, totalItems - 1); if (targetIndex != index) onMove(index, targetIndex); offsetY = 0f },
                            onDragCancel = { offsetY = 0f }, onDrag = { change, dragAmount -> change.consume(); offsetY += dragAmount.y }
                        )
                    })
                }
            }
        }
        Divider(color = MaterialTheme.colorScheme.surfaceVariant)
    }
}

fun countNodes(nodes: List<Node>): Int {
    var count = nodes.size
    nodes.forEach { count += countNodes(it.nodes) }
    return count
}
) {
            cursor = open + 2
            continue
        }
        if (open > 0 && text[open - 1] == '\\') {
            cursor = open + 1
            continue
        }
        val close = text.indexOf('

fun parseMarkdownTables(text: String): List<MarkdownTableBlock> {
    val lines = text.split('\n')
    val offsets = IntArray(lines.size)
    for (i in 1 until lines.size) offsets[i] = offsets[i - 1] + lines[i - 1].length + 1

    fun cells(line: String): List<String>? {
        val trimmed = line.trim()
        if (trimmed.count { it == '|' } < 2) return null
        return trimmed.removePrefix("|").removeSuffix("|").split('|').map { it.trim() }
    }

    fun isSeparator(line: String): Boolean {
        val row = cells(line) ?: return false
        return row.isNotEmpty() && row.all { it.matches(Regex(":?-{3,}:?")) }
    }

    val tables = mutableListOf<MarkdownTableBlock>()
    var i = 0
    while (i < lines.size - 1) {
        val header = cells(lines[i])
        if (header == null || !isSeparator(lines[i + 1])) {
            i++
            continue
        }
        val rows = mutableListOf(header)
        var j = i + 2
        while (j < lines.size) {
            val row = cells(lines[j]) ?: break
            if (isSeparator(lines[j])) break
            rows.add(row)
            j++
        }
        val last = (j - 1).coerceAtLeast(i + 1)
        var end = offsets[last] + lines[last].length
        if (end < text.length && text[end] == '\n') end++
        tables.add(MarkdownTableBlock(offsets[i], end, rows))
        i = j
    }
    return tables
}

data class ContentFormatRange(
    val start: Int,
    val end: Int,
    val format: String
) {
    fun toJson(): JSONObject = JSONObject()
        .put("start", start)
        .put("end", end)
        .put("format", format)

    companion object {
        fun fromJson(obj: JSONObject) = ContentFormatRange(
            start = obj.optInt("start", 0),
            end = obj.optInt("end", 0),
            format = obj.optString("format", "bold")
        )
    }
}

fun adjustFormatRangesForTextChange(
    ranges: List<ContentFormatRange>,
    oldText: String,
    newText: String
): List<ContentFormatRange> {
    if (oldText == newText) return ranges
    var prefix = 0
    while (prefix < oldText.length && prefix < newText.length && oldText[prefix] == newText[prefix]) prefix++
    var suffix = 0
    while (
        suffix < oldText.length - prefix &&
        suffix < newText.length - prefix &&
        oldText[oldText.length - 1 - suffix] == newText[newText.length - 1 - suffix]
    ) suffix++
    val oldEnd = oldText.length - suffix
    val newEnd = newText.length - suffix
    val delta = newText.length - oldText.length

    return ranges.mapNotNull { range ->
        when {
            range.end <= prefix -> range
            range.start >= oldEnd -> range.copy(start = range.start + delta, end = range.end + delta)
            range.start <= prefix && range.end >= oldEnd ->
                range.copy(end = (range.end + delta).coerceAtLeast(range.start + 1))
            range.start < prefix ->
                range.copy(end = prefix).takeIf { it.start < it.end }
            range.end > oldEnd ->
                range.copy(start = newEnd, end = range.end + delta).takeIf { it.start < it.end }
            else -> null
        }
    }.filter { it.start >= 0 && it.end <= newText.length && it.start < it.end }
}

data class Node(
    var id: String = UUID.randomUUID().toString(),
    var title: String = "",
    var nodes: MutableList<Node> = mutableListOf(),
    var isMarked: Boolean = false,
    var subtitle: String = "",
    var content: String = "",
    var customFields: MutableMap<String, String> = mutableMapOf(),
    var contentLinks: MutableList<ContentLink> = mutableListOf(),
    var contentFormats: MutableList<ContentFormatRange> = mutableListOf()
) {
    fun toJson(): JSONObject {
        val obj = JSONObject()
            .put("id", id)
            .put("title", title)
            .put("isMarked", isMarked)
            .put("subtitle", subtitle)
            .put("content", content)
        val arr = JSONArray()
        nodes.forEach { arr.put(it.toJson()) }
        val fields = JSONObject()
        customFields.forEach { (key, value) -> fields.put(key, value) }
        val links = JSONArray()
        contentLinks.forEach { links.put(it.toJson()) }
        val formats = JSONArray()
        contentFormats.forEach { formats.put(it.toJson()) }
        return obj.put("nodes", arr).put("customFields", fields)
            .put("contentLinks", links).put("contentFormats", formats)
    }

    companion object {
        fun fromJson(obj: JSONObject): Node {
            val arr = obj.optJSONArray("nodes") ?: obj.optJSONArray("children") ?: JSONArray()
            val childNodes = mutableListOf<Node>()
            for (i in 0 until arr.length()) childNodes.add(fromJson(arr.getJSONObject(i)))
            val fieldsObject = obj.optJSONObject("customFields") ?: JSONObject()
            val fields = mutableMapOf<String, String>()
            val keys = fieldsObject.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                fields[key] = fieldsObject.optString(key, "")
            }
            val linkArray = obj.optJSONArray("contentLinks") ?: JSONArray()
            val contentLinks = (0 until linkArray.length()).mapNotNull { index ->
                runCatching { ContentLink.fromJson(linkArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            val formatArray = obj.optJSONArray("contentFormats") ?: JSONArray()
            val contentFormats = (0 until formatArray.length()).mapNotNull { index ->
                runCatching { ContentFormatRange.fromJson(formatArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            return Node(
                id = obj.optString("id", UUID.randomUUID().toString()),
                title = obj.optString("title", "Untitled"),
                nodes = childNodes,
                isMarked = obj.optBoolean("isMarked", false),
                subtitle = obj.optString("subtitle", ""),
                content = obj.optString("content", ""),
                customFields = fields,
                contentLinks = contentLinks,
                contentFormats = contentFormats
            )
        }
    }
}

data class LibraryPackage(
    var id: String = UUID.randomUUID().toString(),
    var title: String = "",
    var nodes: MutableList<Node> = mutableListOf(),
    var subtitle: String = "",
    var content: String = "",
    var customFields: MutableMap<String, String> = mutableMapOf(),
    var contentLinks: MutableList<ContentLink> = mutableListOf(),
    var contentFormats: MutableList<ContentFormatRange> = mutableListOf()
) {
    fun toJson(): JSONObject {
        val obj = JSONObject()
            .put("id", id)
            .put("title", title)
            .put("subtitle", subtitle)
            .put("content", content)
        val arr = JSONArray()
        nodes.forEach { arr.put(it.toJson()) }
        val fields = JSONObject()
        customFields.forEach { (key, value) -> fields.put(key, value) }
        val links = JSONArray()
        contentLinks.forEach { links.put(it.toJson()) }
        val formats = JSONArray()
        contentFormats.forEach { formats.put(it.toJson()) }
        return obj.put("nodes", arr).put("customFields", fields)
            .put("contentLinks", links).put("contentFormats", formats)
    }

    companion object {
        fun fromJson(obj: JSONObject): LibraryPackage {
            val arr = obj.optJSONArray("nodes") ?: JSONArray()
            val nodes = mutableListOf<Node>()
            for (i in 0 until arr.length()) nodes.add(Node.fromJson(arr.getJSONObject(i)))
            val fieldsObject = obj.optJSONObject("customFields") ?: JSONObject()
            val fields = mutableMapOf<String, String>()
            val keys = fieldsObject.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                fields[key] = fieldsObject.optString(key, "")
            }
            val linkArray = obj.optJSONArray("contentLinks") ?: JSONArray()
            val contentLinks = (0 until linkArray.length()).mapNotNull { index ->
                runCatching { ContentLink.fromJson(linkArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            val formatArray = obj.optJSONArray("contentFormats") ?: JSONArray()
            val contentFormats = (0 until formatArray.length()).mapNotNull { index ->
                runCatching { ContentFormatRange.fromJson(formatArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            return LibraryPackage(
                id = obj.optString("id", UUID.randomUUID().toString()),
                title = obj.optString("title", "Untitled Item"),
                nodes = nodes,
                subtitle = obj.optString("subtitle", ""),
                content = obj.optString("content", ""),
                customFields = fields,
                contentLinks = contentLinks,
                contentFormats = contentFormats
            )
        }
    }
}

data class ItemRelationship(
    val id: String = UUID.randomUUID().toString(),
    val sourceItemId: String,
    val targetItemId: String,
    var label: String,
    var description: String = "",
    var isDirectional: Boolean = true
) {
    fun toJson(): JSONObject = JSONObject()
        .put("id", id)
        .put("sourceItemId", sourceItemId)
        .put("targetItemId", targetItemId)
        .put("label", label)
        .put("description", description)
        .put("isDirectional", isDirectional)

    companion object {
        fun fromJson(obj: JSONObject) = ItemRelationship(
            id = obj.optString("id", UUID.randomUUID().toString()),
            sourceItemId = obj.optString("sourceItemId", ""),
            targetItemId = obj.optString("targetItemId", ""),
            label = obj.optString("label", "Related to"),
            description = obj.optString("description", ""),
            isDirectional = obj.optBoolean("isDirectional", true)
        )
    }
}

data class ItemReference(
    val id: String,
    val title: String,
    val packageId: String,
    val nodePathIds: List<String>,
    val breadcrumb: String
)

data class Workspace(
    val id: String = UUID.randomUUID().toString(),
    var name: String = ""
) {
    fun toJson(): JSONObject = JSONObject().put("id", id).put("name", name)
    companion object {
        fun fromJson(obj: JSONObject) = Workspace(
            id = obj.optString("id", UUID.randomUUID().toString()),
            name = obj.optString("name", "Workspace")
        )
    }
}

data class SearchResult(
    val node: Node,
    val pkg: LibraryPackage,
    val ancestorIds: List<String>,
    val pathNames: List<String>
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("knowledge-library-native", 0)
        setContent {
            var isDarkMode by remember { mutableStateOf(prefs.getBoolean("dark_mode", false)) }
            val carbonLight = lightColorScheme(
                primary = Color(0xFF0F62FE), onPrimary = Color.White,
                primaryContainer = Color(0xFFD0E2FF), onPrimaryContainer = Color(0xFF001D6C),
                secondary = Color(0xFF393939), onSecondary = Color.White,
                background = Color(0xFFF4F4F4), onBackground = Color(0xFF161616),
                surface = Color(0xFFFFFFFF), onSurface = Color(0xFF161616),
                surfaceVariant = Color(0xFFE0E0E0), onSurfaceVariant = Color(0xFF525252),
                outline = Color(0xFF8D8D8D), error = Color(0xFFDA1E28), onError = Color.White
            )
            val carbonDark = darkColorScheme(
                primary = Color(0xFF78A9FF), onPrimary = Color(0xFF002D9C),
                primaryContainer = Color(0xFF002D9C), onPrimaryContainer = Color(0xFFD0E2FF),
                secondary = Color(0xFFC6C6C6), onSecondary = Color(0xFF262626),
                background = Color(0xFF161616), onBackground = Color(0xFFF4F4F4),
                surface = Color(0xFF262626), onSurface = Color(0xFFF4F4F4),
                surfaceVariant = Color(0xFF393939), onSurfaceVariant = Color(0xFFC6C6C6),
                outline = Color(0xFF6F6F6F), error = Color(0xFFFF8389), onError = Color(0xFF161616)
            )
            val carbonShapes = Shapes(
                small = RoundedCornerShape(0.dp),
                medium = RoundedCornerShape(0.dp),
                large = RoundedCornerShape(0.dp)
            )
            MaterialTheme(
                colorScheme = if (isDarkMode) carbonDark else carbonLight,
                shapes = carbonShapes
            ) {
                Surface(color = MaterialTheme.colorScheme.background, modifier = Modifier.fillMaxSize()) {
                    LibraryApp(isDarkMode, { isDarkMode = it; prefs.edit().putBoolean("dark_mode", it).apply() })
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun LibraryApp(isDarkMode: Boolean, onToggleDarkMode: (Boolean) -> Unit) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val prefs = context.getSharedPreferences("knowledge-library-native", 0)
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()

    var workspaces by remember { mutableStateOf<List<Workspace>>(emptyList()) }
    var activeWorkspaceId by remember { mutableStateOf<String?>(null) }
    var showWorkspaceMenu by remember { mutableStateOf(false) }
    var workspaceActionTargetId by remember { mutableStateOf<String?>(null) }
    var showWorkspaceActions by remember { mutableStateOf(false) }
    var showCreateWorkspaceDialog by remember { mutableStateOf(false) }
    var newWorkspaceName by remember { mutableStateOf("") }
    var showRenameWorkspaceDialog by remember { mutableStateOf(false) }
    var renameWorkspaceName by remember { mutableStateOf("") }
    var showDeleteWorkspaceDialog by remember { mutableStateOf(false) }
    var deleteWorkspaceConfirmation by remember { mutableStateOf("") }
    var isEditMode by remember { mutableStateOf(false) }

    var packages by remember { mutableStateOf<List<LibraryPackage>>(emptyList()) }
    var relationships by remember { mutableStateOf<List<ItemRelationship>>(emptyList()) }
    var showRelationshipDialog by remember { mutableStateOf(false) }
    var showContentLinkPicker by remember { mutableStateOf(false) }
    var pendingContentLinkItemId by remember { mutableStateOf<String?>(null) }
    var pendingContentLinkPhrase by remember { mutableStateOf("") }
    var pendingContentLinkOccurrence by remember { mutableStateOf(0) }
    var contentLinkSearch by remember { mutableStateOf("") }
    var editingRelationshipId by remember { mutableStateOf<String?>(null) }
    var relationshipTargetSearch by remember { mutableStateOf("") }
    var relationshipTargetId by remember { mutableStateOf<String?>(null) }
    var relationshipSourceIsCurrent by remember { mutableStateOf(true) }
    var relationshipLabelDraft by remember { mutableStateOf("") }
    var relationshipDescriptionDraft by remember { mutableStateOf("") }
    var relationshipIsDirectional by remember { mutableStateOf(true) }
    var selectedPkgId by remember { mutableStateOf<String?>(null) }
    var currentPathIds by remember { mutableStateOf<List<String>>(emptyList()) }
    var refreshCounter by remember { mutableStateOf(0) }
    
    val selectedPkg = packages.find { it.id == selectedPkgId }
    val currentPath = if (selectedPkg != null) {
        val path = mutableListOf<Node>(); var currentNodes = selectedPkg.nodes
        for (id in currentPathIds) {
            val foundNode = currentNodes.find { it.id == id }
            if (foundNode != null) { path.add(foundNode); currentNodes = foundNode.nodes } else break
        }
        path
    } else emptyList()
    
    val nodesToDisplay: MutableList<Node> = if (selectedPkg != null) {
        if (currentPath.isEmpty()) selectedPkg.nodes else currentPath.last().nodes
    } else mutableListOf()
    
    val itemReferences = remember(packages) {
        val refs = mutableListOf<ItemReference>()
        packages.forEach { pkg ->
            refs.add(ItemReference(pkg.id, pkg.title, pkg.id, emptyList(), pkg.title))
            fun addNested(nodes: List<Node>, parentPath: List<String>, parentNames: List<String>) {
                nodes.forEach { node ->
                    val path = parentPath + node.id
                    val names = parentNames + node.title
                    refs.add(ItemReference(node.id, node.title, pkg.id, path, names.joinToString(" / ")))
                    addNested(node.nodes, path, names)
                }
            }
            addNested(pkg.nodes, emptyList(), listOf(pkg.title))
        }
        refs
    }

    var searchQuery by remember { mutableStateOf("") }
    var searchScope by remember { mutableStateOf("all") }
    var searchFilterPkgId by remember { mutableStateOf<String?>(null) }
    var showFilterDialog by remember { mutableStateOf(false) }
    var filterSearchQuery by remember { mutableStateOf("") }
    
    var selectionMode by remember { mutableStateOf(false) }
    var selectedNodeIds by remember { mutableStateOf(setOf<String>()) }
    
    var showTransferDialog by remember { mutableStateOf(false) }
    var transferTargetPkgId by remember { mutableStateOf<String?>(null) }
    var transferNodePathIds by remember { mutableStateOf<List<String>>(emptyList()) }
    var transferSearchQuery by remember { mutableStateOf("") }

    var showAddCollectionDialog by remember { mutableStateOf(false) }
    var newCollectionTitle by remember { mutableStateOf("") }
    var showHomeActionsMenu by remember { mutableStateOf(false) }
    var showAddNodeDialog by remember { mutableStateOf(false) }
    var newNodeTitle by remember { mutableStateOf("") }
    var showRenameDialog by remember { mutableStateOf(false) }
    var renameText by remember { mutableStateOf("") }
    var renameTargetId by remember { mutableStateOf<String?>(null) }
    var isRenamingCollection by remember { mutableStateOf(false) }
    var showPasteDialog by remember { mutableStateOf(false) }
    var pasteText by remember { mutableStateOf("") }

    val searchResults = remember(searchQuery, packages, searchScope, searchFilterPkgId) {
        if (searchQuery.isBlank()) emptyList()
        else {
            val results = mutableListOf<SearchResult>()
            fun traverse(nodes: List<Node>, pkg: LibraryPackage, ancestors: List<String>, pathNames: List<String>) {
                for (node in nodes) {
                    val matches = node.title.contains(searchQuery, ignoreCase = true) ||
                        node.subtitle.contains(searchQuery, ignoreCase = true) ||
                        node.content.contains(searchQuery, ignoreCase = true) ||
                        node.customFields.any { (key, value) ->
                            key.contains(searchQuery, ignoreCase = true) || value.contains(searchQuery, ignoreCase = true)
                        }
                    if (matches) results.add(SearchResult(node, pkg, ancestors, pathNames))
                    traverse(node.nodes, pkg, ancestors + node.id, pathNames + node.title)
                }
            }
            if (searchScope == "concepts") packages.forEach { pkg -> traverse(pkg.nodes, pkg, emptyList(), listOf(pkg.title)) }
            else if (searchFilterPkgId != null) packages.find { it.id == searchFilterPkgId }?.let { traverse(it.nodes, it, emptyList(), listOf(it.title)) }
            else packages.forEach { pkg -> traverse(pkg.nodes, pkg, emptyList(), listOf(pkg.title)) }
            results
        }
    }

    BackHandler(enabled = selectedPkgId != null) {
        if (currentPathIds.isNotEmpty()) currentPathIds = currentPathIds.dropLast(1)
        else { selectedPkgId = null; selectionMode = false; selectedNodeIds = emptySet() }
    }

    fun deepCopy(node: Node): Node = Node(
        id = node.id,
        title = node.title,
        nodes = node.nodes.map { deepCopy(it) }.toMutableList(),
        isMarked = node.isMarked,
        subtitle = node.subtitle,
        content = node.content,
        customFields = node.customFields.toMutableMap(),
        contentLinks = node.contentLinks.toMutableList(),
        contentFormats = node.contentFormats.toMutableList()
    )
    fun deepCopyPackages(pkgs: List<LibraryPackage>): List<LibraryPackage> = pkgs.map { pkg ->
        LibraryPackage(
            id = pkg.id,
            title = pkg.title,
            nodes = pkg.nodes.map { deepCopy(it) }.toMutableList(),
            subtitle = pkg.subtitle,
            content = pkg.content,
            customFields = pkg.customFields.toMutableMap(),
            contentLinks = pkg.contentLinks.toMutableList(),
            contentFormats = pkg.contentFormats.toMutableList()
        )
    }

    fun persistWorkspaces() {
        val arr = JSONArray()
        workspaces.forEach { arr.put(it.toJson()) }
        prefs.edit()
            .putString("workspaces", arr.toString())
            .putString("active_workspace_id", activeWorkspaceId)
            .apply()
    }

    fun loadData(workspaceId: String) {
        try {
            val key = "workspace_data_" + workspaceId
            val arr = JSONArray(prefs.getString(key, "[]") ?: "[]")
            val list = mutableListOf<LibraryPackage>()
            for (i in 0 until arr.length()) list.add(LibraryPackage.fromJson(arr.getJSONObject(i)))
            packages = list
            val relationshipArray = JSONArray(
                prefs.getString("workspace_relationships_" + workspaceId, "[]") ?: "[]"
            )
            relationships = (0 until relationshipArray.length()).mapNotNull { index ->
                runCatching { ItemRelationship.fromJson(relationshipArray.getJSONObject(index)) }.getOrNull()
            }
            refreshCounter++
        } catch (e: Throwable) {
            e.printStackTrace()
            packages = emptyList()
        }
    }

    fun saveRelationships() {
        val arr = JSONArray()
        relationships.forEach { arr.put(it.toJson()) }
        activeWorkspaceId?.let { id ->
            prefs.edit().putString("workspace_relationships_" + id, arr.toString()).apply()
        }
    }

    fun saveData() {
        val arr = JSONArray()
        packages.forEach { arr.put(it.toJson()) }
        activeWorkspaceId?.let { id ->
            prefs.edit().putString("workspace_data_" + id, arr.toString()).apply()
        }
        // Keep the same item objects alive while a TextField is being edited.
        // Replacing each node here caused the active editor to lose its input state.
        packages = packages.toList()
        refreshCounter++
    }

    fun clearWorkspaceNavigation() {
        selectedPkgId = null
        currentPathIds = emptyList()
        searchQuery = ""
        searchFilterPkgId = null
        selectionMode = false
        selectedNodeIds = emptySet()
    }

    fun switchWorkspace(workspaceId: String) {
        if (workspaceId == activeWorkspaceId) return
        activeWorkspaceId = workspaceId
        persistWorkspaces()
        loadData(workspaceId)
        clearWorkspaceNavigation()
    }

    fun initializeWorkspaces() {
        try {
            val stored = prefs.getString("workspaces", null)
            val loaded = mutableListOf<Workspace>()
            if (!stored.isNullOrBlank()) {
                val arr = JSONArray(stored)
                for (i in 0 until arr.length()) loaded.add(Workspace.fromJson(arr.getJSONObject(i)))
            }
            if (loaded.isEmpty()) {
                // Preserve the previous single-library installation during migration.
                val initial = Workspace(name = "My Universe")
                workspaces = listOf(initial)
                activeWorkspaceId = initial.id
                val legacyData = prefs.getString("data", "[]") ?: "[]"
                prefs.edit().putString("workspace_data_" + initial.id, legacyData).apply()
                persistWorkspaces()
                loadData(initial.id)
            } else {
                workspaces = loaded
                val savedId = prefs.getString("active_workspace_id", null)
                val selected = loaded.firstOrNull { it.id == savedId } ?: loaded.first()
                activeWorkspaceId = selected.id
                persistWorkspaces()
                loadData(selected.id)
            }
        } catch (e: Throwable) {
            e.printStackTrace()
            val initial = Workspace(name = "My Universe")
            workspaces = listOf(initial)
            activeWorkspaceId = initial.id
            persistWorkspaces()
            loadData(initial.id)
        }
    }

    fun createWorkspace(name: String) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return
        if (workspaces.any { it.name.equals(cleanName, ignoreCase = true) }) {
            Toast.makeText(context, "A workspace with that name already exists.", Toast.LENGTH_LONG).show()
            return
        }
        val created = Workspace(name = cleanName)
        workspaces = (workspaces + created).sortedBy { it.name.lowercase() }
        activeWorkspaceId = created.id
        prefs.edit()
            .putString("workspace_data_" + created.id, "[]")
            .putString("workspace_relationships_" + created.id, "[]")
            .apply()
        persistWorkspaces()
        loadData(created.id)
        clearWorkspaceNavigation()
        newWorkspaceName = ""
        showCreateWorkspaceDialog = false
    }

    fun renameActiveWorkspace(name: String) {
        val cleanName = name.trim()
        val currentId = workspaceActionTargetId ?: activeWorkspaceId ?: return
        if (cleanName.isEmpty()) return
        if (workspaces.any { it.id != currentId && it.name.equals(cleanName, ignoreCase = true) }) {
            Toast.makeText(context, "A workspace with that name already exists.", Toast.LENGTH_LONG).show()
            return
        }
        workspaces = workspaces.map { if (it.id == currentId) it.copy(name = cleanName) else it }
            .sortedBy { it.name.lowercase() }
        persistWorkspaces()
        showRenameWorkspaceDialog = false
        workspaceActionTargetId = null
    }

    fun deleteActiveWorkspace() {
        val targetId = workspaceActionTargetId ?: activeWorkspaceId ?: return
        val current = workspaces.firstOrNull { it.id == targetId } ?: return
        if (workspaces.size <= 1 || deleteWorkspaceConfirmation != current.name) return
        prefs.edit()
            .remove("workspace_data_" + current.id)
            .remove("workspace_relationships_" + current.id)
            .apply()
        workspaces = workspaces.filterNot { it.id == current.id }.sortedBy { it.name.lowercase() }
        if (activeWorkspaceId == current.id) {
            val next = workspaces.first()
            activeWorkspaceId = next.id
            loadData(next.id)
            clearWorkspaceNavigation()
        }
        persistWorkspaces()
        deleteWorkspaceConfirmation = ""
        showDeleteWorkspaceDialog = false
        workspaceActionTargetId = null
    }

    fun renameNode(nodes: MutableList<Node>, targetId: String, newTitle: String): Boolean {
        for (node in nodes) { if (node.id == targetId) { node.title = newTitle; return true }; if (renameNode(node.nodes, targetId, newTitle)) return true }
        return false
    }

    fun findNode(nodes: List<Node>, targetId: String): Node? {
        for (node in nodes) {
            if (node.id == targetId) return node
            val found = findNode(node.nodes, targetId)
            if (found != null) return found
        }
        return null
    }

    fun openItemReference(reference: ItemReference) {
        selectedPkgId = reference.packageId
        currentPathIds = reference.nodePathIds
        searchQuery = ""
        selectionMode = false
        selectedNodeIds = emptySet()
    }

    fun savePendingContentLink(targetItemId: String) {
        val sourceItemId = pendingContentLinkItemId ?: return
        val phrase = pendingContentLinkPhrase
        if (sourceItemId == targetItemId || phrase.isBlank()) return
        val newLink = ContentLink(
            phrase = phrase,
            targetItemId = targetItemId,
            occurrence = pendingContentLinkOccurrence
        )
        val root = packages.firstOrNull { it.id == sourceItemId }
        if (root != null) {
            root.contentLinks = (root.contentLinks.filterNot {
                it.phrase == phrase && it.occurrence == newLink.occurrence
            } + newLink).toMutableList()
        } else {
            val owner = packages.firstOrNull { findNode(it.nodes, sourceItemId) != null } ?: return
            val node = findNode(owner.nodes, sourceItemId) ?: return
            node.contentLinks = (node.contentLinks.filterNot {
                it.phrase == phrase && it.occurrence == newLink.occurrence
            } + newLink).toMutableList()
        }
        saveData()
        showContentLinkPicker = false
        pendingContentLinkItemId = null
        pendingContentLinkPhrase = ""
        contentLinkSearch = ""
    }

    fun openRelationshipEditor(existing: ItemRelationship? = null, currentItemId: String) {
        editingRelationshipId = existing?.id
        relationshipSourceIsCurrent = existing == null || existing.sourceItemId == currentItemId
        relationshipTargetId = existing?.let {
            if (it.sourceItemId == currentItemId) it.targetItemId else it.sourceItemId
        }
        relationshipTargetSearch = relationshipTargetId?.let { target ->
            itemReferences.firstOrNull { it.id == target }?.title
        } ?: ""
        relationshipLabelDraft = existing?.label ?: ""
        relationshipDescriptionDraft = existing?.description ?: ""
        relationshipIsDirectional = existing?.isDirectional ?: true
        showRelationshipDialog = true
    }

    fun saveRelationship(currentItemId: String) {
        val targetId = relationshipTargetId ?: return
        val cleanLabel = relationshipLabelDraft.trim()
        if (cleanLabel.isEmpty() || targetId == currentItemId) return
        val existing = editingRelationshipId?.let { id -> relationships.firstOrNull { it.id == id } }
        val sourceId = if (relationshipSourceIsCurrent) currentItemId else targetId
        val destinationId = if (relationshipSourceIsCurrent) targetId else currentItemId
        val updated = if (existing != null) {
            relationships.map { relationship ->
                if (relationship.id == existing.id) {
                    relationship.copy(
                        sourceItemId = sourceId,
                        targetItemId = destinationId,
                        label = cleanLabel,
                        description = relationshipDescriptionDraft.trim(),
                        isDirectional = relationshipIsDirectional
                    )
                } else relationship
            }
        } else {
            relationships + ItemRelationship(
                sourceItemId = sourceId,
                targetItemId = destinationId,
                label = cleanLabel,
                description = relationshipDescriptionDraft.trim(),
                isDirectional = relationshipIsDirectional
            )
        }
        relationships = updated
        saveRelationships()
        showRelationshipDialog = false
        editingRelationshipId = null
        relationshipTargetSearch = ""
        relationshipTargetId = null
        relationshipLabelDraft = ""
        relationshipDescriptionDraft = ""
        relationshipIsDirectional = true
        relationshipSourceIsCurrent = true
    }

    fun parseAndImport(text: String) {
        val lines = text.lines().filter { it.isNotBlank() }; if (lines.isEmpty()) return
        val newPkg = LibraryPackage(title = lines.first().trim().replace(Regex("^\\d+[\\.\\)]\\s*"), ""))
        val stack = mutableListOf<Pair<Int, Node>>()
        for (i in 1 until lines.size) {
            val line = lines[i].replace("\t", "    "); val indent = line.takeWhile { it == ' ' }.length
            val title = line.trim().replace(Regex("^\\d+[\\.\\)]\\s*"), "")
            while (stack.isNotEmpty() && stack.last().first >= indent) stack.removeAt(stack.size - 1)
            val newNode = Node(title = title)
            if (stack.isEmpty()) newPkg.nodes.add(newNode) else stack.last().second.nodes.add(newNode)
            stack.add(Pair(indent, newNode))
        }
        packages = packages + newPkg; saveData(); Toast.makeText(context, "Imported!", Toast.LENGTH_SHORT).show()
    }

    LaunchedEffect(Unit) { initializeWorkspaces() }

    val activeWorkspace = workspaces.firstOrNull { it.id == activeWorkspaceId }

    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let {
            try {
                val arr = JSONArray(context.contentResolver.openInputStream(it)?.bufferedReader().use { i -> i?.readText() })
                val list = mutableListOf<LibraryPackage>()
                for (i in 0 until arr.length()) list.add(LibraryPackage.fromJson(arr.getJSONObject(i)))
                packages = list; saveData(); selectedPkgId = null; currentPathIds = emptyList()
                Toast.makeText(context, "Imported successfully!", Toast.LENGTH_SHORT).show()
            } catch (e: Throwable) { Toast.makeText(context, "Import failed", Toast.LENGTH_LONG).show() }
        }
    }

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        uri?.let {
            try {
                val arr = JSONArray(); packages.forEach { p -> arr.put(p.toJson()) }
                context.contentResolver.openOutputStream(it)?.bufferedWriter().use { w -> w?.write(arr.toString()) }
                Toast.makeText(context, "Exported successfully!", Toast.LENGTH_SHORT).show()
            } catch (e: Throwable) { e.printStackTrace() }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Box {
                        TextButton(onClick = { showWorkspaceMenu = true }, contentPadding = PaddingValues(horizontal = 4.dp)) {
                            Text(activeWorkspace?.name ?: "My Universe", fontWeight = FontWeight.SemiBold)
                            Text("  ▾", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(expanded = showWorkspaceMenu, onDismissRequest = { showWorkspaceMenu = false }) {
                            workspaces.sortedBy { it.name.lowercase() }.forEach { workspace ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .combinedClickable(
                                            onClick = {
                                                showWorkspaceMenu = false
                                                switchWorkspace(workspace.id)
                                            },
                                            onLongClick = {
                                                if (isEditMode) {
                                                    showWorkspaceMenu = false
                                                    workspaceActionTargetId = workspace.id
                                                    showWorkspaceActions = true
                                                }
                                            }
                                        )
                                        .padding(horizontal = 16.dp, vertical = 14.dp)
                                ) {
                                    Text(
                                        workspace.name,
                                        fontWeight = if (workspace.id == activeWorkspaceId) FontWeight.Bold else FontWeight.Normal
                                    )
                                }
                            }
                            if (isEditMode) {
                                Divider()
                                DropdownMenuItem(text = { Text("New workspace") }, onClick = {
                                    showWorkspaceMenu = false; newWorkspaceName = ""; showCreateWorkspaceDialog = true
                                })
                            }
                        }
                    }
                },
                actions = {
                    TextButton(onClick = {
                        val enteringEditMode = !isEditMode
                        isEditMode = enteringEditMode
                        if (!enteringEditMode) {
                            selectionMode = false
                            selectedNodeIds = emptySet()
                            showHomeActionsMenu = false
                            showAddCollectionDialog = false
                            showAddNodeDialog = false
                            showPasteDialog = false
                        }
                    }) { Text(if (isEditMode) "Done" else "Edit") }
                    if (selectedPkgId != null) {
                        TextButton(onClick = { selectedPkgId = null; currentPathIds = emptyList() }) { Text("Home", fontWeight = FontWeight.Bold) }
                    }
                }
            )
        },
        bottomBar = {
            if (selectionMode) {
                BottomAppBar {
                    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${selectedNodeIds.size} selected", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), verticalAlignment = Alignment.CenterVertically) {
                            if (selectedNodeIds.size == 1) {
                                TextButton(onClick = {
                                    val targetId = selectedNodeIds.first()
                                    fun findTitle(nodes: List<Node>): String? { for (n in nodes) { if (n.id == targetId) return n.title; val f = findTitle(n.nodes); if (f != null) return f }; return null }
                                    renameTargetId = targetId; renameText = findTitle(packages.flatMap { it.nodes }) ?: ""; isRenamingCollection = false; showRenameDialog = true
                                }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Rename", fontSize = 13.sp) }
                            }
                            TextButton(onClick = { transferTargetPkgId = null; transferNodePathIds = emptyList(); transferSearchQuery = ""; showTransferDialog = true }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Transfer", fontSize = 13.sp) }
                            
                            TextButton(onClick = {
                                fun toggleMark(nodes: MutableList<Node>) { nodes.forEach { if (selectedNodeIds.contains(it.id)) it.isMarked = !it.isMarked; toggleMark(it.nodes) } }
                                packages.forEach { toggleMark(it.nodes) }; saveData(); selectionMode = false; selectedNodeIds = emptySet()
                                Toast.makeText(context, "Toggled Marks!", Toast.LENGTH_SHORT).show()
                            }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Mark", fontSize = 13.sp) }
                            
                            TextButton(onClick = { if (selectedNodeIds.size == nodesToDisplay.size && nodesToDisplay.isNotEmpty()) selectedNodeIds = emptySet() else selectedNodeIds = nodesToDisplay.map { it.id }.toSet() }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text(if (selectedNodeIds.size == nodesToDisplay.size && nodesToDisplay.isNotEmpty()) "Clear" else "Select All", fontSize = 13.sp) }
                            
                            TextButton(onClick = {
                                val backup = deepCopyPackages(packages); val count = selectedNodeIds.size
                                fun del(nodes: MutableList<Node>) { nodes.removeAll { selectedNodeIds.contains(it.id) }; nodes.forEach { del(it.nodes) } }
                                packages.forEach { del(it.nodes) }; saveData(); selectionMode = false; selectedNodeIds = emptySet()
                                scope.launch { if (snackbarHostState.showSnackbar("$count deleted", "Undo", duration = SnackbarDuration.Short) == SnackbarResult.ActionPerformed) { packages = backup; saveData() } }
                            }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Delete", color = MaterialTheme.colorScheme.error, fontSize = 13.sp) }
                            TextButton(onClick = { selectionMode = false; selectedNodeIds = emptySet() }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("✕", fontSize = 15.sp) }
                        }
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(
                    if (selectedPkgId == null || selectedPkg == null) {
                        MaterialTheme.colorScheme.background
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                )
                .padding(horizontal = if (selectedPkgId == null || selectedPkg == null) 16.dp else 0.dp)
        ) {
            if (selectedPkgId == null || selectedPkg == null) {
                Spacer(Modifier.height(16.dp))
                if (isEditMode) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            enabled = isEditMode,
                            onClick = { if (isEditMode) showAddCollectionDialog = true }
                        ) { Text("New item") }
                        Box {
                            IconButton(onClick = { showHomeActionsMenu = true }) {
                                Text("⋯", fontSize = 24.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                            DropdownMenu(
                                expanded = showHomeActionsMenu,
                                onDismissRequest = { showHomeActionsMenu = false }
                            ) {
                                DropdownMenuItem(text = { Text("Paste text") }, onClick = {
                                    showHomeActionsMenu = false
                                    showPasteDialog = true
                                })
                                DropdownMenuItem(text = { Text("Copy AI prompt") }, onClick = {
                                    showHomeActionsMenu = false
                                    clipboardManager.setText(AnnotatedString(AI_PROMPT))
                                    Toast.makeText(context, "AI prompt copied.", Toast.LENGTH_SHORT).show()
                                })
                                DropdownMenuItem(text = { Text("Copy file prompt") }, onClick = {
                                    showHomeActionsMenu = false
                                    clipboardManager.setText(AnnotatedString(AI_PROMPT_FILE))
                                    Toast.makeText(context, "File prompt copied.", Toast.LENGTH_SHORT).show()
                                })
                                Divider()
                                DropdownMenuItem(text = { Text("Import backup") }, onClick = {
                                    showHomeActionsMenu = false
                                    importLauncher.launch(arrayOf("application/json"))
                                })
                                DropdownMenuItem(text = { Text("Export backup") }, onClick = {
                                    showHomeActionsMenu = false
                                    exportLauncher.launch("library-backup.json")
                                })
                            }
                        }
                    }
                }
                
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(value = searchQuery, onValueChange = { searchQuery = it }, label = { Text("Search deeply...") }, trailingIcon = { if (searchQuery.isNotEmpty()) IconButton(onClick = { searchQuery = "" }) { Text("✕", fontWeight = FontWeight.Bold) } }, modifier = Modifier.fillMaxWidth())
                
                Spacer(Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        FilterChip(selected = searchScope == "all" && searchFilterPkgId == null, onClick = { searchScope = "all"; searchFilterPkgId = null }, label = { Text("All") })
                        FilterChip(selected = searchFilterPkgId != null, onClick = { filterSearchQuery = ""; showFilterDialog = true }, label = { Row(verticalAlignment = Alignment.CenterVertically) { Text(if (searchFilterPkgId != null) (packages.find { it.id == searchFilterPkgId }?.title ?: "Items") else "Items"); if (searchFilterPkgId != null) Text(" ✕", modifier = Modifier.padding(start = 4.dp).clickable { searchFilterPkgId = null }) else Text(" ▼") } })
                        FilterChip(selected = searchScope == "concepts", onClick = { searchScope = "concepts"; searchFilterPkgId = null }, label = { Text("Items") })
                    }
                    Switch(checked = isDarkMode, onCheckedChange = onToggleDarkMode)
                }
                
                Spacer(Modifier.height(16.dp))
                if (searchQuery.isNotBlank()) {
                    if (searchResults.isEmpty()) Text("No items found for '$searchQuery'.", modifier = Modifier.padding(16.dp))
                    else {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(searchResults) { result ->
                                Card(modifier = Modifier.fillMaxWidth().clickable { selectedPkgId = result.pkg.id; currentPathIds = result.ancestorIds + result.node.id; searchQuery = "" }) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        HighlightText(result.node.title, searchQuery, MaterialTheme.typography.titleMedium); Spacer(Modifier.height(4.dp))
                                        Text(result.pathNames.joinToString(" > "), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                    }
                } else {
                    val filteredPackages = packages.filter { p -> searchFilterPkgId == null || p.id == searchFilterPkgId }
                    key(refreshCounter) {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(filteredPackages) { pkg ->
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { selectedPkgId = pkg.id; currentPathIds = emptyList() }
                                            .padding(vertical = 16.dp)
                                    ) {
                                        Text(pkg.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                        if (pkg.subtitle.isNotBlank()) {
                                            Spacer(Modifier.height(4.dp))
                                            Text(pkg.subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                    }
                                    Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                }
                            }
                        }
                    }
                }
            } else {
                if (currentPath.isNotEmpty()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp, vertical = 12.dp)
                    ) {
                        Text(
                            "‹ Up",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.clickable { currentPathIds = currentPathIds.dropLast(1) }.padding(end = 12.dp),
                            maxLines = 1
                        )
                        Text(
                            selectedPkg!!.title,
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.clickable { currentPathIds = emptyList() }.padding(end = 4.dp),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        currentPath.dropLast(1).forEachIndexed { index, node ->
                            Text(" / ", color = MaterialTheme.colorScheme.outline, fontSize = 13.sp)
                            Text(
                                node.title,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.clickable { currentPathIds = currentPathIds.take(index + 1) }.padding(end = 4.dp),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                }

                val pageNode = currentPath.lastOrNull()
                val pageKey = pageNode?.id ?: "root-${selectedPkg!!.id}"
                val pageTitle = pageNode?.title ?: selectedPkg!!.title
                val pageSubtitle = pageNode?.subtitle ?: selectedPkg!!.subtitle
                val pageContent = pageNode?.content ?: selectedPkg!!.content
                val pageFields = pageNode?.customFields ?: selectedPkg!!.customFields
                val pageContentLinks = pageNode?.contentLinks ?: selectedPkg!!.contentLinks
                val pageContentFormats = pageNode?.contentFormats ?: selectedPkg!!.contentFormats
                val pageChildren = pageNode?.nodes ?: selectedPkg!!.nodes
                val currentPageItemId = pageNode?.id ?: selectedPkg!!.id

                // Compose-owned drafts hold focus/cursor position while the model is autosaved.
                var pageTitleDraft by remember(pageKey) { mutableStateOf(pageTitle) }
                var pageSubtitleDraft by remember(pageKey) { mutableStateOf(pageSubtitle) }
                var pageContentDraft by remember(pageKey) { mutableStateOf(pageContent) }
                var pageContentFormatsDraft by remember(pageKey) { mutableStateOf(pageContentFormats.toList()) }
                var pageContentEditor by remember(pageKey) {
                    mutableStateOf(TextFieldValue(buildLinkedContent(pageContent, pageContentLinks, pageContentFormats), TextRange.Zero))
                }
                var pageFieldsDraft by remember(pageKey) { mutableStateOf(pageFields.entries.map { it.key to it.value }) }

                fun persistPageContentFormats() {
                    if (pageNode != null) pageNode.contentFormats = pageContentFormatsDraft.toMutableList()
                    else selectedPkg!!.contentFormats = pageContentFormatsDraft.toMutableList()
                    saveData()
                }

                fun applyPageFormat(format: String) {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    if (start >= end) {
                        Toast.makeText(context, "Select text to format.", Toast.LENGTH_SHORT).show()
                        return
                    }
                    val alreadyApplied = pageContentFormatsDraft.any {
                        it.start == start && it.end == end && it.format == format
                    }
                    pageContentFormatsDraft = if (alreadyApplied) {
                        pageContentFormatsDraft.filterNot { it.start == start && it.end == end && it.format == format }
                    } else {
                        pageContentFormatsDraft + ContentFormatRange(start, end, format)
                    }
                    persistPageContentFormats()
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(pageContentDraft, pageContentLinks, pageContentFormatsDraft),
                        TextRange(start, end)
                    )
                }

                fun insertMarkdownTable() {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val template = "| Column 1 | Column 2 |\n| --- | --- |\n| Value | Value |\n"
                    val oldText = pageContentEditor.text
                    val updatedText = oldText.replaceRange(start, end, template)
                    val updatedFormats = adjustFormatRangesForTextChange(pageContentFormatsDraft, oldText, updatedText)
                    pageContentDraft = updatedText
                    pageContentFormatsDraft = updatedFormats
                    if (pageNode != null) {
                        pageNode.content = updatedText
                        pageNode.contentFormats = updatedFormats.toMutableList()
                    } else {
                        selectedPkg!!.content = updatedText
                        selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                    }
                    saveData()
                    val cursor = (start + template.length).coerceAtMost(updatedText.length)
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(updatedText, pageContentLinks, updatedFormats),
                        TextRange(cursor)
                    )
                }

                fun applyBulletList() {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    if (start >= end) {
                        Toast.makeText(context, "Select one or more lines first.", Toast.LENGTH_SHORT).show()
                        return
                    }
                    val text = pageContentEditor.text
                    val blockStart = text.lastIndexOf('\n', (start - 1).coerceAtLeast(0)).let { it + 1 }
                    val foundEnd = text.indexOf('\n', end)
                    val blockEnd = if (foundEnd < 0) text.length else foundEnd
                    val block = text.substring(blockStart, blockEnd)
                    val bulletBlock = block.lines().joinToString("\n") { line ->
                        if (line.startsWith("• ")) line else "• $line"
                    }
                    val updatedText = text.replaceRange(blockStart, blockEnd, bulletBlock)
                    val updatedFormats = adjustFormatRangesForTextChange(pageContentFormatsDraft, text, updatedText)
                    pageContentDraft = updatedText
                    pageContentFormatsDraft = updatedFormats
                    if (pageNode != null) {
                        pageNode.content = updatedText
                        pageNode.contentFormats = updatedFormats.toMutableList()
                    } else {
                        selectedPkg!!.content = updatedText
                        selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                    }
                    saveData()
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(updatedText, pageContentLinks, updatedFormats),
                        TextRange(blockStart, (blockStart + bulletBlock.length).coerceAtMost(updatedText.length))
                    )
                }

                fun addPageContentLink(targetId: String, phrase: String, occurrence: Int) {
                    if (phrase.isBlank() || targetId == currentPageItemId) return
                    val link = ContentLink(phrase = phrase, targetItemId = targetId, occurrence = occurrence)
                    val updated = (pageContentLinks.filterNot {
                        it.phrase == phrase && it.occurrence == occurrence
                    } + link).toMutableList()
                    if (pageNode != null) pageNode.contentLinks = updated
                    else selectedPkg!!.contentLinks = updated
                    saveData()
                }

                val selectionStart = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                val selectionEnd = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                val selectedPhrase = if (selectionEnd > selectionStart && selectionEnd <= pageContentEditor.text.length) {
                    pageContentEditor.text.substring(selectionStart, selectionEnd).trim()
                } else ""
                val matchingItemsForSelection = if (selectedPhrase.isBlank()) emptyList() else {
                    itemReferences.filter {
                        it.id != currentPageItemId && it.title.equals(selectedPhrase, ignoreCase = true)
                    }
                }

                fun openLinkPickerForSelection() {
                    if (selectedPhrase.isBlank()) return
                    pendingContentLinkItemId = currentPageItemId
                    pendingContentLinkPhrase = selectedPhrase
                    pendingContentLinkOccurrence = countPhraseOccurrencesBefore(
                        pageContentEditor.text, selectedPhrase, selectionStart
                    )
                    contentLinkSearch = ""
                    showContentLinkPicker = true
                }

                fun persistPageFields() {
                    val updated = pageFieldsDraft
                        .filter { it.first.isNotBlank() }
                        .toMap()
                        .toMutableMap()
                    if (pageNode != null) pageNode.customFields = updated
                    else selectedPkg!!.customFields = updated
                    saveData()
                }

                LazyColumn(state = listState) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surface)
                                .padding(horizontal = 20.dp)
                                .padding(top = 28.dp, bottom = 18.dp)
                        ) {
                            if (isEditMode) {
                                OutlinedTextField(
                                    value = pageTitleDraft,
                                    onValueChange = {
                                        pageTitleDraft = it
                                        if (pageNode != null) pageNode.title = it else selectedPkg!!.title = it
                                        saveData()
                                    },
                                    label = { Text("Title") },
                                    singleLine = true,
                                    textStyle = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.SemiBold),
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(0.dp)
                                )
                            } else {
                                Text(
                                    pageTitle,
                                    style = MaterialTheme.typography.headlineMedium.copy(lineHeight = 36.sp),
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            if (isEditMode || pageSubtitleDraft.isNotBlank()) {
                                Spacer(Modifier.height(10.dp))
                                if (isEditMode) {
                                    OutlinedTextField(
                                        value = pageSubtitleDraft,
                                        onValueChange = {
                                            pageSubtitleDraft = it
                                            if (pageNode != null) pageNode.subtitle = it else selectedPkg!!.subtitle = it
                                            saveData()
                                        },
                                        label = { Text("Subtitle") },
                                        placeholder = { Text("Optional summary") },
                                        modifier = Modifier.fillMaxWidth(),
                                        minLines = 1,
                                        maxLines = 3,
                                        shape = RoundedCornerShape(0.dp)
                                    )
                                } else {
                                    Text(
                                        pageSubtitleDraft,
                                        style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 24.sp),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            if (isEditMode || pageContentDraft.isNotBlank()) {
                                Spacer(Modifier.height(16.dp))
                                if (isEditMode) {
                                    OutlinedTextField(
                                        value = pageContentEditor,
                                        onValueChange = {
                                            val updatedFormats = adjustFormatRangesForTextChange(
                                                pageContentFormatsDraft,
                                                pageContentEditor.text,
                                                it.text
                                            )
                                            pageContentDraft = it.text
                                            pageContentFormatsDraft = updatedFormats
                                            if (pageNode != null) {
                                                pageNode.content = it.text
                                                pageNode.contentFormats = updatedFormats.toMutableList()
                                            } else {
                                                selectedPkg!!.content = it.text
                                                selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                                            }
                                            pageContentEditor = it.copy(
                                                annotatedString = buildLinkedContent(it.text, pageContentLinks, updatedFormats)
                                            )
                                            saveData()
                                        },
                                        label = { Text("Main content") },
                                        placeholder = { Text("Write here") },
                                        modifier = Modifier.fillMaxWidth(),
                                        minLines = 7,
                                        shape = RoundedCornerShape(0.dp)
                                    )
                                    TextButton(onClick = { insertMarkdownTable() }) {
                                        Text("Insert table")
                                    }
                                    if (selectedPhrase.isNotBlank()) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            TextButton(onClick = { applyPageFormat("bold") }) { Text("B", fontWeight = FontWeight.Bold) }
                                            TextButton(onClick = { applyPageFormat("italic") }) { Text("I", fontStyle = androidx.compose.ui.text.font.FontStyle.Italic) }
                                            TextButton(onClick = { applyPageFormat("underline") }) { Text("U", textDecoration = TextDecoration.Underline) }
                                            TextButton(onClick = { applyPageFormat("highlight") }) { Text("Highlight") }
                                            TextButton(onClick = { applyPageFormat("code") }) { Text("Code") }
                                            TextButton(onClick = { applyBulletList() }) { Text("• List") }
                                            TextButton(onClick = { openLinkPickerForSelection() }) { Text("Link") }
                                            matchingItemsForSelection.forEach { match ->
                                                TextButton(onClick = {
                                                    val occurrence = countPhraseOccurrencesBefore(
                                                        pageContentEditor.text, selectedPhrase, selectionStart
                                                    )
                                                    addPageContentLink(match.id, selectedPhrase, occurrence)
                                                    pageContentEditor = pageContentEditor.copy(selection = TextRange.Zero)
                                                }) {
                                                    Text("Link to ${match.title}")
                                                }
                                            }
                                        }
                                    }
                                    if (pageContentLinks.isNotEmpty()) {
                                        Spacer(Modifier.height(8.dp))
                                        Text(
                                            "Linked phrases",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        pageContentLinks.forEach { link ->
                                            val destination = itemReferences.firstOrNull { it.id == link.targetItemId }
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    "${link.phrase} → ${destination?.title ?: "Unavailable item"}",
                                                    modifier = Modifier.weight(1f),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                TextButton(onClick = {
                                                    pendingContentLinkItemId = currentPageItemId
                                                    pendingContentLinkPhrase = link.phrase
                                                    pendingContentLinkOccurrence = link.occurrence
                                                    contentLinkSearch = ""
                                                    showContentLinkPicker = true
                                                }) { Text("Change") }
                                                TextButton(onClick = {
                                                    val updated = pageContentLinks.filterNot { it.id == link.id }.toMutableList()
                                                    if (pageNode != null) pageNode.contentLinks = updated
                                                    else selectedPkg!!.contentLinks = updated
                                                    saveData()
                                                }) { Text("Remove") }
                                            }
                                        }
                                    }
                                } else {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text(
                                            "Main content",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        val linkedContent = buildLinkedContent(pageContentDraft, pageContentLinks, pageContentFormatsDraft)
                                        val tables = parseMarkdownTables(pageContentDraft)
                                        var contentCursor = 0
                                        tables.forEach { table ->
                                            if (table.start > contentCursor) {
                                                val segment = linkedContent.subSequence(contentCursor, table.start)
                                                ClickableText(
                                                    text = segment,
                                                    style = MaterialTheme.typography.bodyLarge.copy(
                                                        lineHeight = 25.sp,
                                                        color = MaterialTheme.colorScheme.onSurface
                                                    ),
                                                    onClick = { offset ->
                                                        segment.getStringAnnotations("linked-item", offset, offset)
                                                            .firstOrNull()?.let { annotation ->
                                                                itemReferences.firstOrNull { it.id == annotation.item }?.let { openItemReference(it) }
                                                            }
                                                    }
                                                )
                                            }
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .horizontalScroll(rememberScrollState())
                                                    .padding(vertical = 8.dp)
                                            ) {
                                                val columnCount = (table.rows.maxOfOrNull { it.size } ?: 1).coerceAtLeast(1)
                                                table.rows.forEachIndexed { rowIndex, row ->
                                                    Row {
                                                        repeat(columnCount) { columnIndex ->
                                                            Box(
                                                                modifier = Modifier
                                                                    .widthIn(min = 112.dp)
                                                                    .weight(1f)
                                                                    .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
                                                                    .background(
                                                                        if (rowIndex == 0) MaterialTheme.colorScheme.surfaceVariant
                                                                        else MaterialTheme.colorScheme.surface
                                                                    )
                                                                    .padding(horizontal = 10.dp, vertical = 9.dp)
                                                            ) {
                                                                Text(
                                                                    row.getOrElse(columnIndex) { "" },
                                                                    style = if (rowIndex == 0) MaterialTheme.typography.labelLarge
                                                                    else MaterialTheme.typography.bodyMedium,
                                                                    fontWeight = if (rowIndex == 0) FontWeight.SemiBold else FontWeight.Normal,
                                                                    color = MaterialTheme.colorScheme.onSurface
                                                                )
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            contentCursor = table.end
                                        }
                                        if (contentCursor < pageContentDraft.length) {
                                            val segment = linkedContent.subSequence(contentCursor, pageContentDraft.length)
                                            ClickableText(
                                                text = segment,
                                                style = MaterialTheme.typography.bodyLarge.copy(
                                                    lineHeight = 25.sp,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                ),
                                                onClick = { offset ->
                                                    segment.getStringAnnotations("linked-item", offset, offset)
                                                        .firstOrNull()?.let { annotation ->
                                                            itemReferences.firstOrNull { it.id == annotation.item }?.let { openItemReference(it) }
                                                        }
                                                }
                                            )
                                        }
                                    }
                                }
                            }

                            if (isEditMode || pageFieldsDraft.isNotEmpty()) {
                                Spacer(Modifier.height(20.dp))
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                    Text("Custom fields", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                                    if (isEditMode) {
                                        TextButton(onClick = {
                                            var number = pageFieldsDraft.size + 1
                                            var fieldName = "Field $number"
                                            while (pageFieldsDraft.any { it.first.equals(fieldName, ignoreCase = true) }) {
                                                number++
                                                fieldName = "Field $number"
                                            }
                                            pageFieldsDraft = pageFieldsDraft + (fieldName to "")
                                            persistPageFields()
                                        }) { Text("Add field") }
                                    }
                                }
                                Spacer(Modifier.height(6.dp))
                                pageFieldsDraft.forEachIndexed { index, field ->
                                    if (isEditMode) {
                                        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                                            OutlinedTextField(
                                                value = field.first,
                                                onValueChange = { newName ->
                                                    if (pageFieldsDraft.withIndex().any { it.index != index && it.value.first.equals(newName, ignoreCase = true) }) {
                                                        Toast.makeText(context, "Field names must be unique.", Toast.LENGTH_SHORT).show()
                                                    } else {
                                                        pageFieldsDraft = pageFieldsDraft.toMutableList().also { it[index] = newName to it[index].second }
                                                        persistPageFields()
                                                    }
                                                },
                                                label = { Text("Field name") },
                                                singleLine = true,
                                                modifier = Modifier.fillMaxWidth(),
                                                shape = RoundedCornerShape(0.dp)
                                            )
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                OutlinedTextField(
                                                    value = field.second,
                                                    onValueChange = { newValue ->
                                                        pageFieldsDraft = pageFieldsDraft.toMutableList().also { it[index] = it[index].first to newValue }
                                                        persistPageFields()
                                                    },
                                                    label = { Text("Value") },
                                                    modifier = Modifier.weight(1f),
                                                    shape = RoundedCornerShape(0.dp)
                                                )
                                                TextButton(onClick = {
                                                    pageFieldsDraft = pageFieldsDraft.filterIndexed { i, _ -> i != index }
                                                    persistPageFields()
                                                }) { Text("Remove") }
                                            }
                                        }
                                    } else {
                                        Column(modifier = Modifier.fillMaxWidth()) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                                                verticalAlignment = Alignment.Top
                                            ) {
                                                Text(
                                                    field.first,
                                                    modifier = Modifier.weight(0.38f),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                Text(
                                                    field.second,
                                                    modifier = Modifier.weight(0.62f),
                                                    style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 23.sp),
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                            Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                        }
                                    }
                                }
                            }

                            val currentItemId = pageNode?.id ?: selectedPkg!!.id
                            val pageRelationships = relationships.filter {
                                it.sourceItemId == currentItemId || it.targetItemId == currentItemId
                            }

                            if (pageRelationships.isNotEmpty() || isEditMode) {
                                Spacer(Modifier.height(24.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        "Relationships",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isEditMode) {
                                        TextButton(onClick = { openRelationshipEditor(currentItemId = currentItemId) }) {
                                            Text("Add")
                                        }
                                    }
                                }
                                pageRelationships.forEach { relationship ->
                                    val isSource = relationship.sourceItemId == currentItemId
                                    val otherItemId = if (isSource) relationship.targetItemId else relationship.sourceItemId
                                    val otherItem = itemReferences.firstOrNull { it.id == otherItemId }
                                    if (otherItem != null) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable { openItemReference(otherItem) }
                                                .padding(vertical = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                val relationshipText = when {
                                                    !relationship.isDirectional -> "${relationship.label}  —  ${otherItem.title}"
                                                    isSource -> "${relationship.label}  →  ${otherItem.title}"
                                                    else -> "${otherItem.title}  →  ${relationship.label}  →  this item"
                                                }
                                                Text(
                                                    relationshipText,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                if (relationship.description.isNotBlank()) {
                                                    Spacer(Modifier.height(3.dp))
                                                    Text(
                                                        relationship.description,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                            }
                                            if (isEditMode) {
                                                TextButton(onClick = { openRelationshipEditor(relationship, currentItemId) }) {
                                                    Text("Edit")
                                                }
                                                TextButton(onClick = {
                                                    relationships = relationships.filterNot { it.id == relationship.id }
                                                    saveRelationships()
                                                }) {
                                                    Text("Remove", color = MaterialTheme.colorScheme.error)
                                                }
                                            } else {
                                                Text("›", color = MaterialTheme.colorScheme.outline, fontSize = 22.sp)
                                            }
                                        }
                                        Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                    }
                                }
                            }

                            if (pageChildren.isNotEmpty() || isEditMode) {
                                Spacer(Modifier.height(24.dp))
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        "Items",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isEditMode && !selectionMode) TextButton(onClick = { selectionMode = true }) { Text("Select") }
                                    if (isEditMode) TextButton(onClick = { newNodeTitle = ""; showAddNodeDialog = true }) { Text("Add item") }
                                }
                                Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                            }
                        }
                    }
                    itemsIndexed(pageChildren.toList(), key = { _, node -> node.id }) { index, node ->
                        NodeRow(node, 0, index, pageChildren.size, isEditMode, selectionMode, selectedNodeIds,
                            onSelect = { id, selected -> selectedNodeIds = if (selected) selectedNodeIds + id else selectedNodeIds - id },
                            onLongPress = { if (isEditMode) { selectionMode = true; selectedNodeIds = selectedNodeIds + node.id } },
                            onClick = {
                                if (selectionMode) {
                                    selectedNodeIds = if (selectedNodeIds.contains(node.id)) selectedNodeIds - node.id else selectedNodeIds + node.id
                                } else {
                                    currentPathIds = currentPathIds + node.id
                                }
                            },
                            onMove = { from, to ->
                                if (to in pageChildren.indices) {
                                    val moved = pageChildren.removeAt(from)
                                    pageChildren.add(to, moved)
                                    saveData()
                                }
                            },
                            onMark = { node.isMarked = !node.isMarked; saveData() }
                        )
                    }
                }
            }
        }
    }

    if (showCreateWorkspaceDialog) {
        AlertDialog(
            onDismissRequest = { showCreateWorkspaceDialog = false },
            title = { Text("New workspace") },
            text = {
                OutlinedTextField(value = newWorkspaceName, onValueChange = { newWorkspaceName = it }, label = { Text("Workspace name") }, singleLine = true)
            },
            confirmButton = { TextButton(onClick = { createWorkspace(newWorkspaceName) }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showCreateWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showWorkspaceActions) {
        val targetWorkspace = workspaces.firstOrNull { it.id == workspaceActionTargetId }
        AlertDialog(
            onDismissRequest = { showWorkspaceActions = false; workspaceActionTargetId = null },
            title = { Text(targetWorkspace?.name ?: "Workspace") },
            text = { Text("What would you like to do with this workspace?") },
            confirmButton = {
                Row {
                    TextButton(onClick = {
                        renameWorkspaceName = targetWorkspace?.name ?: ""
                        showWorkspaceActions = false
                        showRenameWorkspaceDialog = true
                    }) { Text("Rename") }
                    TextButton(
                        enabled = workspaces.size > 1,
                        onClick = {
                            deleteWorkspaceConfirmation = ""
                            showWorkspaceActions = false
                            showDeleteWorkspaceDialog = true
                        },
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                    ) { Text("Delete") }
                }
            },
            dismissButton = {
                TextButton(onClick = { showWorkspaceActions = false; workspaceActionTargetId = null }) { Text("Cancel") }
            }
        )
    }

    if (showRenameWorkspaceDialog) {
        AlertDialog(
            onDismissRequest = { showRenameWorkspaceDialog = false },
            title = { Text("Rename workspace") },
            text = {
                OutlinedTextField(value = renameWorkspaceName, onValueChange = { renameWorkspaceName = it }, label = { Text("Workspace name") }, singleLine = true)
            },
            confirmButton = { TextButton(onClick = { renameActiveWorkspace(renameWorkspaceName) }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { showRenameWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showDeleteWorkspaceDialog) {
        val workspaceToDelete = activeWorkspace
        AlertDialog(
            onDismissRequest = { showDeleteWorkspaceDialog = false },
            title = { Text("Delete workspace permanently?") },
            text = {
                Column {
                    Text("This permanently deletes the workspace and all of its items. This cannot be undone.")
                    Spacer(Modifier.height(12.dp))
                    Text("Type the exact workspace name to confirm: " + (workspaces.firstOrNull { it.id == workspaceActionTargetId }?.name ?: workspaceToDelete?.name ?: ""))
                    OutlinedTextField(value = deleteWorkspaceConfirmation, onValueChange = { deleteWorkspaceConfirmation = it }, label = { Text("Workspace name") }, singleLine = true)
                }
            },
            confirmButton = {
                TextButton(
                    enabled = workspaceActionTargetId != null && workspaces.size > 1 && deleteWorkspaceConfirmation == (workspaces.firstOrNull { it.id == workspaceActionTargetId }?.name ?: ""),
                    onClick = { deleteActiveWorkspace() },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("Delete permanently") }
            },
            dismissButton = { TextButton(onClick = { showDeleteWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showContentLinkPicker) {
        val sourceItemId = pendingContentLinkItemId
        val filteredLinkTargets = itemReferences.filter { reference ->
            reference.id != sourceItemId &&
                (contentLinkSearch.isBlank() ||
                    reference.title.contains(contentLinkSearch, ignoreCase = true) ||
                    reference.breadcrumb.contains(contentLinkSearch, ignoreCase = true))
        }.take(50)
        AlertDialog(
            onDismissRequest = { showContentLinkPicker = false },
            title = { Text("Link selected text") },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth().heightIn(max = 440.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "\"${pendingContentLinkPhrase}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = contentLinkSearch,
                        onValueChange = { contentLinkSearch = it },
                        label = { Text("Find destination item") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 280.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        filteredLinkTargets.forEach { reference ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { savePendingContentLink(reference.id) }
                                    .padding(horizontal = 4.dp, vertical = 10.dp)
                            ) {
                                Text(reference.title, fontWeight = FontWeight.Medium)
                                Text(
                                    reference.breadcrumb,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = { TextButton(onClick = { showContentLinkPicker = false }) { Text("Cancel") } }
        )
    }

    if (showRelationshipDialog) {
        val filteredRelationshipTargets = itemReferences.filter { reference ->
            reference.id != (currentPath.lastOrNull()?.id ?: selectedPkgId) &&
                (relationshipTargetSearch.isBlank() ||
                    reference.title.contains(relationshipTargetSearch, ignoreCase = true) ||
                    reference.breadcrumb.contains(relationshipTargetSearch, ignoreCase = true))
        }.take(40)
        val currentRelationshipItemId = currentPath.lastOrNull()?.id ?: selectedPkgId.orEmpty()
        AlertDialog(
            onDismissRequest = { showRelationshipDialog = false; editingRelationshipId = null },
            title = { Text(if (editingRelationshipId == null) "Add relationship" else "Edit relationship") },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 520.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = relationshipTargetSearch,
                        onValueChange = {
                            relationshipTargetSearch = it
                            relationshipTargetId = null
                        },
                        label = { Text("Find item") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 170.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        filteredRelationshipTargets.forEach { reference ->
                            val selected = relationshipTargetId == reference.id
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface)
                                    .clickable {
                                        relationshipTargetId = reference.id
                                        relationshipTargetSearch = reference.title
                                    }
                                    .padding(horizontal = 10.dp, vertical = 9.dp)
                            ) {
                                Text(
                                    reference.title,
                                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    reference.breadcrumb,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                    OutlinedTextField(
                        value = relationshipLabelDraft,
                        onValueChange = { relationshipLabelDraft = it },
                        label = { Text("Relationship type") },
                        placeholder = { Text("e.g. depends on, contains, influences") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = relationshipDescriptionDraft,
                        onValueChange = { relationshipDescriptionDraft = it },
                        label = { Text("Description (optional)") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Directional", modifier = Modifier.weight(1f))
                        Switch(
                            checked = relationshipIsDirectional,
                            onCheckedChange = { relationshipIsDirectional = it }
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = relationshipTargetId != null &&
                        relationshipTargetId != currentRelationshipItemId &&
                        relationshipLabelDraft.isNotBlank(),
                    onClick = { saveRelationship(currentRelationshipItemId) }
                ) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showRelationshipDialog = false; editingRelationshipId = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showFilterDialog) {
        val filteredCollections = packages.filter { it.title.contains(filterSearchQuery, ignoreCase = true) }
        AlertDialog(
            onDismissRequest = { showFilterDialog = false }, title = { Text("Filter Items") },
            text = { Column { OutlinedTextField(value = filterSearchQuery, onValueChange = { filterSearchQuery = it }, label = { Text("Search...") }, modifier = Modifier.fillMaxWidth(), singleLine = true); Spacer(Modifier.height(12.dp)); LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) { item { DropdownMenuItem(text = { Text("All Items", fontWeight = FontWeight.Bold) }, onClick = { searchFilterPkgId = null; showFilterDialog = false }); Divider() }; items(filteredCollections) { pkg -> DropdownMenuItem(text = { Text(pkg.title) }, onClick = { searchFilterPkgId = pkg.id; showFilterDialog = false }) } } } },
            confirmButton = { TextButton(onClick = { showFilterDialog = false }) { Text("Close") } }
        )
    }
    
    if (showTransferDialog && selectedPkg != null) {
        val currentTargetPkg = packages.find { it.id == transferTargetPkgId }
        val currentTargetPath = if (currentTargetPkg != null) {
            val p = mutableListOf<Node>(); var c = currentTargetPkg.nodes
            for (id in transferNodePathIds) { val f = c.find { it.id == id }; if (f != null) { p.add(f); c = f.nodes } else break }
            p
        } else emptyList()
        val currentTargetNodes = if (currentTargetPkg != null) { if (currentTargetPath.isEmpty()) currentTargetPkg.nodes else currentTargetPath.last().nodes } else mutableListOf()

        AlertDialog(
            onDismissRequest = { showTransferDialog = false }, title = { Text(if (currentTargetPkg == null) "Move to Item" else "Move to: ${currentTargetPkg.title}") },
            text = {
                Column {
                    OutlinedTextField(value = transferSearchQuery, onValueChange = { transferSearchQuery = it }, label = { Text(if (currentTargetPkg == null) "Search items..." else "Search items...") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    Spacer(Modifier.height(8.dp))
                    if (currentTargetPkg != null) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                            TextButton(onClick = { if (currentTargetPath.isNotEmpty()) transferNodePathIds = transferNodePathIds.dropLast(1) else transferTargetPkgId = null }) { Text("← Back") }
                            Spacer(Modifier.weight(1f))
                            Button(onClick = {
                                val extracted = mutableListOf<Node>()
                                fun extractNodes(nodes: MutableList<Node>, ids: Set<String>, ext: MutableList<Node>) {
                                    val it = nodes.iterator(); while (it.hasNext()) { val n = it.next(); if (ids.contains(n.id)) { ext.add(n); it.remove() } else { extractNodes(n.nodes, ids, ext) } }
                                }
                                packages.forEach { extractNodes(it.nodes, selectedNodeIds, extracted) }
                                currentTargetNodes.addAll(extracted); saveData(); showTransferDialog = false; selectionMode = false; selectedNodeIds = emptySet()
                                Toast.makeText(context, "Transferred to ${currentTargetPkg.title}!", Toast.LENGTH_SHORT).show()
                            }) { Text("Transfer Here") }
                        }
                        Divider()
                    }
                    LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) {
                        if (currentTargetPkg == null) {
                            val filteredPkgs = packages.filter { it.title.contains(transferSearchQuery, ignoreCase = true) }
                            items(filteredPkgs) { pkg -> TextButton(onClick = { transferTargetPkgId = pkg.id; transferNodePathIds = emptyList() }, modifier = Modifier.fillMaxWidth()) { Text(pkg.title, modifier = Modifier.fillMaxWidth().padding(8.dp)) } }
                        } else {
                            val filteredNodes = currentTargetNodes.filter { it.title.contains(transferSearchQuery, ignoreCase = true) }
                            items(filteredNodes) { node -> TextButton(onClick = { transferNodePathIds = transferNodePathIds + node.id }, modifier = Modifier.fillMaxWidth()) { Text(node.title, modifier = Modifier.fillMaxWidth().padding(8.dp)) } }
                        }
                    }
                }
            }, confirmButton = {}, dismissButton = { TextButton(onClick = { showTransferDialog = false }) { Text("Cancel") } }
        )
    }

    if (showPasteDialog) {
        AlertDialog(
            onDismissRequest = { showPasteDialog = false }, title = { Text("Paste Text Structure") },
            text = { Column { Text("Paste your numbered text below.", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline); Spacer(Modifier.height(8.dp)); OutlinedTextField(value = pasteText, onValueChange = { pasteText = it }, modifier = Modifier.fillMaxWidth().height(250.dp), singleLine = false, maxLines = 20) } },
            confirmButton = { TextButton(onClick = { if (pasteText.isNotBlank()) { parseAndImport(pasteText); pasteText = ""; showPasteDialog = false } }) { Text("Import") } },
            dismissButton = { TextButton(onClick = { showPasteDialog = false }) { Text("Cancel") } }
        )
    }

    if (showRenameDialog) {
        AlertDialog(
            onDismissRequest = { showRenameDialog = false }, title = { Text("Rename item") },
            text = { OutlinedTextField(value = renameText, onValueChange = { renameText = it }, label = { Text("Enter new name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (renameText.isNotBlank() && renameTargetId != null) { if (isRenamingCollection) packages.find { it.id == renameTargetId }?.title = renameText else packages.forEach { renameNode(it.nodes, renameTargetId!!, renameText) }; saveData(); showRenameDialog = false; selectionMode = false; selectedNodeIds = emptySet() } }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { showRenameDialog = false }) { Text("Cancel") } }
        )
    }

    if (showAddNodeDialog && isEditMode) {
        AlertDialog(
            onDismissRequest = { showAddNodeDialog = false }, title = { Text("New Item") },
            text = { OutlinedTextField(value = newNodeTitle, onValueChange = { newNodeTitle = it }, label = { Text("Enter name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (newNodeTitle.isNotBlank()) { val newNodes = if (currentPath.isEmpty()) selectedPkg?.nodes else currentPath.last().nodes; newNodes?.add(Node(title = newNodeTitle)); saveData(); newNodeTitle = ""; showAddNodeDialog = false } }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showAddNodeDialog = false }) { Text("Cancel") } }
        )
    }

    if (showAddCollectionDialog && isEditMode) {
        AlertDialog(
            onDismissRequest = { showAddCollectionDialog = false }, title = { Text("New Item") },
            text = { OutlinedTextField(value = newCollectionTitle, onValueChange = { newCollectionTitle = it }, label = { Text("Item name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (isEditMode && newCollectionTitle.isNotBlank()) { packages = packages + LibraryPackage(title = newCollectionTitle); saveData(); newCollectionTitle = ""; showAddCollectionDialog = false } }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showAddCollectionDialog = false }) { Text("Cancel") } }
        )
    }
}

@Composable
fun CustomThemeSwitch(isDarkMode: Boolean, onToggle: (Boolean) -> Unit) {
    val trackWidth = 64.dp; val trackHeight = 32.dp; val thumbSize = 28.dp
    val offsetX by animateDpAsState(if (isDarkMode) trackWidth - thumbSize - 2.dp else 2.dp)
    val trackColor = if (isDarkMode) Color(0xFF1E232B) else Color(0xFFF1F3F5)
    val thumbColor = if (isDarkMode) Color.White else Color(0xFF1E232B)
    Box(modifier = Modifier.width(trackWidth).height(trackHeight).clip(RoundedCornerShape(trackHeight / 2)).background(trackColor).clickable { onToggle(!isDarkMode) }, contentAlignment = Alignment.CenterStart) {
        Row(modifier = Modifier.fillMaxSize().padding(horizontal = 6.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("☀️", fontSize = 14.sp); Text("🌙", fontSize = 14.sp)
        }
        Box(modifier = Modifier.padding(start = offsetX).size(thumbSize).clip(CircleShape).background(thumbColor), contentAlignment = Alignment.Center) {
            Text(if (isDarkMode) "🌙" else "☀️", fontSize = 14.sp)
        }
    }
}

@Composable
fun HighlightText(text: String, query: String, style: TextStyle = MaterialTheme.typography.bodyLarge) {
    if (query.isBlank()) { Text(text, style = style); return }
    val startIdx = text.lowercase().indexOf(query.lowercase())
    if (startIdx == -1) { Text(text, style = style) } 
    else {
        val annotated = buildAnnotatedString {
            append(text.substring(0, startIdx))
            withStyle(style = SpanStyle(background = MaterialTheme.colorScheme.primaryContainer, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)) { append(text.substring(startIdx, startIdx + query.length)) }
            append(text.substring(startIdx + query.length))
        }
        Text(annotated, style = style)
    }
}

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun NodeRow(
    node: Node, depth: Int, index: Int, totalItems: Int, isEditMode: Boolean, selectionMode: Boolean, selectedNodeIds: Set<String>, 
    onSelect: (String, Boolean) -> Unit, onLongPress: (Node) -> Unit, onClick: () -> Unit, onMove: (Int, Int) -> Unit, onMark: (Node) -> Unit
) {
    var offsetY by remember { mutableStateOf(0f) }
    val rowHeightPx = with(LocalDensity.current) { 56.dp.toPx() }
    val isSelected = selectedNodeIds.contains(node.id)
    val bgColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else if (offsetY != 0f) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface

    Column(modifier = Modifier.padding(start = (depth * 8).dp).background(bgColor).graphicsLayer { translationY = offsetY; shadowElevation = if (offsetY != 0f) 8.dp.toPx() else 0f }.zIndex(if (offsetY != 0f) 1f else 0f)) {
        Surface(color = bgColor, modifier = Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .combinedClickable(onClick = onClick, onLongClick = { if (isEditMode) onLongPress(node) })
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        node.title,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                    )
                    if (node.subtitle.isNotBlank() && !isEditMode) {
                        Spacer(Modifier.height(3.dp))
                        Text(
                            node.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                if (!isEditMode) {
                    Text("›", fontSize = 24.sp, color = MaterialTheme.colorScheme.outline, modifier = Modifier.padding(start = 12.dp))
                }
                if (isEditMode) {
                    Text(if (node.isMarked) "★" else "☆", fontSize = 18.sp, modifier = Modifier.clickable { onMark(node) }.padding(horizontal = 8.dp))

                    Text("≡", fontSize = 22.sp, color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.outline, modifier = Modifier.padding(horizontal = 12.dp).pointerInput(Unit) {
                        detectDragGestures(
                            onDragEnd = { val rowsMoved = (offsetY / rowHeightPx).roundToInt(); val targetIndex = (index + rowsMoved).coerceIn(0, totalItems - 1); if (targetIndex != index) onMove(index, targetIndex); offsetY = 0f },
                            onDragCancel = { offsetY = 0f }, onDrag = { change, dragAmount -> change.consume(); offsetY += dragAmount.y }
                        )
                    })
                }
            }
        }
        Divider(color = MaterialTheme.colorScheme.surfaceVariant)
    }
}

fun countNodes(nodes: List<Node>): Int {
    var count = nodes.size
    nodes.forEach { count += countNodes(it.nodes) }
    return count
}
, open + 1)
        if (close < 0 || close >= limit || (close + 1 < limit && text[close + 1] == '

fun parseMarkdownTables(text: String): List<MarkdownTableBlock> {
    val lines = text.split('\n')
    val offsets = IntArray(lines.size)
    for (i in 1 until lines.size) offsets[i] = offsets[i - 1] + lines[i - 1].length + 1

    fun cells(line: String): List<String>? {
        val trimmed = line.trim()
        if (trimmed.count { it == '|' } < 2) return null
        return trimmed.removePrefix("|").removeSuffix("|").split('|').map { it.trim() }
    }

    fun isSeparator(line: String): Boolean {
        val row = cells(line) ?: return false
        return row.isNotEmpty() && row.all { it.matches(Regex(":?-{3,}:?")) }
    }

    val tables = mutableListOf<MarkdownTableBlock>()
    var i = 0
    while (i < lines.size - 1) {
        val header = cells(lines[i])
        if (header == null || !isSeparator(lines[i + 1])) {
            i++
            continue
        }
        val rows = mutableListOf(header)
        var j = i + 2
        while (j < lines.size) {
            val row = cells(lines[j]) ?: break
            if (isSeparator(lines[j])) break
            rows.add(row)
            j++
        }
        val last = (j - 1).coerceAtLeast(i + 1)
        var end = offsets[last] + lines[last].length
        if (end < text.length && text[end] == '\n') end++
        tables.add(MarkdownTableBlock(offsets[i], end, rows))
        i = j
    }
    return tables
}

data class ContentFormatRange(
    val start: Int,
    val end: Int,
    val format: String
) {
    fun toJson(): JSONObject = JSONObject()
        .put("start", start)
        .put("end", end)
        .put("format", format)

    companion object {
        fun fromJson(obj: JSONObject) = ContentFormatRange(
            start = obj.optInt("start", 0),
            end = obj.optInt("end", 0),
            format = obj.optString("format", "bold")
        )
    }
}

fun adjustFormatRangesForTextChange(
    ranges: List<ContentFormatRange>,
    oldText: String,
    newText: String
): List<ContentFormatRange> {
    if (oldText == newText) return ranges
    var prefix = 0
    while (prefix < oldText.length && prefix < newText.length && oldText[prefix] == newText[prefix]) prefix++
    var suffix = 0
    while (
        suffix < oldText.length - prefix &&
        suffix < newText.length - prefix &&
        oldText[oldText.length - 1 - suffix] == newText[newText.length - 1 - suffix]
    ) suffix++
    val oldEnd = oldText.length - suffix
    val newEnd = newText.length - suffix
    val delta = newText.length - oldText.length

    return ranges.mapNotNull { range ->
        when {
            range.end <= prefix -> range
            range.start >= oldEnd -> range.copy(start = range.start + delta, end = range.end + delta)
            range.start <= prefix && range.end >= oldEnd ->
                range.copy(end = (range.end + delta).coerceAtLeast(range.start + 1))
            range.start < prefix ->
                range.copy(end = prefix).takeIf { it.start < it.end }
            range.end > oldEnd ->
                range.copy(start = newEnd, end = range.end + delta).takeIf { it.start < it.end }
            else -> null
        }
    }.filter { it.start >= 0 && it.end <= newText.length && it.start < it.end }
}

data class Node(
    var id: String = UUID.randomUUID().toString(),
    var title: String = "",
    var nodes: MutableList<Node> = mutableListOf(),
    var isMarked: Boolean = false,
    var subtitle: String = "",
    var content: String = "",
    var customFields: MutableMap<String, String> = mutableMapOf(),
    var contentLinks: MutableList<ContentLink> = mutableListOf(),
    var contentFormats: MutableList<ContentFormatRange> = mutableListOf()
) {
    fun toJson(): JSONObject {
        val obj = JSONObject()
            .put("id", id)
            .put("title", title)
            .put("isMarked", isMarked)
            .put("subtitle", subtitle)
            .put("content", content)
        val arr = JSONArray()
        nodes.forEach { arr.put(it.toJson()) }
        val fields = JSONObject()
        customFields.forEach { (key, value) -> fields.put(key, value) }
        val links = JSONArray()
        contentLinks.forEach { links.put(it.toJson()) }
        val formats = JSONArray()
        contentFormats.forEach { formats.put(it.toJson()) }
        return obj.put("nodes", arr).put("customFields", fields)
            .put("contentLinks", links).put("contentFormats", formats)
    }

    companion object {
        fun fromJson(obj: JSONObject): Node {
            val arr = obj.optJSONArray("nodes") ?: obj.optJSONArray("children") ?: JSONArray()
            val childNodes = mutableListOf<Node>()
            for (i in 0 until arr.length()) childNodes.add(fromJson(arr.getJSONObject(i)))
            val fieldsObject = obj.optJSONObject("customFields") ?: JSONObject()
            val fields = mutableMapOf<String, String>()
            val keys = fieldsObject.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                fields[key] = fieldsObject.optString(key, "")
            }
            val linkArray = obj.optJSONArray("contentLinks") ?: JSONArray()
            val contentLinks = (0 until linkArray.length()).mapNotNull { index ->
                runCatching { ContentLink.fromJson(linkArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            val formatArray = obj.optJSONArray("contentFormats") ?: JSONArray()
            val contentFormats = (0 until formatArray.length()).mapNotNull { index ->
                runCatching { ContentFormatRange.fromJson(formatArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            return Node(
                id = obj.optString("id", UUID.randomUUID().toString()),
                title = obj.optString("title", "Untitled"),
                nodes = childNodes,
                isMarked = obj.optBoolean("isMarked", false),
                subtitle = obj.optString("subtitle", ""),
                content = obj.optString("content", ""),
                customFields = fields,
                contentLinks = contentLinks,
                contentFormats = contentFormats
            )
        }
    }
}

data class LibraryPackage(
    var id: String = UUID.randomUUID().toString(),
    var title: String = "",
    var nodes: MutableList<Node> = mutableListOf(),
    var subtitle: String = "",
    var content: String = "",
    var customFields: MutableMap<String, String> = mutableMapOf(),
    var contentLinks: MutableList<ContentLink> = mutableListOf(),
    var contentFormats: MutableList<ContentFormatRange> = mutableListOf()
) {
    fun toJson(): JSONObject {
        val obj = JSONObject()
            .put("id", id)
            .put("title", title)
            .put("subtitle", subtitle)
            .put("content", content)
        val arr = JSONArray()
        nodes.forEach { arr.put(it.toJson()) }
        val fields = JSONObject()
        customFields.forEach { (key, value) -> fields.put(key, value) }
        val links = JSONArray()
        contentLinks.forEach { links.put(it.toJson()) }
        val formats = JSONArray()
        contentFormats.forEach { formats.put(it.toJson()) }
        return obj.put("nodes", arr).put("customFields", fields)
            .put("contentLinks", links).put("contentFormats", formats)
    }

    companion object {
        fun fromJson(obj: JSONObject): LibraryPackage {
            val arr = obj.optJSONArray("nodes") ?: JSONArray()
            val nodes = mutableListOf<Node>()
            for (i in 0 until arr.length()) nodes.add(Node.fromJson(arr.getJSONObject(i)))
            val fieldsObject = obj.optJSONObject("customFields") ?: JSONObject()
            val fields = mutableMapOf<String, String>()
            val keys = fieldsObject.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                fields[key] = fieldsObject.optString(key, "")
            }
            val linkArray = obj.optJSONArray("contentLinks") ?: JSONArray()
            val contentLinks = (0 until linkArray.length()).mapNotNull { index ->
                runCatching { ContentLink.fromJson(linkArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            val formatArray = obj.optJSONArray("contentFormats") ?: JSONArray()
            val contentFormats = (0 until formatArray.length()).mapNotNull { index ->
                runCatching { ContentFormatRange.fromJson(formatArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            return LibraryPackage(
                id = obj.optString("id", UUID.randomUUID().toString()),
                title = obj.optString("title", "Untitled Item"),
                nodes = nodes,
                subtitle = obj.optString("subtitle", ""),
                content = obj.optString("content", ""),
                customFields = fields,
                contentLinks = contentLinks,
                contentFormats = contentFormats
            )
        }
    }
}

data class ItemRelationship(
    val id: String = UUID.randomUUID().toString(),
    val sourceItemId: String,
    val targetItemId: String,
    var label: String,
    var description: String = "",
    var isDirectional: Boolean = true
) {
    fun toJson(): JSONObject = JSONObject()
        .put("id", id)
        .put("sourceItemId", sourceItemId)
        .put("targetItemId", targetItemId)
        .put("label", label)
        .put("description", description)
        .put("isDirectional", isDirectional)

    companion object {
        fun fromJson(obj: JSONObject) = ItemRelationship(
            id = obj.optString("id", UUID.randomUUID().toString()),
            sourceItemId = obj.optString("sourceItemId", ""),
            targetItemId = obj.optString("targetItemId", ""),
            label = obj.optString("label", "Related to"),
            description = obj.optString("description", ""),
            isDirectional = obj.optBoolean("isDirectional", true)
        )
    }
}

data class ItemReference(
    val id: String,
    val title: String,
    val packageId: String,
    val nodePathIds: List<String>,
    val breadcrumb: String
)

data class Workspace(
    val id: String = UUID.randomUUID().toString(),
    var name: String = ""
) {
    fun toJson(): JSONObject = JSONObject().put("id", id).put("name", name)
    companion object {
        fun fromJson(obj: JSONObject) = Workspace(
            id = obj.optString("id", UUID.randomUUID().toString()),
            name = obj.optString("name", "Workspace")
        )
    }
}

data class SearchResult(
    val node: Node,
    val pkg: LibraryPackage,
    val ancestorIds: List<String>,
    val pathNames: List<String>
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("knowledge-library-native", 0)
        setContent {
            var isDarkMode by remember { mutableStateOf(prefs.getBoolean("dark_mode", false)) }
            val carbonLight = lightColorScheme(
                primary = Color(0xFF0F62FE), onPrimary = Color.White,
                primaryContainer = Color(0xFFD0E2FF), onPrimaryContainer = Color(0xFF001D6C),
                secondary = Color(0xFF393939), onSecondary = Color.White,
                background = Color(0xFFF4F4F4), onBackground = Color(0xFF161616),
                surface = Color(0xFFFFFFFF), onSurface = Color(0xFF161616),
                surfaceVariant = Color(0xFFE0E0E0), onSurfaceVariant = Color(0xFF525252),
                outline = Color(0xFF8D8D8D), error = Color(0xFFDA1E28), onError = Color.White
            )
            val carbonDark = darkColorScheme(
                primary = Color(0xFF78A9FF), onPrimary = Color(0xFF002D9C),
                primaryContainer = Color(0xFF002D9C), onPrimaryContainer = Color(0xFFD0E2FF),
                secondary = Color(0xFFC6C6C6), onSecondary = Color(0xFF262626),
                background = Color(0xFF161616), onBackground = Color(0xFFF4F4F4),
                surface = Color(0xFF262626), onSurface = Color(0xFFF4F4F4),
                surfaceVariant = Color(0xFF393939), onSurfaceVariant = Color(0xFFC6C6C6),
                outline = Color(0xFF6F6F6F), error = Color(0xFFFF8389), onError = Color(0xFF161616)
            )
            val carbonShapes = Shapes(
                small = RoundedCornerShape(0.dp),
                medium = RoundedCornerShape(0.dp),
                large = RoundedCornerShape(0.dp)
            )
            MaterialTheme(
                colorScheme = if (isDarkMode) carbonDark else carbonLight,
                shapes = carbonShapes
            ) {
                Surface(color = MaterialTheme.colorScheme.background, modifier = Modifier.fillMaxSize()) {
                    LibraryApp(isDarkMode, { isDarkMode = it; prefs.edit().putBoolean("dark_mode", it).apply() })
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun LibraryApp(isDarkMode: Boolean, onToggleDarkMode: (Boolean) -> Unit) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val prefs = context.getSharedPreferences("knowledge-library-native", 0)
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()

    var workspaces by remember { mutableStateOf<List<Workspace>>(emptyList()) }
    var activeWorkspaceId by remember { mutableStateOf<String?>(null) }
    var showWorkspaceMenu by remember { mutableStateOf(false) }
    var workspaceActionTargetId by remember { mutableStateOf<String?>(null) }
    var showWorkspaceActions by remember { mutableStateOf(false) }
    var showCreateWorkspaceDialog by remember { mutableStateOf(false) }
    var newWorkspaceName by remember { mutableStateOf("") }
    var showRenameWorkspaceDialog by remember { mutableStateOf(false) }
    var renameWorkspaceName by remember { mutableStateOf("") }
    var showDeleteWorkspaceDialog by remember { mutableStateOf(false) }
    var deleteWorkspaceConfirmation by remember { mutableStateOf("") }
    var isEditMode by remember { mutableStateOf(false) }

    var packages by remember { mutableStateOf<List<LibraryPackage>>(emptyList()) }
    var relationships by remember { mutableStateOf<List<ItemRelationship>>(emptyList()) }
    var showRelationshipDialog by remember { mutableStateOf(false) }
    var showContentLinkPicker by remember { mutableStateOf(false) }
    var pendingContentLinkItemId by remember { mutableStateOf<String?>(null) }
    var pendingContentLinkPhrase by remember { mutableStateOf("") }
    var pendingContentLinkOccurrence by remember { mutableStateOf(0) }
    var contentLinkSearch by remember { mutableStateOf("") }
    var editingRelationshipId by remember { mutableStateOf<String?>(null) }
    var relationshipTargetSearch by remember { mutableStateOf("") }
    var relationshipTargetId by remember { mutableStateOf<String?>(null) }
    var relationshipSourceIsCurrent by remember { mutableStateOf(true) }
    var relationshipLabelDraft by remember { mutableStateOf("") }
    var relationshipDescriptionDraft by remember { mutableStateOf("") }
    var relationshipIsDirectional by remember { mutableStateOf(true) }
    var selectedPkgId by remember { mutableStateOf<String?>(null) }
    var currentPathIds by remember { mutableStateOf<List<String>>(emptyList()) }
    var refreshCounter by remember { mutableStateOf(0) }
    
    val selectedPkg = packages.find { it.id == selectedPkgId }
    val currentPath = if (selectedPkg != null) {
        val path = mutableListOf<Node>(); var currentNodes = selectedPkg.nodes
        for (id in currentPathIds) {
            val foundNode = currentNodes.find { it.id == id }
            if (foundNode != null) { path.add(foundNode); currentNodes = foundNode.nodes } else break
        }
        path
    } else emptyList()
    
    val nodesToDisplay: MutableList<Node> = if (selectedPkg != null) {
        if (currentPath.isEmpty()) selectedPkg.nodes else currentPath.last().nodes
    } else mutableListOf()
    
    val itemReferences = remember(packages) {
        val refs = mutableListOf<ItemReference>()
        packages.forEach { pkg ->
            refs.add(ItemReference(pkg.id, pkg.title, pkg.id, emptyList(), pkg.title))
            fun addNested(nodes: List<Node>, parentPath: List<String>, parentNames: List<String>) {
                nodes.forEach { node ->
                    val path = parentPath + node.id
                    val names = parentNames + node.title
                    refs.add(ItemReference(node.id, node.title, pkg.id, path, names.joinToString(" / ")))
                    addNested(node.nodes, path, names)
                }
            }
            addNested(pkg.nodes, emptyList(), listOf(pkg.title))
        }
        refs
    }

    var searchQuery by remember { mutableStateOf("") }
    var searchScope by remember { mutableStateOf("all") }
    var searchFilterPkgId by remember { mutableStateOf<String?>(null) }
    var showFilterDialog by remember { mutableStateOf(false) }
    var filterSearchQuery by remember { mutableStateOf("") }
    
    var selectionMode by remember { mutableStateOf(false) }
    var selectedNodeIds by remember { mutableStateOf(setOf<String>()) }
    
    var showTransferDialog by remember { mutableStateOf(false) }
    var transferTargetPkgId by remember { mutableStateOf<String?>(null) }
    var transferNodePathIds by remember { mutableStateOf<List<String>>(emptyList()) }
    var transferSearchQuery by remember { mutableStateOf("") }

    var showAddCollectionDialog by remember { mutableStateOf(false) }
    var newCollectionTitle by remember { mutableStateOf("") }
    var showHomeActionsMenu by remember { mutableStateOf(false) }
    var showAddNodeDialog by remember { mutableStateOf(false) }
    var newNodeTitle by remember { mutableStateOf("") }
    var showRenameDialog by remember { mutableStateOf(false) }
    var renameText by remember { mutableStateOf("") }
    var renameTargetId by remember { mutableStateOf<String?>(null) }
    var isRenamingCollection by remember { mutableStateOf(false) }
    var showPasteDialog by remember { mutableStateOf(false) }
    var pasteText by remember { mutableStateOf("") }

    val searchResults = remember(searchQuery, packages, searchScope, searchFilterPkgId) {
        if (searchQuery.isBlank()) emptyList()
        else {
            val results = mutableListOf<SearchResult>()
            fun traverse(nodes: List<Node>, pkg: LibraryPackage, ancestors: List<String>, pathNames: List<String>) {
                for (node in nodes) {
                    val matches = node.title.contains(searchQuery, ignoreCase = true) ||
                        node.subtitle.contains(searchQuery, ignoreCase = true) ||
                        node.content.contains(searchQuery, ignoreCase = true) ||
                        node.customFields.any { (key, value) ->
                            key.contains(searchQuery, ignoreCase = true) || value.contains(searchQuery, ignoreCase = true)
                        }
                    if (matches) results.add(SearchResult(node, pkg, ancestors, pathNames))
                    traverse(node.nodes, pkg, ancestors + node.id, pathNames + node.title)
                }
            }
            if (searchScope == "concepts") packages.forEach { pkg -> traverse(pkg.nodes, pkg, emptyList(), listOf(pkg.title)) }
            else if (searchFilterPkgId != null) packages.find { it.id == searchFilterPkgId }?.let { traverse(it.nodes, it, emptyList(), listOf(it.title)) }
            else packages.forEach { pkg -> traverse(pkg.nodes, pkg, emptyList(), listOf(pkg.title)) }
            results
        }
    }

    BackHandler(enabled = selectedPkgId != null) {
        if (currentPathIds.isNotEmpty()) currentPathIds = currentPathIds.dropLast(1)
        else { selectedPkgId = null; selectionMode = false; selectedNodeIds = emptySet() }
    }

    fun deepCopy(node: Node): Node = Node(
        id = node.id,
        title = node.title,
        nodes = node.nodes.map { deepCopy(it) }.toMutableList(),
        isMarked = node.isMarked,
        subtitle = node.subtitle,
        content = node.content,
        customFields = node.customFields.toMutableMap(),
        contentLinks = node.contentLinks.toMutableList(),
        contentFormats = node.contentFormats.toMutableList()
    )
    fun deepCopyPackages(pkgs: List<LibraryPackage>): List<LibraryPackage> = pkgs.map { pkg ->
        LibraryPackage(
            id = pkg.id,
            title = pkg.title,
            nodes = pkg.nodes.map { deepCopy(it) }.toMutableList(),
            subtitle = pkg.subtitle,
            content = pkg.content,
            customFields = pkg.customFields.toMutableMap(),
            contentLinks = pkg.contentLinks.toMutableList(),
            contentFormats = pkg.contentFormats.toMutableList()
        )
    }

    fun persistWorkspaces() {
        val arr = JSONArray()
        workspaces.forEach { arr.put(it.toJson()) }
        prefs.edit()
            .putString("workspaces", arr.toString())
            .putString("active_workspace_id", activeWorkspaceId)
            .apply()
    }

    fun loadData(workspaceId: String) {
        try {
            val key = "workspace_data_" + workspaceId
            val arr = JSONArray(prefs.getString(key, "[]") ?: "[]")
            val list = mutableListOf<LibraryPackage>()
            for (i in 0 until arr.length()) list.add(LibraryPackage.fromJson(arr.getJSONObject(i)))
            packages = list
            val relationshipArray = JSONArray(
                prefs.getString("workspace_relationships_" + workspaceId, "[]") ?: "[]"
            )
            relationships = (0 until relationshipArray.length()).mapNotNull { index ->
                runCatching { ItemRelationship.fromJson(relationshipArray.getJSONObject(index)) }.getOrNull()
            }
            refreshCounter++
        } catch (e: Throwable) {
            e.printStackTrace()
            packages = emptyList()
        }
    }

    fun saveRelationships() {
        val arr = JSONArray()
        relationships.forEach { arr.put(it.toJson()) }
        activeWorkspaceId?.let { id ->
            prefs.edit().putString("workspace_relationships_" + id, arr.toString()).apply()
        }
    }

    fun saveData() {
        val arr = JSONArray()
        packages.forEach { arr.put(it.toJson()) }
        activeWorkspaceId?.let { id ->
            prefs.edit().putString("workspace_data_" + id, arr.toString()).apply()
        }
        // Keep the same item objects alive while a TextField is being edited.
        // Replacing each node here caused the active editor to lose its input state.
        packages = packages.toList()
        refreshCounter++
    }

    fun clearWorkspaceNavigation() {
        selectedPkgId = null
        currentPathIds = emptyList()
        searchQuery = ""
        searchFilterPkgId = null
        selectionMode = false
        selectedNodeIds = emptySet()
    }

    fun switchWorkspace(workspaceId: String) {
        if (workspaceId == activeWorkspaceId) return
        activeWorkspaceId = workspaceId
        persistWorkspaces()
        loadData(workspaceId)
        clearWorkspaceNavigation()
    }

    fun initializeWorkspaces() {
        try {
            val stored = prefs.getString("workspaces", null)
            val loaded = mutableListOf<Workspace>()
            if (!stored.isNullOrBlank()) {
                val arr = JSONArray(stored)
                for (i in 0 until arr.length()) loaded.add(Workspace.fromJson(arr.getJSONObject(i)))
            }
            if (loaded.isEmpty()) {
                // Preserve the previous single-library installation during migration.
                val initial = Workspace(name = "My Universe")
                workspaces = listOf(initial)
                activeWorkspaceId = initial.id
                val legacyData = prefs.getString("data", "[]") ?: "[]"
                prefs.edit().putString("workspace_data_" + initial.id, legacyData).apply()
                persistWorkspaces()
                loadData(initial.id)
            } else {
                workspaces = loaded
                val savedId = prefs.getString("active_workspace_id", null)
                val selected = loaded.firstOrNull { it.id == savedId } ?: loaded.first()
                activeWorkspaceId = selected.id
                persistWorkspaces()
                loadData(selected.id)
            }
        } catch (e: Throwable) {
            e.printStackTrace()
            val initial = Workspace(name = "My Universe")
            workspaces = listOf(initial)
            activeWorkspaceId = initial.id
            persistWorkspaces()
            loadData(initial.id)
        }
    }

    fun createWorkspace(name: String) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return
        if (workspaces.any { it.name.equals(cleanName, ignoreCase = true) }) {
            Toast.makeText(context, "A workspace with that name already exists.", Toast.LENGTH_LONG).show()
            return
        }
        val created = Workspace(name = cleanName)
        workspaces = (workspaces + created).sortedBy { it.name.lowercase() }
        activeWorkspaceId = created.id
        prefs.edit()
            .putString("workspace_data_" + created.id, "[]")
            .putString("workspace_relationships_" + created.id, "[]")
            .apply()
        persistWorkspaces()
        loadData(created.id)
        clearWorkspaceNavigation()
        newWorkspaceName = ""
        showCreateWorkspaceDialog = false
    }

    fun renameActiveWorkspace(name: String) {
        val cleanName = name.trim()
        val currentId = workspaceActionTargetId ?: activeWorkspaceId ?: return
        if (cleanName.isEmpty()) return
        if (workspaces.any { it.id != currentId && it.name.equals(cleanName, ignoreCase = true) }) {
            Toast.makeText(context, "A workspace with that name already exists.", Toast.LENGTH_LONG).show()
            return
        }
        workspaces = workspaces.map { if (it.id == currentId) it.copy(name = cleanName) else it }
            .sortedBy { it.name.lowercase() }
        persistWorkspaces()
        showRenameWorkspaceDialog = false
        workspaceActionTargetId = null
    }

    fun deleteActiveWorkspace() {
        val targetId = workspaceActionTargetId ?: activeWorkspaceId ?: return
        val current = workspaces.firstOrNull { it.id == targetId } ?: return
        if (workspaces.size <= 1 || deleteWorkspaceConfirmation != current.name) return
        prefs.edit()
            .remove("workspace_data_" + current.id)
            .remove("workspace_relationships_" + current.id)
            .apply()
        workspaces = workspaces.filterNot { it.id == current.id }.sortedBy { it.name.lowercase() }
        if (activeWorkspaceId == current.id) {
            val next = workspaces.first()
            activeWorkspaceId = next.id
            loadData(next.id)
            clearWorkspaceNavigation()
        }
        persistWorkspaces()
        deleteWorkspaceConfirmation = ""
        showDeleteWorkspaceDialog = false
        workspaceActionTargetId = null
    }

    fun renameNode(nodes: MutableList<Node>, targetId: String, newTitle: String): Boolean {
        for (node in nodes) { if (node.id == targetId) { node.title = newTitle; return true }; if (renameNode(node.nodes, targetId, newTitle)) return true }
        return false
    }

    fun findNode(nodes: List<Node>, targetId: String): Node? {
        for (node in nodes) {
            if (node.id == targetId) return node
            val found = findNode(node.nodes, targetId)
            if (found != null) return found
        }
        return null
    }

    fun openItemReference(reference: ItemReference) {
        selectedPkgId = reference.packageId
        currentPathIds = reference.nodePathIds
        searchQuery = ""
        selectionMode = false
        selectedNodeIds = emptySet()
    }

    fun savePendingContentLink(targetItemId: String) {
        val sourceItemId = pendingContentLinkItemId ?: return
        val phrase = pendingContentLinkPhrase
        if (sourceItemId == targetItemId || phrase.isBlank()) return
        val newLink = ContentLink(
            phrase = phrase,
            targetItemId = targetItemId,
            occurrence = pendingContentLinkOccurrence
        )
        val root = packages.firstOrNull { it.id == sourceItemId }
        if (root != null) {
            root.contentLinks = (root.contentLinks.filterNot {
                it.phrase == phrase && it.occurrence == newLink.occurrence
            } + newLink).toMutableList()
        } else {
            val owner = packages.firstOrNull { findNode(it.nodes, sourceItemId) != null } ?: return
            val node = findNode(owner.nodes, sourceItemId) ?: return
            node.contentLinks = (node.contentLinks.filterNot {
                it.phrase == phrase && it.occurrence == newLink.occurrence
            } + newLink).toMutableList()
        }
        saveData()
        showContentLinkPicker = false
        pendingContentLinkItemId = null
        pendingContentLinkPhrase = ""
        contentLinkSearch = ""
    }

    fun openRelationshipEditor(existing: ItemRelationship? = null, currentItemId: String) {
        editingRelationshipId = existing?.id
        relationshipSourceIsCurrent = existing == null || existing.sourceItemId == currentItemId
        relationshipTargetId = existing?.let {
            if (it.sourceItemId == currentItemId) it.targetItemId else it.sourceItemId
        }
        relationshipTargetSearch = relationshipTargetId?.let { target ->
            itemReferences.firstOrNull { it.id == target }?.title
        } ?: ""
        relationshipLabelDraft = existing?.label ?: ""
        relationshipDescriptionDraft = existing?.description ?: ""
        relationshipIsDirectional = existing?.isDirectional ?: true
        showRelationshipDialog = true
    }

    fun saveRelationship(currentItemId: String) {
        val targetId = relationshipTargetId ?: return
        val cleanLabel = relationshipLabelDraft.trim()
        if (cleanLabel.isEmpty() || targetId == currentItemId) return
        val existing = editingRelationshipId?.let { id -> relationships.firstOrNull { it.id == id } }
        val sourceId = if (relationshipSourceIsCurrent) currentItemId else targetId
        val destinationId = if (relationshipSourceIsCurrent) targetId else currentItemId
        val updated = if (existing != null) {
            relationships.map { relationship ->
                if (relationship.id == existing.id) {
                    relationship.copy(
                        sourceItemId = sourceId,
                        targetItemId = destinationId,
                        label = cleanLabel,
                        description = relationshipDescriptionDraft.trim(),
                        isDirectional = relationshipIsDirectional
                    )
                } else relationship
            }
        } else {
            relationships + ItemRelationship(
                sourceItemId = sourceId,
                targetItemId = destinationId,
                label = cleanLabel,
                description = relationshipDescriptionDraft.trim(),
                isDirectional = relationshipIsDirectional
            )
        }
        relationships = updated
        saveRelationships()
        showRelationshipDialog = false
        editingRelationshipId = null
        relationshipTargetSearch = ""
        relationshipTargetId = null
        relationshipLabelDraft = ""
        relationshipDescriptionDraft = ""
        relationshipIsDirectional = true
        relationshipSourceIsCurrent = true
    }

    fun parseAndImport(text: String) {
        val lines = text.lines().filter { it.isNotBlank() }; if (lines.isEmpty()) return
        val newPkg = LibraryPackage(title = lines.first().trim().replace(Regex("^\\d+[\\.\\)]\\s*"), ""))
        val stack = mutableListOf<Pair<Int, Node>>()
        for (i in 1 until lines.size) {
            val line = lines[i].replace("\t", "    "); val indent = line.takeWhile { it == ' ' }.length
            val title = line.trim().replace(Regex("^\\d+[\\.\\)]\\s*"), "")
            while (stack.isNotEmpty() && stack.last().first >= indent) stack.removeAt(stack.size - 1)
            val newNode = Node(title = title)
            if (stack.isEmpty()) newPkg.nodes.add(newNode) else stack.last().second.nodes.add(newNode)
            stack.add(Pair(indent, newNode))
        }
        packages = packages + newPkg; saveData(); Toast.makeText(context, "Imported!", Toast.LENGTH_SHORT).show()
    }

    LaunchedEffect(Unit) { initializeWorkspaces() }

    val activeWorkspace = workspaces.firstOrNull { it.id == activeWorkspaceId }

    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let {
            try {
                val arr = JSONArray(context.contentResolver.openInputStream(it)?.bufferedReader().use { i -> i?.readText() })
                val list = mutableListOf<LibraryPackage>()
                for (i in 0 until arr.length()) list.add(LibraryPackage.fromJson(arr.getJSONObject(i)))
                packages = list; saveData(); selectedPkgId = null; currentPathIds = emptyList()
                Toast.makeText(context, "Imported successfully!", Toast.LENGTH_SHORT).show()
            } catch (e: Throwable) { Toast.makeText(context, "Import failed", Toast.LENGTH_LONG).show() }
        }
    }

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        uri?.let {
            try {
                val arr = JSONArray(); packages.forEach { p -> arr.put(p.toJson()) }
                context.contentResolver.openOutputStream(it)?.bufferedWriter().use { w -> w?.write(arr.toString()) }
                Toast.makeText(context, "Exported successfully!", Toast.LENGTH_SHORT).show()
            } catch (e: Throwable) { e.printStackTrace() }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Box {
                        TextButton(onClick = { showWorkspaceMenu = true }, contentPadding = PaddingValues(horizontal = 4.dp)) {
                            Text(activeWorkspace?.name ?: "My Universe", fontWeight = FontWeight.SemiBold)
                            Text("  ▾", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(expanded = showWorkspaceMenu, onDismissRequest = { showWorkspaceMenu = false }) {
                            workspaces.sortedBy { it.name.lowercase() }.forEach { workspace ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .combinedClickable(
                                            onClick = {
                                                showWorkspaceMenu = false
                                                switchWorkspace(workspace.id)
                                            },
                                            onLongClick = {
                                                if (isEditMode) {
                                                    showWorkspaceMenu = false
                                                    workspaceActionTargetId = workspace.id
                                                    showWorkspaceActions = true
                                                }
                                            }
                                        )
                                        .padding(horizontal = 16.dp, vertical = 14.dp)
                                ) {
                                    Text(
                                        workspace.name,
                                        fontWeight = if (workspace.id == activeWorkspaceId) FontWeight.Bold else FontWeight.Normal
                                    )
                                }
                            }
                            if (isEditMode) {
                                Divider()
                                DropdownMenuItem(text = { Text("New workspace") }, onClick = {
                                    showWorkspaceMenu = false; newWorkspaceName = ""; showCreateWorkspaceDialog = true
                                })
                            }
                        }
                    }
                },
                actions = {
                    TextButton(onClick = {
                        val enteringEditMode = !isEditMode
                        isEditMode = enteringEditMode
                        if (!enteringEditMode) {
                            selectionMode = false
                            selectedNodeIds = emptySet()
                            showHomeActionsMenu = false
                            showAddCollectionDialog = false
                            showAddNodeDialog = false
                            showPasteDialog = false
                        }
                    }) { Text(if (isEditMode) "Done" else "Edit") }
                    if (selectedPkgId != null) {
                        TextButton(onClick = { selectedPkgId = null; currentPathIds = emptyList() }) { Text("Home", fontWeight = FontWeight.Bold) }
                    }
                }
            )
        },
        bottomBar = {
            if (selectionMode) {
                BottomAppBar {
                    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${selectedNodeIds.size} selected", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), verticalAlignment = Alignment.CenterVertically) {
                            if (selectedNodeIds.size == 1) {
                                TextButton(onClick = {
                                    val targetId = selectedNodeIds.first()
                                    fun findTitle(nodes: List<Node>): String? { for (n in nodes) { if (n.id == targetId) return n.title; val f = findTitle(n.nodes); if (f != null) return f }; return null }
                                    renameTargetId = targetId; renameText = findTitle(packages.flatMap { it.nodes }) ?: ""; isRenamingCollection = false; showRenameDialog = true
                                }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Rename", fontSize = 13.sp) }
                            }
                            TextButton(onClick = { transferTargetPkgId = null; transferNodePathIds = emptyList(); transferSearchQuery = ""; showTransferDialog = true }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Transfer", fontSize = 13.sp) }
                            
                            TextButton(onClick = {
                                fun toggleMark(nodes: MutableList<Node>) { nodes.forEach { if (selectedNodeIds.contains(it.id)) it.isMarked = !it.isMarked; toggleMark(it.nodes) } }
                                packages.forEach { toggleMark(it.nodes) }; saveData(); selectionMode = false; selectedNodeIds = emptySet()
                                Toast.makeText(context, "Toggled Marks!", Toast.LENGTH_SHORT).show()
                            }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Mark", fontSize = 13.sp) }
                            
                            TextButton(onClick = { if (selectedNodeIds.size == nodesToDisplay.size && nodesToDisplay.isNotEmpty()) selectedNodeIds = emptySet() else selectedNodeIds = nodesToDisplay.map { it.id }.toSet() }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text(if (selectedNodeIds.size == nodesToDisplay.size && nodesToDisplay.isNotEmpty()) "Clear" else "Select All", fontSize = 13.sp) }
                            
                            TextButton(onClick = {
                                val backup = deepCopyPackages(packages); val count = selectedNodeIds.size
                                fun del(nodes: MutableList<Node>) { nodes.removeAll { selectedNodeIds.contains(it.id) }; nodes.forEach { del(it.nodes) } }
                                packages.forEach { del(it.nodes) }; saveData(); selectionMode = false; selectedNodeIds = emptySet()
                                scope.launch { if (snackbarHostState.showSnackbar("$count deleted", "Undo", duration = SnackbarDuration.Short) == SnackbarResult.ActionPerformed) { packages = backup; saveData() } }
                            }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Delete", color = MaterialTheme.colorScheme.error, fontSize = 13.sp) }
                            TextButton(onClick = { selectionMode = false; selectedNodeIds = emptySet() }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("✕", fontSize = 15.sp) }
                        }
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(
                    if (selectedPkgId == null || selectedPkg == null) {
                        MaterialTheme.colorScheme.background
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                )
                .padding(horizontal = if (selectedPkgId == null || selectedPkg == null) 16.dp else 0.dp)
        ) {
            if (selectedPkgId == null || selectedPkg == null) {
                Spacer(Modifier.height(16.dp))
                if (isEditMode) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            enabled = isEditMode,
                            onClick = { if (isEditMode) showAddCollectionDialog = true }
                        ) { Text("New item") }
                        Box {
                            IconButton(onClick = { showHomeActionsMenu = true }) {
                                Text("⋯", fontSize = 24.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                            DropdownMenu(
                                expanded = showHomeActionsMenu,
                                onDismissRequest = { showHomeActionsMenu = false }
                            ) {
                                DropdownMenuItem(text = { Text("Paste text") }, onClick = {
                                    showHomeActionsMenu = false
                                    showPasteDialog = true
                                })
                                DropdownMenuItem(text = { Text("Copy AI prompt") }, onClick = {
                                    showHomeActionsMenu = false
                                    clipboardManager.setText(AnnotatedString(AI_PROMPT))
                                    Toast.makeText(context, "AI prompt copied.", Toast.LENGTH_SHORT).show()
                                })
                                DropdownMenuItem(text = { Text("Copy file prompt") }, onClick = {
                                    showHomeActionsMenu = false
                                    clipboardManager.setText(AnnotatedString(AI_PROMPT_FILE))
                                    Toast.makeText(context, "File prompt copied.", Toast.LENGTH_SHORT).show()
                                })
                                Divider()
                                DropdownMenuItem(text = { Text("Import backup") }, onClick = {
                                    showHomeActionsMenu = false
                                    importLauncher.launch(arrayOf("application/json"))
                                })
                                DropdownMenuItem(text = { Text("Export backup") }, onClick = {
                                    showHomeActionsMenu = false
                                    exportLauncher.launch("library-backup.json")
                                })
                            }
                        }
                    }
                }
                
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(value = searchQuery, onValueChange = { searchQuery = it }, label = { Text("Search deeply...") }, trailingIcon = { if (searchQuery.isNotEmpty()) IconButton(onClick = { searchQuery = "" }) { Text("✕", fontWeight = FontWeight.Bold) } }, modifier = Modifier.fillMaxWidth())
                
                Spacer(Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        FilterChip(selected = searchScope == "all" && searchFilterPkgId == null, onClick = { searchScope = "all"; searchFilterPkgId = null }, label = { Text("All") })
                        FilterChip(selected = searchFilterPkgId != null, onClick = { filterSearchQuery = ""; showFilterDialog = true }, label = { Row(verticalAlignment = Alignment.CenterVertically) { Text(if (searchFilterPkgId != null) (packages.find { it.id == searchFilterPkgId }?.title ?: "Items") else "Items"); if (searchFilterPkgId != null) Text(" ✕", modifier = Modifier.padding(start = 4.dp).clickable { searchFilterPkgId = null }) else Text(" ▼") } })
                        FilterChip(selected = searchScope == "concepts", onClick = { searchScope = "concepts"; searchFilterPkgId = null }, label = { Text("Items") })
                    }
                    Switch(checked = isDarkMode, onCheckedChange = onToggleDarkMode)
                }
                
                Spacer(Modifier.height(16.dp))
                if (searchQuery.isNotBlank()) {
                    if (searchResults.isEmpty()) Text("No items found for '$searchQuery'.", modifier = Modifier.padding(16.dp))
                    else {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(searchResults) { result ->
                                Card(modifier = Modifier.fillMaxWidth().clickable { selectedPkgId = result.pkg.id; currentPathIds = result.ancestorIds + result.node.id; searchQuery = "" }) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        HighlightText(result.node.title, searchQuery, MaterialTheme.typography.titleMedium); Spacer(Modifier.height(4.dp))
                                        Text(result.pathNames.joinToString(" > "), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                    }
                } else {
                    val filteredPackages = packages.filter { p -> searchFilterPkgId == null || p.id == searchFilterPkgId }
                    key(refreshCounter) {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(filteredPackages) { pkg ->
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { selectedPkgId = pkg.id; currentPathIds = emptyList() }
                                            .padding(vertical = 16.dp)
                                    ) {
                                        Text(pkg.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                        if (pkg.subtitle.isNotBlank()) {
                                            Spacer(Modifier.height(4.dp))
                                            Text(pkg.subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                    }
                                    Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                }
                            }
                        }
                    }
                }
            } else {
                if (currentPath.isNotEmpty()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp, vertical = 12.dp)
                    ) {
                        Text(
                            "‹ Up",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.clickable { currentPathIds = currentPathIds.dropLast(1) }.padding(end = 12.dp),
                            maxLines = 1
                        )
                        Text(
                            selectedPkg!!.title,
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.clickable { currentPathIds = emptyList() }.padding(end = 4.dp),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        currentPath.dropLast(1).forEachIndexed { index, node ->
                            Text(" / ", color = MaterialTheme.colorScheme.outline, fontSize = 13.sp)
                            Text(
                                node.title,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.clickable { currentPathIds = currentPathIds.take(index + 1) }.padding(end = 4.dp),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                }

                val pageNode = currentPath.lastOrNull()
                val pageKey = pageNode?.id ?: "root-${selectedPkg!!.id}"
                val pageTitle = pageNode?.title ?: selectedPkg!!.title
                val pageSubtitle = pageNode?.subtitle ?: selectedPkg!!.subtitle
                val pageContent = pageNode?.content ?: selectedPkg!!.content
                val pageFields = pageNode?.customFields ?: selectedPkg!!.customFields
                val pageContentLinks = pageNode?.contentLinks ?: selectedPkg!!.contentLinks
                val pageContentFormats = pageNode?.contentFormats ?: selectedPkg!!.contentFormats
                val pageChildren = pageNode?.nodes ?: selectedPkg!!.nodes
                val currentPageItemId = pageNode?.id ?: selectedPkg!!.id

                // Compose-owned drafts hold focus/cursor position while the model is autosaved.
                var pageTitleDraft by remember(pageKey) { mutableStateOf(pageTitle) }
                var pageSubtitleDraft by remember(pageKey) { mutableStateOf(pageSubtitle) }
                var pageContentDraft by remember(pageKey) { mutableStateOf(pageContent) }
                var pageContentFormatsDraft by remember(pageKey) { mutableStateOf(pageContentFormats.toList()) }
                var pageContentEditor by remember(pageKey) {
                    mutableStateOf(TextFieldValue(buildLinkedContent(pageContent, pageContentLinks, pageContentFormats), TextRange.Zero))
                }
                var pageFieldsDraft by remember(pageKey) { mutableStateOf(pageFields.entries.map { it.key to it.value }) }

                fun persistPageContentFormats() {
                    if (pageNode != null) pageNode.contentFormats = pageContentFormatsDraft.toMutableList()
                    else selectedPkg!!.contentFormats = pageContentFormatsDraft.toMutableList()
                    saveData()
                }

                fun applyPageFormat(format: String) {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    if (start >= end) {
                        Toast.makeText(context, "Select text to format.", Toast.LENGTH_SHORT).show()
                        return
                    }
                    val alreadyApplied = pageContentFormatsDraft.any {
                        it.start == start && it.end == end && it.format == format
                    }
                    pageContentFormatsDraft = if (alreadyApplied) {
                        pageContentFormatsDraft.filterNot { it.start == start && it.end == end && it.format == format }
                    } else {
                        pageContentFormatsDraft + ContentFormatRange(start, end, format)
                    }
                    persistPageContentFormats()
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(pageContentDraft, pageContentLinks, pageContentFormatsDraft),
                        TextRange(start, end)
                    )
                }

                fun insertMarkdownTable() {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val template = "| Column 1 | Column 2 |\n| --- | --- |\n| Value | Value |\n"
                    val oldText = pageContentEditor.text
                    val updatedText = oldText.replaceRange(start, end, template)
                    val updatedFormats = adjustFormatRangesForTextChange(pageContentFormatsDraft, oldText, updatedText)
                    pageContentDraft = updatedText
                    pageContentFormatsDraft = updatedFormats
                    if (pageNode != null) {
                        pageNode.content = updatedText
                        pageNode.contentFormats = updatedFormats.toMutableList()
                    } else {
                        selectedPkg!!.content = updatedText
                        selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                    }
                    saveData()
                    val cursor = (start + template.length).coerceAtMost(updatedText.length)
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(updatedText, pageContentLinks, updatedFormats),
                        TextRange(cursor)
                    )
                }

                fun applyBulletList() {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    if (start >= end) {
                        Toast.makeText(context, "Select one or more lines first.", Toast.LENGTH_SHORT).show()
                        return
                    }
                    val text = pageContentEditor.text
                    val blockStart = text.lastIndexOf('\n', (start - 1).coerceAtLeast(0)).let { it + 1 }
                    val foundEnd = text.indexOf('\n', end)
                    val blockEnd = if (foundEnd < 0) text.length else foundEnd
                    val block = text.substring(blockStart, blockEnd)
                    val bulletBlock = block.lines().joinToString("\n") { line ->
                        if (line.startsWith("• ")) line else "• $line"
                    }
                    val updatedText = text.replaceRange(blockStart, blockEnd, bulletBlock)
                    val updatedFormats = adjustFormatRangesForTextChange(pageContentFormatsDraft, text, updatedText)
                    pageContentDraft = updatedText
                    pageContentFormatsDraft = updatedFormats
                    if (pageNode != null) {
                        pageNode.content = updatedText
                        pageNode.contentFormats = updatedFormats.toMutableList()
                    } else {
                        selectedPkg!!.content = updatedText
                        selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                    }
                    saveData()
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(updatedText, pageContentLinks, updatedFormats),
                        TextRange(blockStart, (blockStart + bulletBlock.length).coerceAtMost(updatedText.length))
                    )
                }

                fun addPageContentLink(targetId: String, phrase: String, occurrence: Int) {
                    if (phrase.isBlank() || targetId == currentPageItemId) return
                    val link = ContentLink(phrase = phrase, targetItemId = targetId, occurrence = occurrence)
                    val updated = (pageContentLinks.filterNot {
                        it.phrase == phrase && it.occurrence == occurrence
                    } + link).toMutableList()
                    if (pageNode != null) pageNode.contentLinks = updated
                    else selectedPkg!!.contentLinks = updated
                    saveData()
                }

                val selectionStart = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                val selectionEnd = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                val selectedPhrase = if (selectionEnd > selectionStart && selectionEnd <= pageContentEditor.text.length) {
                    pageContentEditor.text.substring(selectionStart, selectionEnd).trim()
                } else ""
                val matchingItemsForSelection = if (selectedPhrase.isBlank()) emptyList() else {
                    itemReferences.filter {
                        it.id != currentPageItemId && it.title.equals(selectedPhrase, ignoreCase = true)
                    }
                }

                fun openLinkPickerForSelection() {
                    if (selectedPhrase.isBlank()) return
                    pendingContentLinkItemId = currentPageItemId
                    pendingContentLinkPhrase = selectedPhrase
                    pendingContentLinkOccurrence = countPhraseOccurrencesBefore(
                        pageContentEditor.text, selectedPhrase, selectionStart
                    )
                    contentLinkSearch = ""
                    showContentLinkPicker = true
                }

                fun persistPageFields() {
                    val updated = pageFieldsDraft
                        .filter { it.first.isNotBlank() }
                        .toMap()
                        .toMutableMap()
                    if (pageNode != null) pageNode.customFields = updated
                    else selectedPkg!!.customFields = updated
                    saveData()
                }

                LazyColumn(state = listState) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surface)
                                .padding(horizontal = 20.dp)
                                .padding(top = 28.dp, bottom = 18.dp)
                        ) {
                            if (isEditMode) {
                                OutlinedTextField(
                                    value = pageTitleDraft,
                                    onValueChange = {
                                        pageTitleDraft = it
                                        if (pageNode != null) pageNode.title = it else selectedPkg!!.title = it
                                        saveData()
                                    },
                                    label = { Text("Title") },
                                    singleLine = true,
                                    textStyle = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.SemiBold),
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(0.dp)
                                )
                            } else {
                                Text(
                                    pageTitle,
                                    style = MaterialTheme.typography.headlineMedium.copy(lineHeight = 36.sp),
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            if (isEditMode || pageSubtitleDraft.isNotBlank()) {
                                Spacer(Modifier.height(10.dp))
                                if (isEditMode) {
                                    OutlinedTextField(
                                        value = pageSubtitleDraft,
                                        onValueChange = {
                                            pageSubtitleDraft = it
                                            if (pageNode != null) pageNode.subtitle = it else selectedPkg!!.subtitle = it
                                            saveData()
                                        },
                                        label = { Text("Subtitle") },
                                        placeholder = { Text("Optional summary") },
                                        modifier = Modifier.fillMaxWidth(),
                                        minLines = 1,
                                        maxLines = 3,
                                        shape = RoundedCornerShape(0.dp)
                                    )
                                } else {
                                    Text(
                                        pageSubtitleDraft,
                                        style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 24.sp),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            if (isEditMode || pageContentDraft.isNotBlank()) {
                                Spacer(Modifier.height(16.dp))
                                if (isEditMode) {
                                    OutlinedTextField(
                                        value = pageContentEditor,
                                        onValueChange = {
                                            val updatedFormats = adjustFormatRangesForTextChange(
                                                pageContentFormatsDraft,
                                                pageContentEditor.text,
                                                it.text
                                            )
                                            pageContentDraft = it.text
                                            pageContentFormatsDraft = updatedFormats
                                            if (pageNode != null) {
                                                pageNode.content = it.text
                                                pageNode.contentFormats = updatedFormats.toMutableList()
                                            } else {
                                                selectedPkg!!.content = it.text
                                                selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                                            }
                                            pageContentEditor = it.copy(
                                                annotatedString = buildLinkedContent(it.text, pageContentLinks, updatedFormats)
                                            )
                                            saveData()
                                        },
                                        label = { Text("Main content") },
                                        placeholder = { Text("Write here") },
                                        modifier = Modifier.fillMaxWidth(),
                                        minLines = 7,
                                        shape = RoundedCornerShape(0.dp)
                                    )
                                    TextButton(onClick = { insertMarkdownTable() }) {
                                        Text("Insert table")
                                    }
                                    if (selectedPhrase.isNotBlank()) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            TextButton(onClick = { applyPageFormat("bold") }) { Text("B", fontWeight = FontWeight.Bold) }
                                            TextButton(onClick = { applyPageFormat("italic") }) { Text("I", fontStyle = androidx.compose.ui.text.font.FontStyle.Italic) }
                                            TextButton(onClick = { applyPageFormat("underline") }) { Text("U", textDecoration = TextDecoration.Underline) }
                                            TextButton(onClick = { applyPageFormat("highlight") }) { Text("Highlight") }
                                            TextButton(onClick = { applyPageFormat("code") }) { Text("Code") }
                                            TextButton(onClick = { applyBulletList() }) { Text("• List") }
                                            TextButton(onClick = { openLinkPickerForSelection() }) { Text("Link") }
                                            matchingItemsForSelection.forEach { match ->
                                                TextButton(onClick = {
                                                    val occurrence = countPhraseOccurrencesBefore(
                                                        pageContentEditor.text, selectedPhrase, selectionStart
                                                    )
                                                    addPageContentLink(match.id, selectedPhrase, occurrence)
                                                    pageContentEditor = pageContentEditor.copy(selection = TextRange.Zero)
                                                }) {
                                                    Text("Link to ${match.title}")
                                                }
                                            }
                                        }
                                    }
                                    if (pageContentLinks.isNotEmpty()) {
                                        Spacer(Modifier.height(8.dp))
                                        Text(
                                            "Linked phrases",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        pageContentLinks.forEach { link ->
                                            val destination = itemReferences.firstOrNull { it.id == link.targetItemId }
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    "${link.phrase} → ${destination?.title ?: "Unavailable item"}",
                                                    modifier = Modifier.weight(1f),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                TextButton(onClick = {
                                                    pendingContentLinkItemId = currentPageItemId
                                                    pendingContentLinkPhrase = link.phrase
                                                    pendingContentLinkOccurrence = link.occurrence
                                                    contentLinkSearch = ""
                                                    showContentLinkPicker = true
                                                }) { Text("Change") }
                                                TextButton(onClick = {
                                                    val updated = pageContentLinks.filterNot { it.id == link.id }.toMutableList()
                                                    if (pageNode != null) pageNode.contentLinks = updated
                                                    else selectedPkg!!.contentLinks = updated
                                                    saveData()
                                                }) { Text("Remove") }
                                            }
                                        }
                                    }
                                } else {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text(
                                            "Main content",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        val linkedContent = buildLinkedContent(pageContentDraft, pageContentLinks, pageContentFormatsDraft)
                                        val tables = parseMarkdownTables(pageContentDraft)
                                        var contentCursor = 0
                                        tables.forEach { table ->
                                            if (table.start > contentCursor) {
                                                val segment = linkedContent.subSequence(contentCursor, table.start)
                                                ClickableText(
                                                    text = segment,
                                                    style = MaterialTheme.typography.bodyLarge.copy(
                                                        lineHeight = 25.sp,
                                                        color = MaterialTheme.colorScheme.onSurface
                                                    ),
                                                    onClick = { offset ->
                                                        segment.getStringAnnotations("linked-item", offset, offset)
                                                            .firstOrNull()?.let { annotation ->
                                                                itemReferences.firstOrNull { it.id == annotation.item }?.let { openItemReference(it) }
                                                            }
                                                    }
                                                )
                                            }
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .horizontalScroll(rememberScrollState())
                                                    .padding(vertical = 8.dp)
                                            ) {
                                                val columnCount = (table.rows.maxOfOrNull { it.size } ?: 1).coerceAtLeast(1)
                                                table.rows.forEachIndexed { rowIndex, row ->
                                                    Row {
                                                        repeat(columnCount) { columnIndex ->
                                                            Box(
                                                                modifier = Modifier
                                                                    .widthIn(min = 112.dp)
                                                                    .weight(1f)
                                                                    .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
                                                                    .background(
                                                                        if (rowIndex == 0) MaterialTheme.colorScheme.surfaceVariant
                                                                        else MaterialTheme.colorScheme.surface
                                                                    )
                                                                    .padding(horizontal = 10.dp, vertical = 9.dp)
                                                            ) {
                                                                Text(
                                                                    row.getOrElse(columnIndex) { "" },
                                                                    style = if (rowIndex == 0) MaterialTheme.typography.labelLarge
                                                                    else MaterialTheme.typography.bodyMedium,
                                                                    fontWeight = if (rowIndex == 0) FontWeight.SemiBold else FontWeight.Normal,
                                                                    color = MaterialTheme.colorScheme.onSurface
                                                                )
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            contentCursor = table.end
                                        }
                                        if (contentCursor < pageContentDraft.length) {
                                            val segment = linkedContent.subSequence(contentCursor, pageContentDraft.length)
                                            ClickableText(
                                                text = segment,
                                                style = MaterialTheme.typography.bodyLarge.copy(
                                                    lineHeight = 25.sp,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                ),
                                                onClick = { offset ->
                                                    segment.getStringAnnotations("linked-item", offset, offset)
                                                        .firstOrNull()?.let { annotation ->
                                                            itemReferences.firstOrNull { it.id == annotation.item }?.let { openItemReference(it) }
                                                        }
                                                }
                                            )
                                        }
                                    }
                                }
                            }

                            if (isEditMode || pageFieldsDraft.isNotEmpty()) {
                                Spacer(Modifier.height(20.dp))
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                    Text("Custom fields", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                                    if (isEditMode) {
                                        TextButton(onClick = {
                                            var number = pageFieldsDraft.size + 1
                                            var fieldName = "Field $number"
                                            while (pageFieldsDraft.any { it.first.equals(fieldName, ignoreCase = true) }) {
                                                number++
                                                fieldName = "Field $number"
                                            }
                                            pageFieldsDraft = pageFieldsDraft + (fieldName to "")
                                            persistPageFields()
                                        }) { Text("Add field") }
                                    }
                                }
                                Spacer(Modifier.height(6.dp))
                                pageFieldsDraft.forEachIndexed { index, field ->
                                    if (isEditMode) {
                                        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                                            OutlinedTextField(
                                                value = field.first,
                                                onValueChange = { newName ->
                                                    if (pageFieldsDraft.withIndex().any { it.index != index && it.value.first.equals(newName, ignoreCase = true) }) {
                                                        Toast.makeText(context, "Field names must be unique.", Toast.LENGTH_SHORT).show()
                                                    } else {
                                                        pageFieldsDraft = pageFieldsDraft.toMutableList().also { it[index] = newName to it[index].second }
                                                        persistPageFields()
                                                    }
                                                },
                                                label = { Text("Field name") },
                                                singleLine = true,
                                                modifier = Modifier.fillMaxWidth(),
                                                shape = RoundedCornerShape(0.dp)
                                            )
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                OutlinedTextField(
                                                    value = field.second,
                                                    onValueChange = { newValue ->
                                                        pageFieldsDraft = pageFieldsDraft.toMutableList().also { it[index] = it[index].first to newValue }
                                                        persistPageFields()
                                                    },
                                                    label = { Text("Value") },
                                                    modifier = Modifier.weight(1f),
                                                    shape = RoundedCornerShape(0.dp)
                                                )
                                                TextButton(onClick = {
                                                    pageFieldsDraft = pageFieldsDraft.filterIndexed { i, _ -> i != index }
                                                    persistPageFields()
                                                }) { Text("Remove") }
                                            }
                                        }
                                    } else {
                                        Column(modifier = Modifier.fillMaxWidth()) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                                                verticalAlignment = Alignment.Top
                                            ) {
                                                Text(
                                                    field.first,
                                                    modifier = Modifier.weight(0.38f),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                Text(
                                                    field.second,
                                                    modifier = Modifier.weight(0.62f),
                                                    style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 23.sp),
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                            Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                        }
                                    }
                                }
                            }

                            val currentItemId = pageNode?.id ?: selectedPkg!!.id
                            val pageRelationships = relationships.filter {
                                it.sourceItemId == currentItemId || it.targetItemId == currentItemId
                            }

                            if (pageRelationships.isNotEmpty() || isEditMode) {
                                Spacer(Modifier.height(24.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        "Relationships",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isEditMode) {
                                        TextButton(onClick = { openRelationshipEditor(currentItemId = currentItemId) }) {
                                            Text("Add")
                                        }
                                    }
                                }
                                pageRelationships.forEach { relationship ->
                                    val isSource = relationship.sourceItemId == currentItemId
                                    val otherItemId = if (isSource) relationship.targetItemId else relationship.sourceItemId
                                    val otherItem = itemReferences.firstOrNull { it.id == otherItemId }
                                    if (otherItem != null) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable { openItemReference(otherItem) }
                                                .padding(vertical = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                val relationshipText = when {
                                                    !relationship.isDirectional -> "${relationship.label}  —  ${otherItem.title}"
                                                    isSource -> "${relationship.label}  →  ${otherItem.title}"
                                                    else -> "${otherItem.title}  →  ${relationship.label}  →  this item"
                                                }
                                                Text(
                                                    relationshipText,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                if (relationship.description.isNotBlank()) {
                                                    Spacer(Modifier.height(3.dp))
                                                    Text(
                                                        relationship.description,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                            }
                                            if (isEditMode) {
                                                TextButton(onClick = { openRelationshipEditor(relationship, currentItemId) }) {
                                                    Text("Edit")
                                                }
                                                TextButton(onClick = {
                                                    relationships = relationships.filterNot { it.id == relationship.id }
                                                    saveRelationships()
                                                }) {
                                                    Text("Remove", color = MaterialTheme.colorScheme.error)
                                                }
                                            } else {
                                                Text("›", color = MaterialTheme.colorScheme.outline, fontSize = 22.sp)
                                            }
                                        }
                                        Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                    }
                                }
                            }

                            if (pageChildren.isNotEmpty() || isEditMode) {
                                Spacer(Modifier.height(24.dp))
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        "Items",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isEditMode && !selectionMode) TextButton(onClick = { selectionMode = true }) { Text("Select") }
                                    if (isEditMode) TextButton(onClick = { newNodeTitle = ""; showAddNodeDialog = true }) { Text("Add item") }
                                }
                                Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                            }
                        }
                    }
                    itemsIndexed(pageChildren.toList(), key = { _, node -> node.id }) { index, node ->
                        NodeRow(node, 0, index, pageChildren.size, isEditMode, selectionMode, selectedNodeIds,
                            onSelect = { id, selected -> selectedNodeIds = if (selected) selectedNodeIds + id else selectedNodeIds - id },
                            onLongPress = { if (isEditMode) { selectionMode = true; selectedNodeIds = selectedNodeIds + node.id } },
                            onClick = {
                                if (selectionMode) {
                                    selectedNodeIds = if (selectedNodeIds.contains(node.id)) selectedNodeIds - node.id else selectedNodeIds + node.id
                                } else {
                                    currentPathIds = currentPathIds + node.id
                                }
                            },
                            onMove = { from, to ->
                                if (to in pageChildren.indices) {
                                    val moved = pageChildren.removeAt(from)
                                    pageChildren.add(to, moved)
                                    saveData()
                                }
                            },
                            onMark = { node.isMarked = !node.isMarked; saveData() }
                        )
                    }
                }
            }
        }
    }

    if (showCreateWorkspaceDialog) {
        AlertDialog(
            onDismissRequest = { showCreateWorkspaceDialog = false },
            title = { Text("New workspace") },
            text = {
                OutlinedTextField(value = newWorkspaceName, onValueChange = { newWorkspaceName = it }, label = { Text("Workspace name") }, singleLine = true)
            },
            confirmButton = { TextButton(onClick = { createWorkspace(newWorkspaceName) }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showCreateWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showWorkspaceActions) {
        val targetWorkspace = workspaces.firstOrNull { it.id == workspaceActionTargetId }
        AlertDialog(
            onDismissRequest = { showWorkspaceActions = false; workspaceActionTargetId = null },
            title = { Text(targetWorkspace?.name ?: "Workspace") },
            text = { Text("What would you like to do with this workspace?") },
            confirmButton = {
                Row {
                    TextButton(onClick = {
                        renameWorkspaceName = targetWorkspace?.name ?: ""
                        showWorkspaceActions = false
                        showRenameWorkspaceDialog = true
                    }) { Text("Rename") }
                    TextButton(
                        enabled = workspaces.size > 1,
                        onClick = {
                            deleteWorkspaceConfirmation = ""
                            showWorkspaceActions = false
                            showDeleteWorkspaceDialog = true
                        },
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                    ) { Text("Delete") }
                }
            },
            dismissButton = {
                TextButton(onClick = { showWorkspaceActions = false; workspaceActionTargetId = null }) { Text("Cancel") }
            }
        )
    }

    if (showRenameWorkspaceDialog) {
        AlertDialog(
            onDismissRequest = { showRenameWorkspaceDialog = false },
            title = { Text("Rename workspace") },
            text = {
                OutlinedTextField(value = renameWorkspaceName, onValueChange = { renameWorkspaceName = it }, label = { Text("Workspace name") }, singleLine = true)
            },
            confirmButton = { TextButton(onClick = { renameActiveWorkspace(renameWorkspaceName) }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { showRenameWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showDeleteWorkspaceDialog) {
        val workspaceToDelete = activeWorkspace
        AlertDialog(
            onDismissRequest = { showDeleteWorkspaceDialog = false },
            title = { Text("Delete workspace permanently?") },
            text = {
                Column {
                    Text("This permanently deletes the workspace and all of its items. This cannot be undone.")
                    Spacer(Modifier.height(12.dp))
                    Text("Type the exact workspace name to confirm: " + (workspaces.firstOrNull { it.id == workspaceActionTargetId }?.name ?: workspaceToDelete?.name ?: ""))
                    OutlinedTextField(value = deleteWorkspaceConfirmation, onValueChange = { deleteWorkspaceConfirmation = it }, label = { Text("Workspace name") }, singleLine = true)
                }
            },
            confirmButton = {
                TextButton(
                    enabled = workspaceActionTargetId != null && workspaces.size > 1 && deleteWorkspaceConfirmation == (workspaces.firstOrNull { it.id == workspaceActionTargetId }?.name ?: ""),
                    onClick = { deleteActiveWorkspace() },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("Delete permanently") }
            },
            dismissButton = { TextButton(onClick = { showDeleteWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showContentLinkPicker) {
        val sourceItemId = pendingContentLinkItemId
        val filteredLinkTargets = itemReferences.filter { reference ->
            reference.id != sourceItemId &&
                (contentLinkSearch.isBlank() ||
                    reference.title.contains(contentLinkSearch, ignoreCase = true) ||
                    reference.breadcrumb.contains(contentLinkSearch, ignoreCase = true))
        }.take(50)
        AlertDialog(
            onDismissRequest = { showContentLinkPicker = false },
            title = { Text("Link selected text") },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth().heightIn(max = 440.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "\"${pendingContentLinkPhrase}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = contentLinkSearch,
                        onValueChange = { contentLinkSearch = it },
                        label = { Text("Find destination item") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 280.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        filteredLinkTargets.forEach { reference ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { savePendingContentLink(reference.id) }
                                    .padding(horizontal = 4.dp, vertical = 10.dp)
                            ) {
                                Text(reference.title, fontWeight = FontWeight.Medium)
                                Text(
                                    reference.breadcrumb,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = { TextButton(onClick = { showContentLinkPicker = false }) { Text("Cancel") } }
        )
    }

    if (showRelationshipDialog) {
        val filteredRelationshipTargets = itemReferences.filter { reference ->
            reference.id != (currentPath.lastOrNull()?.id ?: selectedPkgId) &&
                (relationshipTargetSearch.isBlank() ||
                    reference.title.contains(relationshipTargetSearch, ignoreCase = true) ||
                    reference.breadcrumb.contains(relationshipTargetSearch, ignoreCase = true))
        }.take(40)
        val currentRelationshipItemId = currentPath.lastOrNull()?.id ?: selectedPkgId.orEmpty()
        AlertDialog(
            onDismissRequest = { showRelationshipDialog = false; editingRelationshipId = null },
            title = { Text(if (editingRelationshipId == null) "Add relationship" else "Edit relationship") },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 520.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = relationshipTargetSearch,
                        onValueChange = {
                            relationshipTargetSearch = it
                            relationshipTargetId = null
                        },
                        label = { Text("Find item") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 170.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        filteredRelationshipTargets.forEach { reference ->
                            val selected = relationshipTargetId == reference.id
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface)
                                    .clickable {
                                        relationshipTargetId = reference.id
                                        relationshipTargetSearch = reference.title
                                    }
                                    .padding(horizontal = 10.dp, vertical = 9.dp)
                            ) {
                                Text(
                                    reference.title,
                                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    reference.breadcrumb,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                    OutlinedTextField(
                        value = relationshipLabelDraft,
                        onValueChange = { relationshipLabelDraft = it },
                        label = { Text("Relationship type") },
                        placeholder = { Text("e.g. depends on, contains, influences") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = relationshipDescriptionDraft,
                        onValueChange = { relationshipDescriptionDraft = it },
                        label = { Text("Description (optional)") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Directional", modifier = Modifier.weight(1f))
                        Switch(
                            checked = relationshipIsDirectional,
                            onCheckedChange = { relationshipIsDirectional = it }
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = relationshipTargetId != null &&
                        relationshipTargetId != currentRelationshipItemId &&
                        relationshipLabelDraft.isNotBlank(),
                    onClick = { saveRelationship(currentRelationshipItemId) }
                ) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showRelationshipDialog = false; editingRelationshipId = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showFilterDialog) {
        val filteredCollections = packages.filter { it.title.contains(filterSearchQuery, ignoreCase = true) }
        AlertDialog(
            onDismissRequest = { showFilterDialog = false }, title = { Text("Filter Items") },
            text = { Column { OutlinedTextField(value = filterSearchQuery, onValueChange = { filterSearchQuery = it }, label = { Text("Search...") }, modifier = Modifier.fillMaxWidth(), singleLine = true); Spacer(Modifier.height(12.dp)); LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) { item { DropdownMenuItem(text = { Text("All Items", fontWeight = FontWeight.Bold) }, onClick = { searchFilterPkgId = null; showFilterDialog = false }); Divider() }; items(filteredCollections) { pkg -> DropdownMenuItem(text = { Text(pkg.title) }, onClick = { searchFilterPkgId = pkg.id; showFilterDialog = false }) } } } },
            confirmButton = { TextButton(onClick = { showFilterDialog = false }) { Text("Close") } }
        )
    }
    
    if (showTransferDialog && selectedPkg != null) {
        val currentTargetPkg = packages.find { it.id == transferTargetPkgId }
        val currentTargetPath = if (currentTargetPkg != null) {
            val p = mutableListOf<Node>(); var c = currentTargetPkg.nodes
            for (id in transferNodePathIds) { val f = c.find { it.id == id }; if (f != null) { p.add(f); c = f.nodes } else break }
            p
        } else emptyList()
        val currentTargetNodes = if (currentTargetPkg != null) { if (currentTargetPath.isEmpty()) currentTargetPkg.nodes else currentTargetPath.last().nodes } else mutableListOf()

        AlertDialog(
            onDismissRequest = { showTransferDialog = false }, title = { Text(if (currentTargetPkg == null) "Move to Item" else "Move to: ${currentTargetPkg.title}") },
            text = {
                Column {
                    OutlinedTextField(value = transferSearchQuery, onValueChange = { transferSearchQuery = it }, label = { Text(if (currentTargetPkg == null) "Search items..." else "Search items...") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    Spacer(Modifier.height(8.dp))
                    if (currentTargetPkg != null) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                            TextButton(onClick = { if (currentTargetPath.isNotEmpty()) transferNodePathIds = transferNodePathIds.dropLast(1) else transferTargetPkgId = null }) { Text("← Back") }
                            Spacer(Modifier.weight(1f))
                            Button(onClick = {
                                val extracted = mutableListOf<Node>()
                                fun extractNodes(nodes: MutableList<Node>, ids: Set<String>, ext: MutableList<Node>) {
                                    val it = nodes.iterator(); while (it.hasNext()) { val n = it.next(); if (ids.contains(n.id)) { ext.add(n); it.remove() } else { extractNodes(n.nodes, ids, ext) } }
                                }
                                packages.forEach { extractNodes(it.nodes, selectedNodeIds, extracted) }
                                currentTargetNodes.addAll(extracted); saveData(); showTransferDialog = false; selectionMode = false; selectedNodeIds = emptySet()
                                Toast.makeText(context, "Transferred to ${currentTargetPkg.title}!", Toast.LENGTH_SHORT).show()
                            }) { Text("Transfer Here") }
                        }
                        Divider()
                    }
                    LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) {
                        if (currentTargetPkg == null) {
                            val filteredPkgs = packages.filter { it.title.contains(transferSearchQuery, ignoreCase = true) }
                            items(filteredPkgs) { pkg -> TextButton(onClick = { transferTargetPkgId = pkg.id; transferNodePathIds = emptyList() }, modifier = Modifier.fillMaxWidth()) { Text(pkg.title, modifier = Modifier.fillMaxWidth().padding(8.dp)) } }
                        } else {
                            val filteredNodes = currentTargetNodes.filter { it.title.contains(transferSearchQuery, ignoreCase = true) }
                            items(filteredNodes) { node -> TextButton(onClick = { transferNodePathIds = transferNodePathIds + node.id }, modifier = Modifier.fillMaxWidth()) { Text(node.title, modifier = Modifier.fillMaxWidth().padding(8.dp)) } }
                        }
                    }
                }
            }, confirmButton = {}, dismissButton = { TextButton(onClick = { showTransferDialog = false }) { Text("Cancel") } }
        )
    }

    if (showPasteDialog) {
        AlertDialog(
            onDismissRequest = { showPasteDialog = false }, title = { Text("Paste Text Structure") },
            text = { Column { Text("Paste your numbered text below.", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline); Spacer(Modifier.height(8.dp)); OutlinedTextField(value = pasteText, onValueChange = { pasteText = it }, modifier = Modifier.fillMaxWidth().height(250.dp), singleLine = false, maxLines = 20) } },
            confirmButton = { TextButton(onClick = { if (pasteText.isNotBlank()) { parseAndImport(pasteText); pasteText = ""; showPasteDialog = false } }) { Text("Import") } },
            dismissButton = { TextButton(onClick = { showPasteDialog = false }) { Text("Cancel") } }
        )
    }

    if (showRenameDialog) {
        AlertDialog(
            onDismissRequest = { showRenameDialog = false }, title = { Text("Rename item") },
            text = { OutlinedTextField(value = renameText, onValueChange = { renameText = it }, label = { Text("Enter new name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (renameText.isNotBlank() && renameTargetId != null) { if (isRenamingCollection) packages.find { it.id == renameTargetId }?.title = renameText else packages.forEach { renameNode(it.nodes, renameTargetId!!, renameText) }; saveData(); showRenameDialog = false; selectionMode = false; selectedNodeIds = emptySet() } }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { showRenameDialog = false }) { Text("Cancel") } }
        )
    }

    if (showAddNodeDialog && isEditMode) {
        AlertDialog(
            onDismissRequest = { showAddNodeDialog = false }, title = { Text("New Item") },
            text = { OutlinedTextField(value = newNodeTitle, onValueChange = { newNodeTitle = it }, label = { Text("Enter name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (newNodeTitle.isNotBlank()) { val newNodes = if (currentPath.isEmpty()) selectedPkg?.nodes else currentPath.last().nodes; newNodes?.add(Node(title = newNodeTitle)); saveData(); newNodeTitle = ""; showAddNodeDialog = false } }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showAddNodeDialog = false }) { Text("Cancel") } }
        )
    }

    if (showAddCollectionDialog && isEditMode) {
        AlertDialog(
            onDismissRequest = { showAddCollectionDialog = false }, title = { Text("New Item") },
            text = { OutlinedTextField(value = newCollectionTitle, onValueChange = { newCollectionTitle = it }, label = { Text("Item name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (isEditMode && newCollectionTitle.isNotBlank()) { packages = packages + LibraryPackage(title = newCollectionTitle); saveData(); newCollectionTitle = ""; showAddCollectionDialog = false } }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showAddCollectionDialog = false }) { Text("Cancel") } }
        )
    }
}

@Composable
fun CustomThemeSwitch(isDarkMode: Boolean, onToggle: (Boolean) -> Unit) {
    val trackWidth = 64.dp; val trackHeight = 32.dp; val thumbSize = 28.dp
    val offsetX by animateDpAsState(if (isDarkMode) trackWidth - thumbSize - 2.dp else 2.dp)
    val trackColor = if (isDarkMode) Color(0xFF1E232B) else Color(0xFFF1F3F5)
    val thumbColor = if (isDarkMode) Color.White else Color(0xFF1E232B)
    Box(modifier = Modifier.width(trackWidth).height(trackHeight).clip(RoundedCornerShape(trackHeight / 2)).background(trackColor).clickable { onToggle(!isDarkMode) }, contentAlignment = Alignment.CenterStart) {
        Row(modifier = Modifier.fillMaxSize().padding(horizontal = 6.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("☀️", fontSize = 14.sp); Text("🌙", fontSize = 14.sp)
        }
        Box(modifier = Modifier.padding(start = offsetX).size(thumbSize).clip(CircleShape).background(thumbColor), contentAlignment = Alignment.Center) {
            Text(if (isDarkMode) "🌙" else "☀️", fontSize = 14.sp)
        }
    }
}

@Composable
fun HighlightText(text: String, query: String, style: TextStyle = MaterialTheme.typography.bodyLarge) {
    if (query.isBlank()) { Text(text, style = style); return }
    val startIdx = text.lowercase().indexOf(query.lowercase())
    if (startIdx == -1) { Text(text, style = style) } 
    else {
        val annotated = buildAnnotatedString {
            append(text.substring(0, startIdx))
            withStyle(style = SpanStyle(background = MaterialTheme.colorScheme.primaryContainer, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)) { append(text.substring(startIdx, startIdx + query.length)) }
            append(text.substring(startIdx + query.length))
        }
        Text(annotated, style = style)
    }
}

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun NodeRow(
    node: Node, depth: Int, index: Int, totalItems: Int, isEditMode: Boolean, selectionMode: Boolean, selectedNodeIds: Set<String>, 
    onSelect: (String, Boolean) -> Unit, onLongPress: (Node) -> Unit, onClick: () -> Unit, onMove: (Int, Int) -> Unit, onMark: (Node) -> Unit
) {
    var offsetY by remember { mutableStateOf(0f) }
    val rowHeightPx = with(LocalDensity.current) { 56.dp.toPx() }
    val isSelected = selectedNodeIds.contains(node.id)
    val bgColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else if (offsetY != 0f) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface

    Column(modifier = Modifier.padding(start = (depth * 8).dp).background(bgColor).graphicsLayer { translationY = offsetY; shadowElevation = if (offsetY != 0f) 8.dp.toPx() else 0f }.zIndex(if (offsetY != 0f) 1f else 0f)) {
        Surface(color = bgColor, modifier = Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .combinedClickable(onClick = onClick, onLongClick = { if (isEditMode) onLongPress(node) })
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        node.title,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                    )
                    if (node.subtitle.isNotBlank() && !isEditMode) {
                        Spacer(Modifier.height(3.dp))
                        Text(
                            node.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                if (!isEditMode) {
                    Text("›", fontSize = 24.sp, color = MaterialTheme.colorScheme.outline, modifier = Modifier.padding(start = 12.dp))
                }
                if (isEditMode) {
                    Text(if (node.isMarked) "★" else "☆", fontSize = 18.sp, modifier = Modifier.clickable { onMark(node) }.padding(horizontal = 8.dp))

                    Text("≡", fontSize = 22.sp, color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.outline, modifier = Modifier.padding(horizontal = 12.dp).pointerInput(Unit) {
                        detectDragGestures(
                            onDragEnd = { val rowsMoved = (offsetY / rowHeightPx).roundToInt(); val targetIndex = (index + rowsMoved).coerceIn(0, totalItems - 1); if (targetIndex != index) onMove(index, targetIndex); offsetY = 0f },
                            onDragCancel = { offsetY = 0f }, onDrag = { change, dragAmount -> change.consume(); offsetY += dragAmount.y }
                        )
                    })
                }
            }
        }
        Divider(color = MaterialTheme.colorScheme.surfaceVariant)
    }
}

fun countNodes(nodes: List<Node>): Int {
    var count = nodes.size
    nodes.forEach { count += countNodes(it.nodes) }
    return count
}
)) {
            cursor = open + 1
            continue
        }
        val formula = text.substring(open + 1, close).trim()
        if (formula.isNotEmpty()) blocks.add(InlineMathBlock(open, close + 1, formula))
        cursor = close + 1
    }
    return blocks
}

fun toReadableMath(source: String): String {
    val greek = mapOf(
        "alpha" to "α", "beta" to "β", "gamma" to "γ", "delta" to "δ",
        "epsilon" to "ε", "varepsilon" to "ϵ", "zeta" to "ζ", "eta" to "η",
        "theta" to "θ", "vartheta" to "ϑ", "iota" to "ι", "kappa" to "κ",
        "lambda" to "λ", "mu" to "μ", "nu" to "ν", "xi" to "ξ", "omicron" to "ο",
        "pi" to "π", "varpi" to "ϖ", "rho" to "ρ", "varrho" to "ϱ",
        "sigma" to "σ", "varsigma" to "ς", "tau" to "τ", "upsilon" to "υ",
        "phi" to "φ", "varphi" to "ϕ", "chi" to "χ", "psi" to "ψ", "omega" to "ω",
        "Gamma" to "Γ", "Delta" to "Δ", "Theta" to "Θ", "Lambda" to "Λ",
        "Xi" to "Ξ", "Pi" to "Π", "Sigma" to "Σ", "Upsilon" to "Υ",
        "Phi" to "Φ", "Psi" to "Ψ", "Omega" to "Ω"
    )
    val symbols = mapOf(
        "times" to "×", "cdot" to "·", "div" to "÷", "pm" to "±", "mp" to "∓",
        "neq" to "≠", "ne" to "≠", "leq" to "≤", "le" to "≤", "geq" to "≥", "ge" to "≥",
        "approx" to "≈", "equiv" to "≡", "infty" to "∞", "sum" to "∑", "prod" to "∏",
        "int" to "∫", "oint" to "∮", "partial" to "∂", "nabla" to "∇",
        "rightarrow" to "→", "to" to "→", "leftarrow" to "←", "leftrightarrow" to "↔",
        "Rightarrow" to "⇒", "Leftarrow" to "⇐", "Leftrightarrow" to "⇔",
        "forall" to "∀", "exists" to "∃", "in" to "∈", "notin" to "∉",
        "subset" to "⊂", "subseteq" to "⊆", "supset" to "⊃", "supseteq" to "⊇",
        "cup" to "∪", "cap" to "∩", "emptyset" to "∅", "therefore" to "∴",
        "because" to "∵", "angle" to "∠", "degree" to "°", "circ" to "°",
        "ldots" to "…", "cdots" to "⋯", "Re" to "ℜ", "Im" to "ℑ"
    )
    val superscripts = mapOf(
        '0' to '⁰', '1' to '¹', '2' to '²', '3' to '³', '4' to '⁴',
        '5' to '⁵', '6' to '⁶', '7' to '⁷', '8' to '⁸', '9' to '⁹',
        '+' to '⁺', '-' to '⁻', '=' to '⁼', '(' to '⁽', ')' to '⁾',
        'n' to 'ⁿ', 'i' to 'ⁱ'
    )
    val subscripts = mapOf(
        '0' to '₀', '1' to '₁', '2' to '₂', '3' to '₃', '4' to '₄',
        '5' to '₅', '6' to '₆', '7' to '₇', '8' to '₈', '9' to '₉',
        '+' to '₊', '-' to '₋', '=' to '₌', '(' to '₍', ')' to '₎',
        'i' to 'ᵢ', 'j' to 'ⱼ', 'n' to 'ₙ', 'x' to 'ₓ'
    )

    var result = source
    result = result.replace(Regex("""\\(?:dfrac|tfrac|frac)\{([^{}]*)\}\{([^{}]*)\}""")) {
        "(\${it.groupValues[1]})⁄(\${it.groupValues[2]})"
    }
    result = result.replace(Regex("""\\sqrt(?:\[(\d+)\])?\{([^{}]*)\}""")) {
        val index = it.groupValues[1]
        (if (index.isBlank()) "√" else "root[$index]") + "(\${it.groupValues[2]})"
    }
    result = result.replace(Regex("""\\(?:text|mathrm|operatorname)\{([^{}]*)\}""")) { it.groupValues[1] }
    result = result.replace(Regex("""\\mathbb\{([A-Z])\}""")) {
        mapOf("N" to "ℕ", "Z" to "ℤ", "Q" to "ℚ", "R" to "ℝ", "C" to "ℂ")
            .getOrDefault(it.groupValues[1], it.groupValues[1])
    }
    result = result.replace(Regex("""\^\{([^{}]+)\}""")) {
        it.groupValues[1].map { ch -> superscripts[ch] ?: ch }.joinToString("")
    }
    result = result.replace(Regex("""_\{([^{}]+)\}""")) {
        it.groupValues[1].map { ch -> subscripts[ch] ?: ch }.joinToString("")
    }
    result = result.replace(Regex("""\^([0-9])""")) {
        superscripts[it.groupValues[1][0]]?.toString() ?: it.groupValues[1]
    }
    result = result.replace(Regex("""_([0-9])""")) {
        subscripts[it.groupValues[1][0]]?.toString() ?: it.groupValues[1]
    }
    result = result.replace(Regex("""\\([A-Za-z]+)""")) {
        greek[it.groupValues[1]] ?: symbols[it.groupValues[1]] ?: it.groupValues[1]
    }
    result = result.replace("\\left", "").replace("\\right", "")
        .replace("\\,", " ").replace("\\;", " ").replace("\\quad", "   ")
        .replace("\\%", "%").replace("\\_", "_")
        .replace("{", "").replace("}", "")
    return result.trim()
}


fun parseMarkdownTables(text: String): List<MarkdownTableBlock> {
    val lines = text.split('\n')
    val offsets = IntArray(lines.size)
    for (i in 1 until lines.size) offsets[i] = offsets[i - 1] + lines[i - 1].length + 1

    fun cells(line: String): List<String>? {
        val trimmed = line.trim()
        if (trimmed.count { it == '|' } < 2) return null
        return trimmed.removePrefix("|").removeSuffix("|").split('|').map { it.trim() }
    }

    fun isSeparator(line: String): Boolean {
        val row = cells(line) ?: return false
        return row.isNotEmpty() && row.all { it.matches(Regex(":?-{3,}:?")) }
    }

    val tables = mutableListOf<MarkdownTableBlock>()
    var i = 0
    while (i < lines.size - 1) {
        val header = cells(lines[i])
        if (header == null || !isSeparator(lines[i + 1])) {
            i++
            continue
        }
        val rows = mutableListOf(header)
        var j = i + 2
        while (j < lines.size) {
            val row = cells(lines[j]) ?: break
            if (isSeparator(lines[j])) break
            rows.add(row)
            j++
        }
        val last = (j - 1).coerceAtLeast(i + 1)
        var end = offsets[last] + lines[last].length
        if (end < text.length && text[end] == '\n') end++
        tables.add(MarkdownTableBlock(offsets[i], end, rows))
        i = j
    }
    return tables
}

data class ContentFormatRange(
    val start: Int,
    val end: Int,
    val format: String
) {
    fun toJson(): JSONObject = JSONObject()
        .put("start", start)
        .put("end", end)
        .put("format", format)

    companion object {
        fun fromJson(obj: JSONObject) = ContentFormatRange(
            start = obj.optInt("start", 0),
            end = obj.optInt("end", 0),
            format = obj.optString("format", "bold")
        )
    }
}

fun adjustFormatRangesForTextChange(
    ranges: List<ContentFormatRange>,
    oldText: String,
    newText: String
): List<ContentFormatRange> {
    if (oldText == newText) return ranges
    var prefix = 0
    while (prefix < oldText.length && prefix < newText.length && oldText[prefix] == newText[prefix]) prefix++
    var suffix = 0
    while (
        suffix < oldText.length - prefix &&
        suffix < newText.length - prefix &&
        oldText[oldText.length - 1 - suffix] == newText[newText.length - 1 - suffix]
    ) suffix++
    val oldEnd = oldText.length - suffix
    val newEnd = newText.length - suffix
    val delta = newText.length - oldText.length

    return ranges.mapNotNull { range ->
        when {
            range.end <= prefix -> range
            range.start >= oldEnd -> range.copy(start = range.start + delta, end = range.end + delta)
            range.start <= prefix && range.end >= oldEnd ->
                range.copy(end = (range.end + delta).coerceAtLeast(range.start + 1))
            range.start < prefix ->
                range.copy(end = prefix).takeIf { it.start < it.end }
            range.end > oldEnd ->
                range.copy(start = newEnd, end = range.end + delta).takeIf { it.start < it.end }
            else -> null
        }
    }.filter { it.start >= 0 && it.end <= newText.length && it.start < it.end }
}

data class Node(
    var id: String = UUID.randomUUID().toString(),
    var title: String = "",
    var nodes: MutableList<Node> = mutableListOf(),
    var isMarked: Boolean = false,
    var subtitle: String = "",
    var content: String = "",
    var customFields: MutableMap<String, String> = mutableMapOf(),
    var contentLinks: MutableList<ContentLink> = mutableListOf(),
    var contentFormats: MutableList<ContentFormatRange> = mutableListOf()
) {
    fun toJson(): JSONObject {
        val obj = JSONObject()
            .put("id", id)
            .put("title", title)
            .put("isMarked", isMarked)
            .put("subtitle", subtitle)
            .put("content", content)
        val arr = JSONArray()
        nodes.forEach { arr.put(it.toJson()) }
        val fields = JSONObject()
        customFields.forEach { (key, value) -> fields.put(key, value) }
        val links = JSONArray()
        contentLinks.forEach { links.put(it.toJson()) }
        val formats = JSONArray()
        contentFormats.forEach { formats.put(it.toJson()) }
        return obj.put("nodes", arr).put("customFields", fields)
            .put("contentLinks", links).put("contentFormats", formats)
    }

    companion object {
        fun fromJson(obj: JSONObject): Node {
            val arr = obj.optJSONArray("nodes") ?: obj.optJSONArray("children") ?: JSONArray()
            val childNodes = mutableListOf<Node>()
            for (i in 0 until arr.length()) childNodes.add(fromJson(arr.getJSONObject(i)))
            val fieldsObject = obj.optJSONObject("customFields") ?: JSONObject()
            val fields = mutableMapOf<String, String>()
            val keys = fieldsObject.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                fields[key] = fieldsObject.optString(key, "")
            }
            val linkArray = obj.optJSONArray("contentLinks") ?: JSONArray()
            val contentLinks = (0 until linkArray.length()).mapNotNull { index ->
                runCatching { ContentLink.fromJson(linkArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            val formatArray = obj.optJSONArray("contentFormats") ?: JSONArray()
            val contentFormats = (0 until formatArray.length()).mapNotNull { index ->
                runCatching { ContentFormatRange.fromJson(formatArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            return Node(
                id = obj.optString("id", UUID.randomUUID().toString()),
                title = obj.optString("title", "Untitled"),
                nodes = childNodes,
                isMarked = obj.optBoolean("isMarked", false),
                subtitle = obj.optString("subtitle", ""),
                content = obj.optString("content", ""),
                customFields = fields,
                contentLinks = contentLinks,
                contentFormats = contentFormats
            )
        }
    }
}

data class LibraryPackage(
    var id: String = UUID.randomUUID().toString(),
    var title: String = "",
    var nodes: MutableList<Node> = mutableListOf(),
    var subtitle: String = "",
    var content: String = "",
    var customFields: MutableMap<String, String> = mutableMapOf(),
    var contentLinks: MutableList<ContentLink> = mutableListOf(),
    var contentFormats: MutableList<ContentFormatRange> = mutableListOf()
) {
    fun toJson(): JSONObject {
        val obj = JSONObject()
            .put("id", id)
            .put("title", title)
            .put("subtitle", subtitle)
            .put("content", content)
        val arr = JSONArray()
        nodes.forEach { arr.put(it.toJson()) }
        val fields = JSONObject()
        customFields.forEach { (key, value) -> fields.put(key, value) }
        val links = JSONArray()
        contentLinks.forEach { links.put(it.toJson()) }
        val formats = JSONArray()
        contentFormats.forEach { formats.put(it.toJson()) }
        return obj.put("nodes", arr).put("customFields", fields)
            .put("contentLinks", links).put("contentFormats", formats)
    }

    companion object {
        fun fromJson(obj: JSONObject): LibraryPackage {
            val arr = obj.optJSONArray("nodes") ?: JSONArray()
            val nodes = mutableListOf<Node>()
            for (i in 0 until arr.length()) nodes.add(Node.fromJson(arr.getJSONObject(i)))
            val fieldsObject = obj.optJSONObject("customFields") ?: JSONObject()
            val fields = mutableMapOf<String, String>()
            val keys = fieldsObject.keys()
            while (keys.hasNext()) {
                val key = keys.next()
                fields[key] = fieldsObject.optString(key, "")
            }
            val linkArray = obj.optJSONArray("contentLinks") ?: JSONArray()
            val contentLinks = (0 until linkArray.length()).mapNotNull { index ->
                runCatching { ContentLink.fromJson(linkArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            val formatArray = obj.optJSONArray("contentFormats") ?: JSONArray()
            val contentFormats = (0 until formatArray.length()).mapNotNull { index ->
                runCatching { ContentFormatRange.fromJson(formatArray.getJSONObject(index)) }.getOrNull()
            }.toMutableList()
            return LibraryPackage(
                id = obj.optString("id", UUID.randomUUID().toString()),
                title = obj.optString("title", "Untitled Item"),
                nodes = nodes,
                subtitle = obj.optString("subtitle", ""),
                content = obj.optString("content", ""),
                customFields = fields,
                contentLinks = contentLinks,
                contentFormats = contentFormats
            )
        }
    }
}

data class ItemRelationship(
    val id: String = UUID.randomUUID().toString(),
    val sourceItemId: String,
    val targetItemId: String,
    var label: String,
    var description: String = "",
    var isDirectional: Boolean = true
) {
    fun toJson(): JSONObject = JSONObject()
        .put("id", id)
        .put("sourceItemId", sourceItemId)
        .put("targetItemId", targetItemId)
        .put("label", label)
        .put("description", description)
        .put("isDirectional", isDirectional)

    companion object {
        fun fromJson(obj: JSONObject) = ItemRelationship(
            id = obj.optString("id", UUID.randomUUID().toString()),
            sourceItemId = obj.optString("sourceItemId", ""),
            targetItemId = obj.optString("targetItemId", ""),
            label = obj.optString("label", "Related to"),
            description = obj.optString("description", ""),
            isDirectional = obj.optBoolean("isDirectional", true)
        )
    }
}

data class ItemReference(
    val id: String,
    val title: String,
    val packageId: String,
    val nodePathIds: List<String>,
    val breadcrumb: String
)

data class Workspace(
    val id: String = UUID.randomUUID().toString(),
    var name: String = ""
) {
    fun toJson(): JSONObject = JSONObject().put("id", id).put("name", name)
    companion object {
        fun fromJson(obj: JSONObject) = Workspace(
            id = obj.optString("id", UUID.randomUUID().toString()),
            name = obj.optString("name", "Workspace")
        )
    }
}

data class SearchResult(
    val node: Node,
    val pkg: LibraryPackage,
    val ancestorIds: List<String>,
    val pathNames: List<String>
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("knowledge-library-native", 0)
        setContent {
            var isDarkMode by remember { mutableStateOf(prefs.getBoolean("dark_mode", false)) }
            val carbonLight = lightColorScheme(
                primary = Color(0xFF0F62FE), onPrimary = Color.White,
                primaryContainer = Color(0xFFD0E2FF), onPrimaryContainer = Color(0xFF001D6C),
                secondary = Color(0xFF393939), onSecondary = Color.White,
                background = Color(0xFFF4F4F4), onBackground = Color(0xFF161616),
                surface = Color(0xFFFFFFFF), onSurface = Color(0xFF161616),
                surfaceVariant = Color(0xFFE0E0E0), onSurfaceVariant = Color(0xFF525252),
                outline = Color(0xFF8D8D8D), error = Color(0xFFDA1E28), onError = Color.White
            )
            val carbonDark = darkColorScheme(
                primary = Color(0xFF78A9FF), onPrimary = Color(0xFF002D9C),
                primaryContainer = Color(0xFF002D9C), onPrimaryContainer = Color(0xFFD0E2FF),
                secondary = Color(0xFFC6C6C6), onSecondary = Color(0xFF262626),
                background = Color(0xFF161616), onBackground = Color(0xFFF4F4F4),
                surface = Color(0xFF262626), onSurface = Color(0xFFF4F4F4),
                surfaceVariant = Color(0xFF393939), onSurfaceVariant = Color(0xFFC6C6C6),
                outline = Color(0xFF6F6F6F), error = Color(0xFFFF8389), onError = Color(0xFF161616)
            )
            val carbonShapes = Shapes(
                small = RoundedCornerShape(0.dp),
                medium = RoundedCornerShape(0.dp),
                large = RoundedCornerShape(0.dp)
            )
            MaterialTheme(
                colorScheme = if (isDarkMode) carbonDark else carbonLight,
                shapes = carbonShapes
            ) {
                Surface(color = MaterialTheme.colorScheme.background, modifier = Modifier.fillMaxSize()) {
                    LibraryApp(isDarkMode, { isDarkMode = it; prefs.edit().putBoolean("dark_mode", it).apply() })
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalFoundationApi::class)
@Composable
fun LibraryApp(isDarkMode: Boolean, onToggleDarkMode: (Boolean) -> Unit) {
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val prefs = context.getSharedPreferences("knowledge-library-native", 0)
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()

    var workspaces by remember { mutableStateOf<List<Workspace>>(emptyList()) }
    var activeWorkspaceId by remember { mutableStateOf<String?>(null) }
    var showWorkspaceMenu by remember { mutableStateOf(false) }
    var workspaceActionTargetId by remember { mutableStateOf<String?>(null) }
    var showWorkspaceActions by remember { mutableStateOf(false) }
    var showCreateWorkspaceDialog by remember { mutableStateOf(false) }
    var newWorkspaceName by remember { mutableStateOf("") }
    var showRenameWorkspaceDialog by remember { mutableStateOf(false) }
    var renameWorkspaceName by remember { mutableStateOf("") }
    var showDeleteWorkspaceDialog by remember { mutableStateOf(false) }
    var deleteWorkspaceConfirmation by remember { mutableStateOf("") }
    var isEditMode by remember { mutableStateOf(false) }

    var packages by remember { mutableStateOf<List<LibraryPackage>>(emptyList()) }
    var relationships by remember { mutableStateOf<List<ItemRelationship>>(emptyList()) }
    var showRelationshipDialog by remember { mutableStateOf(false) }
    var showContentLinkPicker by remember { mutableStateOf(false) }
    var pendingContentLinkItemId by remember { mutableStateOf<String?>(null) }
    var pendingContentLinkPhrase by remember { mutableStateOf("") }
    var pendingContentLinkOccurrence by remember { mutableStateOf(0) }
    var contentLinkSearch by remember { mutableStateOf("") }
    var editingRelationshipId by remember { mutableStateOf<String?>(null) }
    var relationshipTargetSearch by remember { mutableStateOf("") }
    var relationshipTargetId by remember { mutableStateOf<String?>(null) }
    var relationshipSourceIsCurrent by remember { mutableStateOf(true) }
    var relationshipLabelDraft by remember { mutableStateOf("") }
    var relationshipDescriptionDraft by remember { mutableStateOf("") }
    var relationshipIsDirectional by remember { mutableStateOf(true) }
    var selectedPkgId by remember { mutableStateOf<String?>(null) }
    var currentPathIds by remember { mutableStateOf<List<String>>(emptyList()) }
    var refreshCounter by remember { mutableStateOf(0) }
    
    val selectedPkg = packages.find { it.id == selectedPkgId }
    val currentPath = if (selectedPkg != null) {
        val path = mutableListOf<Node>(); var currentNodes = selectedPkg.nodes
        for (id in currentPathIds) {
            val foundNode = currentNodes.find { it.id == id }
            if (foundNode != null) { path.add(foundNode); currentNodes = foundNode.nodes } else break
        }
        path
    } else emptyList()
    
    val nodesToDisplay: MutableList<Node> = if (selectedPkg != null) {
        if (currentPath.isEmpty()) selectedPkg.nodes else currentPath.last().nodes
    } else mutableListOf()
    
    val itemReferences = remember(packages) {
        val refs = mutableListOf<ItemReference>()
        packages.forEach { pkg ->
            refs.add(ItemReference(pkg.id, pkg.title, pkg.id, emptyList(), pkg.title))
            fun addNested(nodes: List<Node>, parentPath: List<String>, parentNames: List<String>) {
                nodes.forEach { node ->
                    val path = parentPath + node.id
                    val names = parentNames + node.title
                    refs.add(ItemReference(node.id, node.title, pkg.id, path, names.joinToString(" / ")))
                    addNested(node.nodes, path, names)
                }
            }
            addNested(pkg.nodes, emptyList(), listOf(pkg.title))
        }
        refs
    }

    var searchQuery by remember { mutableStateOf("") }
    var searchScope by remember { mutableStateOf("all") }
    var searchFilterPkgId by remember { mutableStateOf<String?>(null) }
    var showFilterDialog by remember { mutableStateOf(false) }
    var filterSearchQuery by remember { mutableStateOf("") }
    
    var selectionMode by remember { mutableStateOf(false) }
    var selectedNodeIds by remember { mutableStateOf(setOf<String>()) }
    
    var showTransferDialog by remember { mutableStateOf(false) }
    var transferTargetPkgId by remember { mutableStateOf<String?>(null) }
    var transferNodePathIds by remember { mutableStateOf<List<String>>(emptyList()) }
    var transferSearchQuery by remember { mutableStateOf("") }

    var showAddCollectionDialog by remember { mutableStateOf(false) }
    var newCollectionTitle by remember { mutableStateOf("") }
    var showHomeActionsMenu by remember { mutableStateOf(false) }
    var showAddNodeDialog by remember { mutableStateOf(false) }
    var newNodeTitle by remember { mutableStateOf("") }
    var showRenameDialog by remember { mutableStateOf(false) }
    var renameText by remember { mutableStateOf("") }
    var renameTargetId by remember { mutableStateOf<String?>(null) }
    var isRenamingCollection by remember { mutableStateOf(false) }
    var showPasteDialog by remember { mutableStateOf(false) }
    var pasteText by remember { mutableStateOf("") }

    val searchResults = remember(searchQuery, packages, searchScope, searchFilterPkgId) {
        if (searchQuery.isBlank()) emptyList()
        else {
            val results = mutableListOf<SearchResult>()
            fun traverse(nodes: List<Node>, pkg: LibraryPackage, ancestors: List<String>, pathNames: List<String>) {
                for (node in nodes) {
                    val matches = node.title.contains(searchQuery, ignoreCase = true) ||
                        node.subtitle.contains(searchQuery, ignoreCase = true) ||
                        node.content.contains(searchQuery, ignoreCase = true) ||
                        node.customFields.any { (key, value) ->
                            key.contains(searchQuery, ignoreCase = true) || value.contains(searchQuery, ignoreCase = true)
                        }
                    if (matches) results.add(SearchResult(node, pkg, ancestors, pathNames))
                    traverse(node.nodes, pkg, ancestors + node.id, pathNames + node.title)
                }
            }
            if (searchScope == "concepts") packages.forEach { pkg -> traverse(pkg.nodes, pkg, emptyList(), listOf(pkg.title)) }
            else if (searchFilterPkgId != null) packages.find { it.id == searchFilterPkgId }?.let { traverse(it.nodes, it, emptyList(), listOf(it.title)) }
            else packages.forEach { pkg -> traverse(pkg.nodes, pkg, emptyList(), listOf(pkg.title)) }
            results
        }
    }

    BackHandler(enabled = selectedPkgId != null) {
        if (currentPathIds.isNotEmpty()) currentPathIds = currentPathIds.dropLast(1)
        else { selectedPkgId = null; selectionMode = false; selectedNodeIds = emptySet() }
    }

    fun deepCopy(node: Node): Node = Node(
        id = node.id,
        title = node.title,
        nodes = node.nodes.map { deepCopy(it) }.toMutableList(),
        isMarked = node.isMarked,
        subtitle = node.subtitle,
        content = node.content,
        customFields = node.customFields.toMutableMap(),
        contentLinks = node.contentLinks.toMutableList(),
        contentFormats = node.contentFormats.toMutableList()
    )
    fun deepCopyPackages(pkgs: List<LibraryPackage>): List<LibraryPackage> = pkgs.map { pkg ->
        LibraryPackage(
            id = pkg.id,
            title = pkg.title,
            nodes = pkg.nodes.map { deepCopy(it) }.toMutableList(),
            subtitle = pkg.subtitle,
            content = pkg.content,
            customFields = pkg.customFields.toMutableMap(),
            contentLinks = pkg.contentLinks.toMutableList(),
            contentFormats = pkg.contentFormats.toMutableList()
        )
    }

    fun persistWorkspaces() {
        val arr = JSONArray()
        workspaces.forEach { arr.put(it.toJson()) }
        prefs.edit()
            .putString("workspaces", arr.toString())
            .putString("active_workspace_id", activeWorkspaceId)
            .apply()
    }

    fun loadData(workspaceId: String) {
        try {
            val key = "workspace_data_" + workspaceId
            val arr = JSONArray(prefs.getString(key, "[]") ?: "[]")
            val list = mutableListOf<LibraryPackage>()
            for (i in 0 until arr.length()) list.add(LibraryPackage.fromJson(arr.getJSONObject(i)))
            packages = list
            val relationshipArray = JSONArray(
                prefs.getString("workspace_relationships_" + workspaceId, "[]") ?: "[]"
            )
            relationships = (0 until relationshipArray.length()).mapNotNull { index ->
                runCatching { ItemRelationship.fromJson(relationshipArray.getJSONObject(index)) }.getOrNull()
            }
            refreshCounter++
        } catch (e: Throwable) {
            e.printStackTrace()
            packages = emptyList()
        }
    }

    fun saveRelationships() {
        val arr = JSONArray()
        relationships.forEach { arr.put(it.toJson()) }
        activeWorkspaceId?.let { id ->
            prefs.edit().putString("workspace_relationships_" + id, arr.toString()).apply()
        }
    }

    fun saveData() {
        val arr = JSONArray()
        packages.forEach { arr.put(it.toJson()) }
        activeWorkspaceId?.let { id ->
            prefs.edit().putString("workspace_data_" + id, arr.toString()).apply()
        }
        // Keep the same item objects alive while a TextField is being edited.
        // Replacing each node here caused the active editor to lose its input state.
        packages = packages.toList()
        refreshCounter++
    }

    fun clearWorkspaceNavigation() {
        selectedPkgId = null
        currentPathIds = emptyList()
        searchQuery = ""
        searchFilterPkgId = null
        selectionMode = false
        selectedNodeIds = emptySet()
    }

    fun switchWorkspace(workspaceId: String) {
        if (workspaceId == activeWorkspaceId) return
        activeWorkspaceId = workspaceId
        persistWorkspaces()
        loadData(workspaceId)
        clearWorkspaceNavigation()
    }

    fun initializeWorkspaces() {
        try {
            val stored = prefs.getString("workspaces", null)
            val loaded = mutableListOf<Workspace>()
            if (!stored.isNullOrBlank()) {
                val arr = JSONArray(stored)
                for (i in 0 until arr.length()) loaded.add(Workspace.fromJson(arr.getJSONObject(i)))
            }
            if (loaded.isEmpty()) {
                // Preserve the previous single-library installation during migration.
                val initial = Workspace(name = "My Universe")
                workspaces = listOf(initial)
                activeWorkspaceId = initial.id
                val legacyData = prefs.getString("data", "[]") ?: "[]"
                prefs.edit().putString("workspace_data_" + initial.id, legacyData).apply()
                persistWorkspaces()
                loadData(initial.id)
            } else {
                workspaces = loaded
                val savedId = prefs.getString("active_workspace_id", null)
                val selected = loaded.firstOrNull { it.id == savedId } ?: loaded.first()
                activeWorkspaceId = selected.id
                persistWorkspaces()
                loadData(selected.id)
            }
        } catch (e: Throwable) {
            e.printStackTrace()
            val initial = Workspace(name = "My Universe")
            workspaces = listOf(initial)
            activeWorkspaceId = initial.id
            persistWorkspaces()
            loadData(initial.id)
        }
    }

    fun createWorkspace(name: String) {
        val cleanName = name.trim()
        if (cleanName.isEmpty()) return
        if (workspaces.any { it.name.equals(cleanName, ignoreCase = true) }) {
            Toast.makeText(context, "A workspace with that name already exists.", Toast.LENGTH_LONG).show()
            return
        }
        val created = Workspace(name = cleanName)
        workspaces = (workspaces + created).sortedBy { it.name.lowercase() }
        activeWorkspaceId = created.id
        prefs.edit()
            .putString("workspace_data_" + created.id, "[]")
            .putString("workspace_relationships_" + created.id, "[]")
            .apply()
        persistWorkspaces()
        loadData(created.id)
        clearWorkspaceNavigation()
        newWorkspaceName = ""
        showCreateWorkspaceDialog = false
    }

    fun renameActiveWorkspace(name: String) {
        val cleanName = name.trim()
        val currentId = workspaceActionTargetId ?: activeWorkspaceId ?: return
        if (cleanName.isEmpty()) return
        if (workspaces.any { it.id != currentId && it.name.equals(cleanName, ignoreCase = true) }) {
            Toast.makeText(context, "A workspace with that name already exists.", Toast.LENGTH_LONG).show()
            return
        }
        workspaces = workspaces.map { if (it.id == currentId) it.copy(name = cleanName) else it }
            .sortedBy { it.name.lowercase() }
        persistWorkspaces()
        showRenameWorkspaceDialog = false
        workspaceActionTargetId = null
    }

    fun deleteActiveWorkspace() {
        val targetId = workspaceActionTargetId ?: activeWorkspaceId ?: return
        val current = workspaces.firstOrNull { it.id == targetId } ?: return
        if (workspaces.size <= 1 || deleteWorkspaceConfirmation != current.name) return
        prefs.edit()
            .remove("workspace_data_" + current.id)
            .remove("workspace_relationships_" + current.id)
            .apply()
        workspaces = workspaces.filterNot { it.id == current.id }.sortedBy { it.name.lowercase() }
        if (activeWorkspaceId == current.id) {
            val next = workspaces.first()
            activeWorkspaceId = next.id
            loadData(next.id)
            clearWorkspaceNavigation()
        }
        persistWorkspaces()
        deleteWorkspaceConfirmation = ""
        showDeleteWorkspaceDialog = false
        workspaceActionTargetId = null
    }

    fun renameNode(nodes: MutableList<Node>, targetId: String, newTitle: String): Boolean {
        for (node in nodes) { if (node.id == targetId) { node.title = newTitle; return true }; if (renameNode(node.nodes, targetId, newTitle)) return true }
        return false
    }

    fun findNode(nodes: List<Node>, targetId: String): Node? {
        for (node in nodes) {
            if (node.id == targetId) return node
            val found = findNode(node.nodes, targetId)
            if (found != null) return found
        }
        return null
    }

    fun openItemReference(reference: ItemReference) {
        selectedPkgId = reference.packageId
        currentPathIds = reference.nodePathIds
        searchQuery = ""
        selectionMode = false
        selectedNodeIds = emptySet()
    }

    fun savePendingContentLink(targetItemId: String) {
        val sourceItemId = pendingContentLinkItemId ?: return
        val phrase = pendingContentLinkPhrase
        if (sourceItemId == targetItemId || phrase.isBlank()) return
        val newLink = ContentLink(
            phrase = phrase,
            targetItemId = targetItemId,
            occurrence = pendingContentLinkOccurrence
        )
        val root = packages.firstOrNull { it.id == sourceItemId }
        if (root != null) {
            root.contentLinks = (root.contentLinks.filterNot {
                it.phrase == phrase && it.occurrence == newLink.occurrence
            } + newLink).toMutableList()
        } else {
            val owner = packages.firstOrNull { findNode(it.nodes, sourceItemId) != null } ?: return
            val node = findNode(owner.nodes, sourceItemId) ?: return
            node.contentLinks = (node.contentLinks.filterNot {
                it.phrase == phrase && it.occurrence == newLink.occurrence
            } + newLink).toMutableList()
        }
        saveData()
        showContentLinkPicker = false
        pendingContentLinkItemId = null
        pendingContentLinkPhrase = ""
        contentLinkSearch = ""
    }

    fun openRelationshipEditor(existing: ItemRelationship? = null, currentItemId: String) {
        editingRelationshipId = existing?.id
        relationshipSourceIsCurrent = existing == null || existing.sourceItemId == currentItemId
        relationshipTargetId = existing?.let {
            if (it.sourceItemId == currentItemId) it.targetItemId else it.sourceItemId
        }
        relationshipTargetSearch = relationshipTargetId?.let { target ->
            itemReferences.firstOrNull { it.id == target }?.title
        } ?: ""
        relationshipLabelDraft = existing?.label ?: ""
        relationshipDescriptionDraft = existing?.description ?: ""
        relationshipIsDirectional = existing?.isDirectional ?: true
        showRelationshipDialog = true
    }

    fun saveRelationship(currentItemId: String) {
        val targetId = relationshipTargetId ?: return
        val cleanLabel = relationshipLabelDraft.trim()
        if (cleanLabel.isEmpty() || targetId == currentItemId) return
        val existing = editingRelationshipId?.let { id -> relationships.firstOrNull { it.id == id } }
        val sourceId = if (relationshipSourceIsCurrent) currentItemId else targetId
        val destinationId = if (relationshipSourceIsCurrent) targetId else currentItemId
        val updated = if (existing != null) {
            relationships.map { relationship ->
                if (relationship.id == existing.id) {
                    relationship.copy(
                        sourceItemId = sourceId,
                        targetItemId = destinationId,
                        label = cleanLabel,
                        description = relationshipDescriptionDraft.trim(),
                        isDirectional = relationshipIsDirectional
                    )
                } else relationship
            }
        } else {
            relationships + ItemRelationship(
                sourceItemId = sourceId,
                targetItemId = destinationId,
                label = cleanLabel,
                description = relationshipDescriptionDraft.trim(),
                isDirectional = relationshipIsDirectional
            )
        }
        relationships = updated
        saveRelationships()
        showRelationshipDialog = false
        editingRelationshipId = null
        relationshipTargetSearch = ""
        relationshipTargetId = null
        relationshipLabelDraft = ""
        relationshipDescriptionDraft = ""
        relationshipIsDirectional = true
        relationshipSourceIsCurrent = true
    }

    fun parseAndImport(text: String) {
        val lines = text.lines().filter { it.isNotBlank() }; if (lines.isEmpty()) return
        val newPkg = LibraryPackage(title = lines.first().trim().replace(Regex("^\\d+[\\.\\)]\\s*"), ""))
        val stack = mutableListOf<Pair<Int, Node>>()
        for (i in 1 until lines.size) {
            val line = lines[i].replace("\t", "    "); val indent = line.takeWhile { it == ' ' }.length
            val title = line.trim().replace(Regex("^\\d+[\\.\\)]\\s*"), "")
            while (stack.isNotEmpty() && stack.last().first >= indent) stack.removeAt(stack.size - 1)
            val newNode = Node(title = title)
            if (stack.isEmpty()) newPkg.nodes.add(newNode) else stack.last().second.nodes.add(newNode)
            stack.add(Pair(indent, newNode))
        }
        packages = packages + newPkg; saveData(); Toast.makeText(context, "Imported!", Toast.LENGTH_SHORT).show()
    }

    LaunchedEffect(Unit) { initializeWorkspaces() }

    val activeWorkspace = workspaces.firstOrNull { it.id == activeWorkspaceId }

    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let {
            try {
                val arr = JSONArray(context.contentResolver.openInputStream(it)?.bufferedReader().use { i -> i?.readText() })
                val list = mutableListOf<LibraryPackage>()
                for (i in 0 until arr.length()) list.add(LibraryPackage.fromJson(arr.getJSONObject(i)))
                packages = list; saveData(); selectedPkgId = null; currentPathIds = emptyList()
                Toast.makeText(context, "Imported successfully!", Toast.LENGTH_SHORT).show()
            } catch (e: Throwable) { Toast.makeText(context, "Import failed", Toast.LENGTH_LONG).show() }
        }
    }

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) { uri ->
        uri?.let {
            try {
                val arr = JSONArray(); packages.forEach { p -> arr.put(p.toJson()) }
                context.contentResolver.openOutputStream(it)?.bufferedWriter().use { w -> w?.write(arr.toString()) }
                Toast.makeText(context, "Exported successfully!", Toast.LENGTH_SHORT).show()
            } catch (e: Throwable) { e.printStackTrace() }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Box {
                        TextButton(onClick = { showWorkspaceMenu = true }, contentPadding = PaddingValues(horizontal = 4.dp)) {
                            Text(activeWorkspace?.name ?: "My Universe", fontWeight = FontWeight.SemiBold)
                            Text("  ▾", color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        DropdownMenu(expanded = showWorkspaceMenu, onDismissRequest = { showWorkspaceMenu = false }) {
                            workspaces.sortedBy { it.name.lowercase() }.forEach { workspace ->
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .combinedClickable(
                                            onClick = {
                                                showWorkspaceMenu = false
                                                switchWorkspace(workspace.id)
                                            },
                                            onLongClick = {
                                                if (isEditMode) {
                                                    showWorkspaceMenu = false
                                                    workspaceActionTargetId = workspace.id
                                                    showWorkspaceActions = true
                                                }
                                            }
                                        )
                                        .padding(horizontal = 16.dp, vertical = 14.dp)
                                ) {
                                    Text(
                                        workspace.name,
                                        fontWeight = if (workspace.id == activeWorkspaceId) FontWeight.Bold else FontWeight.Normal
                                    )
                                }
                            }
                            if (isEditMode) {
                                Divider()
                                DropdownMenuItem(text = { Text("New workspace") }, onClick = {
                                    showWorkspaceMenu = false; newWorkspaceName = ""; showCreateWorkspaceDialog = true
                                })
                            }
                        }
                    }
                },
                actions = {
                    TextButton(onClick = {
                        val enteringEditMode = !isEditMode
                        isEditMode = enteringEditMode
                        if (!enteringEditMode) {
                            selectionMode = false
                            selectedNodeIds = emptySet()
                            showHomeActionsMenu = false
                            showAddCollectionDialog = false
                            showAddNodeDialog = false
                            showPasteDialog = false
                        }
                    }) { Text(if (isEditMode) "Done" else "Edit") }
                    if (selectedPkgId != null) {
                        TextButton(onClick = { selectedPkgId = null; currentPathIds = emptyList() }) { Text("Home", fontWeight = FontWeight.Bold) }
                    }
                }
            )
        },
        bottomBar = {
            if (selectionMode) {
                BottomAppBar {
                    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${selectedNodeIds.size} selected", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), verticalAlignment = Alignment.CenterVertically) {
                            if (selectedNodeIds.size == 1) {
                                TextButton(onClick = {
                                    val targetId = selectedNodeIds.first()
                                    fun findTitle(nodes: List<Node>): String? { for (n in nodes) { if (n.id == targetId) return n.title; val f = findTitle(n.nodes); if (f != null) return f }; return null }
                                    renameTargetId = targetId; renameText = findTitle(packages.flatMap { it.nodes }) ?: ""; isRenamingCollection = false; showRenameDialog = true
                                }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Rename", fontSize = 13.sp) }
                            }
                            TextButton(onClick = { transferTargetPkgId = null; transferNodePathIds = emptyList(); transferSearchQuery = ""; showTransferDialog = true }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Transfer", fontSize = 13.sp) }
                            
                            TextButton(onClick = {
                                fun toggleMark(nodes: MutableList<Node>) { nodes.forEach { if (selectedNodeIds.contains(it.id)) it.isMarked = !it.isMarked; toggleMark(it.nodes) } }
                                packages.forEach { toggleMark(it.nodes) }; saveData(); selectionMode = false; selectedNodeIds = emptySet()
                                Toast.makeText(context, "Toggled Marks!", Toast.LENGTH_SHORT).show()
                            }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Mark", fontSize = 13.sp) }
                            
                            TextButton(onClick = { if (selectedNodeIds.size == nodesToDisplay.size && nodesToDisplay.isNotEmpty()) selectedNodeIds = emptySet() else selectedNodeIds = nodesToDisplay.map { it.id }.toSet() }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text(if (selectedNodeIds.size == nodesToDisplay.size && nodesToDisplay.isNotEmpty()) "Clear" else "Select All", fontSize = 13.sp) }
                            
                            TextButton(onClick = {
                                val backup = deepCopyPackages(packages); val count = selectedNodeIds.size
                                fun del(nodes: MutableList<Node>) { nodes.removeAll { selectedNodeIds.contains(it.id) }; nodes.forEach { del(it.nodes) } }
                                packages.forEach { del(it.nodes) }; saveData(); selectionMode = false; selectedNodeIds = emptySet()
                                scope.launch { if (snackbarHostState.showSnackbar("$count deleted", "Undo", duration = SnackbarDuration.Short) == SnackbarResult.ActionPerformed) { packages = backup; saveData() } }
                            }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Delete", color = MaterialTheme.colorScheme.error, fontSize = 13.sp) }
                            TextButton(onClick = { selectionMode = false; selectedNodeIds = emptySet() }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("✕", fontSize = 15.sp) }
                        }
                    }
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .background(
                    if (selectedPkgId == null || selectedPkg == null) {
                        MaterialTheme.colorScheme.background
                    } else {
                        MaterialTheme.colorScheme.surface
                    }
                )
                .padding(horizontal = if (selectedPkgId == null || selectedPkg == null) 16.dp else 0.dp)
        ) {
            if (selectedPkgId == null || selectedPkg == null) {
                Spacer(Modifier.height(16.dp))
                if (isEditMode) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            enabled = isEditMode,
                            onClick = { if (isEditMode) showAddCollectionDialog = true }
                        ) { Text("New item") }
                        Box {
                            IconButton(onClick = { showHomeActionsMenu = true }) {
                                Text("⋯", fontSize = 24.sp, color = MaterialTheme.colorScheme.onSurface)
                            }
                            DropdownMenu(
                                expanded = showHomeActionsMenu,
                                onDismissRequest = { showHomeActionsMenu = false }
                            ) {
                                DropdownMenuItem(text = { Text("Paste text") }, onClick = {
                                    showHomeActionsMenu = false
                                    showPasteDialog = true
                                })
                                DropdownMenuItem(text = { Text("Copy AI prompt") }, onClick = {
                                    showHomeActionsMenu = false
                                    clipboardManager.setText(AnnotatedString(AI_PROMPT))
                                    Toast.makeText(context, "AI prompt copied.", Toast.LENGTH_SHORT).show()
                                })
                                DropdownMenuItem(text = { Text("Copy file prompt") }, onClick = {
                                    showHomeActionsMenu = false
                                    clipboardManager.setText(AnnotatedString(AI_PROMPT_FILE))
                                    Toast.makeText(context, "File prompt copied.", Toast.LENGTH_SHORT).show()
                                })
                                Divider()
                                DropdownMenuItem(text = { Text("Import backup") }, onClick = {
                                    showHomeActionsMenu = false
                                    importLauncher.launch(arrayOf("application/json"))
                                })
                                DropdownMenuItem(text = { Text("Export backup") }, onClick = {
                                    showHomeActionsMenu = false
                                    exportLauncher.launch("library-backup.json")
                                })
                            }
                        }
                    }
                }
                
                Spacer(Modifier.height(16.dp))
                OutlinedTextField(value = searchQuery, onValueChange = { searchQuery = it }, label = { Text("Search deeply...") }, trailingIcon = { if (searchQuery.isNotEmpty()) IconButton(onClick = { searchQuery = "" }) { Text("✕", fontWeight = FontWeight.Bold) } }, modifier = Modifier.fillMaxWidth())
                
                Spacer(Modifier.height(8.dp))
                Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        FilterChip(selected = searchScope == "all" && searchFilterPkgId == null, onClick = { searchScope = "all"; searchFilterPkgId = null }, label = { Text("All") })
                        FilterChip(selected = searchFilterPkgId != null, onClick = { filterSearchQuery = ""; showFilterDialog = true }, label = { Row(verticalAlignment = Alignment.CenterVertically) { Text(if (searchFilterPkgId != null) (packages.find { it.id == searchFilterPkgId }?.title ?: "Items") else "Items"); if (searchFilterPkgId != null) Text(" ✕", modifier = Modifier.padding(start = 4.dp).clickable { searchFilterPkgId = null }) else Text(" ▼") } })
                        FilterChip(selected = searchScope == "concepts", onClick = { searchScope = "concepts"; searchFilterPkgId = null }, label = { Text("Items") })
                    }
                    Switch(checked = isDarkMode, onCheckedChange = onToggleDarkMode)
                }
                
                Spacer(Modifier.height(16.dp))
                if (searchQuery.isNotBlank()) {
                    if (searchResults.isEmpty()) Text("No items found for '$searchQuery'.", modifier = Modifier.padding(16.dp))
                    else {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(searchResults) { result ->
                                Card(modifier = Modifier.fillMaxWidth().clickable { selectedPkgId = result.pkg.id; currentPathIds = result.ancestorIds + result.node.id; searchQuery = "" }) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        HighlightText(result.node.title, searchQuery, MaterialTheme.typography.titleMedium); Spacer(Modifier.height(4.dp))
                                        Text(result.pathNames.joinToString(" > "), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                    }
                } else {
                    val filteredPackages = packages.filter { p -> searchFilterPkgId == null || p.id == searchFilterPkgId }
                    key(refreshCounter) {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(filteredPackages) { pkg ->
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { selectedPkgId = pkg.id; currentPathIds = emptyList() }
                                            .padding(vertical = 16.dp)
                                    ) {
                                        Text(pkg.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                        if (pkg.subtitle.isNotBlank()) {
                                            Spacer(Modifier.height(4.dp))
                                            Text(pkg.subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                    }
                                    Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                }
                            }
                        }
                    }
                }
            } else {
                if (currentPath.isNotEmpty()) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp, vertical = 12.dp)
                    ) {
                        Text(
                            "‹ Up",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.clickable { currentPathIds = currentPathIds.dropLast(1) }.padding(end = 12.dp),
                            maxLines = 1
                        )
                        Text(
                            selectedPkg!!.title,
                            fontSize = 13.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.clickable { currentPathIds = emptyList() }.padding(end = 4.dp),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        currentPath.dropLast(1).forEachIndexed { index, node ->
                            Text(" / ", color = MaterialTheme.colorScheme.outline, fontSize = 13.sp)
                            Text(
                                node.title,
                                fontSize = 13.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.clickable { currentPathIds = currentPathIds.take(index + 1) }.padding(end = 4.dp),
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                }

                val pageNode = currentPath.lastOrNull()
                val pageKey = pageNode?.id ?: "root-${selectedPkg!!.id}"
                val pageTitle = pageNode?.title ?: selectedPkg!!.title
                val pageSubtitle = pageNode?.subtitle ?: selectedPkg!!.subtitle
                val pageContent = pageNode?.content ?: selectedPkg!!.content
                val pageFields = pageNode?.customFields ?: selectedPkg!!.customFields
                val pageContentLinks = pageNode?.contentLinks ?: selectedPkg!!.contentLinks
                val pageContentFormats = pageNode?.contentFormats ?: selectedPkg!!.contentFormats
                val pageChildren = pageNode?.nodes ?: selectedPkg!!.nodes
                val currentPageItemId = pageNode?.id ?: selectedPkg!!.id

                // Compose-owned drafts hold focus/cursor position while the model is autosaved.
                var pageTitleDraft by remember(pageKey) { mutableStateOf(pageTitle) }
                var pageSubtitleDraft by remember(pageKey) { mutableStateOf(pageSubtitle) }
                var pageContentDraft by remember(pageKey) { mutableStateOf(pageContent) }
                var pageContentFormatsDraft by remember(pageKey) { mutableStateOf(pageContentFormats.toList()) }
                var pageContentEditor by remember(pageKey) {
                    mutableStateOf(TextFieldValue(buildLinkedContent(pageContent, pageContentLinks, pageContentFormats), TextRange.Zero))
                }
                var pageFieldsDraft by remember(pageKey) { mutableStateOf(pageFields.entries.map { it.key to it.value }) }

                fun persistPageContentFormats() {
                    if (pageNode != null) pageNode.contentFormats = pageContentFormatsDraft.toMutableList()
                    else selectedPkg!!.contentFormats = pageContentFormatsDraft.toMutableList()
                    saveData()
                }

                fun applyPageFormat(format: String) {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    if (start >= end) {
                        Toast.makeText(context, "Select text to format.", Toast.LENGTH_SHORT).show()
                        return
                    }
                    val alreadyApplied = pageContentFormatsDraft.any {
                        it.start == start && it.end == end && it.format == format
                    }
                    pageContentFormatsDraft = if (alreadyApplied) {
                        pageContentFormatsDraft.filterNot { it.start == start && it.end == end && it.format == format }
                    } else {
                        pageContentFormatsDraft + ContentFormatRange(start, end, format)
                    }
                    persistPageContentFormats()
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(pageContentDraft, pageContentLinks, pageContentFormatsDraft),
                        TextRange(start, end)
                    )
                }

                fun insertMarkdownTable() {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val template = "| Column 1 | Column 2 |\n| --- | --- |\n| Value | Value |\n"
                    val oldText = pageContentEditor.text
                    val updatedText = oldText.replaceRange(start, end, template)
                    val updatedFormats = adjustFormatRangesForTextChange(pageContentFormatsDraft, oldText, updatedText)
                    pageContentDraft = updatedText
                    pageContentFormatsDraft = updatedFormats
                    if (pageNode != null) {
                        pageNode.content = updatedText
                        pageNode.contentFormats = updatedFormats.toMutableList()
                    } else {
                        selectedPkg!!.content = updatedText
                        selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                    }
                    saveData()
                    val cursor = (start + template.length).coerceAtMost(updatedText.length)
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(updatedText, pageContentLinks, updatedFormats),
                        TextRange(cursor)
                    )
                }

                fun applyBulletList() {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    if (start >= end) {
                        Toast.makeText(context, "Select one or more lines first.", Toast.LENGTH_SHORT).show()
                        return
                    }
                    val text = pageContentEditor.text
                    val blockStart = text.lastIndexOf('\n', (start - 1).coerceAtLeast(0)).let { it + 1 }
                    val foundEnd = text.indexOf('\n', end)
                    val blockEnd = if (foundEnd < 0) text.length else foundEnd
                    val block = text.substring(blockStart, blockEnd)
                    val bulletBlock = block.lines().joinToString("\n") { line ->
                        if (line.startsWith("• ")) line else "• $line"
                    }
                    val updatedText = text.replaceRange(blockStart, blockEnd, bulletBlock)
                    val updatedFormats = adjustFormatRangesForTextChange(pageContentFormatsDraft, text, updatedText)
                    pageContentDraft = updatedText
                    pageContentFormatsDraft = updatedFormats
                    if (pageNode != null) {
                        pageNode.content = updatedText
                        pageNode.contentFormats = updatedFormats.toMutableList()
                    } else {
                        selectedPkg!!.content = updatedText
                        selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                    }
                    saveData()
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(updatedText, pageContentLinks, updatedFormats),
                        TextRange(blockStart, (blockStart + bulletBlock.length).coerceAtMost(updatedText.length))
                    )
                }

                fun addPageContentLink(targetId: String, phrase: String, occurrence: Int) {
                    if (phrase.isBlank() || targetId == currentPageItemId) return
                    val link = ContentLink(phrase = phrase, targetItemId = targetId, occurrence = occurrence)
                    val updated = (pageContentLinks.filterNot {
                        it.phrase == phrase && it.occurrence == occurrence
                    } + link).toMutableList()
                    if (pageNode != null) pageNode.contentLinks = updated
                    else selectedPkg!!.contentLinks = updated
                    saveData()
                }

                val selectionStart = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                val selectionEnd = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                val selectedPhrase = if (selectionEnd > selectionStart && selectionEnd <= pageContentEditor.text.length) {
                    pageContentEditor.text.substring(selectionStart, selectionEnd).trim()
                } else ""
                val matchingItemsForSelection = if (selectedPhrase.isBlank()) emptyList() else {
                    itemReferences.filter {
                        it.id != currentPageItemId && it.title.equals(selectedPhrase, ignoreCase = true)
                    }
                }

                fun openLinkPickerForSelection() {
                    if (selectedPhrase.isBlank()) return
                    pendingContentLinkItemId = currentPageItemId
                    pendingContentLinkPhrase = selectedPhrase
                    pendingContentLinkOccurrence = countPhraseOccurrencesBefore(
                        pageContentEditor.text, selectedPhrase, selectionStart
                    )
                    contentLinkSearch = ""
                    showContentLinkPicker = true
                }

                fun persistPageFields() {
                    val updated = pageFieldsDraft
                        .filter { it.first.isNotBlank() }
                        .toMap()
                        .toMutableMap()
                    if (pageNode != null) pageNode.customFields = updated
                    else selectedPkg!!.customFields = updated
                    saveData()
                }

                LazyColumn(state = listState) {
                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(MaterialTheme.colorScheme.surface)
                                .padding(horizontal = 20.dp)
                                .padding(top = 28.dp, bottom = 18.dp)
                        ) {
                            if (isEditMode) {
                                OutlinedTextField(
                                    value = pageTitleDraft,
                                    onValueChange = {
                                        pageTitleDraft = it
                                        if (pageNode != null) pageNode.title = it else selectedPkg!!.title = it
                                        saveData()
                                    },
                                    label = { Text("Title") },
                                    singleLine = true,
                                    textStyle = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.SemiBold),
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(0.dp)
                                )
                            } else {
                                Text(
                                    pageTitle,
                                    style = MaterialTheme.typography.headlineMedium.copy(lineHeight = 36.sp),
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }

                            if (isEditMode || pageSubtitleDraft.isNotBlank()) {
                                Spacer(Modifier.height(10.dp))
                                if (isEditMode) {
                                    OutlinedTextField(
                                        value = pageSubtitleDraft,
                                        onValueChange = {
                                            pageSubtitleDraft = it
                                            if (pageNode != null) pageNode.subtitle = it else selectedPkg!!.subtitle = it
                                            saveData()
                                        },
                                        label = { Text("Subtitle") },
                                        placeholder = { Text("Optional summary") },
                                        modifier = Modifier.fillMaxWidth(),
                                        minLines = 1,
                                        maxLines = 3,
                                        shape = RoundedCornerShape(0.dp)
                                    )
                                } else {
                                    Text(
                                        pageSubtitleDraft,
                                        style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 24.sp),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }

                            if (isEditMode || pageContentDraft.isNotBlank()) {
                                Spacer(Modifier.height(16.dp))
                                if (isEditMode) {
                                    OutlinedTextField(
                                        value = pageContentEditor,
                                        onValueChange = {
                                            val updatedFormats = adjustFormatRangesForTextChange(
                                                pageContentFormatsDraft,
                                                pageContentEditor.text,
                                                it.text
                                            )
                                            pageContentDraft = it.text
                                            pageContentFormatsDraft = updatedFormats
                                            if (pageNode != null) {
                                                pageNode.content = it.text
                                                pageNode.contentFormats = updatedFormats.toMutableList()
                                            } else {
                                                selectedPkg!!.content = it.text
                                                selectedPkg!!.contentFormats = updatedFormats.toMutableList()
                                            }
                                            pageContentEditor = it.copy(
                                                annotatedString = buildLinkedContent(it.text, pageContentLinks, updatedFormats)
                                            )
                                            saveData()
                                        },
                                        label = { Text("Main content") },
                                        placeholder = { Text("Write here") },
                                        modifier = Modifier.fillMaxWidth(),
                                        minLines = 7,
                                        shape = RoundedCornerShape(0.dp)
                                    )
                                    TextButton(onClick = { insertMarkdownTable() }) {
                                        Text("Insert table")
                                    }
                                    if (selectedPhrase.isNotBlank()) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            TextButton(onClick = { applyPageFormat("bold") }) { Text("B", fontWeight = FontWeight.Bold) }
                                            TextButton(onClick = { applyPageFormat("italic") }) { Text("I", fontStyle = androidx.compose.ui.text.font.FontStyle.Italic) }
                                            TextButton(onClick = { applyPageFormat("underline") }) { Text("U", textDecoration = TextDecoration.Underline) }
                                            TextButton(onClick = { applyPageFormat("highlight") }) { Text("Highlight") }
                                            TextButton(onClick = { applyPageFormat("code") }) { Text("Code") }
                                            TextButton(onClick = { applyBulletList() }) { Text("• List") }
                                            TextButton(onClick = { openLinkPickerForSelection() }) { Text("Link") }
                                            matchingItemsForSelection.forEach { match ->
                                                TextButton(onClick = {
                                                    val occurrence = countPhraseOccurrencesBefore(
                                                        pageContentEditor.text, selectedPhrase, selectionStart
                                                    )
                                                    addPageContentLink(match.id, selectedPhrase, occurrence)
                                                    pageContentEditor = pageContentEditor.copy(selection = TextRange.Zero)
                                                }) {
                                                    Text("Link to ${match.title}")
                                                }
                                            }
                                        }
                                    }
                                    if (pageContentLinks.isNotEmpty()) {
                                        Spacer(Modifier.height(8.dp))
                                        Text(
                                            "Linked phrases",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        pageContentLinks.forEach { link ->
                                            val destination = itemReferences.firstOrNull { it.id == link.targetItemId }
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    "${link.phrase} → ${destination?.title ?: "Unavailable item"}",
                                                    modifier = Modifier.weight(1f),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                TextButton(onClick = {
                                                    pendingContentLinkItemId = currentPageItemId
                                                    pendingContentLinkPhrase = link.phrase
                                                    pendingContentLinkOccurrence = link.occurrence
                                                    contentLinkSearch = ""
                                                    showContentLinkPicker = true
                                                }) { Text("Change") }
                                                TextButton(onClick = {
                                                    val updated = pageContentLinks.filterNot { it.id == link.id }.toMutableList()
                                                    if (pageNode != null) pageNode.contentLinks = updated
                                                    else selectedPkg!!.contentLinks = updated
                                                    saveData()
                                                }) { Text("Remove") }
                                            }
                                        }
                                    }
                                } else {
                                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text(
                                            "Main content",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        val linkedContent = buildLinkedContent(pageContentDraft, pageContentLinks, pageContentFormatsDraft)
                                        val tables = parseMarkdownTables(pageContentDraft)
                                        var contentCursor = 0
                                        tables.forEach { table ->
                                            if (table.start > contentCursor) {
                                                val segment = linkedContent.subSequence(contentCursor, table.start)
                                                ClickableText(
                                                    text = segment,
                                                    style = MaterialTheme.typography.bodyLarge.copy(
                                                        lineHeight = 25.sp,
                                                        color = MaterialTheme.colorScheme.onSurface
                                                    ),
                                                    onClick = { offset ->
                                                        segment.getStringAnnotations("linked-item", offset, offset)
                                                            .firstOrNull()?.let { annotation ->
                                                                itemReferences.firstOrNull { it.id == annotation.item }?.let { openItemReference(it) }
                                                            }
                                                    }
                                                )
                                            }
                                            Column(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .horizontalScroll(rememberScrollState())
                                                    .padding(vertical = 8.dp)
                                            ) {
                                                val columnCount = (table.rows.maxOfOrNull { it.size } ?: 1).coerceAtLeast(1)
                                                table.rows.forEachIndexed { rowIndex, row ->
                                                    Row {
                                                        repeat(columnCount) { columnIndex ->
                                                            Box(
                                                                modifier = Modifier
                                                                    .widthIn(min = 112.dp)
                                                                    .weight(1f)
                                                                    .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f))
                                                                    .background(
                                                                        if (rowIndex == 0) MaterialTheme.colorScheme.surfaceVariant
                                                                        else MaterialTheme.colorScheme.surface
                                                                    )
                                                                    .padding(horizontal = 10.dp, vertical = 9.dp)
                                                            ) {
                                                                Text(
                                                                    row.getOrElse(columnIndex) { "" },
                                                                    style = if (rowIndex == 0) MaterialTheme.typography.labelLarge
                                                                    else MaterialTheme.typography.bodyMedium,
                                                                    fontWeight = if (rowIndex == 0) FontWeight.SemiBold else FontWeight.Normal,
                                                                    color = MaterialTheme.colorScheme.onSurface
                                                                )
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            contentCursor = table.end
                                        }
                                        if (contentCursor < pageContentDraft.length) {
                                            val segment = linkedContent.subSequence(contentCursor, pageContentDraft.length)
                                            ClickableText(
                                                text = segment,
                                                style = MaterialTheme.typography.bodyLarge.copy(
                                                    lineHeight = 25.sp,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                ),
                                                onClick = { offset ->
                                                    segment.getStringAnnotations("linked-item", offset, offset)
                                                        .firstOrNull()?.let { annotation ->
                                                            itemReferences.firstOrNull { it.id == annotation.item }?.let { openItemReference(it) }
                                                        }
                                                }
                                            )
                                        }
                                    }
                                }
                            }

                            if (isEditMode || pageFieldsDraft.isNotEmpty()) {
                                Spacer(Modifier.height(20.dp))
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                    Text("Custom fields", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                                    if (isEditMode) {
                                        TextButton(onClick = {
                                            var number = pageFieldsDraft.size + 1
                                            var fieldName = "Field $number"
                                            while (pageFieldsDraft.any { it.first.equals(fieldName, ignoreCase = true) }) {
                                                number++
                                                fieldName = "Field $number"
                                            }
                                            pageFieldsDraft = pageFieldsDraft + (fieldName to "")
                                            persistPageFields()
                                        }) { Text("Add field") }
                                    }
                                }
                                Spacer(Modifier.height(6.dp))
                                pageFieldsDraft.forEachIndexed { index, field ->
                                    if (isEditMode) {
                                        Column(modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp)) {
                                            OutlinedTextField(
                                                value = field.first,
                                                onValueChange = { newName ->
                                                    if (pageFieldsDraft.withIndex().any { it.index != index && it.value.first.equals(newName, ignoreCase = true) }) {
                                                        Toast.makeText(context, "Field names must be unique.", Toast.LENGTH_SHORT).show()
                                                    } else {
                                                        pageFieldsDraft = pageFieldsDraft.toMutableList().also { it[index] = newName to it[index].second }
                                                        persistPageFields()
                                                    }
                                                },
                                                label = { Text("Field name") },
                                                singleLine = true,
                                                modifier = Modifier.fillMaxWidth(),
                                                shape = RoundedCornerShape(0.dp)
                                            )
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                OutlinedTextField(
                                                    value = field.second,
                                                    onValueChange = { newValue ->
                                                        pageFieldsDraft = pageFieldsDraft.toMutableList().also { it[index] = it[index].first to newValue }
                                                        persistPageFields()
                                                    },
                                                    label = { Text("Value") },
                                                    modifier = Modifier.weight(1f),
                                                    shape = RoundedCornerShape(0.dp)
                                                )
                                                TextButton(onClick = {
                                                    pageFieldsDraft = pageFieldsDraft.filterIndexed { i, _ -> i != index }
                                                    persistPageFields()
                                                }) { Text("Remove") }
                                            }
                                        }
                                    } else {
                                        Column(modifier = Modifier.fillMaxWidth()) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                                                verticalAlignment = Alignment.Top
                                            ) {
                                                Text(
                                                    field.first,
                                                    modifier = Modifier.weight(0.38f),
                                                    style = MaterialTheme.typography.bodySmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                                Text(
                                                    field.second,
                                                    modifier = Modifier.weight(0.62f),
                                                    style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 23.sp),
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                            }
                                            Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                        }
                                    }
                                }
                            }

                            val currentItemId = pageNode?.id ?: selectedPkg!!.id
                            val pageRelationships = relationships.filter {
                                it.sourceItemId == currentItemId || it.targetItemId == currentItemId
                            }

                            if (pageRelationships.isNotEmpty() || isEditMode) {
                                Spacer(Modifier.height(24.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        "Relationships",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isEditMode) {
                                        TextButton(onClick = { openRelationshipEditor(currentItemId = currentItemId) }) {
                                            Text("Add")
                                        }
                                    }
                                }
                                pageRelationships.forEach { relationship ->
                                    val isSource = relationship.sourceItemId == currentItemId
                                    val otherItemId = if (isSource) relationship.targetItemId else relationship.sourceItemId
                                    val otherItem = itemReferences.firstOrNull { it.id == otherItemId }
                                    if (otherItem != null) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .clickable { openItemReference(otherItem) }
                                                .padding(vertical = 10.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                val relationshipText = when {
                                                    !relationship.isDirectional -> "${relationship.label}  —  ${otherItem.title}"
                                                    isSource -> "${relationship.label}  →  ${otherItem.title}"
                                                    else -> "${otherItem.title}  →  ${relationship.label}  →  this item"
                                                }
                                                Text(
                                                    relationshipText,
                                                    style = MaterialTheme.typography.bodyMedium,
                                                    color = MaterialTheme.colorScheme.onSurface
                                                )
                                                if (relationship.description.isNotBlank()) {
                                                    Spacer(Modifier.height(3.dp))
                                                    Text(
                                                        relationship.description,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                                    )
                                                }
                                            }
                                            if (isEditMode) {
                                                TextButton(onClick = { openRelationshipEditor(relationship, currentItemId) }) {
                                                    Text("Edit")
                                                }
                                                TextButton(onClick = {
                                                    relationships = relationships.filterNot { it.id == relationship.id }
                                                    saveRelationships()
                                                }) {
                                                    Text("Remove", color = MaterialTheme.colorScheme.error)
                                                }
                                            } else {
                                                Text("›", color = MaterialTheme.colorScheme.outline, fontSize = 22.sp)
                                            }
                                        }
                                        Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                    }
                                }
                            }

                            if (pageChildren.isNotEmpty() || isEditMode) {
                                Spacer(Modifier.height(24.dp))
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        "Items",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (isEditMode && !selectionMode) TextButton(onClick = { selectionMode = true }) { Text("Select") }
                                    if (isEditMode) TextButton(onClick = { newNodeTitle = ""; showAddNodeDialog = true }) { Text("Add item") }
                                }
                                Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                            }
                        }
                    }
                    itemsIndexed(pageChildren.toList(), key = { _, node -> node.id }) { index, node ->
                        NodeRow(node, 0, index, pageChildren.size, isEditMode, selectionMode, selectedNodeIds,
                            onSelect = { id, selected -> selectedNodeIds = if (selected) selectedNodeIds + id else selectedNodeIds - id },
                            onLongPress = { if (isEditMode) { selectionMode = true; selectedNodeIds = selectedNodeIds + node.id } },
                            onClick = {
                                if (selectionMode) {
                                    selectedNodeIds = if (selectedNodeIds.contains(node.id)) selectedNodeIds - node.id else selectedNodeIds + node.id
                                } else {
                                    currentPathIds = currentPathIds + node.id
                                }
                            },
                            onMove = { from, to ->
                                if (to in pageChildren.indices) {
                                    val moved = pageChildren.removeAt(from)
                                    pageChildren.add(to, moved)
                                    saveData()
                                }
                            },
                            onMark = { node.isMarked = !node.isMarked; saveData() }
                        )
                    }
                }
            }
        }
    }

    if (showCreateWorkspaceDialog) {
        AlertDialog(
            onDismissRequest = { showCreateWorkspaceDialog = false },
            title = { Text("New workspace") },
            text = {
                OutlinedTextField(value = newWorkspaceName, onValueChange = { newWorkspaceName = it }, label = { Text("Workspace name") }, singleLine = true)
            },
            confirmButton = { TextButton(onClick = { createWorkspace(newWorkspaceName) }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showCreateWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showWorkspaceActions) {
        val targetWorkspace = workspaces.firstOrNull { it.id == workspaceActionTargetId }
        AlertDialog(
            onDismissRequest = { showWorkspaceActions = false; workspaceActionTargetId = null },
            title = { Text(targetWorkspace?.name ?: "Workspace") },
            text = { Text("What would you like to do with this workspace?") },
            confirmButton = {
                Row {
                    TextButton(onClick = {
                        renameWorkspaceName = targetWorkspace?.name ?: ""
                        showWorkspaceActions = false
                        showRenameWorkspaceDialog = true
                    }) { Text("Rename") }
                    TextButton(
                        enabled = workspaces.size > 1,
                        onClick = {
                            deleteWorkspaceConfirmation = ""
                            showWorkspaceActions = false
                            showDeleteWorkspaceDialog = true
                        },
                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                    ) { Text("Delete") }
                }
            },
            dismissButton = {
                TextButton(onClick = { showWorkspaceActions = false; workspaceActionTargetId = null }) { Text("Cancel") }
            }
        )
    }

    if (showRenameWorkspaceDialog) {
        AlertDialog(
            onDismissRequest = { showRenameWorkspaceDialog = false },
            title = { Text("Rename workspace") },
            text = {
                OutlinedTextField(value = renameWorkspaceName, onValueChange = { renameWorkspaceName = it }, label = { Text("Workspace name") }, singleLine = true)
            },
            confirmButton = { TextButton(onClick = { renameActiveWorkspace(renameWorkspaceName) }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { showRenameWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showDeleteWorkspaceDialog) {
        val workspaceToDelete = activeWorkspace
        AlertDialog(
            onDismissRequest = { showDeleteWorkspaceDialog = false },
            title = { Text("Delete workspace permanently?") },
            text = {
                Column {
                    Text("This permanently deletes the workspace and all of its items. This cannot be undone.")
                    Spacer(Modifier.height(12.dp))
                    Text("Type the exact workspace name to confirm: " + (workspaces.firstOrNull { it.id == workspaceActionTargetId }?.name ?: workspaceToDelete?.name ?: ""))
                    OutlinedTextField(value = deleteWorkspaceConfirmation, onValueChange = { deleteWorkspaceConfirmation = it }, label = { Text("Workspace name") }, singleLine = true)
                }
            },
            confirmButton = {
                TextButton(
                    enabled = workspaceActionTargetId != null && workspaces.size > 1 && deleteWorkspaceConfirmation == (workspaces.firstOrNull { it.id == workspaceActionTargetId }?.name ?: ""),
                    onClick = { deleteActiveWorkspace() },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("Delete permanently") }
            },
            dismissButton = { TextButton(onClick = { showDeleteWorkspaceDialog = false }) { Text("Cancel") } }
        )
    }

    if (showContentLinkPicker) {
        val sourceItemId = pendingContentLinkItemId
        val filteredLinkTargets = itemReferences.filter { reference ->
            reference.id != sourceItemId &&
                (contentLinkSearch.isBlank() ||
                    reference.title.contains(contentLinkSearch, ignoreCase = true) ||
                    reference.breadcrumb.contains(contentLinkSearch, ignoreCase = true))
        }.take(50)
        AlertDialog(
            onDismissRequest = { showContentLinkPicker = false },
            title = { Text("Link selected text") },
            text = {
                Column(
                    modifier = Modifier.fillMaxWidth().heightIn(max = 440.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "\"${pendingContentLinkPhrase}\"",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    OutlinedTextField(
                        value = contentLinkSearch,
                        onValueChange = { contentLinkSearch = it },
                        label = { Text("Find destination item") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 280.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        filteredLinkTargets.forEach { reference ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable { savePendingContentLink(reference.id) }
                                    .padding(horizontal = 4.dp, vertical = 10.dp)
                            ) {
                                Text(reference.title, fontWeight = FontWeight.Medium)
                                Text(
                                    reference.breadcrumb,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                        }
                    }
                }
            },
            confirmButton = {},
            dismissButton = { TextButton(onClick = { showContentLinkPicker = false }) { Text("Cancel") } }
        )
    }

    if (showRelationshipDialog) {
        val filteredRelationshipTargets = itemReferences.filter { reference ->
            reference.id != (currentPath.lastOrNull()?.id ?: selectedPkgId) &&
                (relationshipTargetSearch.isBlank() ||
                    reference.title.contains(relationshipTargetSearch, ignoreCase = true) ||
                    reference.breadcrumb.contains(relationshipTargetSearch, ignoreCase = true))
        }.take(40)
        val currentRelationshipItemId = currentPath.lastOrNull()?.id ?: selectedPkgId.orEmpty()
        AlertDialog(
            onDismissRequest = { showRelationshipDialog = false; editingRelationshipId = null },
            title = { Text(if (editingRelationshipId == null) "Add relationship" else "Edit relationship") },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 520.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedTextField(
                        value = relationshipTargetSearch,
                        onValueChange = {
                            relationshipTargetSearch = it
                            relationshipTargetId = null
                        },
                        label = { Text("Find item") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 170.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        filteredRelationshipTargets.forEach { reference ->
                            val selected = relationshipTargetId == reference.id
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(if (selected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surface)
                                    .clickable {
                                        relationshipTargetId = reference.id
                                        relationshipTargetSearch = reference.title
                                    }
                                    .padding(horizontal = 10.dp, vertical = 9.dp)
                            ) {
                                Text(
                                    reference.title,
                                    fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Text(
                                    reference.breadcrumb,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                    OutlinedTextField(
                        value = relationshipLabelDraft,
                        onValueChange = { relationshipLabelDraft = it },
                        label = { Text("Relationship type") },
                        placeholder = { Text("e.g. depends on, contains, influences") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = relationshipDescriptionDraft,
                        onValueChange = { relationshipDescriptionDraft = it },
                        label = { Text("Description (optional)") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Directional", modifier = Modifier.weight(1f))
                        Switch(
                            checked = relationshipIsDirectional,
                            onCheckedChange = { relationshipIsDirectional = it }
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(
                    enabled = relationshipTargetId != null &&
                        relationshipTargetId != currentRelationshipItemId &&
                        relationshipLabelDraft.isNotBlank(),
                    onClick = { saveRelationship(currentRelationshipItemId) }
                ) { Text("Save") }
            },
            dismissButton = {
                TextButton(onClick = { showRelationshipDialog = false; editingRelationshipId = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showFilterDialog) {
        val filteredCollections = packages.filter { it.title.contains(filterSearchQuery, ignoreCase = true) }
        AlertDialog(
            onDismissRequest = { showFilterDialog = false }, title = { Text("Filter Items") },
            text = { Column { OutlinedTextField(value = filterSearchQuery, onValueChange = { filterSearchQuery = it }, label = { Text("Search...") }, modifier = Modifier.fillMaxWidth(), singleLine = true); Spacer(Modifier.height(12.dp)); LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) { item { DropdownMenuItem(text = { Text("All Items", fontWeight = FontWeight.Bold) }, onClick = { searchFilterPkgId = null; showFilterDialog = false }); Divider() }; items(filteredCollections) { pkg -> DropdownMenuItem(text = { Text(pkg.title) }, onClick = { searchFilterPkgId = pkg.id; showFilterDialog = false }) } } } },
            confirmButton = { TextButton(onClick = { showFilterDialog = false }) { Text("Close") } }
        )
    }
    
    if (showTransferDialog && selectedPkg != null) {
        val currentTargetPkg = packages.find { it.id == transferTargetPkgId }
        val currentTargetPath = if (currentTargetPkg != null) {
            val p = mutableListOf<Node>(); var c = currentTargetPkg.nodes
            for (id in transferNodePathIds) { val f = c.find { it.id == id }; if (f != null) { p.add(f); c = f.nodes } else break }
            p
        } else emptyList()
        val currentTargetNodes = if (currentTargetPkg != null) { if (currentTargetPath.isEmpty()) currentTargetPkg.nodes else currentTargetPath.last().nodes } else mutableListOf()

        AlertDialog(
            onDismissRequest = { showTransferDialog = false }, title = { Text(if (currentTargetPkg == null) "Move to Item" else "Move to: ${currentTargetPkg.title}") },
            text = {
                Column {
                    OutlinedTextField(value = transferSearchQuery, onValueChange = { transferSearchQuery = it }, label = { Text(if (currentTargetPkg == null) "Search items..." else "Search items...") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    Spacer(Modifier.height(8.dp))
                    if (currentTargetPkg != null) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                            TextButton(onClick = { if (currentTargetPath.isNotEmpty()) transferNodePathIds = transferNodePathIds.dropLast(1) else transferTargetPkgId = null }) { Text("← Back") }
                            Spacer(Modifier.weight(1f))
                            Button(onClick = {
                                val extracted = mutableListOf<Node>()
                                fun extractNodes(nodes: MutableList<Node>, ids: Set<String>, ext: MutableList<Node>) {
                                    val it = nodes.iterator(); while (it.hasNext()) { val n = it.next(); if (ids.contains(n.id)) { ext.add(n); it.remove() } else { extractNodes(n.nodes, ids, ext) } }
                                }
                                packages.forEach { extractNodes(it.nodes, selectedNodeIds, extracted) }
                                currentTargetNodes.addAll(extracted); saveData(); showTransferDialog = false; selectionMode = false; selectedNodeIds = emptySet()
                                Toast.makeText(context, "Transferred to ${currentTargetPkg.title}!", Toast.LENGTH_SHORT).show()
                            }) { Text("Transfer Here") }
                        }
                        Divider()
                    }
                    LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) {
                        if (currentTargetPkg == null) {
                            val filteredPkgs = packages.filter { it.title.contains(transferSearchQuery, ignoreCase = true) }
                            items(filteredPkgs) { pkg -> TextButton(onClick = { transferTargetPkgId = pkg.id; transferNodePathIds = emptyList() }, modifier = Modifier.fillMaxWidth()) { Text(pkg.title, modifier = Modifier.fillMaxWidth().padding(8.dp)) } }
                        } else {
                            val filteredNodes = currentTargetNodes.filter { it.title.contains(transferSearchQuery, ignoreCase = true) }
                            items(filteredNodes) { node -> TextButton(onClick = { transferNodePathIds = transferNodePathIds + node.id }, modifier = Modifier.fillMaxWidth()) { Text(node.title, modifier = Modifier.fillMaxWidth().padding(8.dp)) } }
                        }
                    }
                }
            }, confirmButton = {}, dismissButton = { TextButton(onClick = { showTransferDialog = false }) { Text("Cancel") } }
        )
    }

    if (showPasteDialog) {
        AlertDialog(
            onDismissRequest = { showPasteDialog = false }, title = { Text("Paste Text Structure") },
            text = { Column { Text("Paste your numbered text below.", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline); Spacer(Modifier.height(8.dp)); OutlinedTextField(value = pasteText, onValueChange = { pasteText = it }, modifier = Modifier.fillMaxWidth().height(250.dp), singleLine = false, maxLines = 20) } },
            confirmButton = { TextButton(onClick = { if (pasteText.isNotBlank()) { parseAndImport(pasteText); pasteText = ""; showPasteDialog = false } }) { Text("Import") } },
            dismissButton = { TextButton(onClick = { showPasteDialog = false }) { Text("Cancel") } }
        )
    }

    if (showRenameDialog) {
        AlertDialog(
            onDismissRequest = { showRenameDialog = false }, title = { Text("Rename item") },
            text = { OutlinedTextField(value = renameText, onValueChange = { renameText = it }, label = { Text("Enter new name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (renameText.isNotBlank() && renameTargetId != null) { if (isRenamingCollection) packages.find { it.id == renameTargetId }?.title = renameText else packages.forEach { renameNode(it.nodes, renameTargetId!!, renameText) }; saveData(); showRenameDialog = false; selectionMode = false; selectedNodeIds = emptySet() } }) { Text("Save") } },
            dismissButton = { TextButton(onClick = { showRenameDialog = false }) { Text("Cancel") } }
        )
    }

    if (showAddNodeDialog && isEditMode) {
        AlertDialog(
            onDismissRequest = { showAddNodeDialog = false }, title = { Text("New Item") },
            text = { OutlinedTextField(value = newNodeTitle, onValueChange = { newNodeTitle = it }, label = { Text("Enter name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (newNodeTitle.isNotBlank()) { val newNodes = if (currentPath.isEmpty()) selectedPkg?.nodes else currentPath.last().nodes; newNodes?.add(Node(title = newNodeTitle)); saveData(); newNodeTitle = ""; showAddNodeDialog = false } }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showAddNodeDialog = false }) { Text("Cancel") } }
        )
    }

    if (showAddCollectionDialog && isEditMode) {
        AlertDialog(
            onDismissRequest = { showAddCollectionDialog = false }, title = { Text("New Item") },
            text = { OutlinedTextField(value = newCollectionTitle, onValueChange = { newCollectionTitle = it }, label = { Text("Item name") }, singleLine = true) },
            confirmButton = { TextButton(onClick = { if (isEditMode && newCollectionTitle.isNotBlank()) { packages = packages + LibraryPackage(title = newCollectionTitle); saveData(); newCollectionTitle = ""; showAddCollectionDialog = false } }) { Text("Create") } },
            dismissButton = { TextButton(onClick = { showAddCollectionDialog = false }) { Text("Cancel") } }
        )
    }
}

@Composable
fun CustomThemeSwitch(isDarkMode: Boolean, onToggle: (Boolean) -> Unit) {
    val trackWidth = 64.dp; val trackHeight = 32.dp; val thumbSize = 28.dp
    val offsetX by animateDpAsState(if (isDarkMode) trackWidth - thumbSize - 2.dp else 2.dp)
    val trackColor = if (isDarkMode) Color(0xFF1E232B) else Color(0xFFF1F3F5)
    val thumbColor = if (isDarkMode) Color.White else Color(0xFF1E232B)
    Box(modifier = Modifier.width(trackWidth).height(trackHeight).clip(RoundedCornerShape(trackHeight / 2)).background(trackColor).clickable { onToggle(!isDarkMode) }, contentAlignment = Alignment.CenterStart) {
        Row(modifier = Modifier.fillMaxSize().padding(horizontal = 6.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("☀️", fontSize = 14.sp); Text("🌙", fontSize = 14.sp)
        }
        Box(modifier = Modifier.padding(start = offsetX).size(thumbSize).clip(CircleShape).background(thumbColor), contentAlignment = Alignment.Center) {
            Text(if (isDarkMode) "🌙" else "☀️", fontSize = 14.sp)
        }
    }
}

@Composable
fun HighlightText(text: String, query: String, style: TextStyle = MaterialTheme.typography.bodyLarge) {
    if (query.isBlank()) { Text(text, style = style); return }
    val startIdx = text.lowercase().indexOf(query.lowercase())
    if (startIdx == -1) { Text(text, style = style) } 
    else {
        val annotated = buildAnnotatedString {
            append(text.substring(0, startIdx))
            withStyle(style = SpanStyle(background = MaterialTheme.colorScheme.primaryContainer, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onPrimaryContainer)) { append(text.substring(startIdx, startIdx + query.length)) }
            append(text.substring(startIdx + query.length))
        }
        Text(annotated, style = style)
    }
}

@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun NodeRow(
    node: Node, depth: Int, index: Int, totalItems: Int, isEditMode: Boolean, selectionMode: Boolean, selectedNodeIds: Set<String>, 
    onSelect: (String, Boolean) -> Unit, onLongPress: (Node) -> Unit, onClick: () -> Unit, onMove: (Int, Int) -> Unit, onMark: (Node) -> Unit
) {
    var offsetY by remember { mutableStateOf(0f) }
    val rowHeightPx = with(LocalDensity.current) { 56.dp.toPx() }
    val isSelected = selectedNodeIds.contains(node.id)
    val bgColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else if (offsetY != 0f) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface

    Column(modifier = Modifier.padding(start = (depth * 8).dp).background(bgColor).graphicsLayer { translationY = offsetY; shadowElevation = if (offsetY != 0f) 8.dp.toPx() else 0f }.zIndex(if (offsetY != 0f) 1f else 0f)) {
        Surface(color = bgColor, modifier = Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .combinedClickable(onClick = onClick, onLongClick = { if (isEditMode) onLongPress(node) })
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        node.title,
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Medium,
                        color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                    )
                    if (node.subtitle.isNotBlank() && !isEditMode) {
                        Spacer(Modifier.height(3.dp))
                        Text(
                            node.subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                if (!isEditMode) {
                    Text("›", fontSize = 24.sp, color = MaterialTheme.colorScheme.outline, modifier = Modifier.padding(start = 12.dp))
                }
                if (isEditMode) {
                    Text(if (node.isMarked) "★" else "☆", fontSize = 18.sp, modifier = Modifier.clickable { onMark(node) }.padding(horizontal = 8.dp))

                    Text("≡", fontSize = 22.sp, color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.outline, modifier = Modifier.padding(horizontal = 12.dp).pointerInput(Unit) {
                        detectDragGestures(
                            onDragEnd = { val rowsMoved = (offsetY / rowHeightPx).roundToInt(); val targetIndex = (index + rowsMoved).coerceIn(0, totalItems - 1); if (targetIndex != index) onMove(index, targetIndex); offsetY = 0f },
                            onDragCancel = { offsetY = 0f }, onDrag = { change, dragAmount -> change.consume(); offsetY += dragAmount.y }
                        )
                    })
                }
            }
        }
        Divider(color = MaterialTheme.colorScheme.surfaceVariant)
    }
}

fun countNodes(nodes: List<Node>): Int {
    var count = nodes.size
    nodes.forEach { count += countNodes(it.nodes) }
    return count
}
