package com.example

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.KeyboardArrowUp
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Snackbar
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.PortfolioData
import com.example.data.PortfolioSection
import com.example.ui.PortfolioViewModel
import com.example.ui.components.AnimatedNebulaBackground
import com.example.ui.components.MobileNavigationSheet
import com.example.ui.components.PortfolioStickyNavBar
import com.example.ui.sections.AboutSection
import com.example.ui.sections.ContactSection
import com.example.ui.sections.EducationSection
import com.example.ui.sections.FooterSection
import com.example.ui.sections.HeroSection
import com.example.ui.sections.PlaceholderLinkDialog
import com.example.ui.sections.ProjectDetailsBottomSheet
import com.example.ui.sections.ProjectsSection
import com.example.ui.sections.ResumePreviewSheet
import com.example.ui.sections.ResumeSection
import com.example.ui.sections.SkillsSection
import com.example.ui.theme.CyberCyan
import com.example.ui.theme.MidnightIndigo
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PortfolioTheme
import com.example.ui.theme.TextPrimary
import com.example.util.ResumePdfGenerator
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PortfolioTheme {
                PortfolioApp()
            }
        }
    }
}

@Composable
fun PortfolioApp(
    viewModel: PortfolioViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val clipboardManager = LocalClipboardManager.current
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val sectionOrder = remember {
        listOf(
            PortfolioSection.HERO,
            PortfolioSection.ABOUT,
            PortfolioSection.EDUCATION,
            PortfolioSection.SKILLS,
            PortfolioSection.PROJECTS,
            PortfolioSection.RESUME,
            PortfolioSection.CONTACT
        )
    }

    // Track currently visible section from scroll state
    val visibleSection by remember {
        derivedStateOf {
            val firstIndex = listState.firstVisibleItemIndex.coerceIn(0, sectionOrder.lastIndex)
            sectionOrder[firstIndex]
        }
    }

    LaunchedEffect(visibleSection) {
        viewModel.setActiveSection(visibleSection)
    }

    val showBackToTop by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex > 0 || listState.firstVisibleItemScrollOffset > 280
        }
    }

    // Show snackbar messages from ViewModel
    LaunchedEffect(uiState.snackbarMessage) {
        val message = uiState.snackbarMessage
        if (message != null) {
            snackbarHostState.showSnackbar(message)
            viewModel.clearMessage()
        }
    }

    // Storage Access Framework PDF Saver
    val savePdfLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.CreateDocument("application/pdf")
    ) { uri: Uri? ->
        if (uri != null) {
            ResumePdfGenerator.writePlaceholderResumeToUri(context, uri)
                .onSuccess {
                    viewModel.showMessage("Placeholder Resume PDF downloaded successfully.")
                }
                .onFailure { err ->
                    viewModel.showMessage("Could not save PDF: ${err.localizedMessage ?: "Unknown error"}")
                }
        }
    }

    fun scrollToSection(section: PortfolioSection) {
        val targetIndex = sectionOrder.indexOf(section).coerceAtLeast(0)
        coroutineScope.launch {
            listState.animateScrollToItem(targetIndex)
        }
    }

    fun triggerPdfDownload() {
        savePdfLauncher.launch(ResumePdfGenerator.DEFAULT_FILE_NAME)
    }

    fun triggerPdfShareOrView() {
        ResumePdfGenerator.generateShareableCachePdf(context)
            .onSuccess { contentUri ->
                val viewIntent = Intent(Intent.ACTION_VIEW).apply {
                    setDataAndType(contentUri, "application/pdf")
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                val shareIntent = Intent(Intent.ACTION_SEND).apply {
                    type = "application/pdf"
                    putExtra(Intent.EXTRA_STREAM, contentUri)
                    addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                }
                val started = runCatching {
                    context.startActivity(Intent.createChooser(viewIntent, "Open or Share Resume PDF"))
                }.isSuccess
                if (!started) {
                    runCatching {
                        context.startActivity(Intent.createChooser(shareIntent, "Share Resume PDF"))
                    }.onFailure {
                        viewModel.showMessage("No PDF viewer installed. Use Download Resume (PDF) to save.")
                    }
                }
            }
            .onFailure {
                viewModel.showMessage("Unable to generate preview PDF.")
            }
    }

    fun openExternalUrl(url: String) {
        runCatching {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            context.startActivity(intent)
        }.onFailure {
            viewModel.showMessage("No app found to open link. URL copied to clipboard.")
            clipboardManager.setText(AnnotatedString(url))
        }
    }

    fun launchEmailComposer() {
        val form = uiState.contactForm
        val mailUri = Uri.parse(
            "mailto:${PortfolioData.Placeholders.EMAIL}" +
                "?subject=${Uri.encode(form.subject.trim())}" +
                "&body=${Uri.encode("From: ${form.name.trim()} (${form.email.trim()})\n\n${form.message.trim()}")}"
        )
        runCatching {
            context.startActivity(Intent(Intent.ACTION_SENDTO, mailUri))
        }.onFailure {
            viewModel.showMessage(viewModel.getPlaceholderNoticeForEmail())
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        // Persistent Animated Gradient & Grid Background
        AnimatedNebulaBackground()

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = Color.Transparent,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            topBar = {
                PortfolioStickyNavBar(
                    activeSection = uiState.activeSection,
                    onSelectSection = ::scrollToSection,
                    onOpenMobileMenu = { viewModel.setMobileNavOpen(true) }
                )
            },
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.navigationBarsPadding()
                ) { data ->
                    Snackbar(
                        snackbarData = data,
                        containerColor = MidnightIndigo,
                        contentColor = TextPrimary,
                        actionColor = CyberCyan
                    )
                }
            },
            floatingActionButton = {
                AnimatedVisibility(
                    visible = showBackToTop,
                    enter = fadeIn() + scaleIn(),
                    exit = fadeOut() + scaleOut()
                ) {
                    Surface(
                        shape = CircleShape,
                        border = BorderStroke(1.2.dp, CyberCyan.copy(alpha = 0.7f)),
                        color = Color.Transparent,
                        modifier = Modifier.navigationBarsPadding()
                    ) {
                        FloatingActionButton(
                            onClick = { scrollToSection(PortfolioSection.HERO) },
                            containerColor = MidnightIndigo,
                            contentColor = CyberCyan,
                            shape = CircleShape,
                            modifier = Modifier
                                .size(54.dp)
                                .testTag("back_to_top_fab")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.KeyboardArrowUp,
                                contentDescription = stringResource(R.string.action_back_to_top)
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .testTag("portfolio_scroll_list"),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 20.dp,
                    bottom = 84.dp
                ),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(36.dp)
            ) {
                // 1. HERO
                item(key = "hero") {
                    ResponsiveSectionContainer {
                        HeroSection(
                            onViewProjects = { scrollToSection(PortfolioSection.PROJECTS) },
                            onDownloadResume = { triggerPdfDownload() },
                            onSocialClick = { link ->
                                viewModel.openPlaceholderLink(
                                    title = link.label,
                                    url = link.url,
                                    hint = link.editHint
                                )
                            }
                        )
                    }
                }

                // 2. ABOUT ME
                item(key = "about") {
                    ResponsiveSectionContainer {
                        AboutSection()
                    }
                }

                // 3. EDUCATION
                item(key = "education") {
                    ResponsiveSectionContainer {
                        EducationSection()
                    }
                }

                // 4. TECHNICAL SKILLS
                item(key = "skills") {
                    ResponsiveSectionContainer {
                        SkillsSection(
                            selectedCategory = uiState.selectedSkillCategory,
                            expandedSkillId = uiState.expandedSkillId,
                            onSelectCategory = viewModel::selectSkillCategory,
                            onToggleSkill = viewModel::toggleSkillExpansion
                        )
                    }
                }

                // 5. PROJECTS
                item(key = "projects") {
                    ResponsiveSectionContainer {
                        ProjectsSection(
                            onOpenDetails = viewModel::openProjectDetails,
                            onOpenGithub = { project ->
                                viewModel.openPlaceholderLink(
                                    title = "${project.title} — GitHub",
                                    url = project.githubUrl,
                                    hint = "Replace PortfolioData.Placeholders.GITHUB_URL or project githubUrl with your live repository link."
                                )
                            }
                        )
                    }
                }

                // 6. RESUME
                item(key = "resume") {
                    ResponsiveSectionContainer {
                        ResumeSection(
                            onDownloadPdf = ::triggerPdfDownload,
                            onPreviewAndSharePdf = ::triggerPdfShareOrView,
                            onOpenResumeModal = { viewModel.setResumePreviewOpen(true) }
                        )
                    }
                }

                // 7. CONTACT
                item(key = "contact") {
                    ResponsiveSectionContainer {
                        ContactSection(
                            formState = uiState.contactForm,
                            onNameChange = viewModel::onNameChanged,
                            onEmailChange = viewModel::onEmailChanged,
                            onSubjectChange = viewModel::onSubjectChanged,
                            onMessageChange = viewModel::onMessageChanged,
                            onSubmit = { viewModel.validateAndSubmitContactForm() },
                            onResetForm = viewModel::resetContactForm,
                            onLaunchEmailApp = ::launchEmailComposer,
                            onSocialClick = { link ->
                                viewModel.openPlaceholderLink(
                                    title = link.label,
                                    url = link.url,
                                    hint = link.editHint
                                )
                            }
                        )
                    }
                }

                // 8. FOOTER
                item(key = "footer") {
                    ResponsiveSectionContainer {
                        FooterSection(
                            onSocialClick = { link ->
                                viewModel.openPlaceholderLink(
                                    title = link.label,
                                    url = link.url,
                                    hint = link.editHint
                                )
                            },
                            onNavigateSection = ::scrollToSection
                        )
                    }
                }
            }
        }

        // Responsive Mobile Navigation Sheet
        if (uiState.isMobileNavOpen) {
            MobileNavigationSheet(
                activeSection = uiState.activeSection,
                onSelectSection = ::scrollToSection,
                onDismiss = { viewModel.setMobileNavOpen(false) }
            )
        }

        // Project Detail Sheet
        uiState.selectedProject?.let { project ->
            ProjectDetailsBottomSheet(
                project = project,
                onOpenGithub = { selected ->
                    viewModel.closeProjectDetails()
                    viewModel.openPlaceholderLink(
                        title = "${selected.title} — GitHub",
                        url = selected.githubUrl,
                        hint = "Replace PortfolioData.Placeholders.GITHUB_URL with your real GitHub username."
                    )
                },
                onDismiss = viewModel::closeProjectDetails
            )
        }

        // Resume Quick Preview Sheet
        if (uiState.isResumePreviewOpen) {
            ResumePreviewSheet(
                onDownloadPdf = ::triggerPdfDownload,
                onDismiss = { viewModel.setResumePreviewOpen(false) }
            )
        }

        // Placeholder Link Inspection Dialog
        uiState.placeholderPreview?.let { preview ->
            PlaceholderLinkDialog(
                preview = preview,
                onCopyUrl = { url ->
                    clipboardManager.setText(AnnotatedString(url))
                    viewModel.showMessage("Copied placeholder link to clipboard.")
                },
                onOpenUrl = ::openExternalUrl,
                onDismiss = viewModel::closePlaceholderLink
            )
        }
    }
}

@Composable
private fun ResponsiveSectionContainer(
    content: @Composable () -> Unit
) {
    Column(
        modifier = Modifier
            .widthIn(max = 1080.dp)
            .fillMaxWidth()
    ) {
        content()
    }
}
