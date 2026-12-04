package com.example.ui.sections

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Hub
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.WorkOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PortfolioData
import com.example.data.SocialPlaceholder
import com.example.ui.components.GlassCard
import com.example.ui.components.NeonGradientText
import com.example.ui.components.NeonPrimaryButton
import com.example.ui.components.NeonSecondaryButton
import com.example.ui.components.NeonStatusBadge
import com.example.ui.components.ScrollRevealBox
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.DeepGlassSurface
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GlassBorderLight
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.delay

@Composable
fun HeroSection(
    onViewProjects: () -> Unit,
    onDownloadResume: () -> Unit,
    onSocialClick: (SocialPlaceholder) -> Unit,
    modifier: Modifier = Modifier
) {
    val roles = PortfolioData.ROTATING_ROLES
    var roleIndex by remember { mutableIntStateOf(0) }
    var typedText by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        while (true) {
            val target = roles[roleIndex]
            for (i in 1..target.length) {
                typedText = target.substring(0, i)
                delay(55)
            }
            delay(1450)
            for (i in target.length downTo 0) {
                typedText = target.substring(0, i)
                delay(28)
            }
            roleIndex = (roleIndex + 1) % roles.size
            delay(180)
        }
    }

    val cursorTransition = rememberInfiniteTransition(label = "cursor_blink")
    val cursorAlpha by cursorTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(550),
            repeatMode = RepeatMode.Reverse
        ),
        label = "cursor_alpha"
    )

    ScrollRevealBox(modifier = modifier.fillMaxWidth()) {
        BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
            val isWide = maxWidth >= 720.dp
            if (isWide) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(24.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    HeroTextColumn(
                        typedText = typedText,
                        cursorAlpha = cursorAlpha,
                        onViewProjects = onViewProjects,
                        onDownloadResume = onDownloadResume,
                        onSocialClick = onSocialClick,
                        modifier = Modifier.weight(1.15f)
                    )
                    HeroVisualCard(modifier = Modifier.weight(0.85f))
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    HeroTextColumn(
                        typedText = typedText,
                        cursorAlpha = cursorAlpha,
                        onViewProjects = onViewProjects,
                        onDownloadResume = onDownloadResume,
                        onSocialClick = onSocialClick
                    )
                    HeroVisualCard()
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HeroTextColumn(
    typedText: String,
    cursorAlpha: Float,
    onViewProjects: () -> Unit,
    onDownloadResume: () -> Unit,
    onSocialClick: (SocialPlaceholder) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        NeonStatusBadge(text = stringResource(R.string.hero_badge))

        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(
                text = "Hello, I'm",
                style = MaterialTheme.typography.titleMedium,
                color = TextSecondary
            )
            NeonGradientText(
                text = PortfolioData.FULL_NAME,
                style = MaterialTheme.typography.displayLarge
            )
        }

        // Animated role terminal line + full subtitle
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = DeepGlassSurface.copy(alpha = 0.72f),
            border = BorderStroke(1.dp, CyberCyan.copy(alpha = 0.3f))
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "> role: ",
                        style = MaterialTheme.typography.labelMedium,
                        color = NeonPurple
                    )
                    Text(
                        text = typedText,
                        style = MaterialTheme.typography.titleMedium,
                        color = CyberCyan,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "_",
                        style = MaterialTheme.typography.titleMedium,
                        color = CyberCyan.copy(alpha = cursorAlpha),
                        fontWeight = FontWeight.Bold
                    )
                }
                Text(
                    text = PortfolioData.SUBTITLE_FULL,
                    style = MaterialTheme.typography.labelSmall,
                    color = TextMuted
                )
            }
        }

        Text(
            text = stringResource(R.string.hero_headline),
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary
        )

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            NeonPrimaryButton(
                text = stringResource(R.string.hero_cta_projects),
                onClick = onViewProjects,
                testTag = "hero_view_projects_button",
                leadingIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                        contentDescription = null,
                        tint = ObsidianVoid,
                        modifier = Modifier.size(18.dp)
                    )
                }
            )
            NeonSecondaryButton(
                text = stringResource(R.string.hero_cta_resume),
                onClick = onDownloadResume,
                testTag = "hero_download_resume_button",
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Download,
                        contentDescription = null,
                        tint = CyberCyan,
                        modifier = Modifier.size(18.dp)
                    )
                }
            )
        }

        // Social Quick Icons
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = "CONNECT:",
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )
            PortfolioData.SOCIAL_LINKS.forEach { link ->
                val icon = when (link.id) {
                    "github" -> Icons.Rounded.Code
                    "linkedin" -> Icons.Rounded.WorkOutline
                    else -> Icons.Rounded.Email
                }
                val cd = when (link.id) {
                    "github" -> stringResource(R.string.cd_github_link)
                    "linkedin" -> stringResource(R.string.cd_linkedin_link)
                    else -> stringResource(R.string.cd_email_link)
                }
                IconButton(
                    onClick = { onSocialClick(link) },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(DeepGlassSurface.copy(alpha = 0.85f))
                        .border(1.dp, GlassBorderLight, CircleShape)
                        .testTag("hero_social_${link.id}")
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = cd,
                        tint = CyberCyan
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HeroVisualCard(modifier: Modifier = Modifier) {
    GlassCard(
        modifier = modifier.fillMaxWidth(),
        glowAccent = NeonPurple,
        contentPadding = PaddingValues(14.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(215.dp)
                .clip(RoundedCornerShape(16.dp))
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_neural_1796363234516),
                contentDescription = stringResource(R.string.cd_hero_art),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                ObsidianVoid.copy(alpha = 0.1f),
                                ObsidianVoid.copy(alpha = 0.72f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "NEURAL CORE // PORTFOLIO v1.0",
                    style = MaterialTheme.typography.labelSmall,
                    color = CyberCyan
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    MetricChip(label = "B.Tech AIML")
                    MetricChip(label = "Reva University")
                    MetricChip(label = "1st Year")
                }
            }
        }
    }
}

