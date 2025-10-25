package ru.yandex.practicum.playlistmaker.ui.view_model

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.core.net.toUri
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import ru.yandex.practicum.playlistmaker.R

class SettingsViewModel : ViewModel() {
    
    private val _showNotUsableToast = MutableStateFlow(false)
    val showNotUsableToast: StateFlow<Boolean> = _showNotUsableToast
    
    fun openEmailClient(context: Context) {
        val supportEmail = context.getString(R.string.support_email)
        val subject = context.getString(R.string.support_subject)
        val body = context.getString(R.string.support_body)
        
        val emailIntent = Intent(Intent.ACTION_SENDTO).apply {
            data = "mailto:".toUri()
            putExtra(Intent.EXTRA_EMAIL, arrayOf(supportEmail))
            putExtra(Intent.EXTRA_SUBJECT, subject)
            putExtra(Intent.EXTRA_TEXT, body)
        }
        
        try {
            context.startActivity(Intent.createChooser(emailIntent, context.getString(R.string.contact_support)))
        } catch (_: Exception) {
            Toast.makeText(context, "No email app found", Toast.LENGTH_SHORT).show()
        }
    }
    
    fun shareApp(context: Context) {
        val shareText = context.getString(R.string.share_app_text)
        val shareUrl = context.getString(R.string.share_app_url)
        val fullShareText = "$shareText\n\n$shareUrl"
        
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, fullShareText)
        }
        
        try {
            context.startActivity(Intent.createChooser(shareIntent, context.getString(R.string.share_app)))
        } catch (_: Exception) {
            Toast.makeText(context, "No sharing app found", Toast.LENGTH_SHORT).show()
        }
    }
    
    fun openPrivacyPolicy(context: Context) {
        val privacyPolicyUrl = context.getString(R.string.privacy_policy_url)
        
        val browserIntent = Intent(Intent.ACTION_VIEW, Uri.parse(privacyPolicyUrl))
        
        try {
            context.startActivity(browserIntent)
        } catch (_: Exception) {
            Toast.makeText(context, "No browser app found", Toast.LENGTH_SHORT).show()
        }
    }
    
    fun showNotUsableFeature() {
        _showNotUsableToast.value = true
    }
    
    fun onNotUsableToastShown() {
        _showNotUsableToast.value = false
    }
}