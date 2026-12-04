package com.example.ui.sections

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import com.example.data.ProjectItem
import com.example.data.SkillCategory
import com.example.data.SkillItem
import com.example.ui.components.GlassCard
import com.example.ui.components.NeonPrimaryButton
import com.example.ui.components.NeonSecondaryButton
import com.example.ui.components.PortfolioWireframeGraphic
import com.example.ui.components.ScrollRevealBox
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.DeepGlassSurface
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GlassBorderLight
import com.example.ui.theme.MidnightIndigo
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@Composable
fun SkillsSection(
    selectedCategory: SkillCategory,
    expandedSkillId: String?,
    onSelectCategory: (SkillCategory) -> Unit,
    onToggleSkill: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredSkills = remember(selectedCategory) {
        if (selectedCategory == SkillCategory.ALL) {
            PortfolioData.SKILLS
        } else {
            PortfolioData.SKILLS.filter { it.category == selectedCategory }
        }
    }

    ScrollRevealBox(delayMillis = 120, modifier = modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            SectionHeader(
                tag = stringResource(R.string.section_skills_tag),
                title = stringResource(R.string.section_skills_title),
                subtitle = "Tap any skill card to inspect core capabilities and focus areas."
            )

            // Category Filter Pills
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                SkillCategory.entries.forEach { category ->
                    val active = category == selectedCategory
                    Surface(
                        onClick = { onSelectCategory(category) },
                        modifier = Modifier.testTag("skill_filter_${category.name.lowercase()}"),
                        shape = RoundedCornerShape(50),
                        color = if (active) CyberCyan.copy(alpha = 0.16f) else DeepGlassSurface.copy(alpha = 0.7f),
                        border = BorderStroke(
                            1.dp,
                            if (active) CyberCyan else GlassBorderLight
                        )
                    ) {
                        Text(
                            text = category.label,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (active) CyberCyan else TextSecondary
                        )
                    }
                }
            }

            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val columns = if (maxWidth >= 680.dp) 2 else 1
                if (columns == 2) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        filteredSkills.chunked(2).forEach { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                pair.forEach { skill ->
                                    SkillCard(
                                        skill = skill,
                                        isExpanded = expandedSkillId == skill.id,
                                        onClick = { onToggleSkill(skill.id) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                if (pair.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        filteredSkills.forEach { skill ->
                            SkillCard(
                                skill = skill,
                                isExpanded = expandedSkillId == skill.id,
                                onClick = { onToggleSkill(skill.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SkillCard(
    skill: SkillItem,
    isExpanded: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var startAnim by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { startAnim = true }
    val animatedProgress by animateFloatAsState(
        targetValue = if (startAnim) skill.proficiency else 0f,
        animationSpec = tween(durationMillis = 850, easing = FastOutSlowInEasing),
        label = "skill_progress_${skill.id}"
    )

    GlassCard(
        modifier = modifier
            .fillMaxWidth()
            .testTag("skill_card_${skill.id}"),
        cornerRadius = 18.dp,
        glowAccent = if (isExpanded) CyberCyan else ElectricBlue,
        contentPadding = PaddingValues(16.dp),
        onClick = onClick
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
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
                            imageVector = skill.icon,
                            contentDescription = "${skill.name} icon",
                            tint = CyberCyan,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                    Column {
                        Text(
                            text = skill.name,
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary
                        )
                        Text(
                            text = skill.levelTag,
                            style = MaterialTheme.typography.labelSmall,
                            color = CyberCyan
                        )
                    }
                }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "${(skill.proficiency * 100).toInt()}%",
                        style = MaterialTheme.typography.labelMedium,
                        color = TextSecondary
                    )
                    Icon(
                        imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                        contentDescription = null,
                        tint = TextMuted
                    )
                }
            }

            // Neon gradient progress track
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(RoundedCornerShape(50))
                    .background(ObsidianVoid.copy(alpha = 0.8f))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animatedProgress)
                        .height(7.dp)
                        .clip(RoundedCornerShape(50))
                        .background(
                            Brush.horizontalGradient(
                                listOf(NeonPurple, ElectricBlue, CyberCyan)
                            )
                        )
                )
            }

            AnimatedVisibility(visible = isExpanded) {
                Text(
                    text = skill.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }
        }
    }
}

@Composable
fun ProjectsSection(
    onOpenDetails: (ProjectItem) -> Unit,
    onOpenGithub: (ProjectItem) -> Unit,
    modifier: Modifier = Modifier
) {
    ScrollRevealBox(delayMillis = 140, modifier = modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            SectionHeader(
                tag = stringResource(R.string.section_projects_tag),
                title = stringResource(R.string.section_projects_title),
                subtitle = "Academic and personal builds combining Python, IoT telemetry, structured systems, and futuristic UI."
            )

            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val columns = if (maxWidth >= 720.dp) 2 else 1
                val projects = PortfolioData.PROJECTS
                if (columns == 2) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        projects.chunked(2).forEach { pair ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(16.dp)
                            ) {
                                pair.forEach { project ->
                                    ProjectCard(
                                        project = project,
                                        onOpenDetails = { onOpenDetails(project) },
                                        onOpenGithub = { onOpenGithub(project) },
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                            }
                        }
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        projects.forEach { project ->
                            ProjectCard(
                                project = project,
                                onOpenDetails = { onOpenDetails(project) },
                                onOpenGithub = { onOpenGithub(project) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProjectCard(
    project: ProjectItem,
    onOpenDetails: () -> Unit,
    onOpenGithub: () -> Unit,
    modifier: Modifier = Modifier
) {
    GlassCard(
        modifier = modifier
            .fillMaxWidth()
            .testTag("project_card_${project.id}"),
        cornerRadius = 22.dp,
        glowAccent = NeonPurple,
        contentPadding = PaddingValues(0.dp),
        onClick = onOpenDetails
    ) {
        Column {
            // Project Header Artwork
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
            ) {
                if (project.useCustomWireframeArt || project.imageRes == null) {
                    PortfolioWireframeGraphic(modifier = Modifier.fillMaxSize())
                } else {
                    Image(
                        painter = painterResource(id = project.imageRes),
                        contentDescription = "${project.title} preview visual",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(
                                    ObsidianVoid.copy(alpha = 0.08f),
                                    ObsidianVoid.copy(alpha = 0.78f)
                                )
                            )
                        )
                )
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(12.dp),
                    shape = RoundedCornerShape(10.dp),
                    color = ObsidianVoid.copy(alpha = 0.78f),
                    border = BorderStroke(1.dp, CyberCyan.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = project.icon,
                            contentDescription = null,
                            tint = CyberCyan,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = project.subtitle,
                            style = MaterialTheme.typography.labelSmall,
                            color = CyberCyan
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = project.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary
                )
                Text(
                    text = project.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    project.techStack.forEach { tech ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = DeepGlassSurface,
                            border = BorderStroke(1.dp, GlassBorderLight)
                        ) {
                            Text(
                                text = tech,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(4.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    NeonSecondaryButton(
                        text = stringResource(R.string.action_view_details),
                        onClick = onOpenDetails,
                        testTag = "project_details_btn_${project.id}",
                        modifier = Modifier.weight(1f),
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Info,
                                contentDescription = null,
                                tint = CyberCyan,
                                modifier = Modifier.size(17.dp)
                            )
                        }
                    )
                    NeonPrimaryButton(
                        text = stringResource(R.string.action_view_github),
                        onClick = onOpenGithub,
                        testTag = "project_github_btn_${project.id}",
                        modifier = Modifier.weight(1f),
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Rounded.Code,
                                contentDescription = null,
                                tint = ObsidianVoid,
                                modifier = Modifier.size(17.dp)
                            )
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ProjectDetailsBottomSheet(
    project: ProjectItem,
    onOpenGithub: (ProjectItem) -> Unit,
    onDismiss: () -> Unit
) {
    BackHandler(onBack = onDismiss)
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MidnightIndigo,
        contentColor = TextPrimary,
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = project.subtitle.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = CyberCyan
                )
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("project_sheet_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Close project details",
                        tint = TextSecondary
                    )
                }
            }

            if (project.useCustomWireframeArt || project.imageRes == null) {
                PortfolioWireframeGraphic(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                )
            } else {
                Image(
                    painter = painterResource(id = project.imageRes),
                    contentDescription = "${project.title} banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(16.dp))
                )
            }

            Text(
                text = project.title,
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary
            )
            Text(
                text = project.description,
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary
            )

            Text(
                text = "KEY HIGHLIGHTS",
                style = MaterialTheme.typography.labelSmall,
                color = NeonPurple,
                fontWeight = FontWeight.Bold
            )

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                project.highlights.forEach { bullet ->
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.CheckCircle,
                            contentDescription = null,
                            tint = CyberCyan,
                            modifier = Modifier
                                .padding(top = 2.dp)
                                .size(18.dp)
                        )
                        Text(
                            text = bullet,
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextPrimary
                        )
                    }
                }
            }

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                project.techStack.forEach { tech ->
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = DeepGlassSurface,
                        border = BorderStroke(1.dp, CyberCyan.copy(alpha = 0.35f))
                    ) {
                        Text(
                            text = tech,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = CyberCyan
                        )
                    }
                }
            }

            NeonPrimaryButton(
                text = "Open GitHub Repository (Placeholder)",
                onClick = { onOpenGithub(project) },
                testTag = "project_sheet_github_button",
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                        contentDescription = null,
                        tint = ObsidianVoid,
                        modifier = Modifier.size(18.dp)
                    )
                }
            )
        }
    }
}