@Composable
private fun MetricChip(label: String) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = ObsidianVoid.copy(alpha = 0.75f),
        border = BorderStroke(1.dp, CyberCyan.copy(alpha = 0.4f))
    ) {
        Text(
            text = label,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            style = MaterialTheme.typography.labelSmall,
            color = TextPrimary
        )
    }
}

@Composable
fun AboutSection(modifier: Modifier = Modifier) {
    ScrollRevealBox(delayMillis = 80, modifier = modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            SectionHeader(
                tag = stringResource(R.string.section_about_tag),
                title = stringResource(R.string.section_about_title)
            )

            GlassCard(glowAccent = ElectricBlue) {
                Text(
                    text = PortfolioData.ABOUT_BIO,
                    style = MaterialTheme.typography.bodyLarge,
                    color = TextSecondary
                )
            }

            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val columns = if (maxWidth >= 680.dp) 2 else 1
                val pillars = PortfolioData.ABOUT_PILLARS
                if (columns == 2) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        pillars.chunked(2).forEach { rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                rowItems.forEach { pillar ->
                                    AboutPillarCard(
                                        title = pillar.title,
                                        description = pillar.description,
                                        icon = pillar.icon,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        pillars.forEach { pillar ->
                            AboutPillarCard(
                                title = pillar.title,
                                description = pillar.description,
                                icon = pillar.icon
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AboutPillarCard(
    title: String,
    description: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    modifier: Modifier = Modifier
) {
    GlassCard(
        modifier = modifier.fillMaxWidth(),
        cornerRadius = 18.dp,
        glowAccent = CyberCyan,
        contentPadding = PaddingValues(16.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(NeonPurple.copy(alpha = 0.25f), CyberCyan.copy(alpha = 0.22f))
                        )
                    )
                    .border(1.dp, CyberCyan.copy(alpha = 0.45f), RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = CyberCyan,
                    modifier = Modifier.size(22.dp)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = TextPrimary
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EducationSection(modifier: Modifier = Modifier) {
    val edu = PortfolioData.EDUCATION
    ScrollRevealBox(delayMillis = 120, modifier = modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            SectionHeader(
                tag = stringResource(R.string.section_education_tag),
                title = stringResource(R.string.section_education_title)
            )

            GlassCard(glowAccent = NeonPurple) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    // Glowing timeline icon node
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(
                                    Brush.linearGradient(listOf(NeonPurple, ElectricBlue))
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.School,
                                contentDescription = null,
                                tint = TextPrimary,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .width(2.dp)
                                .height(64.dp)
                                .background(
                                    Brush.verticalGradient(
                                        listOf(NeonPurple, CyberCyan.copy(alpha = 0.1f))
                                    )
                                )
                        )
                    }

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        NeonStatusBadge(
                            text = edu.status,
                            accentColor = NeonPurple
                        )
                        Text(
                            text = "${edu.degree} in ${edu.specialization}",
                            style = MaterialTheme.typography.headlineMedium,
                            color = TextPrimary
                        )
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Hub,
                                contentDescription = null,
                                tint = CyberCyan,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = edu.institution,
                                style = MaterialTheme.typography.titleMedium,
                                color = CyberCyan
                            )
                        }
                        Text(
                            text = edu.summary,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "KEY FOCUS AREAS",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            edu.coursework.forEach { course ->
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = DeepGlassSurface,
                                    border = BorderStroke(1.dp, GlassBorderLight)
                                ) {
                                    Text(
                                        text = course,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = TextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
