package com.knowledgelibrary

import android.os.Bundle
import android.content.Intent
import android.content.ActivityNotFoundException
import android.graphics.BitmapFactory
import android.provider.OpenableColumns
import android.webkit.MimeTypeMap
import java.io.File
import java.io.FileOutputStream
import androidx.core.content.FileProvider
import java.io.BufferedInputStream
import java.io.ByteArrayOutputStream
import java.util.zip.ZipEntry
import java.util.zip.ZipInputStream
import java.util.zip.ZipOutputStream
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.RectangleShape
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

data class ContentFile(
    val id: String = UUID.randomUUID().toString(),
    val fileName: String,
    val displayName: String,
    val mimeType: String = "application/octet-stream",
    val sizeBytes: Long = 0L
) {
    fun toJson(): JSONObject = JSONObject()
        .put("id", id)
        .put("fileName", fileName)
        .put("displayName", displayName)
        .put("mimeType", mimeType)
        .put("sizeBytes", sizeBytes)

    companion object {
        fun fromJson(obj: JSONObject) = ContentFile(
            id = obj.optString("id", UUID.randomUUID().toString()),
            fileName = obj.optString("fileName", "").let { name ->
                if (name.isNotBlank() && name == File(name).name &&
                    !name.contains("..") && name.matches(Regex("[A-Za-z0-9._-]+"))
                ) name else ""
            },
            displayName = obj.optString("displayName", "File"),
            mimeType = obj.optString("mimeType", "application/octet-stream"),
            sizeBytes = obj.optLong("sizeBytes", 0L).coerceAtLeast(0L)
        )
    }
}

data class ContentImage(
    val id: String = UUID.randomUUID().toString(),
    val fileName: String,
    val displayName: String,
    val mimeType: String = "image/jpeg"
) {
    fun toJson(): JSONObject = JSONObject()
        .put("id", id)
        .put("fileName", fileName)
        .put("displayName", displayName)
        .put("mimeType", mimeType)

    companion object {
        fun fromJson(obj: JSONObject) = ContentImage(
            id = obj.optString("id", UUID.randomUUID().toString()),
            fileName = obj.optString("fileName", "").let { name ->
                if (name.isNotBlank() && name == File(name).name &&
                    !name.contains("..") && name.matches(Regex("[A-Za-z0-9._-]+"))
                ) name else ""
            },
            displayName = obj.optString("displayName", "Image"),
            mimeType = obj.optString("mimeType", "image/jpeg")
        )
    }
}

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

data class InlineMathBlock(val start: Int, val end: Int, val formula: String)

