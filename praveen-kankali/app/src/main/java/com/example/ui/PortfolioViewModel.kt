package com.example.ui

import android.util.Patterns
import androidx.lifecycle.ViewModel
import com.example.data.PortfolioData
import com.example.data.PortfolioSection
import com.example.data.ProjectItem
import com.example.data.SkillCategory
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class PlaceholderLinkPreview(
    val title: String,
    val url: String,
    val hint: String
)

data class ContactFormState(
    val name: String = "",
    val email: String = "",
    val subject: String = "",
    val message: String = "",
    val nameError: String? = null,
    val emailError: String? = null,
    val subjectError: String? = null,
    val messageError: String? = null,
    val isSubmitted: Boolean = false
)

data class PortfolioUiState(
    val activeSection: PortfolioSection = PortfolioSection.HERO,
    val selectedSkillCategory: SkillCategory = SkillCategory.ALL,
    val expandedSkillId: String? = "python",
    val selectedProject: ProjectItem? = null,
    val placeholderPreview: PlaceholderLinkPreview? = null,
    val isMobileNavOpen: Boolean = false,
    val isResumePreviewOpen: Boolean = false,
    val contactForm: ContactFormState = ContactFormState(),
    val snackbarMessage: String? = null
)

class PortfolioViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(PortfolioUiState())
    val uiState: StateFlow<PortfolioUiState> = _uiState.asStateFlow()

    fun setActiveSection(section: PortfolioSection) {
        _uiState.update { it.copy(activeSection = section) }
    }

    fun setMobileNavOpen(open: Boolean) {
        _uiState.update { it.copy(isMobileNavOpen = open) }
    }

    fun selectSkillCategory(category: SkillCategory) {
        _uiState.update { it.copy(selectedSkillCategory = category) }
    }

    fun toggleSkillExpansion(skillId: String) {
        _uiState.update { current ->
            current.copy(
                expandedSkillId = if (current.expandedSkillId == skillId) null else skillId
            )
        }
    }

    fun openProjectDetails(project: ProjectItem) {
        _uiState.update { it.copy(selectedProject = project) }
    }

    fun closeProjectDetails() {
        _uiState.update { it.copy(selectedProject = null) }
    }

    fun openPlaceholderLink(title: String, url: String, hint: String) {
        _uiState.update {
            it.copy(placeholderPreview = PlaceholderLinkPreview(title, url, hint))
        }
    }

    fun closePlaceholderLink() {
        _uiState.update { it.copy(placeholderPreview = null) }
    }

    fun setResumePreviewOpen(open: Boolean) {
        _uiState.update { it.copy(isResumePreviewOpen = open) }
    }

    fun onNameChanged(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    name = value,
                    nameError = null,
                    isSubmitted = false
                )
            )
        }
    }

    fun onEmailChanged(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    email = value,
                    emailError = null,
                    isSubmitted = false
                )
            )
        }
    }

    fun onSubjectChanged(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    subject = value,
                    subjectError = null,
                    isSubmitted = false
                )
            )
        }
    }

    fun onMessageChanged(value: String) {
        _uiState.update {
            it.copy(
                contactForm = it.contactForm.copy(
                    message = value,
                    messageError = null,
                    isSubmitted = false
                )
            )
        }
    }

    fun validateAndSubmitContactForm(): Boolean {
        val form = _uiState.value.contactForm
        val trimmedName = form.name.trim()
        val trimmedEmail = form.email.trim()
        val trimmedSubject = form.subject.trim()
        val trimmedMessage = form.message.trim()

        val nameErr = when {
            trimmedName.isEmpty() -> "Please enter your name."
            trimmedName.length < 2 -> "Name must be at least 2 characters."
            else -> null
        }
        val emailErr = when {
            trimmedEmail.isEmpty() -> "Please enter your email address."
            !Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches() ->
                "Please enter a valid email address."
            else -> null
        }
        val subjectErr = when {
            trimmedSubject.isEmpty() -> "Please enter a subject."
            trimmedSubject.length < 3 -> "Subject must be at least 3 characters."
            else -> null
        }
        val messageErr = when {
            trimmedMessage.isEmpty() -> "Please write a message."
            trimmedMessage.length < 10 -> "Message must be at least 10 characters."
            else -> null
        }

        val hasErrors = listOf(nameErr, emailErr, subjectErr, messageErr).any { it != null }
        if (hasErrors) {
            _uiState.update {
                it.copy(
                    contactForm = form.copy(
                        nameError = nameErr,
                        emailError = emailErr,
                        subjectError = subjectErr,
                        messageError = messageErr,
                        isSubmitted = false
                    )
                )
            }
            return false
        }

        _uiState.update {
            it.copy(
                contactForm = form.copy(
                    nameError = null,
                    emailError = null,
                    subjectError = null,
                    messageError = null,
                    isSubmitted = true
                ),
                snackbarMessage = "Message validated and ready! Thank you, $trimmedName."
            )
        }
        return true
    }

    fun resetContactForm() {
        _uiState.update {
            it.copy(contactForm = ContactFormState())
        }
    }

    fun showMessage(message: String) {
        _uiState.update { it.copy(snackbarMessage = message) }
    }

    fun clearMessage() {
        _uiState.update { it.copy(snackbarMessage = null) }
    }

    fun getPlaceholderNoticeForEmail(): String =
        "Placeholder email (${PortfolioData.Placeholders.EMAIL}) is active. Replace it in PortfolioData.kt before publishing."
}
