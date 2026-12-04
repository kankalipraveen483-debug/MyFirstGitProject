package com.example.data

import androidx.annotation.DrawableRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalanceWallet
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Css
import androidx.compose.material.icons.rounded.DataObject
import androidx.compose.material.icons.rounded.Html
import androidx.compose.material.icons.rounded.Hub
import androidx.compose.material.icons.rounded.Javascript
import androidx.compose.material.icons.rounded.Memory
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Sensors
import androidx.compose.material.icons.rounded.Terminal
import androidx.compose.material.icons.rounded.Web
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.R

enum class PortfolioSection(val label: String) {
    HERO("Home"),
    ABOUT("About"),
    EDUCATION("Education"),
    SKILLS("Skills"),
    PROJECTS("Projects"),
    RESUME("Resume"),
    CONTACT("Contact")
}

enum class SkillCategory(val label: String) {
    ALL("All"),
    LANGUAGES("Languages"),
    WEB("Web Tech"),
    TOOLS("Tools")
}

data class SkillItem(
    val id: String,
    val name: String,
    val category: SkillCategory,
    val proficiency: Float,
    val levelTag: String,
    val description: String,
    val icon: ImageVector
)

data class ProjectItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val description: String,
    val highlights: List<String>,
    val techStack: List<String>,
    val githubUrl: String,
    val isPlaceholderUrl: Boolean = true,
    @DrawableRes val imageRes: Int?,
    val icon: ImageVector,
    val useCustomWireframeArt: Boolean = false
)

data class AboutPillar(
    val title: String,
    val description: String,
    val icon: ImageVector
)

data class EducationRecord(
    val degree: String,
    val specialization: String,
    val institution: String,
    val status: String,
    val summary: String,
    val coursework: List<String>
)

data class SocialPlaceholder(
    val id: String,
    val label: String,
    val displayValue: String,
    val url: String,
    val isPlaceholder: Boolean = true,
    val editHint: String
)

/**
 * Centralized Portfolio Content & Editable Placeholders.
 *
 * Replace the placeholder URLs and email in [Placeholders] with your real links
 * before publishing.
 */
object PortfolioData {

    object Placeholders {
        // TODO: Replace with your real email address
        const val EMAIL = "praveen.kankali.placeholder@example.com"
        // TODO: Replace with your real GitHub profile URL
        const val GITHUB_URL = "https://github.com/your-github-username"
        const val GITHUB_DISPLAY = "github.com/your-github-username"
        // TODO: Replace with your real LinkedIn profile URL
        const val LINKEDIN_URL = "https://linkedin.com/in/your-linkedin-profile"
        const val LINKEDIN_DISPLAY = "linkedin.com/in/your-linkedin-profile"
        // TODO: Replace with your real Phone / Location if desired
        const val LOCATION = "Bengaluru, India"
    }

    const val FULL_NAME = "Praveen Kankali"
    const val MONOGRAM = "PK"
    const val HEADLINE = "Turning Ideas Into Intelligent Solutions."
    val ROTATING_ROLES = listOf(
        "AIML Student",
        "Programmer",
        "Future Innovator"
    )
    const val SUBTITLE_FULL = "AIML Student | Programmer | Future Innovator"

    const val ABOUT_BIO =
        "I am a first-year B.Tech Artificial Intelligence and Machine Learning student at Reva University with a deep curiosity for how intelligent systems learn, reason, and solve real-world problems. Passionate about programming, AI, web development, and emerging technology, I enjoy transforming foundational concepts in C, Python, and modern web interfaces into clean, functional software."

    val ABOUT_PILLARS = listOf(
        AboutPillar(
            title = "AI & Machine Learning",
            description = "Exploring neural foundations, data-driven logic, and intelligent automation.",
            icon = Icons.Rounded.Psychology
        ),
        AboutPillar(
            title = "Core Programming",
            description = "Building algorithmic thinking with structured C logic and versatile Python workflows.",
            icon = Icons.Rounded.Terminal
        ),
        AboutPillar(
            title = "Web Development",
            description = "Crafting responsive, modern user interfaces with HTML, CSS, and JavaScript.",
            icon = Icons.Rounded.Web
        ),
        AboutPillar(
            title = "Future Innovation",
            description = "Bridging software, IoT telemetry, and clean engineering for practical impact.",
            icon = Icons.Rounded.AutoAwesome
        )
    )

    val EDUCATION = EducationRecord(
        degree = "Bachelor of Technology (B.Tech)",
        specialization = "Artificial Intelligence & Machine Learning",
        institution = "Reva University",
        status = "First Year • Current",
        summary = "Building a strong foundation in computational thinking, structured programming, web engineering, and mathematical principles powering modern AI.",
        coursework = listOf(
            "Problem Solving in C",
            "Python Programming",
            "Web Technologies",
            "Engineering Mathematics",
            "AI & Logic Foundations",
            "Version Control"
        )
    )