fun parseDisplayMathBlocks(text: String): List<MathDisplayBlock> {
    val blocks = mutableListOf<MathDisplayBlock>()
    var searchFrom = 0
    while (searchFrom < text.length) {
        val open = text.indexOf("$$", searchFrom)
        if (open < 0) break
        val lineStart = text.lastIndexOf('\n', (open - 1).coerceAtLeast(0)) + 1
        if (text.substring(lineStart, open).isNotBlank()) {
            searchFrom = open + 2
            continue
        }
        val close = text.indexOf("$$", open + 2)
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
        val open = text.indexOf('$', cursor)
        if (open < 0 || open >= limit) break
        if (open + 1 < limit && text[open + 1] == '$') {
            cursor = open + 2
            continue
        }
        if (open > 0 && text[open - 1] == '\\') {
            cursor = open + 1
            continue
        }
        val close = text.indexOf('$', open + 1)
        if (close < 0 || close >= limit || (close + 1 < limit && text[close + 1] == '$')) {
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
        "(" + it.groupValues[1] + ")⁄(" + it.groupValues[2] + ")"
    }
    result = result.replace(Regex("""\\sqrt(?:\[(\d+)\])?\{([^{}]*)\}""")) {
        val index = it.groupValues[1]
        (if (index.isBlank()) "√" else "root[$index]") + "(" + it.groupValues[2] + ")"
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
    result = result.replace(Regex("""_([ijnx])""")) {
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

fun buildReadableProse(
    content: String,
    linkedContent: AnnotatedString,
    start: Int,
    end: Int
): AnnotatedString = buildAnnotatedString {
    val inlineMath = parseInlineMathBlocks(content, start, end)
    var cursor = start
    inlineMath.forEach { formula ->
        if (formula.start > cursor) append(linkedContent.subSequence(cursor, formula.start))
        append(toReadableMath(formula.formula))
        cursor = formula.end
    }
    if (cursor < end) append(linkedContent.subSequence(cursor, end))
}

@Composable
fun RichContentRenderer(
    content: String,
    links: List<ContentLink>,
    formats: List<ContentFormatRange>,
    onOpenItem: (String) -> Unit,
    onPlainTextClick: (() -> Unit)? = null
) {
    val linkedContent = buildLinkedContent(content, links, formats)
    val tables = parseMarkdownTables(content)
    val mathBlocks = parseDisplayMathBlocks(content)
    val displayBlocks = (
        tables.map { RichDisplayBlock(it.start, it.end, tableRows = it.rows) } +
            mathBlocks.map { RichDisplayBlock(it.start, it.end, formula = it.formula) }
    ).sortedBy { it.start }

    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        var contentCursor = 0

        displayBlocks.forEach { block ->
            if (block.start > contentCursor) {
                val segment = buildReadableProse(content, linkedContent, contentCursor, block.start)
                ClickableText(
                    text = segment,
                    style = MaterialTheme.typography.bodyLarge.copy(
                        lineHeight = 25.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    ),
                    onClick = { offset ->
                        val annotation = segment.getStringAnnotations("linked-item", offset, offset).firstOrNull()
                        if (annotation != null) onOpenItem(annotation.item)
                        else onPlainTextClick?.invoke()
                    }
                )
            }

            if (block.tableRows != null) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .clickable(enabled = onPlainTextClick != null) { onPlainTextClick?.invoke() }
                        .padding(vertical = 8.dp)
                ) {
                    val columnCount = (block.tableRows.maxOfOrNull { it.size } ?: 1).coerceAtLeast(1)
                    block.tableRows.forEachIndexed { rowIndex, row ->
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
            } else if (block.formula != null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState())
                        .clickable(enabled = onPlainTextClick != null) { onPlainTextClick?.invoke() }
                        .padding(vertical = 10.dp)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f))
                        .padding(horizontal = 18.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        toReadableMath(block.formula),
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = androidx.compose.ui.text.font.FontFamily.Serif
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            contentCursor = block.end
        }

        if (contentCursor < content.length) {
            val segment = buildReadableProse(content, linkedContent, contentCursor, content.length)
            ClickableText(
                text = segment,
                style = MaterialTheme.typography.bodyLarge.copy(
                    lineHeight = 25.sp,
                    color = MaterialTheme.colorScheme.onSurface
                ),
                onClick = { offset ->
                    val annotation = segment.getStringAnnotations("linked-item", offset, offset).firstOrNull()
                    if (annotation != null) onOpenItem(annotation.item)
                    else onPlainTextClick?.invoke()
                }
            )
        }
    }
}


fun readZipEntryLimited(input: ZipInputStream, maxBytes: Int): ByteArray {
    val output = ByteArrayOutputStream()
    val buffer = ByteArray(8192)
    while (true) {
        val count = input.read(buffer)
        if (count < 0) break
        if (output.size() + count > maxBytes) {
            throw IllegalArgumentException("Backup contains a file that is too large")
        }
        output.write(buffer, 0, count)
    }
    return output.toByteArray()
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
    var lastOpenedAt: Long = 0L,
    var lastEditedAt: Long = 0L,
    var subtitle: String = "",
    var content: String = "",
    var customFields: MutableMap<String, String> = mutableMapOf(),
    var contentLinks: MutableList<ContentLink> = mutableListOf(),
    var contentFormats: MutableList<ContentFormatRange> = mutableListOf(),
    var contentImages: MutableList<ContentImage> = mutableListOf(),
    var contentFiles: MutableList<ContentFile> = mutableListOf(),
    var tags: MutableList<String> = mutableListOf(),
    var isArchived: Boolean = false,
    var isDeleted: Boolean = false,
    var deletedAt: Long = 0L
) {
    fun toJson(): JSONObject {
        val obj = JSONObject()
            .put("id", id)
            .put("title", title)
            .put("isMarked", isMarked)
            .put("lastOpenedAt", lastOpenedAt)
            .put("lastEditedAt", lastEditedAt)
            .put("subtitle", subtitle)
            .put("content", content)
            .put("isArchived", isArchived)
            .put("isDeleted", isDeleted)
            .put("deletedAt", deletedAt)
        val arr = JSONArray()
        nodes.forEach { arr.put(it.toJson()) }
        val fields = JSONObject()
        customFields.forEach { (key, value) -> fields.put(key, value) }
        val links = JSONArray()
        contentLinks.forEach { links.put(it.toJson()) }
        val formats = JSONArray()
        contentFormats.forEach { formats.put(it.toJson()) }
        val images = JSONArray()
        contentImages.forEach { images.put(it.toJson()) }
        val files = JSONArray()
        contentFiles.forEach { files.put(it.toJson()) }
        val tagsArray = JSONArray()
        tags.forEach { tagsArray.put(it) }
        return obj.put("nodes", arr).put("customFields", fields)
            .put("contentLinks", links).put("contentFormats", formats)
            .put("contentImages", images).put("contentFiles", files)
            .put("tags", tagsArray)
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
            val imageArray = obj.optJSONArray("contentImages") ?: JSONArray()
            val contentImages = (0 until imageArray.length()).mapNotNull { index ->
                runCatching { ContentImage.fromJson(imageArray.getJSONObject(index)) }.getOrNull()
            }.filter { it.fileName.isNotBlank() }.toMutableList()
            val fileArray = obj.optJSONArray("contentFiles") ?: JSONArray()
            val contentFiles = (0 until fileArray.length()).mapNotNull { index ->
                runCatching { ContentFile.fromJson(fileArray.getJSONObject(index)) }.getOrNull()
            }.filter { it.fileName.isNotBlank() }.toMutableList()
            val tagArray = obj.optJSONArray("tags") ?: JSONArray()
            val tags = (0 until tagArray.length()).map { index ->
                tagArray.optString(index).trim().removePrefix("#").trim()
            }.filter { it.isNotBlank() }.distinctBy { it.lowercase() }.toMutableList()
            return Node(
                id = obj.optString("id", UUID.randomUUID().toString()),
                title = obj.optString("title", "Untitled"),
                nodes = childNodes,
                isMarked = obj.optBoolean("isMarked", false),
                lastOpenedAt = obj.optLong("lastOpenedAt", 0L),
                lastEditedAt = obj.optLong("lastEditedAt", 0L),
                subtitle = obj.optString("subtitle", ""),
                content = obj.optString("content", ""),
                customFields = fields,
                contentLinks = contentLinks,
                contentFormats = contentFormats,
                contentImages = contentImages,
                contentFiles = contentFiles,
                tags = tags,
                isArchived = obj.optBoolean("isArchived", false),
                isDeleted = obj.optBoolean("isDeleted", false),
                deletedAt = obj.optLong("deletedAt", 0L)
            )
        }
    }
}

data class LibraryPackage(
    var id: String = UUID.randomUUID().toString(),
    var title: String = "",
    var isMarked: Boolean = false,
    var lastOpenedAt: Long = 0L,
    var lastEditedAt: Long = 0L,
    var nodes: MutableList<Node> = mutableListOf(),
    var subtitle: String = "",
    var content: String = "",
    var customFields: MutableMap<String, String> = mutableMapOf(),
    var contentLinks: MutableList<ContentLink> = mutableListOf(),
    var contentFormats: MutableList<ContentFormatRange> = mutableListOf(),
    var contentImages: MutableList<ContentImage> = mutableListOf(),
    var contentFiles: MutableList<ContentFile> = mutableListOf(),
    var tags: MutableList<String> = mutableListOf(),
    var isArchived: Boolean = false,
    var isDeleted: Boolean = false,
    var deletedAt: Long = 0L
) {
    fun toJson(): JSONObject {
        val obj = JSONObject()
            .put("id", id)
            .put("title", title)
            .put("isMarked", isMarked)
            .put("lastOpenedAt", lastOpenedAt)
            .put("lastEditedAt", lastEditedAt)
            .put("subtitle", subtitle)
            .put("content", content)
            .put("isArchived", isArchived)
            .put("isDeleted", isDeleted)
            .put("deletedAt", deletedAt)
        val arr = JSONArray()
        nodes.forEach { arr.put(it.toJson()) }
        val fields = JSONObject()
        customFields.forEach { (key, value) -> fields.put(key, value) }
        val links = JSONArray()
        contentLinks.forEach { links.put(it.toJson()) }
        val formats = JSONArray()
        contentFormats.forEach { formats.put(it.toJson()) }
        val images = JSONArray()
        contentImages.forEach { images.put(it.toJson()) }
        val files = JSONArray()
        contentFiles.forEach { files.put(it.toJson()) }
        val tagsArray = JSONArray()
        tags.forEach { tagsArray.put(it) }
        return obj.put("nodes", arr).put("customFields", fields)
            .put("contentLinks", links).put("contentFormats", formats)
            .put("contentImages", images).put("contentFiles", files)
            .put("tags", tagsArray)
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
            val imageArray = obj.optJSONArray("contentImages") ?: JSONArray()
            val contentImages = (0 until imageArray.length()).mapNotNull { index ->
                runCatching { ContentImage.fromJson(imageArray.getJSONObject(index)) }.getOrNull()
            }.filter { it.fileName.isNotBlank() }.toMutableList()
            val fileArray = obj.optJSONArray("contentFiles") ?: JSONArray()
            val contentFiles = (0 until fileArray.length()).mapNotNull { index ->
                runCatching { ContentFile.fromJson(fileArray.getJSONObject(index)) }.getOrNull()
            }.filter { it.fileName.isNotBlank() }.toMutableList()
            val tagArray = obj.optJSONArray("tags") ?: JSONArray()
            val tags = (0 until tagArray.length()).map { index ->
                tagArray.optString(index).trim().removePrefix("#").trim()
            }.filter { it.isNotBlank() }.distinctBy { it.lowercase() }.toMutableList()
            return LibraryPackage(
                id = obj.optString("id", UUID.randomUUID().toString()),
                title = obj.optString("title", "Untitled Item"),
                isMarked = obj.optBoolean("isMarked", false),
                lastOpenedAt = obj.optLong("lastOpenedAt", 0L),
                lastEditedAt = obj.optLong("lastEditedAt", 0L),
                nodes = nodes,
                subtitle = obj.optString("subtitle", ""),
                content = obj.optString("content", ""),
                customFields = fields,
                contentLinks = contentLinks,
                contentFormats = contentFormats,
                contentImages = contentImages,
                contentFiles = contentFiles,
                tags = tags,
                isArchived = obj.optBoolean("isArchived", false),
                isDeleted = obj.optBoolean("isDeleted", false),
                deletedAt = obj.optLong("deletedAt", 0L)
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

data class LinkIntegrityReport(
    val brokenContentLinkIds: Set<String> = emptySet(),
    val brokenRelationshipIds: Set<String> = emptySet(),
    val affectedItemTitles: List<String> = emptyList()
) {
    val hasIssues: Boolean
        get() = brokenContentLinkIds.isNotEmpty() || brokenRelationshipIds.isNotEmpty()
}

fun inspectLinkIntegrity(
    packages: List<LibraryPackage>,
    relationships: List<ItemRelationship>
): LinkIntegrityReport {
    val knownItemIds = linkedSetOf<String>()
    fun collectNodeIds(node: Node) {
        knownItemIds.add(node.id)
        node.nodes.forEach { collectNodeIds(it) }
    }
    packages.forEach { pkg ->
        knownItemIds.add(pkg.id)
        pkg.nodes.forEach { collectNodeIds(it) }
    }

    val brokenLinkIds = linkedSetOf<String>()
    val affectedTitles = linkedSetOf<String>()
    fun inspectContentLinks(title: String, content: String, links: List<ContentLink>) {
        links.forEach { link ->
            val missingTarget = link.targetItemId !in knownItemIds
            val missingPhrase = findPhraseOccurrence(content, link.phrase, link.occurrence) < 0
            if (missingTarget || missingPhrase) {
                brokenLinkIds.add(link.id)
                affectedTitles.add(title.ifBlank { "Untitled item" })
            }
        }
    }
    fun inspectNodes(nodes: List<Node>) {
        nodes.forEach { node ->
            inspectContentLinks(node.title, node.content, node.contentLinks)
            inspectNodes(node.nodes)
        }
    }
    packages.forEach { pkg ->
        inspectContentLinks(pkg.title, pkg.content, pkg.contentLinks)
        inspectNodes(pkg.nodes)
    }

    val brokenRelationshipIds = relationships.filter {
        it.sourceItemId !in knownItemIds || it.targetItemId !in knownItemIds
    }.map { it.id }.toSet()

    return LinkIntegrityReport(
        brokenContentLinkIds = brokenLinkIds,
        brokenRelationshipIds = brokenRelationshipIds,
        affectedItemTitles = affectedTitles.take(8)
    )
}

data class ItemReference(
    val id: String,
    val title: String,
    val packageId: String,
    val nodePathIds: List<String>,
    val breadcrumb: String
)

data class ItemTemplate(
    val id: String = UUID.randomUUID().toString(),
    var name: String,
    var templateJson: String
) {
    fun toJson(): JSONObject = JSONObject()
        .put("id", id)
        .put("name", name)
        .put("templateJson", templateJson)

    companion object {
        fun fromJson(obj: JSONObject) = ItemTemplate(
            id = obj.optString("id", UUID.randomUUID().toString()),
            name = obj.optString("name", "Template"),
            templateJson = obj.optString("templateJson", "")
        )
    }
}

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
    val itemId: String,
    val title: String,
    val pkg: LibraryPackage,
    val ancestorIds: List<String>,
    val pathNames: List<String>,
    val isStarred: Boolean = false,
    val lastOpenedAt: Long = 0L,
    val lastEditedAt: Long = 0L
)

data class UpdatedItemResult(
    val reference: ItemReference,
    val lastEditedAt: Long
)

data class BacklinkResult(
    val reference: ItemReference,
    val phrases: List<String>
)

data class RecentItemResult(
    val reference: ItemReference,
    val lastOpenedAt: Long
)


data class KnowledgeOutlineImportPreview(
    val item: LibraryPackage,
    val nodeCount: Int,
    val hierarchyLevels: Int,
    val ignoredLines: Int,
    val adjustedLevels: Int
)

fun parseKnowledgeOutline(rawText: String): KnowledgeOutlineImportPreview {
    require(rawText.isNotBlank()) { "Paste the AI-generated outline first." }
    val lines = rawText.removePrefix("\uFEFF").replace("\r\n", "\n").replace("\r", "\n").lines()

    fun clean(raw: String): String {
        var value = raw.trim().replace(Regex("^#{1,6}\\s+"), "").replace(Regex("^>+\\s*"), "")
        val match = Regex("^(\\d+(?:\\.\\d+)*[.)]?|[A-Za-z][.)])\\s+(.+)$").find(value)
        if (match != null) value = match.groupValues[2]
        return value.removeSurrounding("**").removeSurrounding("__").trim()
    }

    fun isNotice(raw: String): Boolean {
        val value = raw.trim().lowercase()
        return value.startsWith("here is the outline") || value.startsWith("here's the outline") ||
            value.startsWith("below is the outline") || value.startsWith("outline:") ||
            value.startsWith("part ") || value.startsWith("continuation") ||
            value.startsWith("next part:") || value.startsWith("the outline is complete") ||
            value == "continue"
    }

    val rootLine = lines.firstOrNull {
        it.trim().isNotEmpty() && !it.trim().startsWith("\u0060\u0060\u0060") &&
            !it.trim().startsWith("---") && !isNotice(it)
    } ?: throw IllegalArgumentException("The root topic was not found. Start with the topic name.")
    val rootTitle = clean(rootLine)
    require(rootTitle.isNotBlank()) { "The root topic is empty." }
    val rootIndex = lines.indexOf(rootLine)

    val numberPattern = Regex("^(\\d+(?:\\.\\d+)*[.)]?|[A-Za-z][.)])\\s+(.+)$")
    val headingPattern = Regex("^(#{1,6})\\s+(.+)$")
    val bulletPattern = Regex("^[-*+]\\s+(.+)$")
    data class Entry(val indent: Int, val title: String, val pathDepth: Int, val headingDepth: Int)
    val entries = mutableListOf<Entry>()
    var ignored = 0

    for (index in rootIndex + 1 until lines.size) {
        val line = lines[index].replace("\t", "    ").trimEnd()
        val trimmed = line.trim()
        if (trimmed.isBlank() || trimmed.startsWith("\u0060\u0060\u0060") ||
            trimmed.startsWith("---") || isNotice(trimmed)
        ) continue
        val indent = line.takeWhile { it == ' ' }.length
        var body = line.drop(indent).trim()
        while (body.startsWith(">")) body = body.removePrefix(">").trimStart()
        val bullet = bulletPattern.find(body)
        if (bullet != null) body = bullet.groupValues[1].trimStart()

        val heading = headingPattern.find(body)
        if (heading != null) {
            val title = clean(heading.groupValues[2])
            if (title.isNotBlank()) entries.add(Entry(indent, title, 0, (heading.groupValues[1].length - 2).coerceAtLeast(0)))
            continue
        }
        val number = numberPattern.find(body)
        if (number != null) {
            val path = number.groupValues[1].trimEnd('.', ')')
            val title = clean(number.groupValues[2])
            if (title.isNotBlank()) entries.add(Entry(indent, title, path.split(".").size - 1, 0))
            continue
        }
        if (bullet != null) {
            val title = clean(body)
            if (title.isNotBlank()) entries.add(Entry(indent, title, 0, 0))
            continue
        }
        ignored++
    }

    require(entries.isNotEmpty()) { "No hierarchy items were detected. Paste the numbered items below the root topic." }
    val levels = entries.map { it.indent }.distinct().sorted()
    val step = levels.zipWithNext().map { it.second - it.first }.filter { it > 0 }.minOrNull() ?: 4
    val base = levels.firstOrNull() ?: 0
    val time = System.currentTimeMillis()
    val item = LibraryPackage(title = rootTitle, lastEditedAt = time)
    val stack = mutableListOf<Pair<Int, Node>>()
    var adjusted = 0

    entries.forEach { entry ->
        val byIndent = ((entry.indent - base).coerceAtLeast(0) / step).coerceAtLeast(0)
        var depth = maxOf(byIndent, entry.pathDepth, entry.headingDepth)
        val maximum = (stack.lastOrNull()?.first ?: -1) + 1
        if (depth > maximum) {
            depth = maximum.coerceAtLeast(0)
            adjusted++
        }
        while (stack.isNotEmpty() && stack.last().first >= depth) stack.removeAt(stack.lastIndex)
        val node = Node(title = entry.title, lastEditedAt = time)
        val parent = stack.lastOrNull()?.takeIf { it.first == depth - 1 }?.second
        if (parent == null) {
            if (depth > 0) adjusted++
            item.nodes.add(node)
            depth = 0
        } else {
            parent.nodes.add(node)
        }
        stack.add(depth to node)
    }

    var count = 0
    var maximumLevel = 0
    fun countNodes(nodes: List<Node>, depth: Int) {
        nodes.forEach {
            count++
            maximumLevel = maxOf(maximumLevel, depth)
            countNodes(it.nodes, depth + 1)
        }
    }
    countNodes(item.nodes, 1)
    return KnowledgeOutlineImportPreview(item, count, maximumLevel, ignored, adjusted)
}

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
    var showWorkspaceOverview by remember { mutableStateOf(false) }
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
    var itemTemplates by remember { mutableStateOf<List<ItemTemplate>>(emptyList()) }
    var showSaveTemplateDialog by remember { mutableStateOf(false) }
    var saveTemplateName by remember { mutableStateOf("") }
    var showTemplatePickerDialog by remember { mutableStateOf(false) }
    var showTemplateManagerDialog by remember { mutableStateOf(false) }
    var showLinkIntegrityDialog by remember { mutableStateOf(false) }
    var showTemplateRenameDialog by remember { mutableStateOf(false) }
    var templateRenameTargetId by remember { mutableStateOf<String?>(null) }
    var templateRenameDraft by remember { mutableStateOf("") }
    var showTemplateDeleteDialog by remember { mutableStateOf(false) }
    var templateDeleteTargetId by remember { mutableStateOf<String?>(null) }
    var showApplyTemplateDialog by remember { mutableStateOf(false) }
    var pendingTemplateId by remember { mutableStateOf<String?>(null) }
    var newTemplateItemTitle by remember { mutableStateOf("") }
    var templateTargetIsRoot by remember { mutableStateOf(false) }
    var templateTargetPackageId by remember { mutableStateOf<String?>(null) }
    var templateTargetParentNodeId by remember { mutableStateOf<String?>(null) }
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
    var pendingSingleItemExport by remember { mutableStateOf<LibraryPackage?>(null) }
    var pendingSingleItemExportRelationships by remember { mutableStateOf<List<ItemRelationship>>(emptyList()) }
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
            if (pkg.isDeleted) return@forEach
            refs.add(ItemReference(pkg.id, pkg.title, pkg.id, emptyList(), pkg.title))
            fun addNested(nodes: List<Node>, parentPath: List<String>, parentNames: List<String>) {
                nodes.forEach { node ->
                    if (node.isDeleted) return@forEach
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
    var showStarredOnly by remember { mutableStateOf(false) }
    var showRecentOnly by remember { mutableStateOf(false) }
    var showRecentlyEditedOnly by remember { mutableStateOf(false) }
    var showArchivedOnly by remember { mutableStateOf(false) }
    var showTrashOnly by remember { mutableStateOf(false) }
    var trashDeleteTargetId by remember { mutableStateOf<String?>(null) }
    var showEmptyTrashDialog by remember { mutableStateOf(false) }
    var selectedTagFilter by remember { mutableStateOf<String?>(null) }
    var showTagBrowserDialog by remember { mutableStateOf(false) }
    var showTagManagerDialog by remember { mutableStateOf(false) }
    var showTagRenameDialog by remember { mutableStateOf(false) }
    var tagRenameTarget by remember { mutableStateOf<String?>(null) }
    var tagRenameDraft by remember { mutableStateOf("") }
    var showTagDeleteDialog by remember { mutableStateOf(false) }
    var tagDeleteTarget by remember { mutableStateOf<String?>(null) }
    var searchFilterPkgId by remember { mutableStateOf<String?>(null) }
    var showFilterDialog by remember { mutableStateOf(false) }
    var filterSearchQuery by remember { mutableStateOf("") }

    val recentResults = remember(refreshCounter, packages, itemReferences) {
        val results = mutableListOf<RecentItemResult>()
        packages.forEach { pkg ->
            if (pkg.isArchived || pkg.isDeleted) return@forEach
            if (pkg.lastOpenedAt > 0L) {
                results.add(
                    RecentItemResult(
                        ItemReference(pkg.id, pkg.title, pkg.id, emptyList(), pkg.title),
                        pkg.lastOpenedAt
                    )
                )
            }
            fun traverse(nodes: List<Node>, ancestors: List<String>, parentNames: List<String>) {
                nodes.forEach { node ->
                    if (node.isArchived || node.isDeleted) return@forEach
                    if (node.lastOpenedAt > 0L) {
                        val names = parentNames + node.title
                        results.add(
                            RecentItemResult(
                                ItemReference(
                                    node.id,
                                    node.title,
                                    pkg.id,
                                    ancestors + node.id,
                                    names.joinToString(" / ")
                                ),
                                node.lastOpenedAt
                            )
                        )
                    }
                    traverse(node.nodes, ancestors + node.id, parentNames + node.title)
                }
            }
            traverse(pkg.nodes, emptyList(), listOf(pkg.title))
        }
        results.sortedByDescending { it.lastOpenedAt }.take(40)
    }
    
    val recentlyEditedResults = remember(refreshCounter, packages, itemReferences) {
        val results = mutableListOf<UpdatedItemResult>()
        packages.forEach { pkg ->
            if (pkg.isArchived || pkg.isDeleted) return@forEach
            if (pkg.lastEditedAt > 0L) {
                results.add(
                    UpdatedItemResult(
                        ItemReference(pkg.id, pkg.title, pkg.id, emptyList(), pkg.title),
                        pkg.lastEditedAt
                    )
                )
            }
            fun traverse(nodes: List<Node>, ancestors: List<String>, parentNames: List<String>) {
                nodes.forEach { node ->
                    if (node.isArchived || node.isDeleted) return@forEach
                    if (node.lastEditedAt > 0L) {
                        results.add(
                            UpdatedItemResult(
                                ItemReference(
                                    node.id,
                                    node.title,
                                    pkg.id,
                                    ancestors + node.id,
                                    (parentNames + node.title).joinToString(" / ")
                                ),
                                node.lastEditedAt
                            )
                        )
                    }
                    traverse(node.nodes, ancestors + node.id, parentNames + node.title)
                }
            }
            traverse(pkg.nodes, emptyList(), listOf(pkg.title))
        }
        results.sortedByDescending { it.lastEditedAt }.take(40)
    }

    var selectionMode by remember { mutableStateOf(false) }
    var selectedNodeIds by remember { mutableStateOf(setOf<String>()) }
    
    var showTransferDialog by remember { mutableStateOf(false) }
    var transferTargetPkgId by remember { mutableStateOf<String?>(null) }
    var transferNodePathIds by remember { mutableStateOf<List<String>>(emptyList()) }
    var transferSearchQuery by remember { mutableStateOf("") }

    var showAddCollectionDialog by remember { mutableStateOf(false) }
    var newCollectionTitle by remember { mutableStateOf("") }
    var showHomeActionsMenu by remember { mutableStateOf(false) }
    var showHomeSortMenu by remember { mutableStateOf(false) }
    var homeSortOrder by remember { mutableStateOf(prefs.getString("home_sort_order", "custom") ?: "custom") }
    var showAddNodeDialog by remember { mutableStateOf(false) }
    var newNodeTitle by remember { mutableStateOf("") }
    var showRenameDialog by remember { mutableStateOf(false) }
    var renameText by remember { mutableStateOf("") }
    var renameTargetId by remember { mutableStateOf<String?>(null) }
    var isRenamingCollection by remember { mutableStateOf(false) }
    var showPasteDialog by remember { mutableStateOf(false) }
    var pasteText by remember { mutableStateOf("") }
    var showAiImportDialog by remember { mutableStateOf(false) }
    var aiImportTopic by remember { mutableStateOf("") }
    var aiImportResponse by remember { mutableStateOf("") }
    val aiImportPreviewResult = remember(aiImportResponse) {
        if (aiImportResponse.isBlank()) null else runCatching { parseKnowledgeOutline(aiImportResponse) }
    }

    val starredResults = remember(packages, searchFilterPkgId) {
        val results = mutableListOf<SearchResult>()
        packages.forEach { pkg ->
            if (pkg.isArchived || pkg.isDeleted) return@forEach
            if (pkg.isMarked && (searchFilterPkgId == null || pkg.id == searchFilterPkgId)) {
                results.add(
                    SearchResult(
                        itemId = pkg.id,
                        title = pkg.title,
                        pkg = pkg,
                        ancestorIds = emptyList(),
                        pathNames = listOf(pkg.title),
                        isStarred = true
                    )
                )
            }
            fun traverse(nodes: List<Node>, ancestors: List<String>, parentNames: List<String>) {
                nodes.forEach { node ->
                    if (node.isArchived || node.isDeleted) return@forEach
                    if (node.isMarked && (searchFilterPkgId == null || pkg.id == searchFilterPkgId)) {
                        results.add(
                            SearchResult(
                                itemId = node.id,
                                title = node.title,
                                pkg = pkg,
                                ancestorIds = ancestors,
                                pathNames = parentNames,
                                isStarred = true
                            )
                        )
                    }
                    traverse(node.nodes, ancestors + node.id, parentNames + node.title)
                }
            }
            traverse(pkg.nodes, emptyList(), listOf(pkg.title))
        }
        results
    }

    val tagCounts = remember(packages) {
        val counts = linkedMapOf<String, Int>()
        fun countTags(itemTags: List<String>) {
            itemTags.map { it.trim().removePrefix("#").trim() }
                .filter { it.isNotBlank() }
                .distinctBy { it.lowercase() }
                .forEach { tag ->
                    val canonical = counts.keys.firstOrNull { it.equals(tag, ignoreCase = true) } ?: tag
                    counts[canonical] = (counts[canonical] ?: 0) + 1
                }
        }
        packages.forEach { pkg ->
            if (pkg.isArchived || pkg.isDeleted) return@forEach
            countTags(pkg.tags)
            fun traverse(nodes: List<Node>) {
                nodes.forEach { node ->
                    if (node.isArchived || node.isDeleted) return@forEach
                    countTags(node.tags)
                    traverse(node.nodes)
                }
            }
            traverse(pkg.nodes)
        }
        counts.entries.sortedBy { it.key.lowercase() }.map { it.key to it.value }
    }

    val allTagCounts = remember(packages) {
        val counts = linkedMapOf<String, Int>()
        fun countTags(itemTags: List<String>) {
            itemTags.map { it.trim().removePrefix("#").trim() }
                .filter { it.isNotBlank() }
                .distinctBy { it.lowercase() }
                .forEach { tag ->
                    val canonical = counts.keys.firstOrNull { it.equals(tag, ignoreCase = true) } ?: tag
                    counts[canonical] = (counts[canonical] ?: 0) + 1
                }
        }
        packages.forEach { pkg ->
            countTags(pkg.tags)
            fun traverse(nodes: List<Node>) {
                nodes.forEach { node ->
                    countTags(node.tags)
                    traverse(node.nodes)
                }
            }
            traverse(pkg.nodes)
        }
        counts.entries.sortedBy { it.key.lowercase() }.map { it.key to it.value }
    }

    val taggedResults = remember(packages, selectedTagFilter) {
        val selectedTag = selectedTagFilter
        if (selectedTag.isNullOrBlank()) emptyList()
        else {
            val results = mutableListOf<SearchResult>()
            packages.forEach { pkg ->
                if (pkg.isArchived || pkg.isDeleted) return@forEach
                if (pkg.tags.any { it.equals(selectedTag, ignoreCase = true) }) {
                    results.add(
                        SearchResult(
                            itemId = pkg.id,
                            title = pkg.title,
                            pkg = pkg,
                            ancestorIds = emptyList(),
                            pathNames = listOf(pkg.title),
                            isStarred = pkg.isMarked,
                            lastOpenedAt = pkg.lastOpenedAt,
                            lastEditedAt = pkg.lastEditedAt
                        )
                    )
                }
                fun traverse(nodes: List<Node>, ancestors: List<String>, parentNames: List<String>) {
                    nodes.forEach { node ->
                        if (node.isArchived || node.isDeleted) return@forEach
                        if (node.tags.any { it.equals(selectedTag, ignoreCase = true) }) {
                            results.add(
                                SearchResult(
                                    itemId = node.id,
                                    title = node.title,
                                    pkg = pkg,
                                    ancestorIds = ancestors,
                                    pathNames = parentNames,
                                    isStarred = node.isMarked,
                                    lastOpenedAt = node.lastOpenedAt,
                                    lastEditedAt = node.lastEditedAt
                                )
                            )
                        }
                        traverse(node.nodes, ancestors + node.id, parentNames + node.title)
                    }
                }
                traverse(pkg.nodes, emptyList(), listOf(pkg.title))
            }
            results
        }
    }

    val archivedResults = remember(packages) {
        val results = mutableListOf<SearchResult>()
        packages.forEach { pkg ->
            if (pkg.isDeleted) return@forEach
            if (pkg.isArchived) {
                results.add(SearchResult(
                    itemId = pkg.id, title = pkg.title, pkg = pkg,
                    ancestorIds = emptyList(), pathNames = listOf(pkg.title)
                ))
            } else {
                fun traverse(nodes: List<Node>, ancestors: List<String>, parentNames: List<String>) {
                    nodes.forEach { node ->
                        if (node.isDeleted) return@forEach
                        if (node.isArchived) {
                            results.add(SearchResult(
                                itemId = node.id, title = node.title, pkg = pkg,
                                ancestorIds = ancestors, pathNames = parentNames
                            ))
                        } else {
                            traverse(node.nodes, ancestors + node.id, parentNames + node.title)
                        }
                    }
                }
                traverse(pkg.nodes, emptyList(), listOf(pkg.title))
            }
        }
        results
    }

    val deletedResults = remember(packages) {
        val results = mutableListOf<SearchResult>()
        packages.forEach { pkg ->
            if (pkg.isDeleted) {
                results.add(SearchResult(itemId = pkg.id, title = pkg.title, pkg = pkg, ancestorIds = emptyList(), pathNames = listOf(pkg.title)))
            } else {
                fun traverse(nodes: List<Node>, ancestors: List<String>, parentNames: List<String>) {
                    nodes.forEach { node ->
                        if (node.isDeleted) {
                            results.add(SearchResult(itemId = node.id, title = node.title, pkg = pkg, ancestorIds = ancestors, pathNames = parentNames))
                        } else if (!node.isArchived) {
                            traverse(node.nodes, ancestors + node.id, parentNames + node.title)
                        }
                    }
                }
                if (!pkg.isArchived) traverse(pkg.nodes, emptyList(), listOf(pkg.title))
            }
        }
        results
    }

    val searchResults = remember(searchQuery, packages, refreshCounter, searchScope, searchFilterPkgId, showStarredOnly, showRecentOnly, showRecentlyEditedOnly) {
        if (searchQuery.isBlank()) emptyList()
        else {
            val results = mutableListOf<SearchResult>()

            fun itemMatches(
                title: String,
                subtitle: String,
                content: String,
                fields: Map<String, String>,
                tags: List<String>
            ): Boolean {
                return title.contains(searchQuery, ignoreCase = true) ||
                    subtitle.contains(searchQuery, ignoreCase = true) ||
                    content.contains(searchQuery, ignoreCase = true) ||
                    fields.any { (key, value) ->
                        key.contains(searchQuery, ignoreCase = true) ||
                            value.contains(searchQuery, ignoreCase = true)
                    } || tags.any { it.contains(searchQuery, ignoreCase = true) }
            }

            fun traverse(nodes: List<Node>, pkg: LibraryPackage, ancestors: List<String>, pathNames: List<String>) {
                for (node in nodes) {
                    if (node.isArchived || node.isDeleted) continue
                    if (itemMatches(node.title, node.subtitle, node.content, node.customFields, node.tags)) {
                        results.add(
                            SearchResult(
                                itemId = node.id,
                                title = node.title,
                                pkg = pkg,
                                ancestorIds = ancestors,
                                pathNames = pathNames,
                                isStarred = node.isMarked,
                                lastOpenedAt = node.lastOpenedAt,
                                lastEditedAt = node.lastEditedAt
                            )
                        )
                    }
                    traverse(node.nodes, pkg, ancestors + node.id, pathNames + node.title)
                }
            }

            val packagesToSearch = if (searchFilterPkgId != null) {
                packages.filter { it.id == searchFilterPkgId }
            } else {
                packages
            }

            packagesToSearch.forEach { pkg ->
                if (pkg.isArchived || pkg.isDeleted) return@forEach
                if (itemMatches(pkg.title, pkg.subtitle, pkg.content, pkg.customFields, pkg.tags)) {
                    results.add(
                        SearchResult(
                            itemId = pkg.id,
                            title = pkg.title,
                            pkg = pkg,
                            ancestorIds = emptyList(),
                            pathNames = listOf(pkg.title),
                            isStarred = pkg.isMarked,
                            lastOpenedAt = pkg.lastOpenedAt,
                            lastEditedAt = pkg.lastEditedAt
                        )
                    )
                }
                traverse(pkg.nodes, pkg, emptyList(), listOf(pkg.title))
            }
            when {
                showStarredOnly -> results.filter { it.isStarred }
                showRecentOnly -> results.filter { it.lastOpenedAt > 0L }
                showRecentlyEditedOnly -> results.filter { it.lastEditedAt > 0L }
                else -> results
            }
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
        lastOpenedAt = node.lastOpenedAt,
        lastEditedAt = node.lastEditedAt,
        subtitle = node.subtitle,
        content = node.content,
        customFields = node.customFields.toMutableMap(),
        contentLinks = node.contentLinks.toMutableList(),
        contentFormats = node.contentFormats.toMutableList(),
        contentImages = node.contentImages.toMutableList(),
        contentFiles = node.contentFiles.toMutableList(),
        tags = node.tags.toMutableList(),
        isArchived = node.isArchived,
        isDeleted = node.isDeleted,
        deletedAt = node.deletedAt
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
            contentFormats = pkg.contentFormats.toMutableList(),
            contentImages = pkg.contentImages.toMutableList(),
            contentFiles = pkg.contentFiles.toMutableList(),
            tags = pkg.tags.toMutableList(),
            isArchived = pkg.isArchived,
            isDeleted = pkg.isDeleted,
            deletedAt = pkg.deletedAt,
            isMarked = pkg.isMarked,
            lastOpenedAt = pkg.lastOpenedAt,
            lastEditedAt = pkg.lastEditedAt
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
            val templateArray = JSONArray(prefs.getString("workspace_templates_" + workspaceId, "[]") ?: "[]")
            itemTemplates = (0 until templateArray.length()).mapNotNull { index ->
                runCatching { ItemTemplate.fromJson(templateArray.getJSONObject(index)) }.getOrNull()
            }.filter { it.name.isNotBlank() && it.templateJson.isNotBlank() }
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

    fun saveItemTemplates() {
        val arr = JSONArray()
        itemTemplates.forEach { arr.put(it.toJson()) }
        activeWorkspaceId?.let { id ->
            prefs.edit().putString("workspace_templates_" + id, arr.toString()).apply()
        }
    }

    fun saveData(markAsEdited: Boolean = true) {
        if (markAsEdited) {
            val editedAt = System.currentTimeMillis()
            val currentNode = currentPath.lastOrNull()
            if (currentNode != null) {
                currentNode.lastEditedAt = editedAt
            } else {
                selectedPkg?.lastEditedAt = editedAt
            }
        }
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

    fun normalizeManagedTag(raw: String): String =
        raw.trim().removePrefix("#").trim().replace(Regex("\\s+"), " ").take(40)

    fun renameWorkspaceTag(oldTag: String, rawNewTag: String) {
        val newTag = normalizeManagedTag(rawNewTag)
        if (newTag.isBlank()) return
        var changed = 0
        fun rename(tags: MutableList<String>) {
            val updated = tags.map { tag ->
                if (tag.equals(oldTag, ignoreCase = true)) {
                    changed++
                    newTag
                } else tag
            }.distinctBy { it.lowercase() }
            tags.clear()
            tags.addAll(updated)
        }
        packages.forEach { pkg ->
            rename(pkg.tags)
            fun traverse(nodes: List<Node>) {
                nodes.forEach { node ->
                    rename(node.tags)
                    traverse(node.nodes)
                }
            }
            traverse(pkg.nodes)
        }
        if (selectedTagFilter?.equals(oldTag, ignoreCase = true) == true) {
            selectedTagFilter = newTag
        }
        saveData(markAsEdited = false)
        Toast.makeText(
            context,
            if (newTag.equals(oldTag, ignoreCase = true)) "Tag updated on $changed items."
            else "Tag renamed on $changed items. Matching tags were merged.",
            Toast.LENGTH_SHORT
        ).show()
    }

    fun deleteWorkspaceTag(tagToDelete: String) {
        var removed = 0
        fun remove(tags: MutableList<String>) {
            val oldSize = tags.size
            tags.removeAll { it.equals(tagToDelete, ignoreCase = true) }
            removed += oldSize - tags.size
        }
        packages.forEach { pkg ->
            remove(pkg.tags)
            fun traverse(nodes: List<Node>) {
                nodes.forEach { node ->
                    remove(node.tags)
                    traverse(node.nodes)
                }
            }
            traverse(pkg.nodes)
        }
        if (selectedTagFilter?.equals(tagToDelete, ignoreCase = true) == true) {
            selectedTagFilter = null
        }
        saveData(markAsEdited = false)
        Toast.makeText(context, "Removed tag from $removed items.", Toast.LENGTH_SHORT).show()
    }

    fun clearWorkspaceNavigation() {
        selectedPkgId = null
        currentPathIds = emptyList()
        searchQuery = ""
        searchFilterPkgId = null
        showStarredOnly = false
        showRecentOnly = false
        showRecentlyEditedOnly = false
        showArchivedOnly = false
        showTrashOnly = false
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
            .putString("workspace_templates_" + created.id, "[]")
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
            .remove("workspace_templates_" + current.id)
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

    fun buildCurrentTemplatePackage(): LibraryPackage? {
        val owner = selectedPkg ?: return null
        val currentNode = currentPath.lastOrNull()
        val templatePackage = if (currentNode == null) {
            LibraryPackage.fromJson(owner.toJson())
        } else {
            val node = Node.fromJson(currentNode.toJson())
            LibraryPackage(
                id = node.id,
                title = node.title,
                nodes = node.nodes,
                subtitle = node.subtitle,
                content = node.content,
                customFields = node.customFields,
                contentLinks = node.contentLinks,
                contentFormats = node.contentFormats,
                contentImages = node.contentImages,
                contentFiles = node.contentFiles,
                tags = node.tags,
                isArchived = node.isArchived,
                isMarked = node.isMarked,
                lastOpenedAt = node.lastOpenedAt,
                lastEditedAt = node.lastEditedAt
            )
        }

        fun sanitizeNode(node: Node) {
            node.id = UUID.randomUUID().toString()
            node.isMarked = false
            node.isArchived = false
            node.isDeleted = false
            node.deletedAt = 0L
            node.lastOpenedAt = 0L
            node.lastEditedAt = 0L
            node.subtitle = ""
            node.content = ""
            node.customFields = node.customFields.keys.associateWith { "" }.toMutableMap()
            node.contentLinks.clear()
            node.contentFormats.clear()
            node.contentImages.clear()
            node.contentFiles.clear()
            node.nodes.forEach { sanitizeNode(it) }
        }
        templatePackage.id = UUID.randomUUID().toString()
        templatePackage.isMarked = false
        templatePackage.isArchived = false
        templatePackage.isDeleted = false
        templatePackage.deletedAt = 0L
        templatePackage.lastOpenedAt = 0L
        templatePackage.lastEditedAt = 0L
        templatePackage.subtitle = ""
        templatePackage.content = ""
        templatePackage.customFields = templatePackage.customFields.keys.associateWith { "" }.toMutableMap()
        templatePackage.contentLinks.clear()
        templatePackage.contentFormats.clear()
        templatePackage.contentImages.clear()
        templatePackage.contentFiles.clear()
        templatePackage.nodes.forEach { sanitizeNode(it) }
        return templatePackage
    }

    fun saveCurrentItemAsTemplate(name: String) {
        val cleanName = name.trim().take(60)
        if (cleanName.isBlank()) return
        if (itemTemplates.any { it.name.equals(cleanName, ignoreCase = true) }) {
            Toast.makeText(context, "A template with that name already exists.", Toast.LENGTH_LONG).show()
            return
        }
        val templatePackage = buildCurrentTemplatePackage() ?: return
        itemTemplates = itemTemplates + ItemTemplate(
            name = cleanName,
            templateJson = templatePackage.toJson().toString()
        )
        saveItemTemplates()
        showSaveTemplateDialog = false
        saveTemplateName = ""
        Toast.makeText(context, "Template saved.", Toast.LENGTH_SHORT).show()
    }

    fun renameItemTemplate(templateId: String, newName: String) {
        val cleanName = newName.trim().take(60)
        val target = itemTemplates.firstOrNull { it.id == templateId } ?: return
        if (cleanName.isBlank()) return
        if (itemTemplates.any { it.id != templateId && it.name.equals(cleanName, ignoreCase = true) }) {
            Toast.makeText(context, "A template with that name already exists.", Toast.LENGTH_LONG).show()
            return
        }
        target.name = cleanName
        itemTemplates = itemTemplates.toList()
        saveItemTemplates()
        showTemplateRenameDialog = false
        templateRenameTargetId = null
        templateRenameDraft = ""
        showTemplateManagerDialog = true
        Toast.makeText(context, "Template renamed.", Toast.LENGTH_SHORT).show()
    }

    fun deleteItemTemplate(templateId: String) {
        val existed = itemTemplates.any { it.id == templateId }
        if (!existed) return
        itemTemplates = itemTemplates.filterNot { it.id == templateId }
        saveItemTemplates()
        if (pendingTemplateId == templateId) pendingTemplateId = null
        showTemplateDeleteDialog = false
        templateDeleteTargetId = null
        showTemplateManagerDialog = true
        Toast.makeText(context, "Template deleted.", Toast.LENGTH_SHORT).show()
    }

    fun createItemFromTemplate(template: ItemTemplate, title: String) {
        val cleanTitle = title.trim().take(120)
        if (cleanTitle.isBlank()) return
        try {
            val created = LibraryPackage.fromJson(JSONObject(template.templateJson))
            val now = System.currentTimeMillis()
            val newRootId = UUID.randomUUID().toString()
            created.id = newRootId
            created.title = cleanTitle
            created.isMarked = false
            created.isArchived = false
            created.isDeleted = false
            created.deletedAt = 0L
            created.lastOpenedAt = 0L
            created.lastEditedAt = now
            created.subtitle = ""
            created.content = ""
            created.customFields = created.customFields.keys.associateWith { "" }.toMutableMap()
            created.contentLinks.clear()
            created.contentFormats.clear()
            created.contentImages.clear()
            created.contentFiles.clear()
            fun resetNode(node: Node) {
                node.id = UUID.randomUUID().toString()
                node.isMarked = false
                node.isArchived = false
                node.isDeleted = false
                node.deletedAt = 0L
                node.lastOpenedAt = 0L
                node.lastEditedAt = 0L
                node.subtitle = ""
                node.content = ""
                node.customFields = node.customFields.keys.associateWith { "" }.toMutableMap()
                node.contentLinks.clear()
                node.contentFormats.clear()
                node.contentImages.clear()
                node.contentFiles.clear()
                node.nodes.forEach { resetNode(it) }
            }
            created.nodes.forEach { resetNode(it) }

            if (templateTargetIsRoot) {
                packages = packages + created
                selectedPkgId = created.id
                currentPathIds = emptyList()
            } else {
                val owner = packages.firstOrNull { it.id == templateTargetPackageId }
                    ?: error("The destination workspace item could not be found")
                val parentId = templateTargetParentNodeId
                val parent = parentId?.let { findNode(owner.nodes, it) }
                if (parentId != null && parent == null) error("The destination item could not be found")
                val newNode = Node(
                    id = created.id,
                    title = created.title,
                    nodes = created.nodes,
                    isMarked = false,
                    lastEditedAt = now,
                    subtitle = created.subtitle,
                    content = created.content,
                    customFields = created.customFields,
                    contentLinks = created.contentLinks,
                    contentFormats = created.contentFormats,
                    contentImages = created.contentImages,
                    contentFiles = created.contentFiles,
                    tags = created.tags
                )
                (parent?.nodes ?: owner.nodes).add(newNode)
                packages = packages.toList()
            }
            saveData()
            showApplyTemplateDialog = false
            showTemplatePickerDialog = false
            pendingTemplateId = null
            Toast.makeText(context, "Created from template.", Toast.LENGTH_SHORT).show()
        } catch (e: Throwable) {
            Toast.makeText(context, e.message ?: "Could not create item from template", Toast.LENGTH_LONG).show()
        }
    }

    fun markItemOpened(itemId: String) {
        val openedAt = System.currentTimeMillis()
        val pkg = packages.firstOrNull { it.id == itemId }
        if (pkg != null) {
            pkg.lastOpenedAt = openedAt
            saveData(markAsEdited = false)
            return
        }
        for (owner in packages) {
            val node = findNode(owner.nodes, itemId)
            if (node != null) {
                node.lastOpenedAt = openedAt
                saveData(markAsEdited = false)
                return
            }
        }
    }

    fun setItemArchived(itemId: String, archived: Boolean): Boolean {
        val root = packages.firstOrNull { it.id == itemId }
        if (root != null) {
            root.isArchived = archived
            saveData(markAsEdited = false)
            return true
        }
        packages.forEach { owner ->
            val node = findNode(owner.nodes, itemId)
            if (node != null) {
                node.isArchived = archived
                saveData(markAsEdited = false)
                return true
            }
        }
        return false
    }

    fun setItemDeleted(itemId: String, deleted: Boolean): Boolean {
        val root = packages.firstOrNull { it.id == itemId }
        val timestamp = if (deleted) System.currentTimeMillis() else 0L
        if (root != null) {
            root.isDeleted = deleted
            root.deletedAt = timestamp
            saveData(markAsEdited = false)
            return true
        }
        packages.forEach { owner ->
            val node = findNode(owner.nodes, itemId)
            if (node != null) {
                node.isDeleted = deleted
                node.deletedAt = timestamp
                saveData(markAsEdited = false)
                return true
            }
        }
        return false
    }

    fun restoreAllDeletedItems(): Int {
        var restoredCount = 0

        fun restoreNodeBranch(node: Node) {
            if (node.isDeleted) restoredCount++
            node.isDeleted = false
            node.deletedAt = 0L
            node.nodes.forEach { child -> restoreNodeBranch(child) }
        }

        packages.forEach { pkg ->
            if (pkg.isDeleted) {
                restoredCount++
                pkg.isDeleted = false
                pkg.deletedAt = 0L
                pkg.nodes.forEach { child -> restoreNodeBranch(child) }
            } else if (!pkg.isArchived) {
                fun restoreVisibleBranches(nodes: List<Node>) {
                    nodes.forEach { node ->
                        when {
                            node.isDeleted -> restoreNodeBranch(node)
                            !node.isArchived -> restoreVisibleBranches(node.nodes)
                        }
                    }
                }
                restoreVisibleBranches(pkg.nodes)
            }
        }

        if (restoredCount > 0) saveData(markAsEdited = false)
        return restoredCount
    }

    fun permanentlyDeleteItem(itemId: String): Boolean {
        val attachmentNames = linkedSetOf<String>()
        val removedIds = linkedSetOf<String>()
        fun collectNode(node: Node) {
            removedIds.add(node.id)
            node.contentImages.forEach { attachmentNames.add(it.fileName) }
            node.contentFiles.forEach { attachmentNames.add(it.fileName) }
            node.nodes.forEach { child -> collectNode(child) }
        }
        val root = packages.firstOrNull { it.id == itemId }
        if (root != null) {
            removedIds.add(root.id)
            root.contentImages.forEach { attachmentNames.add(it.fileName) }
            root.contentFiles.forEach { attachmentNames.add(it.fileName) }
            root.nodes.forEach { child -> collectNode(child) }
            packages = packages.filterNot { it.id == itemId }
        } else {
            var found = false
            fun removeFrom(nodes: MutableList<Node>): Boolean {
                val target = nodes.firstOrNull { it.id == itemId }
                if (target != null) {
                    collectNode(target)
                    nodes.remove(target)
                    return true
                }
                for (node in nodes) {
                    if (removeFrom(node.nodes)) return true
                }
                return false
            }
            for (owner in packages) {
                if (removeFrom(owner.nodes)) {
                    found = true
                    break
                }
            }
            if (!found) return false
        }

        relationships = relationships.filterNot {
            removedIds.contains(it.sourceItemId) || removedIds.contains(it.targetItemId)
        }

        val remainingNames = linkedSetOf<String>()
        packages.forEach { pkg ->
            pkg.contentImages.forEach { remainingNames.add(it.fileName) }
            pkg.contentFiles.forEach { remainingNames.add(it.fileName) }
            fun collectRemaining(nodes: List<Node>) {
                nodes.forEach { node ->
                    node.contentImages.forEach { remainingNames.add(it.fileName) }
                    node.contentFiles.forEach { remainingNames.add(it.fileName) }
                    collectRemaining(node.nodes)
                }
            }
            collectRemaining(pkg.nodes)
        }
        val attachmentDir = File(context.filesDir, "attachments")
        attachmentNames.filter { it.isNotBlank() && !remainingNames.contains(it) }
            .forEach { name ->
                if (name == File(name).name && !name.contains("..")) {
                    File(attachmentDir, name).delete()
                }
            }
        saveData(markAsEdited = false)
        saveRelationships()
        return true
    }

    fun openItemReference(reference: ItemReference) {
        markItemOpened(reference.id)
        selectedPkgId = reference.packageId
        currentPathIds = reference.nodePathIds
        searchQuery = ""
        selectionMode = false
        selectedNodeIds = emptySet()
    }

    fun duplicateCurrentItem() {
        val owner = selectedPkg ?: return
        val sourceNode = currentPath.lastOrNull()
        val duplicate = if (sourceNode == null) {
            deepCopyPackages(listOf(owner)).single()
        } else {
            val node = deepCopy(sourceNode)
            LibraryPackage(
                id = node.id,
                title = node.title,
                nodes = node.nodes,
                subtitle = node.subtitle,
                content = node.content,
                customFields = node.customFields,
                contentLinks = node.contentLinks,
                contentFormats = node.contentFormats,
                contentImages = node.contentImages,
                contentFiles = node.contentFiles,
                tags = node.tags,
                isArchived = node.isArchived,
                isMarked = node.isMarked,
                lastOpenedAt = node.lastOpenedAt,
                lastEditedAt = node.lastEditedAt
            )
        }

        val idMap = linkedMapOf<String, String>()
        val oldRootId = duplicate.id
        duplicate.id = UUID.randomUUID().toString()
        idMap[oldRootId] = duplicate.id
        fun assignNewIds(node: Node) {
            val oldId = node.id
            node.id = UUID.randomUUID().toString()
            idMap[oldId] = node.id
            node.nodes.forEach { assignNewIds(it) }
        }
        duplicate.nodes.forEach { assignNewIds(it) }

        val attachmentNames = linkedSetOf<String>()
        duplicate.contentImages.forEach { attachmentNames.add(it.fileName) }
        duplicate.contentFiles.forEach { attachmentNames.add(it.fileName) }
        fun collectNodeAttachments(nodes: List<Node>) {
            nodes.forEach { node ->
                node.contentImages.forEach { attachmentNames.add(it.fileName) }
                node.contentFiles.forEach { attachmentNames.add(it.fileName) }
                collectNodeAttachments(node.nodes)
            }
        }
        collectNodeAttachments(duplicate.nodes)

        val attachmentDirectory = File(context.filesDir, "attachments").apply { mkdirs() }
        val attachmentNameMap = linkedMapOf<String, String>()
        val createdAttachmentFiles = mutableListOf<File>()
        try {
            attachmentNames.forEach { oldName ->
                if (oldName.isNotBlank() && oldName == File(oldName).name &&
                    !oldName.contains("..") && oldName.matches(Regex("[A-Za-z0-9._-]+"))
                ) {
                    val source = File(attachmentDirectory, oldName)
                    if (source.isFile) {
                        val extension = oldName.substringAfterLast('.', "")
                            .takeIf { it.matches(Regex("[A-Za-z0-9]{1,10}")) }
                        val newName = UUID.randomUUID().toString() +
                            (extension?.let { ".$it" } ?: "")
                        val destination = File(attachmentDirectory, newName)
                        source.copyTo(destination, overwrite = false)
                        attachmentNameMap[oldName] = newName
                        createdAttachmentFiles.add(destination)
                    }
                }
            }

            fun remapLinks(links: MutableList<ContentLink>): MutableList<ContentLink> =
                links.map { link ->
                    link.copy(
                        id = UUID.randomUUID().toString(),
                        targetItemId = idMap[link.targetItemId] ?: link.targetItemId
                    )
                }.toMutableList()

            duplicate.contentLinks = remapLinks(duplicate.contentLinks)
            duplicate.contentImages = duplicate.contentImages.map { image ->
                image.copy(
                    id = UUID.randomUUID().toString(),
                    fileName = attachmentNameMap[image.fileName] ?: image.fileName
                )
            }.toMutableList()
            duplicate.contentFiles = duplicate.contentFiles.map { attachment ->
                attachment.copy(
                    id = UUID.randomUUID().toString(),
                    fileName = attachmentNameMap[attachment.fileName] ?: attachment.fileName
                )
            }.toMutableList()

            fun remapNode(node: Node) {
                node.contentLinks = remapLinks(node.contentLinks)
                node.contentImages = node.contentImages.map { image ->
                    image.copy(
                        id = UUID.randomUUID().toString(),
                        fileName = attachmentNameMap[image.fileName] ?: image.fileName
                    )
                }.toMutableList()
                node.contentFiles = node.contentFiles.map { attachment ->
                    attachment.copy(
                        id = UUID.randomUUID().toString(),
                        fileName = attachmentNameMap[attachment.fileName] ?: attachment.fileName
                    )
                }.toMutableList()
                node.nodes.forEach { remapNode(it) }
            }
            duplicate.nodes.forEach { remapNode(it) }

            val now = System.currentTimeMillis()
            duplicate.title = duplicate.title + " (Copy)"
            duplicate.isMarked = false
            duplicate.lastOpenedAt = 0L
            duplicate.lastEditedAt = now

            val duplicatedRelationships = relationships
                .filter { idMap.containsKey(it.sourceItemId) || idMap.containsKey(it.targetItemId) }
                .map { relationship ->
                    relationship.copy(
                        id = UUID.randomUUID().toString(),
                        sourceItemId = idMap[relationship.sourceItemId] ?: relationship.sourceItemId,
                        targetItemId = idMap[relationship.targetItemId] ?: relationship.targetItemId
                    )
                }

            if (sourceNode == null) {
                packages = packages + duplicate
            } else {
                val duplicateNode = Node(
                    id = duplicate.id,
                    title = duplicate.title,
                    nodes = duplicate.nodes,
                    isMarked = duplicate.isMarked,
                    lastOpenedAt = duplicate.lastOpenedAt,
                    lastEditedAt = duplicate.lastEditedAt,
                    subtitle = duplicate.subtitle,
                    content = duplicate.content,
                    customFields = duplicate.customFields,
                    contentLinks = duplicate.contentLinks,
                    contentFormats = duplicate.contentFormats,
                    contentImages = duplicate.contentImages,
                    contentFiles = duplicate.contentFiles,
                    tags = duplicate.tags,
                    isArchived = duplicate.isArchived
                )
                val siblings = if (currentPath.size <= 1) {
                    owner.nodes
                } else {
                    currentPath[currentPath.lastIndex - 1].nodes
                }
                siblings.add(duplicateNode)
                packages = packages.toList()
            }
            relationships = relationships + duplicatedRelationships
            saveData(markAsEdited = false)
            saveRelationships()
            Toast.makeText(context, "Created \"" + duplicate.title + "\"", Toast.LENGTH_SHORT).show()
        } catch (e: Throwable) {
            createdAttachmentFiles.forEach { it.delete() }
            Toast.makeText(
                context,
                e.message ?: "Could not duplicate item",
                Toast.LENGTH_LONG
            ).show()
        }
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

    fun parseAndImport(text: String): Boolean {
        return try {
            val parsed = parseKnowledgeOutline(text)
            packages = packages + parsed.item
            saveData()
            Toast.makeText(
                context,
                "Imported " + parsed.item.title + " with " + parsed.nodeCount + " nested items.",
                Toast.LENGTH_LONG
            ).show()
            true
        } catch (error: Throwable) {
            Toast.makeText(context, error.message ?: "The outline could not be imported.", Toast.LENGTH_LONG).show()
            false
        }
    }

    LaunchedEffect(Unit) { initializeWorkspaces() }

    val activeWorkspace = workspaces.firstOrNull { it.id == activeWorkspaceId }

    val importLauncher = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) { uri ->
        uri?.let { selectedUri ->
            try {
                val source = context.contentResolver.openInputStream(selectedUri)
                    ?: error("Could not open backup")
                var importedName: String? = null
                var importedRelationships = mutableListOf<ItemRelationship>()
                var importedTemplates = mutableListOf<ItemTemplate>()
                var hasImportedTemplates = false
                var isItemImport = false
                val importedPackages = mutableListOf<LibraryPackage>()
                val stagedAttachments = linkedMapOf<String, ByteArray>()

                BufferedInputStream(source).use { buffered ->
                    buffered.mark(4)
                    val signature = ByteArray(4)
                    val signatureLength = buffered.read(signature)
                    buffered.reset()
                    val isZip = signatureLength >= 4 &&
                        signature[0] == 0x50.toByte() && signature[1] == 0x4B.toByte()

                    if (isZip) {
                        var manifestText: String? = null
                        var totalUncompressed = 0L
                        ZipInputStream(buffered).use { zip ->
                            while (true) {
                                val entry = zip.nextEntry ?: break
                                if (!entry.isDirectory) {
                                    when {
                                        entry.name == "manifest.json" -> {
                                            val bytes = readZipEntryLimited(zip, 10 * 1024 * 1024)
                                            totalUncompressed += bytes.size
                                            manifestText = bytes.toString(Charsets.UTF_8)
                                        }
                                        entry.name.startsWith("attachments/") -> {
                                            val fileName = entry.name.removePrefix("attachments/")
                                            val safeName = fileName.isNotBlank() &&
                                                fileName == File(fileName).name &&
                                                !fileName.contains("..") &&
                                                fileName.matches(Regex("[A-Za-z0-9._-]+"))
                                            if (safeName) {
                                                val bytes = readZipEntryLimited(zip, 50 * 1024 * 1024)
                                                totalUncompressed += bytes.size
                                                stagedAttachments[fileName] = bytes
                                            } else {
                                                readZipEntryLimited(zip, 1)
                                            }
                                        }
                                        else -> readZipEntryLimited(zip, 10 * 1024 * 1024)
                                    }
                                }
                                if (totalUncompressed > 150L * 1024L * 1024L) {
                                    error("Backup is too large to import")
                                }
                                zip.closeEntry()
                            }
                        }

                        val manifest = JSONObject(manifestText ?: error("Backup manifest is missing"))
                        when (manifest.optString("format")) {
                            "knowledge-library-backup" -> {
                                importedName = manifest.optString("workspaceName", "").takeIf { it.isNotBlank() }
                                val packageArray = manifest.optJSONArray("packages") ?: error("Backup items are missing")
                                for (index in 0 until packageArray.length()) {
                                    importedPackages.add(LibraryPackage.fromJson(packageArray.getJSONObject(index)))
                                }
                                manifest.optJSONArray("templates")?.let { templateArray ->
                                    hasImportedTemplates = true
                                    for (index in 0 until templateArray.length()) {
                                        runCatching { ItemTemplate.fromJson(templateArray.getJSONObject(index)) }
                                            .getOrNull()?.takeIf { it.name.isNotBlank() && it.templateJson.isNotBlank() }
                                            ?.let { importedTemplates.add(it) }
                                    }
                                }
                            }
                            "knowledge-library-item-export" -> {
                                isItemImport = true
                                val itemObject = manifest.optJSONObject("item")
                                    ?: error("The exported item is missing")
                                importedPackages.add(LibraryPackage.fromJson(itemObject))
                            }
                            else -> error("This ZIP is not a Knowledge Library export")
                        }
                        val relationshipArray = manifest.optJSONArray("relationships") ?: JSONArray()
                        for (index in 0 until relationshipArray.length()) {
                            runCatching {
                                ItemRelationship.fromJson(relationshipArray.getJSONObject(index))
                            }.getOrNull()?.let { importedRelationships.add(it) }
                        }
                    } else {
                        val legacyJson = buffered.reader(Charsets.UTF_8).use { it.readText() }
                        val packageArray = JSONArray(legacyJson)
                        for (index in 0 until packageArray.length()) {
                            importedPackages.add(LibraryPackage.fromJson(packageArray.getJSONObject(index)))
                        }
                    }
                }

                if (isItemImport) {
                    val importedItem = importedPackages.singleOrNull()
                        ?: error("The item export must contain exactly one item")
                    val idMap = linkedMapOf<String, String>()
                    val oldRootId = importedItem.id
                    idMap[oldRootId] = UUID.randomUUID().toString()
                    importedItem.id = idMap.getValue(oldRootId)
                    fun assignNewNodeIds(node: Node) {
                        val oldId = node.id
                        val newId = UUID.randomUUID().toString()
                        idMap[oldId] = newId
                        node.id = newId
                        node.nodes.forEach { assignNewNodeIds(it) }
                    }
                    importedItem.nodes.forEach { assignNewNodeIds(it) }

                    fun remapContentLinks(links: MutableList<ContentLink>): MutableList<ContentLink> =
                        links.mapNotNull { link ->
                            idMap[link.targetItemId]?.let { mappedId ->
                                link.copy(targetItemId = mappedId)
                            }
                        }.toMutableList()

                    importedItem.contentLinks = remapContentLinks(importedItem.contentLinks)
                    fun remapNodeLinks(node: Node) {
                        node.contentLinks = remapContentLinks(node.contentLinks)
                        node.nodes.forEach { remapNodeLinks(it) }
                    }
                    importedItem.nodes.forEach { remapNodeLinks(it) }

                    importedRelationships = importedRelationships.mapNotNull { relationship ->
                        val mappedSource = idMap[relationship.sourceItemId]
                        val mappedTarget = idMap[relationship.targetItemId]
                        if (mappedSource == null || mappedTarget == null) null
                        else relationship.copy(
                            id = UUID.randomUUID().toString(),
                            sourceItemId = mappedSource,
                            targetItemId = mappedTarget
                        )
                    }.toMutableList()

                    val attachmentNameMap = stagedAttachments.keys.associateWith { oldName ->
                        val extension = oldName.substringAfterLast('.', "")
                            .takeIf { it.matches(Regex("[A-Za-z0-9]{1,10}")) }
                        UUID.randomUUID().toString() + (extension?.let { ".$it" } ?: "")
                    }
                    fun remapNodeAttachments(node: Node) {
                        node.contentImages = node.contentImages.map { image ->
                            attachmentNameMap[image.fileName]?.let { image.copy(fileName = it) } ?: image
                        }.toMutableList()
                        node.contentFiles = node.contentFiles.map { attachment ->
                            attachmentNameMap[attachment.fileName]?.let { attachment.copy(fileName = it) } ?: attachment
                        }.toMutableList()
                        node.nodes.forEach { remapNodeAttachments(it) }
                    }
                    importedItem.contentImages = importedItem.contentImages.map { image ->
                        attachmentNameMap[image.fileName]?.let { image.copy(fileName = it) } ?: image
                    }.toMutableList()
                    importedItem.contentFiles = importedItem.contentFiles.map { attachment ->
                        attachmentNameMap[attachment.fileName]?.let { attachment.copy(fileName = it) } ?: attachment
                    }.toMutableList()
                    importedItem.nodes.forEach { remapNodeAttachments(it) }

                    val renamedAttachments = stagedAttachments.map { (oldName, bytes) ->
                        (attachmentNameMap[oldName] ?: oldName) to bytes
                    }
                    stagedAttachments.clear()
                    renamedAttachments.forEach { (newName, bytes) -> stagedAttachments[newName] = bytes }
                }

                if (stagedAttachments.isNotEmpty()) {
                    val attachmentDirectory = File(context.filesDir, "attachments").apply { mkdirs() }
                    stagedAttachments.forEach { (fileName, bytes) ->
                        File(attachmentDirectory, fileName).outputStream().use { output -> output.write(bytes) }
                    }
                }

                if (isItemImport) {
                    packages = packages + importedPackages
                    relationships = relationships + importedRelationships
                } else {
                    packages = importedPackages
                    relationships = importedRelationships
                }
                importedName?.let { name ->
                    activeWorkspace?.name = name
                    persistWorkspaces()
                }
                if (hasImportedTemplates) {
                    itemTemplates = importedTemplates
                    saveItemTemplates()
                }
                saveData()
                saveRelationships()
                selectedPkgId = null
                currentPathIds = emptyList()
                selectionMode = false
                selectedNodeIds = emptySet()
                Toast.makeText(
                    context,
                    when {
                        isItemImport && stagedAttachments.isNotEmpty() ->
                            "Item imported with ${stagedAttachments.size} attachments"
                        isItemImport -> "Item imported"
                        stagedAttachments.isNotEmpty() ->
                            "Backup imported with ${stagedAttachments.size} attachments"
                        else -> "Imported successfully"
                    },
                    Toast.LENGTH_LONG
                ).show()
            } catch (e: Throwable) {
                Toast.makeText(context, e.message ?: "Import failed", Toast.LENGTH_LONG).show()
            }
        }
    }

    val exportLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/zip")) { uri ->
        uri?.let {
            try {
                val packageArray = JSONArray()
                packages.forEach { packageItem -> packageArray.put(packageItem.toJson()) }
                val relationshipArray = JSONArray()
                relationships.forEach { itemRelationship -> relationshipArray.put(itemRelationship.toJson()) }
                val manifest = JSONObject()
                    .put("format", "knowledge-library-backup")
                    .put("version", 1)
                    .put("workspaceName", activeWorkspace?.name ?: "My Universe")
                    .put("packages", packageArray)
                    .put("relationships", relationshipArray)
                    .put("templates", JSONArray().apply { itemTemplates.forEach { put(it.toJson()) } })

                val attachmentFileNames = linkedSetOf<String>()
                fun collectAttachments(nodes: List<Node>) {
                    nodes.forEach { node ->
                        node.contentImages.forEach { attachmentFileNames.add(it.fileName) }
                        node.contentFiles.forEach { attachmentFileNames.add(it.fileName) }
                        collectAttachments(node.nodes)
                    }
                }
                packages.forEach { packageItem ->
                    packageItem.contentImages.forEach { attachmentFileNames.add(it.fileName) }
                    packageItem.contentFiles.forEach { attachmentFileNames.add(it.fileName) }
                    collectAttachments(packageItem.nodes)
                }

                val attachmentDirectory = File(context.filesDir, "attachments")
                val output = context.contentResolver.openOutputStream(it)
                    ?: error("Could not create backup file")
                ZipOutputStream(output).use { zip ->
                    zip.putNextEntry(ZipEntry("manifest.json"))
                    zip.write(manifest.toString().toByteArray(Charsets.UTF_8))
                    zip.closeEntry()

                    attachmentFileNames.forEach { fileName ->
                        if (fileName.isNotBlank() && fileName == File(fileName).name &&
                            !fileName.contains("..") && fileName.matches(Regex("[A-Za-z0-9._-]+"))
                        ) {
                            val imageFile = File(attachmentDirectory, fileName)
                            if (imageFile.isFile) {
                                zip.putNextEntry(ZipEntry("attachments/$fileName"))
                                imageFile.inputStream().use { input -> input.copyTo(zip) }
                                zip.closeEntry()
                            }
                        }
                    }
                }
                Toast.makeText(context, "Workspace backup exported", Toast.LENGTH_SHORT).show()
            } catch (e: Throwable) {
                Toast.makeText(context, e.message ?: "Export failed", Toast.LENGTH_LONG).show()
            }
        }
    }

    val exportItemLauncher = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/zip")) { uri ->
        uri?.let {
            try {
                val item = pendingSingleItemExport ?: error("No item selected")
                val itemObject = item.toJson()
                val relationshipArray = JSONArray()
                pendingSingleItemExportRelationships.forEach { relationship ->
                    relationshipArray.put(relationship.toJson())
                }
                val manifest = JSONObject()
                    .put("format", "knowledge-library-item-export")
                    .put("version", 1)
                    .put("item", itemObject)
                    .put("relationships", relationshipArray)

                val attachmentFileNames = linkedSetOf<String>()
                item.contentImages.forEach { attachmentFileNames.add(it.fileName) }
                item.contentFiles.forEach { attachmentFileNames.add(it.fileName) }
                fun collectAttachments(nodes: List<Node>) {
                    nodes.forEach { node ->
                        node.contentImages.forEach { attachmentFileNames.add(it.fileName) }
                        node.contentFiles.forEach { attachmentFileNames.add(it.fileName) }
                        collectAttachments(node.nodes)
                    }
                }
                collectAttachments(item.nodes)

                val attachmentDirectory = File(context.filesDir, "attachments")
                val output = context.contentResolver.openOutputStream(it)
                    ?: error("Could not create item export")
                ZipOutputStream(output).use { zip ->
                    zip.putNextEntry(ZipEntry("manifest.json"))
                    zip.write(manifest.toString().toByteArray(Charsets.UTF_8))
                    zip.closeEntry()
                    attachmentFileNames.forEach { fileName ->
                        if (fileName.isNotBlank() && fileName == File(fileName).name &&
                            !fileName.contains("..") && fileName.matches(Regex("[A-Za-z0-9._-]+"))
                        ) {
                            val attachmentFile = File(attachmentDirectory, fileName)
                            if (attachmentFile.isFile) {
                                zip.putNextEntry(ZipEntry("attachments/$fileName"))
                                attachmentFile.inputStream().use { input -> input.copyTo(zip) }
                                zip.closeEntry()
                            }
                        }
                    }
                }
                Toast.makeText(context, "Item exported", Toast.LENGTH_SHORT).show()
            } catch (e: Throwable) {
                Toast.makeText(context, e.message ?: "Item export failed", Toast.LENGTH_LONG).show()
            }
        }
        pendingSingleItemExport = null
        pendingSingleItemExportRelationships = emptyList()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            Column(modifier = Modifier.fillMaxWidth()) {
                TopAppBar(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)),
                    title = {
                        Box {
                            TextButton(
                                shape = RectangleShape,
                                onClick = { showWorkspaceMenu = true },
                                contentPadding = PaddingValues(horizontal = 8.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        activeWorkspace?.name ?: "My Universe",
                                        fontWeight = FontWeight.SemiBold,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text("  ▾", color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            DropdownMenu(
                                expanded = showWorkspaceMenu,
                                onDismissRequest = { showWorkspaceMenu = false }
                            ) {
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
                                Divider()
                                DropdownMenuItem(
                                    text = { Text("Workspace overview") },
                                    onClick = {
                                        showWorkspaceMenu = false
                                        showWorkspaceOverview = true
                                    }
                                )
                                if (isEditMode) {
                                    Divider()
                                    DropdownMenuItem(
                                        text = { Text("New workspace") },
                                        onClick = {
                                            showWorkspaceMenu = false
                                            newWorkspaceName = ""
                                            showCreateWorkspaceDialog = true
                                        }
                                    )
                                }
                            }
                        }
                    },
                    actions = {
                        OutlinedButton(
                            shape = RectangleShape,
                            onClick = {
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
                            },
                            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                        ) {
                            Text(if (isEditMode) "Done" else "Edit", maxLines = 1, softWrap = false)
                        }
                    }
                )
                if (selectedPkgId != null && selectedPkg != null) {
                    val currentItemArchived = currentPath.lastOrNull()?.isArchived ?: selectedPkg.isArchived
                    val currentItemDeleted = currentPath.lastOrNull()?.isDeleted ?: selectedPkg.isDeleted
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                    ) {
                        FlatToolbarAction(
                            label = "Export",
                            modifier = Modifier.weight(1f),
                            drawSeparator = true,
                            onClick = {
                                val currentNode = currentPath.lastOrNull()
                                val exportItem = if (currentNode == null) {
                                    LibraryPackage.fromJson(selectedPkg.toJson())
                                } else {
                                    val copiedNode = Node.fromJson(currentNode.toJson())
                                    LibraryPackage(
                                        id = copiedNode.id,
                                        title = copiedNode.title,
                                        isMarked = copiedNode.isMarked,
                                        lastOpenedAt = copiedNode.lastOpenedAt,
                                        lastEditedAt = copiedNode.lastEditedAt,
                                        nodes = copiedNode.nodes,
                                        subtitle = copiedNode.subtitle,
                                        content = copiedNode.content,
                                        customFields = copiedNode.customFields,
                                        contentLinks = copiedNode.contentLinks,
                                        contentFormats = copiedNode.contentFormats,
                                        contentImages = copiedNode.contentImages,
                                        contentFiles = copiedNode.contentFiles,
                                        tags = copiedNode.tags,
                                        isArchived = copiedNode.isArchived,
                                        isDeleted = copiedNode.isDeleted,
                                        deletedAt = copiedNode.deletedAt
                                    )
                                }
                                val includedIds = mutableSetOf(exportItem.id)
                                fun collectIds(nodes: List<Node>) {
                                    nodes.forEach { node ->
                                        includedIds.add(node.id)
                                        collectIds(node.nodes)
                                    }
                                }
                                collectIds(exportItem.nodes)
                                exportItem.contentLinks = exportItem.contentLinks
                                    .filter { includedIds.contains(it.targetItemId) }.toMutableList()
                                fun pruneExternalLinks(node: Node) {
                                    node.contentLinks = node.contentLinks
                                        .filter { includedIds.contains(it.targetItemId) }.toMutableList()
                                    node.nodes.forEach { pruneExternalLinks(it) }
                                }
                                exportItem.nodes.forEach { pruneExternalLinks(it) }
                                pendingSingleItemExport = exportItem
                                pendingSingleItemExportRelationships = relationships.filter {
                                    includedIds.contains(it.sourceItemId) && includedIds.contains(it.targetItemId)
                                }
                                val safeName = exportItem.title
                                    .replace(Regex("[^A-Za-z0-9._-]+"), "-")
                                    .trim('.', '-', '_')
                                    .take(60)
                                    .ifBlank { "item" }
                                exportItemLauncher.launch("$safeName.knowledge-item.zip")
                            }
                        )
                        FlatToolbarAction(
                            label = if (currentItemDeleted) "Restore" else "Delete",
                            modifier = Modifier.weight(1f),
                            drawSeparator = true,
                            color = if (currentItemDeleted) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                            onClick = {
                                val itemId = currentPath.lastOrNull()?.id ?: selectedPkg.id
                                setItemDeleted(itemId, !currentItemDeleted)
                                selectedPkgId = null
                                currentPathIds = emptyList()
                                selectionMode = false
                                selectedNodeIds = emptySet()
                                if (currentItemDeleted) {
                                    showTrashOnly = true
                                    Toast.makeText(context, "Item restored", Toast.LENGTH_SHORT).show()
                                } else {
                                    Toast.makeText(context, "Moved to Trash", Toast.LENGTH_SHORT).show()
                                }
                            }
                        )
                        if (!currentItemDeleted) {
                            FlatToolbarAction(
                                label = if (currentItemArchived) "Restore" else "Archive",
                                modifier = Modifier.weight(1f),
                                drawSeparator = true,
                                onClick = {
                                    val itemId = currentPath.lastOrNull()?.id ?: selectedPkg.id
                                    val archived = !currentItemArchived
                                    setItemArchived(itemId, archived)
                                    selectedPkgId = null
                                    currentPathIds = emptyList()
                                    selectionMode = false
                                    selectedNodeIds = emptySet()
                                    Toast.makeText(
                                        context,
                                        if (archived) "Item archived" else "Item restored",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            )
                        }
                        FlatToolbarAction(
                            label = "Duplicate",
                            modifier = Modifier.weight(1f),
                            drawSeparator = false,
                            onClick = { duplicateCurrentItem() }
                        )
                    }
                }
                if (selectedPkgId != null && selectedPkg != null) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 48.dp)
                            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                            .clickable { clearWorkspaceNavigation() }
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("⌂", fontSize = 20.sp, color = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(10.dp))
                        Text(
                            "Home",
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(Modifier.weight(1f))
                        Text(
                            "Back to workspace",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        },
        bottomBar = {
            if (selectionMode) {
                BottomAppBar {
                    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("${selectedNodeIds.size} selected", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Row(modifier = Modifier.horizontalScroll(rememberScrollState()), verticalAlignment = Alignment.CenterVertically) {
                            if (selectedNodeIds.size == 1) {
                                OutlinedButton(shape = RectangleShape, onClick = {
                                    val targetId = selectedNodeIds.first()
                                    fun findTitle(nodes: List<Node>): String? { for (n in nodes) { if (n.id == targetId) return n.title; val f = findTitle(n.nodes); if (f != null) return f }; return null }
                                    renameTargetId = targetId; renameText = findTitle(packages.flatMap { it.nodes }) ?: ""; isRenamingCollection = false; showRenameDialog = true
                                }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Rename", fontSize = 13.sp) }
                            }
                            OutlinedButton(shape = RectangleShape, onClick = { transferTargetPkgId = null; transferNodePathIds = emptyList(); transferSearchQuery = ""; showTransferDialog = true }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Transfer", fontSize = 13.sp) }
                            
                            OutlinedButton(shape = RectangleShape, onClick = {
                                fun toggleMark(nodes: MutableList<Node>) { nodes.forEach { if (selectedNodeIds.contains(it.id)) it.isMarked = !it.isMarked; toggleMark(it.nodes) } }
                                packages.forEach { toggleMark(it.nodes) }; saveData(); selectionMode = false; selectedNodeIds = emptySet()
                                Toast.makeText(context, "Toggled Marks!", Toast.LENGTH_SHORT).show()
                            }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Mark", fontSize = 13.sp) }

                            OutlinedButton(shape = RectangleShape, 
                                enabled = selectedNodeIds.isNotEmpty(),
                                onClick = {
                                    val idsToArchive = selectedNodeIds.toSet()
                                    var archivedCount = 0
                                    fun archiveSelected(nodes: List<Node>) {
                                        nodes.forEach { node ->
                                            if (node.id in idsToArchive && !node.isArchived) {
                                                node.isArchived = true
                                                archivedCount++
                                            }
                                            archiveSelected(node.nodes)
                                        }
                                    }
                                    packages.forEach { pkg ->
                                        archiveSelected(pkg.nodes)
                                    }
                                    saveData(markAsEdited = false)
                                    selectionMode = false
                                    selectedNodeIds = emptySet()
                                    scope.launch {
                                        val result = snackbarHostState.showSnackbar(
                                            "$archivedCount " + if (archivedCount == 1) "item archived" else "items archived",
                                            actionLabel = "Undo",
                                            duration = SnackbarDuration.Short
                                        )
                                        if (result == SnackbarResult.ActionPerformed) {
                                            fun undoArchive(nodes: List<Node>) {
                                                nodes.forEach { node ->
                                                    if (node.id in idsToArchive) node.isArchived = false
                                                    undoArchive(node.nodes)
                                                }
                                            }
                                            packages.forEach { pkg -> undoArchive(pkg.nodes) }
                                            saveData(markAsEdited = false)
                                        }
                                    }
                                },
                                contentPadding = PaddingValues(horizontal = 8.dp)
                            ) { Text("Archive", fontSize = 13.sp) }

                            OutlinedButton(shape = RectangleShape, onClick = { if (selectedNodeIds.size == nodesToDisplay.size && nodesToDisplay.isNotEmpty()) selectedNodeIds = emptySet() else selectedNodeIds = nodesToDisplay.map { it.id }.toSet() }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text(if (selectedNodeIds.size == nodesToDisplay.size && nodesToDisplay.isNotEmpty()) "Clear" else "Select All", fontSize = 13.sp) }
                            
                            OutlinedButton(shape = RectangleShape, onClick = {
                                val idsToDelete = selectedNodeIds.toSet()
                                val count = idsToDelete.size
                                fun markDeleted(nodes: List<Node>) {
                                    nodes.forEach { node ->
                                        if (idsToDelete.contains(node.id)) {
                                            node.isDeleted = true
                                            node.deletedAt = System.currentTimeMillis()
                                        }
                                        markDeleted(node.nodes)
                                    }
                                }
                                packages.forEach { pkg -> markDeleted(pkg.nodes) }
                                saveData(markAsEdited = false)
                                selectionMode = false
                                selectedNodeIds = emptySet()
                                scope.launch {
                                    if (snackbarHostState.showSnackbar("$count moved to Trash", "Undo", duration = SnackbarDuration.Short) == SnackbarResult.ActionPerformed) {
                                        fun restore(nodes: List<Node>) {
                                            nodes.forEach { node ->
                                                if (idsToDelete.contains(node.id)) {
                                                    node.isDeleted = false
                                                    node.deletedAt = 0L
                                                }
                                                restore(node.nodes)
                                            }
                                        }
                                        packages.forEach { pkg -> restore(pkg.nodes) }
                                        saveData(markAsEdited = false)
                                    }
                                }
                            }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("Delete", color = MaterialTheme.colorScheme.error, fontSize = 13.sp) }
                            OutlinedButton(shape = RectangleShape, onClick = { selectionMode = false; selectedNodeIds = emptySet() }, contentPadding = PaddingValues(horizontal = 8.dp)) { Text("✕", fontSize = 15.sp) }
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
                .padding(horizontal = 0.dp)
        ) {
            if (selectedPkgId == null || selectedPkg == null) {
                if (isEditMode) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(shape = RectangleShape, 
                            enabled = isEditMode,
                            onClick = { if (isEditMode) showAddCollectionDialog = true }
                        ) { Text("New item") }
                        Box {
                            OutlinedButton(shape = RectangleShape, 
                                onClick = { showHomeActionsMenu = true },
                                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
                            ) {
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
                                DropdownMenuItem(text = { Text("AI import") }, onClick = {
                                    showHomeActionsMenu = false
                                    aiImportTopic = ""
                                    aiImportResponse = ""
                                    showAiImportDialog = true
                                })
                                DropdownMenuItem(text = { Text("Copy file prompt") }, onClick = {
                                    showHomeActionsMenu = false
                                    clipboardManager.setText(AnnotatedString(AI_PROMPT_FILE))
                                    Toast.makeText(context, "File prompt copied.", Toast.LENGTH_SHORT).show()
                                })
                                Divider()
                                DropdownMenuItem(
                                    text = { Text("Manage templates") },
                                    onClick = {
                                        showHomeActionsMenu = false
                                        showTemplateManagerDialog = true
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Manage tags") },
                                    onClick = {
                                        showHomeActionsMenu = false
                                        showTagManagerDialog = true
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("Check link integrity") },
                                    onClick = {
                                        showHomeActionsMenu = false
                                        showLinkIntegrityDialog = true
                                    }
                                )
                                Divider()
                                DropdownMenuItem(text = { Text("Import backup") }, onClick = {
                                    showHomeActionsMenu = false
                                    importLauncher.launch(arrayOf("application/json", "application/zip", "application/x-zip-compressed", "application/octet-stream"))
                                })
                                DropdownMenuItem(text = { Text("Export backup") }, onClick = {
                                    showHomeActionsMenu = false
                                    exportLauncher.launch("knowledge-library-backup.zip")
                                })
                            }
                        }
                    }
                }
                
                OutlinedTextField(
                    shape = RectangleShape,
                    value = searchQuery,
                    onValueChange = {
                        searchQuery = it
                        if (it.isNotBlank()) selectedTagFilter = null
                    },
                    label = { Text("Search deeply...") },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Text("✕", fontWeight = FontWeight.Bold)
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(0.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                            .horizontalScroll(rememberScrollState())
                    ) {
                        FlatFilterOption(
                            selected = searchScope == "all" && searchFilterPkgId == null && !showStarredOnly && !showRecentOnly && !showRecentlyEditedOnly && selectedTagFilter == null && !showArchivedOnly && !showTrashOnly,
                            onClick = { searchScope = "all"; searchFilterPkgId = null; showStarredOnly = false; showRecentOnly = false; showRecentlyEditedOnly = false; selectedTagFilter = null; showArchivedOnly = false; showTrashOnly = false },
                            label = { Text("All") }
                        )
                        FlatFilterOption(selected = searchFilterPkgId != null, onClick = { showArchivedOnly = false; showTrashOnly = false; selectedTagFilter = null; filterSearchQuery = ""; showFilterDialog = true }, label = { Row(verticalAlignment = Alignment.CenterVertically) { Text(if (searchFilterPkgId != null) (packages.find { it.id == searchFilterPkgId }?.title ?: "Items") else "Items"); if (searchFilterPkgId != null) Text(" ✕", modifier = Modifier.padding(start = 4.dp).clickable { searchFilterPkgId = null }) else Text(" ▼") } })
                        FlatFilterOption(
                            selected = searchScope == "concepts" && !showStarredOnly && !showRecentOnly && !showRecentlyEditedOnly && !showArchivedOnly,
                            onClick = { searchScope = "concepts"; searchFilterPkgId = null; showStarredOnly = false; showRecentOnly = false; showRecentlyEditedOnly = false; selectedTagFilter = null; showArchivedOnly = false; showTrashOnly = false },
                            label = { Text("Items") }
                        )
                        FlatFilterOption(
                            selected = showStarredOnly,
                            onClick = {
                                selectedTagFilter = null
                                showArchivedOnly = false
                                showTrashOnly = false
                                showStarredOnly = !showStarredOnly
                                if (showStarredOnly) {
                                    showRecentOnly = false
                                    showRecentlyEditedOnly = false
                                }
                                searchScope = "all"
                            },
                            label = { Text("★ Starred") }
                        )
                        FlatFilterOption(
                            selected = showRecentOnly,
                            onClick = {
                                selectedTagFilter = null
                                showArchivedOnly = false
                                showTrashOnly = false
                                showRecentOnly = !showRecentOnly
                                if (showRecentOnly) {
                                    showStarredOnly = false
                                    showRecentlyEditedOnly = false
                                }
                                searchScope = "all"
                            },
                            label = { Text("Recently opened") }
                        )
                        FlatFilterOption(
                            selected = showRecentlyEditedOnly,
                            onClick = {
                                selectedTagFilter = null
                                showArchivedOnly = false
                                showTrashOnly = false
                                showRecentlyEditedOnly = !showRecentlyEditedOnly
                                if (showRecentlyEditedOnly) {
                                    showStarredOnly = false
                                    showRecentOnly = false
                                }
                                searchScope = "all"
                            },
                            label = { Text("Recently edited") }
                        )
                        FlatFilterOption(
                            selected = selectedTagFilter != null,
                            onClick = { showArchivedOnly = false; showTrashOnly = false; showTagBrowserDialog = true },
                            label = {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(selectedTagFilter?.let { "#$it" } ?: "Tags")
                                    if (selectedTagFilter != null) {
                                        Text(" ✕", modifier = Modifier.clickable { selectedTagFilter = null })
                                    }
                                }
                            }
                        )
                        FlatFilterOption(
                            selected = showArchivedOnly,
                            onClick = {
                                showArchivedOnly = !showArchivedOnly
                                showTrashOnly = false
                                if (showArchivedOnly) {
                                    showStarredOnly = false
                                    showRecentOnly = false
                                    showRecentlyEditedOnly = false
                                    selectedTagFilter = null
                                    searchFilterPkgId = null
                                    searchScope = "all"
                                }
                            },
                            label = { Text("Archived") }
                        )
                        FlatFilterOption(
                            selected = showTrashOnly,
                            onClick = {
                                showTrashOnly = !showTrashOnly
                                if (showTrashOnly) {
                                    showArchivedOnly = false
                                    showStarredOnly = false
                                    showRecentOnly = false
                                    showRecentlyEditedOnly = false
                                    selectedTagFilter = null
                                    searchFilterPkgId = null
                                    searchScope = "all"
                                }
                            },
                            label = { Text("Trash") }
                        )
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 46.dp)
                            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                            .padding(start = 16.dp, end = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            "Appearance",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.weight(1f))
                        TextButton(
                            shape = RectangleShape,
                            onClick = { onToggleDarkMode(!isDarkMode) },
                            contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp)
                        ) {
                            Text(if (isDarkMode) "Dark mode" else "Light mode")
                            Text("  ↔", color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
                
                if (showArchivedOnly) {
                    val visibleArchived = archivedResults.filter { result ->
                        searchQuery.isBlank() || result.title.contains(searchQuery, ignoreCase = true) ||
                            result.pathNames.joinToString(" > ").contains(searchQuery, ignoreCase = true)
                    }
                    if (visibleArchived.isEmpty()) {
                        Text(
                            if (searchQuery.isBlank()) "Your archive is empty." else "No archived items match '$searchQuery'.",
                            modifier = Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(0.dp)) {
                            items(visibleArchived, key = { it.itemId }) { result ->
                                FlatSection(modifier = Modifier.fillMaxWidth()) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(
                                            modifier = Modifier.weight(1f).clickable {
                                                val reference = ItemReference(
                                                    id = result.itemId,
                                                    title = result.title,
                                                    packageId = result.pkg.id,
                                                    nodePathIds = if (result.itemId == result.pkg.id) emptyList() else result.ancestorIds + result.itemId,
                                                    breadcrumb = (result.pathNames + result.title).joinToString(" / ")
                                                )
                                                openItemReference(reference)
                                                showArchivedOnly = false
                                            }
                                        ) {
                                            Text(result.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                            Spacer(Modifier.height(4.dp))
                                            Text(
                                                result.pathNames.joinToString(" > "),
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.primary,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        OutlinedButton(shape = RectangleShape, onClick = {
                                            setItemArchived(result.itemId, false)
                                            Toast.makeText(context, "Item restored", Toast.LENGTH_SHORT).show()
                                        }) { Text("Restore") }
                                    }
                                }
                            }
                        }
                    }
                } else if (showTrashOnly) {
                    val visibleTrash = deletedResults.filter { result ->
                        searchQuery.isBlank() || result.title.contains(searchQuery, ignoreCase = true) ||
                            result.pathNames.joinToString(" > ").contains(searchQuery, ignoreCase = true)
                    }
                    if (visibleTrash.isEmpty()) {
                        Text(
                            if (searchQuery.isBlank()) "Trash is empty." else "No deleted items match '$searchQuery'.",
                            modifier = Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    "${deletedResults.size} deleted ${if (deletedResults.size == 1) "item" else "items"}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.weight(1f)
                                )
                                OutlinedButton(shape = RectangleShape, onClick = {
                                    val restoredCount = restoreAllDeletedItems()
                                    searchQuery = ""
                                    Toast.makeText(
                                        context,
                                        if (restoredCount > 0) {
                                            "Restored $restoredCount ${if (restoredCount == 1) "item" else "items"}"
                                        } else {
                                            "Nothing to restore"
                                        },
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }) {
                                    Text("Restore all")
                                }
                                OutlinedButton(shape = RectangleShape, onClick = { showEmptyTrashDialog = true }) {
                                    Text("Empty Trash", color = MaterialTheme.colorScheme.error)
                                }
                            }
                            LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(0.dp)) {
                            items(visibleTrash, key = { it.itemId }) { result ->
                                FlatSection(modifier = Modifier.fillMaxWidth()) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(
                                            modifier = Modifier.weight(1f).clickable {
                                                val reference = ItemReference(
                                                    id = result.itemId,
                                                    title = result.title,
                                                    packageId = result.pkg.id,
                                                    nodePathIds = if (result.itemId == result.pkg.id) emptyList() else result.ancestorIds + result.itemId,
                                                    breadcrumb = (result.pathNames + result.title).joinToString(" / ")
                                                )
                                                openItemReference(reference)
                                                showTrashOnly = false
                                            }
                                        ) {
                                            Text(result.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                            Spacer(Modifier.height(4.dp))
                                            Text(
                                                result.pathNames.joinToString(" > "),
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.primary,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            val deletedAt = if (result.itemId == result.pkg.id) result.pkg.deletedAt
                                                else findNode(result.pkg.nodes, result.itemId)?.deletedAt ?: 0L
                                            if (deletedAt > 0L) {
                                                Spacer(Modifier.height(4.dp))
                                                Text(
                                                    "Deleted " + android.text.format.DateUtils.getRelativeTimeSpanString(deletedAt, System.currentTimeMillis(), android.text.format.DateUtils.MINUTE_IN_MILLIS).toString(),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                                )
                                            }
                                        }
                                        Column(horizontalAlignment = Alignment.End) {
                                            OutlinedButton(shape = RectangleShape, onClick = {
                                                setItemDeleted(result.itemId, false)
                                                Toast.makeText(context, "Item restored", Toast.LENGTH_SHORT).show()
                                            }) { Text("Restore") }
                                            OutlinedButton(shape = RectangleShape, onClick = { trashDeleteTargetId = result.itemId }) {
                                                Text("Delete forever", color = MaterialTheme.colorScheme.error)
                                            }
                                        }
                                    }
                                }
                            }
                            }
                        }
                    }
                } else if (searchQuery.isNotBlank()) {
                    if (searchResults.isEmpty()) Text("No items found for '$searchQuery'.", modifier = Modifier.padding(16.dp))
                    else {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(0.dp)) {
                            items(searchResults) { result ->
                                FlatSection(modifier = Modifier.fillMaxWidth().clickable {
                                    markItemOpened(result.itemId)
                                    selectedPkgId = result.pkg.id
                                    currentPathIds = if (result.itemId == result.pkg.id) {
                                        emptyList()
                                    } else {
                                        result.ancestorIds + result.itemId
                                    }
                                    searchQuery = ""
                                }) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        HighlightText(result.title, searchQuery, MaterialTheme.typography.titleMedium)
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            result.pathNames.joinToString(" > "),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else if (selectedTagFilter != null) {
                    if (taggedResults.isEmpty()) {
                        Text(
                            "No items currently use #$selectedTagFilter.",
                            modifier = Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(0.dp)) {
                            item {
                                Text(
                                    "Items tagged #$selectedTagFilter",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(vertical = 4.dp)
                                )
                            }
                            items(taggedResults, key = { it.itemId }) { result ->
                                FlatSection(modifier = Modifier.fillMaxWidth().clickable {
                                    markItemOpened(result.itemId)
                                    selectedPkgId = result.pkg.id
                                    currentPathIds = if (result.itemId == result.pkg.id) emptyList()
                                        else result.ancestorIds + result.itemId
                                    selectedTagFilter = null
                                }) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Text(result.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            result.pathNames.joinToString(" > "),
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.primary,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else if (showRecentOnly) {
                    if (recentResults.isEmpty()) {
                        Text(
                            "Items you open will appear here.",
                            modifier = Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(0.dp)) {
                            items(recentResults, key = { it.reference.id }) { result ->
                                FlatSection(
                                    modifier = Modifier.fillMaxWidth().clickable {
                                        openItemReference(result.reference)
                                        showRecentOnly = false
                                    }
                                ) {
                                    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                                        Text(
                                            result.reference.title,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            result.reference.breadcrumb,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.primary,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Spacer(Modifier.height(5.dp))
                                        Text(
                                            "Opened " + android.text.format.DateUtils.getRelativeTimeSpanString(
                                                result.lastOpenedAt,
                                                System.currentTimeMillis(),
                                                android.text.format.DateUtils.MINUTE_IN_MILLIS
                                            ).toString(),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else if (showRecentlyEditedOnly) {
                    if (recentlyEditedResults.isEmpty()) {
                        Text(
                            "Items you edit will appear here.",
                            modifier = Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(0.dp)) {
                            items(recentlyEditedResults, key = { it.reference.id }) { result ->
                                FlatSection(
                                    modifier = Modifier.fillMaxWidth().clickable {
                                        openItemReference(result.reference)
                                        showRecentlyEditedOnly = false
                                    }
                                ) {
                                    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                                        Text(
                                            result.reference.title,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Spacer(Modifier.height(4.dp))
                                        Text(
                                            result.reference.breadcrumb,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.primary,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Spacer(Modifier.height(5.dp))
                                        Text(
                                            "Edited " + android.text.format.DateUtils.getRelativeTimeSpanString(
                                                result.lastEditedAt,
                                                System.currentTimeMillis(),
                                                android.text.format.DateUtils.MINUTE_IN_MILLIS
                                            ).toString(),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
                    }
                } else if (showStarredOnly) {
                    if (starredResults.isEmpty()) {
                        Text(
                            "No starred items yet. In Edit Mode, tap the star beside an item to save it here.",
                            modifier = Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(0.dp)) {
                            items(starredResults, key = { it.itemId }) { result ->
                                FlatSection(
                                    modifier = Modifier.fillMaxWidth().clickable {
                                        markItemOpened(result.itemId)
                                        selectedPkgId = result.pkg.id
                                        currentPathIds = if (result.itemId == result.pkg.id) emptyList()
                                            else result.ancestorIds + result.itemId
                                        showStarredOnly = false
                                    }
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(result.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                            Spacer(Modifier.height(4.dp))
                                            Text(
                                                result.pathNames.joinToString(" > "),
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                        Text("★", color = MaterialTheme.colorScheme.tertiary, fontSize = 18.sp)
                                    }
                                }
                            }
                        }
                    }
                } else {
                    val filteredPackages = packages.filter { p -> !p.isArchived && !p.isDeleted && (searchFilterPkgId == null || p.id == searchFilterPkgId) }
                    val sortedPackages = when (homeSortOrder) {
                        "title_asc" -> filteredPackages.sortedBy { it.title.trim().lowercase() }
                        "title_desc" -> filteredPackages.sortedByDescending { it.title.trim().lowercase() }
                        "edited" -> filteredPackages.sortedByDescending { it.lastEditedAt }
                        "opened" -> filteredPackages.sortedByDescending { it.lastOpenedAt }
                        else -> filteredPackages
                    }
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                                .clickable { showHomeSortMenu = true }
                                .padding(horizontal = 16.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                "Sort by",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(Modifier.weight(1f))
                            Text(
                                when (homeSortOrder) {
                                    "title_asc" -> "A–Z"
                                    "title_desc" -> "Z–A"
                                    "edited" -> "Recently updated"
                                    "opened" -> "Recently opened"
                                    else -> "Custom order"
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text("  ▾", color = MaterialTheme.colorScheme.primary)
                        }
                        DropdownMenu(
                            expanded = showHomeSortMenu,
                            onDismissRequest = { showHomeSortMenu = false }
                        ) {
                            listOf(
                                "custom" to "Custom order",
                                "title_asc" to "Title: A–Z",
                                "title_desc" to "Title: Z–A",
                                "edited" to "Recently updated",
                                "opened" to "Recently opened"
                            ).forEach { (value, label) ->
                                DropdownMenuItem(
                                    text = {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(label)
                                            if (homeSortOrder == value) {
                                                Text("✓", color = MaterialTheme.colorScheme.primary)
                                            }
                                        }
                                    },
                                    onClick = {
                                        homeSortOrder = value
                                        prefs.edit().putString("home_sort_order", value).apply()
                                        showHomeSortMenu = false
                                    }
                                )
                            }
                        }
                    }
                    key(refreshCounter) {
                        LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(0.dp)) {
                            items(sortedPackages, key = { it.id }) { pkg ->
                                FlatSection(modifier = Modifier.fillMaxWidth()) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(
                                            modifier = Modifier
                                                .weight(1f)
                                                .clickable { markItemOpened(pkg.id); selectedPkgId = pkg.id; currentPathIds = emptyList() }
                                                .padding(vertical = 8.dp)
                                        ) {
                                            Text(pkg.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                            if (pkg.subtitle.isNotBlank()) {
                                                Spacer(Modifier.height(4.dp))
                                                Text(pkg.subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                            }
                                        }
                                        val visibleChildCount = pkg.nodes.count { child ->
                                            !child.isArchived && !child.isDeleted
                                        }
                                        if (visibleChildCount > 0) {
                                            Text(
                                                visibleChildCount.toString(),
                                                style = MaterialTheme.typography.labelLarge,
                                                fontWeight = FontWeight.SemiBold,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.padding(horizontal = 12.dp)
                                            )
                                        }
                                        if (isEditMode) {
                                            OutlinedButton(shape = RectangleShape, onClick = {
                                                pkg.isMarked = !pkg.isMarked
                                                saveData()
                                            }, contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp)) {
                                                Text(
                                                    if (pkg.isMarked) "★" else "☆",
                                                    color = if (pkg.isMarked) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.outline,
                                                    fontSize = 20.sp
                                                )
                                            }
                                        } else if (pkg.isMarked) {
                                            Text("★", color = MaterialTheme.colorScheme.tertiary, modifier = Modifier.padding(horizontal = 12.dp))
                                        }
                                    }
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
                            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                            .padding(horizontal = 16.dp, vertical = 12.dp)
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
                val visiblePageChildren = pageChildren.filterNot { it.isArchived || it.isDeleted }
                val currentPageItemId = pageNode?.id ?: selectedPkg!!.id

                // Compose-owned drafts hold focus/cursor position while the model is autosaved.
                var pageTitleDraft by remember(pageKey) { mutableStateOf(pageTitle) }
                var pageSubtitleDraft by remember(pageKey) { mutableStateOf(pageSubtitle) }
                var pageContentDraft by remember(pageKey) { mutableStateOf(pageContent) }
                var subtitleExpandedInView by remember(pageKey) { mutableStateOf(false) }
                var mainContentExpandedInView by remember(pageKey) { mutableStateOf(false) }
                var pageContentFormatsDraft by remember(pageKey) { mutableStateOf(pageContentFormats.toList()) }
                var pageContentEditor by remember(pageKey) {
                    mutableStateOf(TextFieldValue(buildLinkedContent(pageContent, pageContentLinks, pageContentFormats), TextRange.Zero))
                }
                var pageFieldsDraft by remember(pageKey) { mutableStateOf(pageFields.entries.map { it.key to it.value }) }
                var pageTagsDraft by remember(pageKey) {
                    mutableStateOf((pageNode?.tags ?: selectedPkg!!.tags).toList())
                }
                var pageTagInput by remember(pageKey) { mutableStateOf("") }

                fun persistPageTags(updatedTags: List<String>) {
                    val normalized = updatedTags.map {
                        it.trim().removePrefix("#").trim().replace(Regex("\\s+"), " ").take(40)
                    }.filter { it.isNotBlank() }
                        .distinctBy { it.lowercase() }
                        .take(30)
                    pageTagsDraft = normalized
                    if (pageNode != null) pageNode.tags = normalized.toMutableList()
                    else selectedPkg!!.tags = normalized.toMutableList()
                    saveData()
                }

                fun addPageTag() {
                    val candidate = pageTagInput.trim().removePrefix("#").trim()
                        .replace(Regex("\\s+"), " ").take(40)
                    if (candidate.isNotBlank() && pageTagsDraft.none { it.equals(candidate, ignoreCase = true) }) {
                        if (pageTagsDraft.size < 30) persistPageTags(pageTagsDraft + candidate)
                        else Toast.makeText(context, "An item can have up to 30 tags.", Toast.LENGTH_SHORT).show()
                    }
                    pageTagInput = ""
                }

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

                fun insertMathBlock(inline: Boolean) {
                    val start = minOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val end = maxOf(pageContentEditor.selection.start, pageContentEditor.selection.end)
                    val formula = if (inline) "x^2" else "\\frac{a}{b}"
                    val oldText = pageContentEditor.text
                    val prefix = if (!inline && start > 0 && oldText[start - 1] != '\n') "\n" else ""
                    val snippet = if (inline) "\$" + formula + "\$" else prefix + "\$\$\n" + formula + "\n\$\$\n"
                    val updatedText = oldText.replaceRange(start, end, snippet)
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
                    val expressionStart = start + if (inline) 1 else prefix.length + 3
                    val expressionEnd = expressionStart + formula.length
                    pageContentEditor = TextFieldValue(
                        buildLinkedContent(updatedText, pageContentLinks, updatedFormats),
                        TextRange(expressionStart.coerceAtMost(updatedText.length), expressionEnd.coerceAtMost(updatedText.length))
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
                                .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                                .padding(horizontal = 16.dp)
                                .padding(top = 20.dp, bottom = 16.dp)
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
                                } else if (subtitleExpandedInView) {
                                    Text(
                                        pageSubtitleDraft.ifBlank { "No subtitle" },
                                        style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 24.sp),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { subtitleExpandedInView = false }
                                            .padding(vertical = 4.dp)
                                    )
                                } else {
                                    Text(
                                        "Subtitle",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { subtitleExpandedInView = true }
                                            .padding(vertical = 8.dp)
                                    )
                                }

                            if (isEditMode) {
                                OutlinedButton(shape = RectangleShape, 
                                    onClick = {
                                        saveTemplateName = pageTitleDraft.trim().ifBlank { "New template" }
                                        showSaveTemplateDialog = true
                                    },
                                    contentPadding = PaddingValues(horizontal = 0.dp)
                                ) { Text("Save as template") }
                            }

                            if (isEditMode || pageTagsDraft.isNotEmpty()) {
                                Spacer(Modifier.height(16.dp))
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text(
                                        "Tags",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    if (pageTagsDraft.isNotEmpty()) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            pageTagsDraft.forEach { tag ->
                                                FlatFilterOption(
                                                    selected = false,
                                                    onClick = {
                                                        if (isEditMode) {
                                                            persistPageTags(pageTagsDraft.filterNot { it.equals(tag, ignoreCase = true) })
                                                        } else {
                                                            selectedTagFilter = tag
                                                            selectedPkgId = null
                                                            currentPathIds = emptyList()
                                                            searchQuery = ""
                                                            searchFilterPkgId = null
                                                            showStarredOnly = false
                                                            showRecentOnly = false
                                                            showRecentlyEditedOnly = false
                                                        }
                                                    },
                                                    label = { Text("#$tag") }
                                                )
                                            }
                                        }
                                    }
                                    if (isEditMode) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            OutlinedTextField(shape = RectangleShape, 
                                                value = pageTagInput,
                                                onValueChange = { pageTagInput = it.take(40) },
                                                label = { Text("Add a tag") },
                                                placeholder = { Text("e.g. physics") },
                                                singleLine = true,
                                                modifier = Modifier.weight(1f)
                                            )
                                            OutlinedButton(shape = RectangleShape, 
                                                enabled = pageTagInput.isNotBlank(),
                                                onClick = { addPageTag() }
                                            ) { Text("Add") }
                                        }
                                        Text(
                                            "Tap a tag to remove it.",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    } else {
                                        Text(
                                            "Tap a tag to find related items.",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }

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
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.Start
                                    ) {
                                        OutlinedButton(shape = RectangleShape, onClick = { insertMarkdownTable() }) { Text("Insert table") }
                                        OutlinedButton(shape = RectangleShape, onClick = { insertMathBlock(inline = false) }) { Text("Insert equation") }
                                        OutlinedButton(shape = RectangleShape, onClick = { insertMathBlock(inline = true) }) { Text("Inline math") }
                                    }
                                    if (selectedPhrase.isNotBlank()) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                                        ) {
                                            OutlinedButton(shape = RectangleShape, onClick = { applyPageFormat("bold") }) { Text("B", fontWeight = FontWeight.Bold) }
                                            OutlinedButton(shape = RectangleShape, onClick = { applyPageFormat("italic") }) { Text("I", fontStyle = androidx.compose.ui.text.font.FontStyle.Italic) }
                                            OutlinedButton(shape = RectangleShape, onClick = { applyPageFormat("underline") }) { Text("U", textDecoration = TextDecoration.Underline) }
                                            OutlinedButton(shape = RectangleShape, onClick = { applyPageFormat("highlight") }) { Text("Highlight") }
                                            OutlinedButton(shape = RectangleShape, onClick = { applyPageFormat("code") }) { Text("Code") }
                                            OutlinedButton(shape = RectangleShape, onClick = { applyBulletList() }) { Text("• List") }
                                            OutlinedButton(shape = RectangleShape, onClick = { openLinkPickerForSelection() }) { Text("Link") }
                                            matchingItemsForSelection.forEach { match ->
                                                OutlinedButton(shape = RectangleShape, onClick = {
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
                                                OutlinedButton(shape = RectangleShape, onClick = {
                                                    pendingContentLinkItemId = currentPageItemId
                                                    pendingContentLinkPhrase = link.phrase
                                                    pendingContentLinkOccurrence = link.occurrence
                                                    contentLinkSearch = ""
                                                    showContentLinkPicker = true
                                                }) { Text("Change") }
                                                OutlinedButton(shape = RectangleShape, onClick = {
                                                    val updated = pageContentLinks.filterNot { it.id == link.id }.toMutableList()
                                                    if (pageNode != null) pageNode.contentLinks = updated
                                                    else selectedPkg!!.contentLinks = updated
                                                    saveData()
                                                }) { Text("Remove") }
                                            }
                                        }
                                    }
                                } else if (!mainContentExpandedInView) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                                            .clickable { mainContentExpandedInView = true }
                                            .padding(16.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            "Main content",
                                            style = MaterialTheme.typography.titleSmall,
                                            fontWeight = FontWeight.SemiBold,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                } else {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                                            .padding(16.dp),
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        if (pageContentDraft.isNotBlank()) {
                                            RichContentRenderer(
                                                content = pageContentDraft,
                                                links = pageContentLinks,
                                                formats = pageContentFormatsDraft,
                                                onOpenItem = { targetId ->
                                                    itemReferences.firstOrNull { it.id == targetId }?.let { openItemReference(it) }
                                                },
                                                onPlainTextClick = {
                                                    mainContentExpandedInView = false
                                                }
                                            )
                                        } else {
                                            Text(
                                                "No main content",
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clickable { mainContentExpandedInView = false }
                                            )
                                        }
                                    }
                                }

                            if (isEditMode || pageFieldsDraft.isNotEmpty()) {
                                Spacer(Modifier.height(20.dp))
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                    Text("Custom fields", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold, modifier = Modifier.weight(1f))
                                    if (isEditMode) {
                                        OutlinedButton(shape = RectangleShape, onClick = {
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
                                                OutlinedButton(shape = RectangleShape, onClick = {
                                                    pageFieldsDraft = pageFieldsDraft.filterIndexed { i, _ -> i != index }
                                                    persistPageFields()
                                                }) { Text("Remove") }
                                            }
                                        }
                                    } else {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                                                .padding(12.dp)
                                        ) {
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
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
                                        }
                                    }
                                }
                            }

                            val currentItemId = pageNode?.id ?: selectedPkg!!.id
                            val backlinkResults = itemReferences.mapNotNull { sourceReference ->
                                if (sourceReference.id == currentItemId) return@mapNotNull null
                                val sourceLinks = if (sourceReference.id == sourceReference.packageId) {
                                    packages.firstOrNull { it.id == sourceReference.packageId }?.contentLinks.orEmpty()
                                } else {
                                    val sourcePackage = packages.firstOrNull { it.id == sourceReference.packageId }
                                    sourcePackage?.let { findNode(it.nodes, sourceReference.id)?.contentLinks }.orEmpty()
                                }
                                val phrases = sourceLinks
                                    .filter { it.targetItemId == currentItemId }
                                    .map { it.phrase }
                                    .filter { it.isNotBlank() }
                                    .distinct()
                                if (phrases.isEmpty()) null else BacklinkResult(sourceReference, phrases)
                            }
                            if (backlinkResults.isNotEmpty()) {
                                Spacer(Modifier.height(24.dp))
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        "Referenced by",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Text(
                                        backlinkResults.size.toString(),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                backlinkResults.forEach { backlink ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { openItemReference(backlink.reference) }
                                            .padding(vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                backlink.reference.title,
                                                style = MaterialTheme.typography.bodyMedium,
                                                fontWeight = FontWeight.Medium,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Spacer(Modifier.height(3.dp))
                                            Text(
                                                backlink.reference.breadcrumb,
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.primary,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Spacer(Modifier.height(3.dp))
                                            Text(
                                                "Linked from: " + backlink.phrases.joinToString(" · "),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        Text("›", color = MaterialTheme.colorScheme.outline, fontSize = 22.sp)
                                    }
                                    Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                                }
                            }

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
                                        OutlinedButton(shape = RectangleShape, onClick = { openRelationshipEditor(currentItemId = currentItemId) }) {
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
                                                OutlinedButton(shape = RectangleShape, onClick = { openRelationshipEditor(relationship, currentItemId) }) {
                                                    Text("Edit")
                                                }
                                                OutlinedButton(shape = RectangleShape, onClick = {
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

                            if (isEditMode) {
                                Spacer(Modifier.height(24.dp))
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        "Items (" + visiblePageChildren.size + ")",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.weight(1f)
                                    )
                                    if (!selectionMode) OutlinedButton(shape = RectangleShape, onClick = { selectionMode = true }) { Text("Select") }
                                    OutlinedButton(shape = RectangleShape, onClick = { newNodeTitle = ""; showAddNodeDialog = true }) { Text("Add item") }
                                }
                                Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                            }
                        }
                    }
                    itemsIndexed(visiblePageChildren, key = { _, node -> node.id }) { index, node ->
                        NodeRow(node, 0, index, visiblePageChildren.size, isEditMode, selectionMode, selectedNodeIds,
                            onSelect = { id, selected -> selectedNodeIds = if (selected) selectedNodeIds + id else selectedNodeIds - id },
                            onLongPress = { if (isEditMode) { selectionMode = true; selectedNodeIds = selectedNodeIds + node.id } },
                            onClick = {
                                if (selectionMode) {
                                    selectedNodeIds = if (selectedNodeIds.contains(node.id)) selectedNodeIds - node.id else selectedNodeIds + node.id
                                } else {
                                    markItemOpened(node.id)
                                    currentPathIds = currentPathIds + node.id
                                }
                            },
                            onMove = { from, to ->
                                if (from in visiblePageChildren.indices && to in visiblePageChildren.indices) {
                                    val moved = visiblePageChildren[from]
                                    pageChildren.remove(moved)
                                    val remainingVisible = pageChildren.filterNot { it.isArchived || it.isDeleted }
                                    val target = remainingVisible.getOrNull(to)
                                    val targetIndex = if (target != null) pageChildren.indexOf(target) else pageChildren.size
                                    pageChildren.add(targetIndex.coerceIn(0, pageChildren.size), moved)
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

    if (showEmptyTrashDialog) {
        val itemCount = deletedResults.size
        AlertDialog(
            onDismissRequest = { showEmptyTrashDialog = false },
            title = { Text("Empty Trash?") },
            text = {
                Text(
                    "Permanently delete all $itemCount deleted ${if (itemCount == 1) "item" else "items"} and their nested items? Attachments used by other items will be kept. This cannot be undone."
                )
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, 
                    onClick = {
                        val idsToDelete = deletedResults.map { it.itemId }
                        var deletedCount = 0
                        idsToDelete.forEach { id ->
                            if (permanentlyDeleteItem(id)) deletedCount++
                        }
                        showEmptyTrashDialog = false
                        searchQuery = ""
                        Toast.makeText(
                            context,
                            if (deletedCount > 0) "Trash emptied" else "Trash is already empty",
                            Toast.LENGTH_SHORT
                        ).show()
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("Empty Trash") }
            },
            dismissButton = {
                OutlinedButton(shape = RectangleShape, onClick = { showEmptyTrashDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (trashDeleteTargetId != null) {
        val targetId = trashDeleteTargetId
        AlertDialog(
            onDismissRequest = { trashDeleteTargetId = null },
            title = { Text("Delete permanently?") },
            text = {
                Text("This item and all of its nested items will be permanently deleted. Attachments that are not used elsewhere will also be removed. This cannot be undone.")
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, 
                    onClick = {
                        if (targetId != null && permanentlyDeleteItem(targetId)) {
                            Toast.makeText(context, "Item permanently deleted", Toast.LENGTH_SHORT).show()
                        }
                        trashDeleteTargetId = null
                    },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("Delete forever") }
            },
            dismissButton = {
                OutlinedButton(shape = RectangleShape, onClick = { trashDeleteTargetId = null }) { Text("Cancel") }
            }
        )
    }

    if (showWorkspaceOverview) {
        val overview = calculateWorkspaceStats(packages, relationships, itemTemplates)
        AlertDialog(
            onDismissRequest = { showWorkspaceOverview = false },
            title = { Text(activeWorkspace?.name?.let { "$it overview" } ?: "Workspace overview") },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 520.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f).padding(12.dp)) {
                                Text("ACTIVE ITEMS", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(overview.activeItems.toString(), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                            }
                            Box(
                                modifier = Modifier
                                    .width(1.dp)
                                    .height(52.dp)
                                    .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                            )
                            Column(modifier = Modifier.weight(1f).padding(12.dp)) {
                                Text("ARCHIVED", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(overview.archivedItems.toString(), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
                            }
                        }
                        Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f))
                    }
                    WorkspaceOverviewStatRow("In Trash", overview.trashedItems.toString())
                    WorkspaceOverviewStatRow("Top-level collections", overview.topLevelCollections.toString())
                    WorkspaceOverviewStatRow("Nested items", overview.nestedItems.toString())
                    WorkspaceOverviewStatRow("Starred items", overview.starredItems.toString())
                    WorkspaceOverviewStatRow("Unique tags", overview.uniqueTags.toString())
                    WorkspaceOverviewStatRow("Relationships", overview.relationships.toString())
                    WorkspaceOverviewStatRow("Saved templates", overview.templates.toString())

                    if (overview.lastEditedAt > 0L) {
                        Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                        Text("Last edited", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Text(
                            android.text.format.DateUtils.getRelativeTimeSpanString(
                                overview.lastEditedAt,
                                System.currentTimeMillis(),
                                android.text.format.DateUtils.MINUTE_IN_MILLIS
                            ).toString(),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium
                        )
                    }
                    Text(
                        "Counts are limited to this workspace. Archived and trashed entries keep their nested content; attachments include active, archived, and trashed items.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, onClick = { showWorkspaceOverview = false }) { Text("Done") }
            }
        )
    }

    if (showCreateWorkspaceDialog) {
        AlertDialog(
            onDismissRequest = { showCreateWorkspaceDialog = false },
            title = { Text("New workspace") },
            text = {
                OutlinedTextField(shape = RectangleShape, value = newWorkspaceName, onValueChange = { newWorkspaceName = it }, label = { Text("Workspace name") }, singleLine = true)
            },
            confirmButton = { OutlinedButton(shape = RectangleShape, onClick = { createWorkspace(newWorkspaceName) }) { Text("Create") } },
            dismissButton = { OutlinedButton(shape = RectangleShape, onClick = { showCreateWorkspaceDialog = false }) { Text("Cancel") } }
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
                    OutlinedButton(shape = RectangleShape, onClick = {
                        renameWorkspaceName = targetWorkspace?.name ?: ""
                        showWorkspaceActions = false
                        showRenameWorkspaceDialog = true
                    }) { Text("Rename") }
                    OutlinedButton(shape = RectangleShape, 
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
                OutlinedButton(shape = RectangleShape, onClick = { showWorkspaceActions = false; workspaceActionTargetId = null }) { Text("Cancel") }
            }
        )
    }

    if (showRenameWorkspaceDialog) {
        AlertDialog(
            onDismissRequest = { showRenameWorkspaceDialog = false },
            title = { Text("Rename workspace") },
            text = {
                OutlinedTextField(shape = RectangleShape, value = renameWorkspaceName, onValueChange = { renameWorkspaceName = it }, label = { Text("Workspace name") }, singleLine = true)
            },
            confirmButton = { OutlinedButton(shape = RectangleShape, onClick = { renameActiveWorkspace(renameWorkspaceName) }) { Text("Save") } },
            dismissButton = { OutlinedButton(shape = RectangleShape, onClick = { showRenameWorkspaceDialog = false }) { Text("Cancel") } }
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
                    OutlinedTextField(shape = RectangleShape, value = deleteWorkspaceConfirmation, onValueChange = { deleteWorkspaceConfirmation = it }, label = { Text("Workspace name") }, singleLine = true)
                }
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, 
                    enabled = workspaceActionTargetId != null && workspaces.size > 1 && deleteWorkspaceConfirmation == (workspaces.firstOrNull { it.id == workspaceActionTargetId }?.name ?: ""),
                    onClick = { deleteActiveWorkspace() },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("Delete permanently") }
            },
            dismissButton = { OutlinedButton(shape = RectangleShape, onClick = { showDeleteWorkspaceDialog = false }) { Text("Cancel") } }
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
                    OutlinedTextField(shape = RectangleShape, 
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
            dismissButton = { OutlinedButton(shape = RectangleShape, onClick = { showContentLinkPicker = false }) { Text("Cancel") } }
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
                    OutlinedTextField(shape = RectangleShape, 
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
                    OutlinedTextField(shape = RectangleShape, 
                        value = relationshipLabelDraft,
                        onValueChange = { relationshipLabelDraft = it },
                        label = { Text("Relationship type") },
                        placeholder = { Text("e.g. depends on, contains, influences") },
                        modifier = Modifier.fillMaxWidth(),
                        singleLine = true
                    )
                    OutlinedTextField(shape = RectangleShape, 
                        value = relationshipDescriptionDraft,
                        onValueChange = { relationshipDescriptionDraft = it },
                        label = { Text("Description (optional)") },
                        modifier = Modifier.fillMaxWidth(),
                        minLines = 2
                    )
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("Directional", modifier = Modifier.weight(1f))
                        OutlinedButton(shape = RectangleShape, 
                            onClick = { relationshipIsDirectional = !relationshipIsDirectional },
                            contentPadding = PaddingValues(horizontal = 8.dp)
                        ) { Text(if (relationshipIsDirectional) "On" else "Off") }
                    }
                }
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, 
                    enabled = relationshipTargetId != null &&
                        relationshipTargetId != currentRelationshipItemId &&
                        relationshipLabelDraft.isNotBlank(),
                    onClick = { saveRelationship(currentRelationshipItemId) }
                ) { Text("Save") }
            },
            dismissButton = {
                OutlinedButton(shape = RectangleShape, onClick = { showRelationshipDialog = false; editingRelationshipId = null }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showTagBrowserDialog) {
        AlertDialog(
            onDismissRequest = { showTagBrowserDialog = false },
            title = { Text("Browse tags") },
            text = {
                if (tagCounts.isEmpty()) {
                    Text(
                        "No tags yet. Open any item in Edit Mode to add its first tag.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    LazyColumn(modifier = Modifier.heightIn(max = 360.dp)) {
                        items(tagCounts, key = { it.first.lowercase() }) { (tag, count) ->
                            DropdownMenuItem(
                                text = {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text("#$tag", modifier = Modifier.weight(1f))
                                        Text(
                                            count.toString(),
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                },
                                onClick = {
                                    selectedTagFilter = tag
                                    showTagBrowserDialog = false
                                    searchQuery = ""
                                    searchFilterPkgId = null
                                    showStarredOnly = false
                                    showRecentOnly = false
                                    showRecentlyEditedOnly = false
                                }
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Row {
                    if (isEditMode) {
                        OutlinedButton(shape = RectangleShape, onClick = {
                            showTagBrowserDialog = false
                            showTagManagerDialog = true
                        }) { Text("Manage tags") }
                    }
                    OutlinedButton(shape = RectangleShape, onClick = { showTagBrowserDialog = false }) { Text("Close") }
                }
            }
        )
    }

    if (showTagManagerDialog) {
        AlertDialog(
            onDismissRequest = { showTagManagerDialog = false },
            title = { Text("Manage tags") },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 440.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "Tags are managed across this entire workspace, including archived and deleted items.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (allTagCounts.isEmpty()) {
                        Text(
                            "No tags to manage yet. Add tags from any item page in Edit Mode.",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        allTagCounts.forEach { (tag, count) ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("#$tag", fontWeight = FontWeight.Medium)
                                    Text(
                                        "$count " + if (count == 1) "item" else "items",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                OutlinedButton(shape = RectangleShape, onClick = {
                                    tagRenameTarget = tag
                                    tagRenameDraft = tag
                                    showTagManagerDialog = false
                                    showTagRenameDialog = true
                                }) { Text("Rename") }
                                OutlinedButton(shape = RectangleShape, 
                                    onClick = {
                                        tagDeleteTarget = tag
                                        showTagManagerDialog = false
                                        showTagDeleteDialog = true
                                    },
                                    colors = ButtonDefaults.textButtonColors(
                                        contentColor = MaterialTheme.colorScheme.error
                                    )
                                ) { Text("Remove") }
                            }
                            Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.25f))
                        }
                    }
                }
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, onClick = { showTagManagerDialog = false }) { Text("Done") }
            }
        )
    }

    if (showTagRenameDialog) {
        AlertDialog(
            onDismissRequest = {
                showTagRenameDialog = false
                showTagManagerDialog = true
            },
            title = { Text("Rename tag") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(shape = RectangleShape, 
                        value = tagRenameDraft,
                        onValueChange = { tagRenameDraft = it.take(80) },
                        label = { Text("New tag name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        "The name is updated everywhere in this workspace. If the new name already exists, matching tags are merged.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, 
                    enabled = normalizeManagedTag(tagRenameDraft).isNotBlank(),
                    onClick = {
                        tagRenameTarget?.let { renameWorkspaceTag(it, tagRenameDraft) }
                        showTagRenameDialog = false
                        showTagManagerDialog = true
                    }
                ) { Text("Save") }
            },
            dismissButton = {
                OutlinedButton(shape = RectangleShape, onClick = {
                    showTagRenameDialog = false
                    showTagManagerDialog = true
                }) { Text("Cancel") }
            }
        )
    }

    if (showTagDeleteDialog) {
        val targetTag = tagDeleteTarget
        AlertDialog(
            onDismissRequest = {
                showTagDeleteDialog = false
                showTagManagerDialog = true
            },
            title = { Text("Remove tag?") },
            text = {
                Text(
                    "Remove #${targetTag ?: ""} from every item in this workspace? " +
                        "Items and their content will remain unchanged."
                )
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, 
                    onClick = {
                        targetTag?.let { deleteWorkspaceTag(it) }
                        showTagDeleteDialog = false
                        showTagManagerDialog = true
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) { Text("Remove tag") }
            },
            dismissButton = {
                OutlinedButton(shape = RectangleShape, onClick = {
                    showTagDeleteDialog = false
                    showTagManagerDialog = true
                }) { Text("Cancel") }
            }
        )
    }

    if (showFilterDialog) {
        val filteredCollections = packages.filter { it.title.contains(filterSearchQuery, ignoreCase = true) }
        AlertDialog(
            onDismissRequest = { showFilterDialog = false }, title = { Text("Filter Items") },
            text = { Column { OutlinedTextField(shape = RectangleShape, value = filterSearchQuery, onValueChange = { filterSearchQuery = it }, label = { Text("Search...") }, modifier = Modifier.fillMaxWidth(), singleLine = true); Spacer(Modifier.height(12.dp)); LazyColumn(modifier = Modifier.heightIn(max = 300.dp)) { item { DropdownMenuItem(text = { Text("All Items", fontWeight = FontWeight.Bold) }, onClick = { searchFilterPkgId = null; showFilterDialog = false }); Divider() }; items(filteredCollections) { pkg -> DropdownMenuItem(text = { Text(pkg.title) }, onClick = { searchFilterPkgId = pkg.id; showFilterDialog = false }) } } } },
            confirmButton = { OutlinedButton(shape = RectangleShape, onClick = { showFilterDialog = false }) { Text("Close") } }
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
                    OutlinedTextField(shape = RectangleShape, value = transferSearchQuery, onValueChange = { transferSearchQuery = it }, label = { Text(if (currentTargetPkg == null) "Search items..." else "Search items...") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    Spacer(Modifier.height(8.dp))
                    if (currentTargetPkg != null) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)) {
                            OutlinedButton(shape = RectangleShape, onClick = { if (currentTargetPath.isNotEmpty()) transferNodePathIds = transferNodePathIds.dropLast(1) else transferTargetPkgId = null }) { Text("← Back") }
                            Spacer(Modifier.weight(1f))
                            OutlinedButton(shape = RectangleShape, onClick = {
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
                            items(filteredPkgs) { pkg -> OutlinedButton(shape = RectangleShape, onClick = { transferTargetPkgId = pkg.id; transferNodePathIds = emptyList() }, modifier = Modifier.fillMaxWidth()) { Text(pkg.title, modifier = Modifier.fillMaxWidth().padding(8.dp)) } }
                        } else {
                            val filteredNodes = currentTargetNodes.filter { it.title.contains(transferSearchQuery, ignoreCase = true) }
                            items(filteredNodes) { node -> OutlinedButton(shape = RectangleShape, onClick = { transferNodePathIds = transferNodePathIds + node.id }, modifier = Modifier.fillMaxWidth()) { Text(node.title, modifier = Modifier.fillMaxWidth().padding(8.dp)) } }
                        }
                    }
                }
            }, confirmButton = {}, dismissButton = { OutlinedButton(shape = RectangleShape, onClick = { showTransferDialog = false }) { Text("Cancel") } }
        )
    }


    if (showAiImportDialog) {
        val parsedPreview = aiImportPreviewResult?.getOrNull()
        val parseError = aiImportPreviewResult?.exceptionOrNull()?.message
        AlertDialog(
            onDismissRequest = { showAiImportDialog = false },
            title = { Text("AI Import") },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 560.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        "1. Choose a subject",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    OutlinedTextField(
                        shape = RectangleShape,
                        value = aiImportTopic,
                        onValueChange = { aiImportTopic = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text("Topic or subject") },
                        placeholder = { Text("For example: Astronomy") },
                        singleLine = true
                    )
                    OutlinedButton(
                        shape = RectangleShape,
                        enabled = aiImportTopic.isNotBlank(),
                        onClick = {
                            val subject = aiImportTopic.trim().replace("\"", "\\\"")
                            val prompt = AI_PROMPT.replace(
                                "Create a comprehensive, deeply hierarchical Knowledge Outline of \"\".",
                                "Create a comprehensive, deeply hierarchical Knowledge Outline of \"" + subject + "\"."
                            )
                            clipboardManager.setText(AnnotatedString(prompt))
                            Toast.makeText(context, "Topic-specific AI prompt copied.", Toast.LENGTH_SHORT).show()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Copy AI prompt")
                    }
                    Text(
                        "Paste the prompt into your AI chat. Ask it to finish every part, then copy the complete outline.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Divider(color = MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                    Text(
                        "2. Paste the AI response",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                    OutlinedTextField(
                        shape = RectangleShape,
                        value = aiImportResponse,
                        onValueChange = { aiImportResponse = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 190.dp, max = 280.dp),
                        placeholder = { Text("Paste the complete numbered outline here...") },
                        minLines = 8,
                        maxLines = 16
                    )

                    when {
                        aiImportResponse.isBlank() -> {
                            Text(
                                "The result will be imported as one new root item, keeping its nested categories and subcategories.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        parsedPreview != null -> {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Text(
                                    "Ready to import",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(parsedPreview.item.title, fontWeight = FontWeight.SemiBold)
                                Text(
                                    parsedPreview.nodeCount.toString() + " nested items • " +
                                        parsedPreview.hierarchyLevels.toString() + " levels",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (parsedPreview.ignoredLines > 0) {
                                    Text(
                                        parsedPreview.ignoredLines.toString() + " non-outline lines will be skipped.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                if (parsedPreview.adjustedLevels > 0) {
                                    Text(
                                        parsedPreview.adjustedLevels.toString() + " hierarchy jumps were normalized to keep every item attached.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                        else -> {
                            Text(
                                parseError ?: "The outline format could not be recognized. Check that the root topic and numbered items are included.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            },
            confirmButton = {
                OutlinedButton(
                    shape = RectangleShape,
                    enabled = parsedPreview != null,
                    onClick = {
                        parsedPreview?.let { parsed ->
                            packages = packages + parsed.item
                            saveData()
                            showAiImportDialog = false
                            aiImportTopic = ""
                            aiImportResponse = ""
                            Toast.makeText(
                                context,
                                "Imported \"" + parsed.item.title + "\" with " +
                                    parsed.nodeCount + " nested items.",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                ) { Text("Import as new item") }
            },
            dismissButton = {
                OutlinedButton(
                    shape = RectangleShape,
                    onClick = { showAiImportDialog = false }
                ) { Text("Cancel") }
            }
        )
    }

    if (showPasteDialog) {
        AlertDialog(
            onDismissRequest = { showPasteDialog = false }, title = { Text("Paste Text Structure") },
            text = { Column { Text("Paste your numbered text below.", fontSize = 12.sp, color = MaterialTheme.colorScheme.outline); Spacer(Modifier.height(8.dp)); OutlinedTextField(shape = RectangleShape, value = pasteText, onValueChange = { pasteText = it }, modifier = Modifier.fillMaxWidth().height(250.dp), singleLine = false, maxLines = 20) } },
            confirmButton = {
                OutlinedButton(
                    shape = RectangleShape,
                    enabled = pasteText.isNotBlank(),
                    onClick = {
                        if (parseAndImport(pasteText)) {
                            pasteText = ""
                            showPasteDialog = false
                        }
                    }
                ) { Text("Import") }
            },
            dismissButton = { OutlinedButton(shape = RectangleShape, onClick = { showPasteDialog = false }) { Text("Cancel") } }
        )
    }

    if (showRenameDialog) {
        AlertDialog(
            onDismissRequest = { showRenameDialog = false }, title = { Text("Rename item") },
            text = { OutlinedTextField(shape = RectangleShape, value = renameText, onValueChange = { renameText = it }, label = { Text("Enter new name") }, singleLine = true) },
            confirmButton = { OutlinedButton(shape = RectangleShape, onClick = { if (renameText.isNotBlank() && renameTargetId != null) { if (isRenamingCollection) packages.find { it.id == renameTargetId }?.title = renameText else packages.forEach { renameNode(it.nodes, renameTargetId!!, renameText) }; saveData(); showRenameDialog = false; selectionMode = false; selectedNodeIds = emptySet() } }) { Text("Save") } },
            dismissButton = { OutlinedButton(shape = RectangleShape, onClick = { showRenameDialog = false }) { Text("Cancel") } }
        )
    }

    if (showAddNodeDialog && isEditMode) {
        AlertDialog(
            onDismissRequest = { showAddNodeDialog = false }, title = { Text("New Item") },
            text = {
                Column {
                    OutlinedTextField(shape = RectangleShape, value = newNodeTitle, onValueChange = { newNodeTitle = it }, label = { Text("Enter name") }, singleLine = true)
                    OutlinedButton(shape = RectangleShape, onClick = {
                        templateTargetIsRoot = false
                        templateTargetPackageId = selectedPkg?.id
                        templateTargetParentNodeId = currentPath.lastOrNull()?.id
                        showAddNodeDialog = false
                        showTemplatePickerDialog = true
                    }) { Text("Use a template…") }
                }
            },
            confirmButton = { OutlinedButton(shape = RectangleShape, onClick = { if (newNodeTitle.isNotBlank()) { val newNodes = if (currentPath.isEmpty()) selectedPkg?.nodes else currentPath.last().nodes; newNodes?.add(Node(title = newNodeTitle, lastEditedAt = System.currentTimeMillis())); saveData(); newNodeTitle = ""; showAddNodeDialog = false } }) { Text("Create") } },
            dismissButton = { OutlinedButton(shape = RectangleShape, onClick = { showAddNodeDialog = false }) { Text("Cancel") } }
        )
    }

    if (showSaveTemplateDialog && selectedPkg != null && isEditMode) {
        AlertDialog(
            onDismissRequest = { showSaveTemplateDialog = false },
            title = { Text("Save item as template") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        "The template keeps the hierarchy, custom-field names, and tags, but clears notes, links, and attachments.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        style = MaterialTheme.typography.bodySmall
                    )
                    OutlinedTextField(shape = RectangleShape, 
                        value = saveTemplateName,
                        onValueChange = { saveTemplateName = it.take(60) },
                        label = { Text("Template name") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, 
                    enabled = saveTemplateName.isNotBlank(),
                    onClick = { saveCurrentItemAsTemplate(saveTemplateName) }
                ) { Text("Save template") }
            },
            dismissButton = {
                OutlinedButton(shape = RectangleShape, onClick = { showSaveTemplateDialog = false }) { Text("Cancel") }
            }
        )
    }

    if (showLinkIntegrityDialog) {
        val report = remember(packages, relationships) {
            inspectLinkIntegrity(packages, relationships)
        }
        AlertDialog(
            onDismissRequest = { showLinkIntegrityDialog = false },
            title = { Text("Link integrity") },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 420.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (!report.hasIssues) {
                        Text(
                            "Everything looks good. No broken internal links or relationships were found.",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        Text(
                            "${report.brokenContentLinkIds.size} broken internal " +
                                if (report.brokenContentLinkIds.size == 1) "link" else "links",
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            "${report.brokenRelationshipIds.size} relationship " +
                                if (report.brokenRelationshipIds.size == 1) "references a missing item." else "references point to missing items."
                        )
                        if (report.affectedItemTitles.isNotEmpty()) {
                            Text(
                                "Affected items",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            report.affectedItemTitles.forEach { title ->
                                Text("• $title", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                        Text(
                            "Repair removes only invalid links and relationships. Your items, notes, and attachments are not deleted.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            },
            confirmButton = {
                if (report.hasIssues) {
                    OutlinedButton(shape = RectangleShape, onClick = {
                        val brokenLinkIds = report.brokenContentLinkIds
                        val brokenRelationshipIds = report.brokenRelationshipIds
                        var removedLinks = 0
                        fun repairNodes(nodes: List<Node>) {
                            nodes.forEach { node ->
                                val kept = node.contentLinks.filterNot { link ->
                                    val remove = link.id in brokenLinkIds
                                    if (remove) removedLinks++
                                    remove
                                }
                                node.contentLinks = kept.toMutableList()
                                repairNodes(node.nodes)
                            }
                        }
                        packages.forEach { pkg ->
                            val kept = pkg.contentLinks.filterNot { link ->
                                val remove = link.id in brokenLinkIds
                                if (remove) removedLinks++
                                remove
                            }
                            pkg.contentLinks = kept.toMutableList()
                            repairNodes(pkg.nodes)
                        }
                        relationships = relationships.filterNot { it.id in brokenRelationshipIds }
                        saveData(markAsEdited = false)
                        saveRelationships()
                        showLinkIntegrityDialog = false
                        Toast.makeText(
                            context,
                            "Removed $removedLinks broken links and ${brokenRelationshipIds.size} broken relationships",
                            Toast.LENGTH_LONG
                        ).show()
                    }) { Text("Repair links") }
                } else {
                    OutlinedButton(shape = RectangleShape, onClick = { showLinkIntegrityDialog = false }) { Text("Done") }
                }
            },
            dismissButton = {
                if (report.hasIssues) {
                    OutlinedButton(shape = RectangleShape, onClick = { showLinkIntegrityDialog = false }) { Text("Cancel") }
                }
            }
        )
    }

    if (showTemplateManagerDialog) {
        AlertDialog(
            onDismissRequest = { showTemplateManagerDialog = false },
            title = { Text("Manage templates") },
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 480.dp)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (itemTemplates.isEmpty()) {
                        Text(
                            "No saved templates yet. Open an item in Edit Mode and choose Save as template.",
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        Text(
                            "${itemTemplates.size} saved " + if (itemTemplates.size == 1) "template" else "templates",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        itemTemplates.sortedBy { it.name.lowercase() }.forEach { template ->
                            Column(modifier = Modifier.fillMaxWidth()) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clickable {
                                                templateTargetIsRoot = true
                                                templateTargetPackageId = null
                                                templateTargetParentNodeId = null
                                                pendingTemplateId = template.id
                                                newTemplateItemTitle = template.name
                                                showTemplateManagerDialog = false
                                                showApplyTemplateDialog = true
                                            }
                                            .padding(vertical = 8.dp)
                                    ) {
                                        Text(template.name, fontWeight = FontWeight.SemiBold)
                                        Text(
                                            "Reusable item structure",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    OutlinedButton(shape = RectangleShape, onClick = {
                                        templateRenameTargetId = template.id
                                        templateRenameDraft = template.name
                                        showTemplateManagerDialog = false
                                        showTemplateRenameDialog = true
                                    }) { Text("Rename") }
                                    OutlinedButton(shape = RectangleShape, 
                                        onClick = {
                                            templateDeleteTargetId = template.id
                                            showTemplateManagerDialog = false
                                            showTemplateDeleteDialog = true
                                        },
                                        colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                                    ) { Text("Delete") }
                                }
                                Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, onClick = { showTemplateManagerDialog = false }) { Text("Done") }
            }
        )
    }

    if (showTemplateRenameDialog) {
        val template = itemTemplates.firstOrNull { it.id == templateRenameTargetId }
        AlertDialog(
            onDismissRequest = {
                showTemplateRenameDialog = false
                templateRenameTargetId = null
                templateRenameDraft = ""
                showTemplateManagerDialog = true
            },
            title = { Text("Rename template") },
            text = {
                OutlinedTextField(shape = RectangleShape, 
                    value = templateRenameDraft,
                    onValueChange = { templateRenameDraft = it.take(60) },
                    label = { Text("Template name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, 
                    enabled = template != null && templateRenameDraft.isNotBlank(),
                    onClick = {
                        templateRenameTargetId?.let { renameItemTemplate(it, templateRenameDraft) }
                    }
                ) { Text("Save") }
            },
            dismissButton = {
                OutlinedButton(shape = RectangleShape, onClick = {
                    showTemplateRenameDialog = false
                    templateRenameTargetId = null
                    templateRenameDraft = ""
                    showTemplateManagerDialog = true
                }) { Text("Cancel") }
            }
        )
    }

    if (showTemplateDeleteDialog) {
        val template = itemTemplates.firstOrNull { it.id == templateDeleteTargetId }
        AlertDialog(
            onDismissRequest = {
                showTemplateDeleteDialog = false
                templateDeleteTargetId = null
                showTemplateManagerDialog = true
            },
            title = { Text("Delete template?") },
            text = {
                Text(
                    "${template?.name ?: "This template"} will be removed from this workspace. Items already created from it will not be affected."
                )
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, 
                    enabled = template != null,
                    onClick = { templateDeleteTargetId?.let { deleteItemTemplate(it) } },
                    colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)
                ) { Text("Delete template") }
            },
            dismissButton = {
                OutlinedButton(shape = RectangleShape, onClick = {
                    showTemplateDeleteDialog = false
                    templateDeleteTargetId = null
                    showTemplateManagerDialog = true
                }) { Text("Cancel") }
            }
        )
    }

    if (showTemplatePickerDialog) {
        AlertDialog(
            onDismissRequest = { showTemplatePickerDialog = false },
            title = { Text("Choose a template") },
            text = {
                if (itemTemplates.isEmpty()) {
                    Text(
                        "No saved templates yet. Open an item in Edit Mode and choose Save as template.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    LazyColumn(modifier = Modifier.heightIn(max = 380.dp)) {
                        items(itemTemplates, key = { it.id }) { template ->
                            Column {
                                Row(
                                    modifier = Modifier.fillMaxWidth().clickable {
                                        pendingTemplateId = template.id
                                        newTemplateItemTitle = template.name
                                        showTemplatePickerDialog = false
                                        showApplyTemplateDialog = true
                                    }.padding(vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(template.name, fontWeight = FontWeight.Medium)
                                        Text(
                                            "Reusable item structure",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                    Text("›", fontSize = 22.sp, color = MaterialTheme.colorScheme.outline)
                                }
                                Divider(color = MaterialTheme.colorScheme.surfaceVariant)
                            }
                        }
                    }
                }
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, onClick = { showTemplatePickerDialog = false }) { Text("Close") }
            }
        )
    }

    if (showApplyTemplateDialog) {
        val chosenTemplate = itemTemplates.firstOrNull { it.id == pendingTemplateId }
        AlertDialog(
            onDismissRequest = { showApplyTemplateDialog = false; pendingTemplateId = null },
            title = { Text("Create from template") },
            text = {
                OutlinedTextField(shape = RectangleShape, 
                    value = newTemplateItemTitle,
                    onValueChange = { newTemplateItemTitle = it.take(120) },
                    label = { Text("New item name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                OutlinedButton(shape = RectangleShape, 
                    enabled = chosenTemplate != null && newTemplateItemTitle.isNotBlank(),
                    onClick = { chosenTemplate?.let { createItemFromTemplate(it, newTemplateItemTitle) } }
                ) { Text("Create") }
            },
            dismissButton = {
                OutlinedButton(shape = RectangleShape, onClick = { showApplyTemplateDialog = false; pendingTemplateId = null }) { Text("Cancel") }
            }
        )
    }

    if (showAddCollectionDialog && isEditMode) {
        AlertDialog(
            onDismissRequest = { showAddCollectionDialog = false }, title = { Text("New Item") },
            text = {
                Column {
                    OutlinedTextField(shape = RectangleShape, value = newCollectionTitle, onValueChange = { newCollectionTitle = it }, label = { Text("Item name") }, singleLine = true)
                    OutlinedButton(shape = RectangleShape, onClick = {
                        templateTargetIsRoot = true
                        templateTargetPackageId = null
                        templateTargetParentNodeId = null
                        showAddCollectionDialog = false
                        showTemplatePickerDialog = true
                    }) { Text("Use a template…") }
                }
            },
            confirmButton = { OutlinedButton(shape = RectangleShape, onClick = { if (isEditMode && newCollectionTitle.isNotBlank()) { packages = packages + LibraryPackage(title = newCollectionTitle, lastEditedAt = System.currentTimeMillis()); saveData(); newCollectionTitle = ""; showAddCollectionDialog = false } }) { Text("Create") } },
            dismissButton = { OutlinedButton(shape = RectangleShape, onClick = { showAddCollectionDialog = false }) { Text("Cancel") } }
        )
    }
}

@Composable
fun CustomThemeSwitch(isDarkMode: Boolean, onToggle: (Boolean) -> Unit) {
    OutlinedButton(shape = RectangleShape, 
        onClick = { onToggle(!isDarkMode) },
        contentPadding = PaddingValues(horizontal = 8.dp)
    ) {
        Text(if (isDarkMode) "Dark mode" else "Light mode")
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

@Composable
fun FlatToolbarAction(
    label: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary,
    drawSeparator: Boolean,
    onClick: () -> Unit
) {
    val separatorColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.65f)
    Box(
        modifier = modifier
            .fillMaxHeight()
            .drawBehind {
                if (drawSeparator) {
                    val separatorWidth = 1.dp.toPx()
                    val x = size.width - separatorWidth / 2f
                    drawLine(
                        color = separatorColor,
                        start = Offset(x, 0f),
                        end = Offset(x, size.height),
                        strokeWidth = separatorWidth
                    )
                }
            }
            .clickable(onClick = onClick)
            .padding(horizontal = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            label,
            color = color,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Clip
        )
    }
}

@Composable
fun FlatSection(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
    ) {
        content()
    }
}

@Composable
fun FlatFilterOption(
    selected: Boolean,
    onClick: () -> Unit,
    label: @Composable () -> Unit
) {
    val separatorColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)
    val selectedColor = MaterialTheme.colorScheme.primary
    Row(
        modifier = Modifier
            .background(
                if (selected) selectedColor.copy(alpha = 0.10f)
                else MaterialTheme.colorScheme.surface
            )
            .drawBehind {
                val separatorWidth = 1.dp.toPx()
                val separatorX = size.width - separatorWidth / 2f
                drawLine(
                    color = separatorColor,
                    start = Offset(separatorX, 0f),
                    end = Offset(separatorX, size.height),
                    strokeWidth = separatorWidth
                )
                if (selected) {
                    val accentWidth = 2.dp.toPx()
                    val accentY = size.height - accentWidth / 2f
                    drawLine(
                        color = selectedColor,
                        start = Offset(0f, accentY),
                        end = Offset(size.width, accentY),
                        strokeWidth = accentWidth
                    )
                }
            }
            .clickable(onClick = onClick)
            .heightIn(min = 48.dp)
            .padding(horizontal = 14.dp, vertical = 11.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        label()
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
    val visibleChildCount = node.nodes.count { child ->
        !child.isArchived && !child.isDeleted
    }
    val bgColor = if (isSelected) MaterialTheme.colorScheme.primaryContainer else if (offsetY != 0f) MaterialTheme.colorScheme.surfaceVariant else MaterialTheme.colorScheme.surface

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
            .background(bgColor)
            .graphicsLayer { translationY = offsetY; shadowElevation = 0f }
            .zIndex(if (offsetY != 0f) 1f else 0f)
    ) {
        Surface(color = bgColor, modifier = Modifier.fillMaxWidth()) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .combinedClickable(onClick = onClick, onLongClick = { if (isEditMode) onLongPress(node) })
                    .padding(start = 16.dp + (depth * 12).dp, end = 16.dp, top = 12.dp, bottom = 12.dp)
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
                if (visibleChildCount > 0) {
                    Text(
                        visibleChildCount.toString(),
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 8.dp)
                    )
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
    }
}

data class WorkspaceOverviewStats(
    val activeItems: Int = 0,
    val archivedItems: Int = 0,
    val trashedItems: Int = 0,
    val topLevelCollections: Int = 0,
    val nestedItems: Int = 0,
    val starredItems: Int = 0,
    val uniqueTags: Int = 0,
    val relationships: Int = 0,
    val templates: Int = 0,
    val lastEditedAt: Long = 0L
)

fun calculateWorkspaceStats(
    packages: List<LibraryPackage>,
    relationships: List<ItemRelationship>,
    templates: List<ItemTemplate>
): WorkspaceOverviewStats {
    var activeItems = 0
    var archivedItems = 0
    var trashedItems = 0
    var topLevelCollections = 0
    var nestedItems = 0
    var starredItems = 0
    var lastEditedAt = 0L
    val tags = linkedSetOf<String>()

    fun collectTags(itemTags: List<String>) {
        itemTags.map { it.trim().removePrefix("#").trim() }
            .filter { it.isNotBlank() }
            .forEach { tags.add(it.lowercase()) }
    }

    fun collectNode(node: Node, parentArchived: Boolean, parentDeleted: Boolean) {
        val deleted = parentDeleted || node.isDeleted
        val archived = parentArchived || node.isArchived
        if (node.isDeleted) trashedItems++
        if (!deleted) {
            if (archived) {
                archivedItems++
            } else {
                activeItems++
                nestedItems++
                if (node.isMarked) starredItems++
                collectTags(node.tags)
            }
        }
        if (node.lastEditedAt > lastEditedAt) lastEditedAt = node.lastEditedAt
        node.nodes.forEach { child -> collectNode(child, archived, deleted) }
    }

    packages.forEach { pkg ->
        if (pkg.isDeleted) trashedItems++
        if (!pkg.isDeleted) {
            if (pkg.isArchived) {
                archivedItems++
            } else {
                activeItems++
                topLevelCollections++
                if (pkg.isMarked) starredItems++
                collectTags(pkg.tags)
            }
        }
        if (pkg.lastEditedAt > lastEditedAt) lastEditedAt = pkg.lastEditedAt
        pkg.nodes.forEach { node -> collectNode(node, pkg.isArchived, pkg.isDeleted) }
    }

    return WorkspaceOverviewStats(
        activeItems = activeItems,
        archivedItems = archivedItems,
        trashedItems = trashedItems,
        topLevelCollections = topLevelCollections,
        nestedItems = nestedItems,
        starredItems = starredItems,
        uniqueTags = tags.size,
        relationships = relationships.size,
        templates = templates.size,
        lastEditedAt = lastEditedAt
    )
}

@Composable
fun WorkspaceOverviewStatRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.65f))
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
    }
}

fun countNodes(nodes: List<Node>): Int {
    var count = nodes.size
    nodes.forEach { count += countNodes(it.nodes) }
    return count
}
