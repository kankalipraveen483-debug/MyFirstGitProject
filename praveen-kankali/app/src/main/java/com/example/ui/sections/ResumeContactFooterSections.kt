package com.example.ui.sections

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.WorkOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.PortfolioData
import com.example.data.PortfolioSection
import com.example.data.SocialPlaceholder
import com.example.ui.ContactFormState
import com.example.ui.PlaceholderLinkPreview
import com.example.ui.components.GlassCard
import com.example.ui.components.NeonPrimaryButton
import com.example.ui.components.NeonSecondaryButton
import com.example.ui.components.NeonStatusBadge
import com.example.ui.components.ScrollRevealBox
import com.example.ui.components.SectionHeader
import com.example.ui.theme.AmberWarning
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.DeepGlassSurface
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldSuccess
import com.example.ui.theme.GlassBorderLight
import com.example.ui.theme.MidnightIndigo
import com.example.ui.theme.NeonPurple
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.RoseError
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ResumeSection(
    onDownloadPdf: () -> Unit,
    onPreviewAndSharePdf: () -> Unit,
    onOpenResumeModal: () -> Unit,
    modifier: Modifier = Modifier
) {
    ScrollRevealBox(delayMillis = 150, modifier = modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            SectionHeader(
                tag = stringResource(R.string.section_resume_tag),
                title = stringResource(R.string.section_resume_title),
                subtitle = "Download a generated placeholder PDF resume template or preview it before replacing with your final CV."
            )

            GlassCard(glowAccent = CyberCyan) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(
                                        Brush.linearGradient(listOf(NeonPurple, CyberCyan))
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Description,
                                    contentDescription = null,
                                    tint = ObsidianVoid,
                                    modifier = Modifier.size(26.dp)
                                )
                            }
                            Column {
                                Text(
                                    text = "${PortfolioData.FULL_NAME} — CV",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "Placeholder Resume PDF • Ready to Replace",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = AmberWarning
                                )
                            }
                        }
                    }

                    // Mini CV Snapshot Preview
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = ObsidianVoid.copy(alpha = 0.65f),
                        border = BorderStroke(1.dp, GlassBorderLight)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "EDUCATION",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CyberCyan
                                )
                                Text(
                                    text = "PLACEHOLDER TEMPLATE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = AmberWarning
                                )
                            }
                            Text(
                                text = "${PortfolioData.EDUCATION.degree} (${PortfolioData.EDUCATION.specialization}) — ${PortfolioData.EDUCATION.institution}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextPrimary
                            )
                            Text(
                                text = "SKILLS: C, Python, HTML, CSS, JavaScript, Git, GitHub",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextSecondary
                            )
                            Text(
                                text = "PROJECTS: Smart Expense Tracker (Python), Weather Monitoring System (IoT), Student Management System, Personal Portfolio Website",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMuted
                            )
                        }
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        NeonPrimaryButton(
                            text = stringResource(R.string.action_download_pdf),
                            onClick = onDownloadPdf,
                            testTag = "resume_download_pdf_button",
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Download,
                                    contentDescription = null,
                                    tint = ObsidianVoid,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        )
                        NeonSecondaryButton(
                            text = stringResource(R.string.action_preview_pdf),
                            onClick = onPreviewAndSharePdf,
                            testTag = "resume_share_pdf_button",
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                                    contentDescription = null,
                                    tint = CyberCyan,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        )
                        NeonSecondaryButton(
                            text = "Quick View",
                            onClick = onOpenResumeModal,
                            testTag = "resume_quick_view_button",
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Rounded.Visibility,
                                    contentDescription = null,
                                    tint = NeonPurple,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResumePreviewSheet(
    onDownloadPdf: () -> Unit,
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
                NeonStatusBadge(text = "PLACEHOLDER CV PREVIEW", accentColor = AmberWarning)
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("resume_sheet_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Close,
                        contentDescription = "Close resume preview",
                        tint = TextSecondary
                    )
                }
            }

            Text(
                text = PortfolioData.FULL_NAME,
                style = MaterialTheme.typography.displayMedium,
                color = TextPrimary
            )
            Text(
                text = PortfolioData.SUBTITLE_FULL,
                style = MaterialTheme.typography.titleMedium,
                color = CyberCyan
            )
            Text(
                text = "${PortfolioData.Placeholders.EMAIL} • ${PortfolioData.Placeholders.GITHUB_DISPLAY} • ${PortfolioData.Placeholders.LINKEDIN_DISPLAY}",
                style = MaterialTheme.typography.labelSmall,
                color = TextMuted
            )

            HorizontalDivider(color = GlassBorderLight)

            Text(
                text = "PROFILE",
                style = MaterialTheme.typography.labelMedium,
                color = NeonPurple
            )
            Text(
                text = PortfolioData.ABOUT_BIO,
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )

            Text(
                text = "EDUCATION",
                style = MaterialTheme.typography.labelMedium,
                color = NeonPurple
            )
            Text(
                text = "${PortfolioData.EDUCATION.degree} — ${PortfolioData.EDUCATION.specialization}\n${PortfolioData.EDUCATION.institution} (${PortfolioData.EDUCATION.status})",
                style = MaterialTheme.typography.bodyMedium,
                color = TextPrimary
            )

            Text(
                text = "TECHNICAL SKILLS",
                style = MaterialTheme.typography.labelMedium,
                color = NeonPurple
            )
            Text(
                text = PortfolioData.SKILLS.joinToString(" • ") { it.name },
                style = MaterialTheme.typography.bodyMedium,
                color = TextSecondary
            )

            Text(
                text = "PROJECTS",
                style = MaterialTheme.typography.labelMedium,
                color = NeonPurple
            )
            PortfolioData.PROJECTS.forEach { proj ->
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "• ${proj.title}",
                        style = MaterialTheme.typography.titleMedium,
                        color = TextPrimary
                    )
                    Text(
                        text = proj.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            NeonPrimaryButton(
                text = stringResource(R.string.action_download_pdf),
                onClick = {
                    onDismiss()
                    onDownloadPdf()
                },
                testTag = "resume_sheet_download_button",
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Rounded.Download,
                        contentDescription = null,
                        tint = ObsidianVoid,
                        modifier = Modifier.size(18.dp)
                    )
                }
            )
        }
    }
}

