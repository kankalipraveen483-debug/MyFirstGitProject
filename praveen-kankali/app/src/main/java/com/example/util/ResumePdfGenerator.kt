package com.example.util

import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Shader
import android.graphics.Typeface
import android.graphics.pdf.PdfDocument
import android.net.Uri
import androidx.core.content.FileProvider
import com.example.data.PortfolioData
import java.io.File
import java.io.FileOutputStream
import java.io.OutputStream

object ResumePdfGenerator {

    const val DEFAULT_FILE_NAME = "Praveen_Kankali_Resume_Placeholder.pdf"

    fun writePlaceholderResumeToUri(context: Context, uri: Uri): Result<Unit> = runCatching {
        context.contentResolver.openOutputStream(uri)?.use { out ->
            generatePdfToStream(out)
        } ?: error("Unable to open output stream for selected destination.")
    }

    fun generateShareableCachePdf(context: Context): Result<Uri> = runCatching {
        val resumeDir = File(context.cacheDir, "resumes").apply { mkdirs() }
        val pdfFile = File(resumeDir, DEFAULT_FILE_NAME)
        FileOutputStream(pdfFile).use { out ->
            generatePdfToStream(out)
        }
        FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            pdfFile
        )
    }

    private fun generatePdfToStream(outputStream: OutputStream) {
        val document = PdfDocument()
        // Standard A4-like proportion at 72 DPI
        val pageWidth = 595
        val pageHeight = 842
        val pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, 1).create()
        val page = document.startPage(pageInfo)
        val canvas: Canvas = page.canvas

        drawResumePage(canvas, pageWidth, pageHeight)

        document.finishPage(page)
        document.writeTo(outputStream)
        document.close()
    }

    private fun drawResumePage(canvas: Canvas, width: Int, height: Int) {
        val margin = 42f
        val contentWidth = width - margin * 2

        // Clean light-paper PDF background for crisp printing & readability
        canvas.drawColor(Color.WHITE)

        // Header banner with futuristic dark-to-indigo gradient
        val headerHeight = 122f
        val headerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, 0f, width.toFloat(), headerHeight,
                intArrayOf(
                    Color.rgb(11, 16, 36),
                    Color.rgb(30, 27, 75),
                    Color.rgb(15, 35, 66)
                ),
                floatArrayOf(0f, 0.55f, 1f),
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, 0f, width.toFloat(), headerHeight, headerPaint)

        // Accent bar under header
        val accentBarPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            shader = LinearGradient(
                0f, 0f, width.toFloat(), 0f,
                intArrayOf(
                    Color.rgb(168, 85, 247),
                    Color.rgb(59, 130, 246),
                    Color.rgb(0, 245, 255)
                ),
                null,
                Shader.TileMode.CLAMP
            )
        }
        canvas.drawRect(0f, headerHeight - 4f, width.toFloat(), headerHeight, accentBarPaint)

        val namePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.WHITE
            textSize = 26f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        val subtitlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(103, 232, 249)
            textSize = 11.5f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        val contactHeaderPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(203, 213, 225)
            textSize = 9.5f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }
        val placeholderTagPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(251, 191, 36)
            textSize = 8.5f
            typeface = Typeface.create(Typeface.MONOSPACE, Typeface.BOLD)
        }

        canvas.drawText(PortfolioData.FULL_NAME, margin, 44f, namePaint)
        canvas.drawText(PortfolioData.SUBTITLE_FULL, margin, 64f, subtitlePaint)
        canvas.drawText(
            "Email: ${PortfolioData.Placeholders.EMAIL}  |  GitHub: ${PortfolioData.Placeholders.GITHUB_DISPLAY}",
            margin,
            84f,
            contactHeaderPaint
        )
        canvas.drawText(
            "LinkedIn: ${PortfolioData.Placeholders.LINKEDIN_DISPLAY}  |  ${PortfolioData.Placeholders.LOCATION}",
            margin,
            99f,
            contactHeaderPaint
        )
        canvas.drawText(
            "[PLACEHOLDER RESUME TEMPLATE — REPLACE WITH YOUR FINAL CV DETAILS]",
            margin,
            113f,
            placeholderTagPaint
        )

        val sectionPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(79, 70, 229)
            textSize = 12.5f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        val dividerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(226, 232, 240)
            strokeWidth = 1.2f
        }
        val itemTitlePaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(15, 23, 42)
            textSize = 11f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD)
        }
        val itemMetaPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(71, 85, 105)
            textSize = 9.8f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.ITALIC)
        }
        val bodyPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(51, 65, 85)
            textSize = 10f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }

        var y = headerHeight + 30f

        fun drawSectionTitle(title: String) {
            canvas.drawText(title.uppercase(), margin, y, sectionPaint)
            y += 6f
            canvas.drawLine(margin, y, width - margin, y, dividerPaint)
            y += 16f
        }

        fun drawWrappedText(text: String, paint: Paint, lineHeight: Float = 14.5f, indent: Float = 0f) {
            val words = text.split(" ")
            val maxW = contentWidth - indent
            val line = StringBuilder()
            for (word in words) {
                val candidate = if (line.isEmpty()) word else "$line $word"
                if (paint.measureText(candidate) <= maxW) {
                    line.clear()
                    line.append(candidate)
                } else {
                    canvas.drawText(line.toString(), margin + indent, y, paint)
                    y += lineHeight
                    line.clear()
                    line.append(word)
                }
            }
            if (line.isNotEmpty()) {
                canvas.drawText(line.toString(), margin + indent, y, paint)
                y += lineHeight
            }
        }

        // PROFILE SUMMARY
        drawSectionTitle("Profile Summary")
        drawWrappedText(PortfolioData.ABOUT_BIO, bodyPaint)
        y += 12f

        // EDUCATION
        drawSectionTitle("Education")
        canvas.drawText(
            "${PortfolioData.EDUCATION.degree} — ${PortfolioData.EDUCATION.specialization}",
            margin,
            y,
            itemTitlePaint
        )
        y += 15f
        canvas.drawText(
            "${PortfolioData.EDUCATION.institution}  |  ${PortfolioData.EDUCATION.status}",
            margin,
            y,
            itemMetaPaint
        )
        y += 15f
        drawWrappedText(PortfolioData.EDUCATION.summary, bodyPaint)
        y += 12f

        // TECHNICAL SKILLS
        drawSectionTitle("Technical Skills")
        val skillsText = PortfolioData.SKILLS.joinToString("  •  ") { "${it.name} (${it.levelTag})" }
        drawWrappedText(skillsText, bodyPaint)
        y += 12f

        // PROJECTS
        drawSectionTitle("Academic & Technical Projects")
        PortfolioData.PROJECTS.forEach { project ->
            canvas.drawText(project.title, margin, y, itemTitlePaint)
            y += 14f
            canvas.drawText("Stack: ${project.techStack.joinToString(", ")}", margin, y, itemMetaPaint)
            y += 14f
            drawWrappedText("• ${project.description}", bodyPaint, indent = 8f)
            y += 8f
        }

        // FOOTER NOTE
        val footerPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = Color.rgb(148, 163, 184)
            textSize = 8.5f
            typeface = Typeface.create(Typeface.SANS_SERIF, Typeface.NORMAL)
        }
        canvas.drawText(
            "Generated from Praveen Kankali Portfolio App • Placeholder Resume Template",
            margin,
            height - 26f,
            footerPaint
        )
    }
}