    val SKILLS = listOf(
        SkillItem(
            id = "c",
            name = "C",
            category = SkillCategory.LANGUAGES,
            proficiency = 0.82f,
            levelTag = "Core Logic",
            description = "Pointers, memory fundamentals, control flow, and structured algorithmic problem solving.",
            icon = Icons.Rounded.Memory
        ),
        SkillItem(
            id = "python",
            name = "Python",
            category = SkillCategory.LANGUAGES,
            proficiency = 0.88f,
            levelTag = "AI & Scripting",
            description = "Data handling, automation scripts, expense analytics, and foundational AI/ML experimentation.",
            icon = Icons.Rounded.DataObject
        ),
        SkillItem(
            id = "html",
            name = "HTML",
            category = SkillCategory.WEB,
            proficiency = 0.90f,
            levelTag = "Semantic Markup",
            description = "Accessible, SEO-friendly document architecture and clean semantic web layouts.",
            icon = Icons.Rounded.Html
        ),
        SkillItem(
            id = "css",
            name = "CSS",
            category = SkillCategory.WEB,
            proficiency = 0.85f,
            levelTag = "Modern Styling",
            description = "Responsive Flexbox/Grid systems, glassmorphism surfaces, gradients, and smooth transitions.",
            icon = Icons.Rounded.Css
        ),
        SkillItem(
            id = "javascript",
            name = "JavaScript",
            category = SkillCategory.WEB,
            proficiency = 0.78f,
            levelTag = "Interactivity",
            description = "DOM manipulation, client-side validation, dynamic UI state, and interactive web logic.",
            icon = Icons.Rounded.Javascript
        ),
        SkillItem(
            id = "git",
            name = "Git",
            category = SkillCategory.TOOLS,
            proficiency = 0.84f,
            levelTag = "Version Control",
            description = "Clean commit histories, branching workflows, and reliable project iteration.",
            icon = Icons.Rounded.Code
        ),
        SkillItem(
            id = "github",
            name = "GitHub",
            category = SkillCategory.TOOLS,
            proficiency = 0.86f,
            levelTag = "Collaboration",
            description = "Repository management, documentation, open-source exploration, and code hosting.",
            icon = Icons.Rounded.Hub
        )
    )

    val PROJECTS = listOf(
        ProjectItem(
            id = "expense-tracker",
            title = "Smart Expense Tracker – Python",
            subtitle = "Personal Finance & Spending Analytics",
            description = "A Python-powered financial tracking utility that categorizes daily expenses, computes monthly budget summaries, and highlights spending patterns.",
            highlights = listOf(
                "Categorized expense logging with persistent file/CSV storage",
                "Automated monthly & category-wise spending breakdowns",
                "Threshold budget alerts to curb overspending"
            ),
            techStack = listOf("Python", "CSV / JSON", "Analytics", "CLI"),
            // TODO: Replace with your real repository URL
            githubUrl = "${Placeholders.GITHUB_URL}/smart-expense-tracker-python",
            imageRes = R.drawable.img_project_expense_1796363234994,
            icon = Icons.Rounded.AccountBalanceWallet
        ),
        ProjectItem(
            id = "weather-iot",
            title = "Weather Monitoring System – IoT",
            subtitle = "Real-Time Environmental Telemetry",
            description = "An IoT sensor monitoring prototype designed to capture ambient temperature and humidity readings and present live environmental condition alerts.",
            highlights = listOf(
                "Continuous temperature & humidity sensor data acquisition",
                "Threshold-based climate anomaly alerts",
                "Clean telemetry dashboard concept for real-time tracking"
            ),
            techStack = listOf("IoT Sensors", "Embedded C", "Telemetry", "Monitoring"),
            // TODO: Replace with your real repository URL
            githubUrl = "${Placeholders.GITHUB_URL}/weather-monitoring-iot",
            imageRes = R.drawable.img_project_weather_1796363235003,
            icon = Icons.Rounded.Sensors
        ),
        ProjectItem(
            id = "student-management",
            title = "Student Management System",
            subtitle = "Academic Records & Enrollment Utility",
            description = "A structured record management system built to add, search, update, and organize student profiles, course enrollments, and academic grades.",
            highlights = listOf(
                "Fast student ID lookup and record modification",
                "Structured storage for attendance and grade summaries",
                "Input validation for clean academic data integrity"
            ),
            techStack = listOf("C / Python", "CRUD", "Data Structures", "Validation"),
            // TODO: Replace with your real repository URL
            githubUrl = "${Placeholders.GITHUB_URL}/student-management-system",
            imageRes = R.drawable.img_project_campus_1796363234950,
            icon = Icons.Rounded.School
        ),
        ProjectItem(
            id = "personal-portfolio",
            title = "Personal Portfolio Website",
            subtitle = "Futuristic Glassmorphic Showcase",
            description = "A sleek, responsive personal portfolio engineered with dark glassmorphism, neon gradients, interactive skill cards, and validated contact workflows.",
            highlights = listOf(
                "Neon purple, electric blue, and cyan glassmorphism UI",
                "Responsive layout across mobile, tablet, and desktop views",
                "Interactive resume showcase and validated contact form"
            ),
            techStack = listOf("HTML/CSS/JS", "Compose UI", "Glassmorphism", "Responsive"),
            // TODO: Replace with your real repository URL
            githubUrl = "${Placeholders.GITHUB_URL}/personal-portfolio",
            imageRes = null,
            icon = Icons.Rounded.Web,
            useCustomWireframeArt = true
        )
    )

    val SOCIAL_LINKS = listOf(
        SocialPlaceholder(
            id = "email",
            label = "Email",
            displayValue = Placeholders.EMAIL,
            url = "mailto:${Placeholders.EMAIL}",
            editHint = "Update PortfolioData.Placeholders.EMAIL with your real email."
        ),
        SocialPlaceholder(
            id = "github",
            label = "GitHub",
            displayValue = Placeholders.GITHUB_DISPLAY,
            url = Placeholders.GITHUB_URL,
            editHint = "Update PortfolioData.Placeholders.GITHUB_URL with your GitHub link."
        ),
        SocialPlaceholder(
            id = "linkedin",
            label = "LinkedIn",
            displayValue = Placeholders.LINKEDIN_DISPLAY,
            url = Placeholders.LINKEDIN_URL,
            editHint = "Update PortfolioData.Placeholders.LINKEDIN_URL with your LinkedIn link."
        )
    )
}