@Composable
fun ContactSection(
    formState: ContactFormState,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onSubjectChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onResetForm: () -> Unit,
    onLaunchEmailApp: () -> Unit,
    onSocialClick: (SocialPlaceholder) -> Unit,
    modifier: Modifier = Modifier
) {
    ScrollRevealBox(delayMillis = 160, modifier = modifier.fillMaxWidth()) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            SectionHeader(
                tag = stringResource(R.string.section_contact_tag),
                title = stringResource(R.string.section_contact_title),
                subtitle = "Reach out for collaborations, hackathons, or tech discussions. Replace placeholder links in PortfolioData.kt with your final profiles."
            )

            BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                val isWide = maxWidth >= 720.dp
                if (isWide) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.Top
                    ) {
                        ContactChannelsColumn(
                            onSocialClick = onSocialClick,
                            modifier = Modifier.weight(0.9f)
                        )
                        ContactFormCard(
                            formState = formState,
                            onNameChange = onNameChange,
                            onEmailChange = onEmailChange,
                            onSubjectChange = onSubjectChange,
                            onMessageChange = onMessageChange,
                            onSubmit = onSubmit,
                            onResetForm = onResetForm,
                            onLaunchEmailApp = onLaunchEmailApp,
                            modifier = Modifier.weight(1.1f)
                        )
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        ContactChannelsColumn(onSocialClick = onSocialClick)
                        ContactFormCard(
                            formState = formState,
                            onNameChange = onNameChange,
                            onEmailChange = onEmailChange,
                            onSubjectChange = onSubjectChange,
                            onMessageChange = onMessageChange,
                            onSubmit = onSubmit,
                            onResetForm = onResetForm,
                            onLaunchEmailApp = onLaunchEmailApp
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ContactChannelsColumn(
    onSocialClick: (SocialPlaceholder) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        PortfolioData.SOCIAL_LINKS.forEach { link ->
            val icon = when (link.id) {
                "github" -> Icons.Rounded.Code
                "linkedin" -> Icons.Rounded.WorkOutline
                else -> Icons.Rounded.Email
            }
            GlassCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("contact_card_${link.id}"),
                cornerRadius = 18.dp,
                glowAccent = ElectricBlue,
                contentPadding = PaddingValues(16.dp),
                onClick = { onSocialClick(link) }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(44.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(DeepGlassSurface)
                                .border(1.dp, CyberCyan.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = link.label,
                                tint = CyberCyan
                            )
                        }
                        Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = link.label,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = TextPrimary
                                )
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = AmberWarning.copy(alpha = 0.14f)
                                ) {
                                    Text(
                                        text = "Placeholder",
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = AmberWarning
                                    )
                                }
                            }
                            Text(
                                text = link.displayValue,
                                style = MaterialTheme.typography.bodyMedium,
                                color = TextSecondary
                            )
                        }
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                        contentDescription = null,
                        tint = TextMuted,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun ContactFormCard(
    formState: ContactFormState,
    onNameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onSubjectChange: (String) -> Unit,
    onMessageChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onResetForm: () -> Unit,
    onLaunchEmailApp: () -> Unit,
    modifier: Modifier = Modifier
) {
    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = CyberCyan,
        unfocusedBorderColor = GlassBorderLight,
        errorBorderColor = RoseError,
        focusedLabelColor = CyberCyan,
        unfocusedLabelColor = TextMuted,
        focusedTextColor = TextPrimary,
        unfocusedTextColor = TextPrimary,
        cursorColor = CyberCyan,
        focusedContainerColor = ObsidianVoid.copy(alpha = 0.55f),
        unfocusedContainerColor = ObsidianVoid.copy(alpha = 0.45f)
    )

    GlassCard(
        modifier = modifier.fillMaxWidth(),
        glowAccent = NeonPurple
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text(
                text = "Send a Direct Message",
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary
            )

            OutlinedTextField(
                value = formState.name,
                onValueChange = onNameChange,
                label = { Text("Your Name") },
                isError = formState.nameError != null,
                supportingText = formState.nameError?.let { err -> { Text(err, color = RoseError) } },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                colors = fieldColors,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("contact_name_input")
            )

            OutlinedTextField(
                value = formState.email,
                onValueChange = onEmailChange,
                label = { Text("Email Address") },
                isError = formState.emailError != null,
                supportingText = formState.emailError?.let { err -> { Text(err, color = RoseError) } },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Email,
                    imeAction = ImeAction.Next
                ),
                colors = fieldColors,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("contact_email_input")
            )

            OutlinedTextField(
                value = formState.subject,
                onValueChange = onSubjectChange,
                label = { Text("Subject") },
                isError = formState.subjectError != null,
                supportingText = formState.subjectError?.let { err -> { Text(err, color = RoseError) } },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
                colors = fieldColors,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("contact_subject_input")
            )

            OutlinedTextField(
                value = formState.message,
                onValueChange = onMessageChange,
                label = { Text("Message") },
                isError = formState.messageError != null,
                supportingText = formState.messageError?.let { err -> { Text(err, color = RoseError) } },
                minLines = 3,
                maxLines = 5,
                colors = fieldColors,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("contact_message_input")
            )

            AnimatedVisibility(visible = formState.isSubmitted) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = EmeraldSuccess.copy(alpha = 0.14f),
                    border = BorderStroke(1.dp, EmeraldSuccess.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = EmeraldSuccess
                            )
                            Text(
                                text = "Message Validated & Ready!",
                                style = MaterialTheme.typography.titleMedium,
                                color = EmeraldSuccess
                            )
                        }
                        Text(
                            text = "Thanks ${formState.name.trim()}! You can open your email app to dispatch this note directly, or clear the form.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextSecondary
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            TextButton(onClick = onLaunchEmailApp) {
                                Text("Open Email App", color = CyberCyan)
                            }
                            TextButton(onClick = onResetForm) {
                                Icon(
                                    imageVector = Icons.Rounded.Refresh,
                                    contentDescription = null,
                                    tint = TextSecondary,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("New Message", color = TextSecondary)
                            }
                        }
                    }
                }
            }

            NeonPrimaryButton(
                text = stringResource(R.string.action_send_message),
                onClick = onSubmit,
                testTag = "contact_submit_button",
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Send,
                        contentDescription = null,
                        tint = ObsidianVoid,
                        modifier = Modifier.size(18.dp)
                    )
                }
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FooterSection(
    onSocialClick: (SocialPlaceholder) -> Unit,
    onNavigateSection: (PortfolioSection) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 12.dp, bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        HorizontalDivider(color = GlassBorderLight)

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(14.dp, Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(
                PortfolioSection.HERO,
                PortfolioSection.ABOUT,
                PortfolioSection.SKILLS,
                PortfolioSection.PROJECTS,
                PortfolioSection.RESUME,
                PortfolioSection.CONTACT
            ).forEach { section ->
                TextButton(
                    onClick = { onNavigateSection(section) },
                    modifier = Modifier.testTag("footer_nav_${section.name.lowercase()}")
                ) {
                    Text(
                        text = section.label,
                        style = MaterialTheme.typography.labelLarge,
                        color = TextSecondary
                    )
                }
            }
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            PortfolioData.SOCIAL_LINKS.forEach { link ->
                val icon = when (link.id) {
                    "github" -> Icons.Rounded.Code
                    "linkedin" -> Icons.Rounded.WorkOutline
                    else -> Icons.Rounded.Email
                }
                IconButton(
                    onClick = { onSocialClick(link) },
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(DeepGlassSurface)
                        .border(1.dp, GlassBorderLight, CircleShape)
                        .testTag("footer_social_${link.id}")
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = link.label,
                        tint = CyberCyan
                    )
                }
            }
        }

        Text(
            text = stringResource(R.string.footer_copyright),
            style = MaterialTheme.typography.bodyMedium,
            color = TextPrimary,
            textAlign = TextAlign.Center
        )
        Text(
            text = stringResource(R.string.footer_tagline),
            style = MaterialTheme.typography.labelSmall,
            color = TextMuted,
            textAlign = TextAlign.Center
        )
    }
}

@Composable
fun PlaceholderLinkDialog(
    preview: PlaceholderLinkPreview,
    onCopyUrl: (String) -> Unit,
    onOpenUrl: (String) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MidnightIndigo,
        titleContentColor = TextPrimary,
        textContentColor = TextSecondary,
        title = {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                NeonStatusBadge(text = "EDITABLE PLACEHOLDER LINK", accentColor = AmberWarning)
                Text(
                    text = preview.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = ObsidianVoid.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, GlassBorderLight)
                ) {
                    Text(
                        text = preview.url,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp),
                        style = MaterialTheme.typography.labelMedium,
                        color = CyberCyan
                    )
                }
                Text(
                    text = preview.hint,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    onOpenUrl(preview.url)
                    onDismiss()
                },
                modifier = Modifier.testTag("placeholder_dialog_open_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.OpenInNew,
                    contentDescription = null,
                    tint = CyberCyan,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text("Open Link", color = CyberCyan)
            }
        },
        dismissButton = {
            Row {
                TextButton(
                    onClick = {
                        onCopyUrl(preview.url)
                        onDismiss()
                    },
                    modifier = Modifier.testTag("placeholder_dialog_copy_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ContentCopy,
                        contentDescription = null,
                        tint = TextPrimary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Copy", color = TextPrimary)
                }
                TextButton(onClick = onDismiss) {
                    Text("Close", color = TextMuted)
                }
            }
        }
    )
}
