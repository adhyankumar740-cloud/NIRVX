package com.nirvana.music.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import coil3.compose.AsyncImage
import com.nirvana.music.R
import com.nirvana.music.constants.InnerTubeCookieKey
import com.nirvana.music.constants.YtmSyncKey
import com.nirvana.music.utils.Announcement
import com.nirvana.music.utils.AnnouncementFetcher
import com.nirvana.music.utils.SyncUtils
import com.nirvana.music.utils.dataStore
import com.nirvana.music.utils.rememberPreference

private val SyncedLoginKey = stringPreferencesKey("syncedLogin")
private val SeenAnnouncementKey = stringPreferencesKey("seenAnnouncement")

/** Runs one full library sync for every new login, without waiting for the auto sync cooldown. */
@Composable
fun SyncOnLogin(syncUtils: SyncUtils) {
    val context = LocalContext.current
    val cookie by rememberPreference(InnerTubeCookieKey, "")
    val ytmSync by rememberPreference(YtmSyncKey, true)

    LaunchedEffect(cookie, ytmSync) {
        val login = if (cookie.isEmpty()) "" else cookie.hashCode().toString()
        var isNewLogin = false
        context.dataStore.edit { prefs ->
            if (login.isEmpty()) {
                prefs.remove(SyncedLoginKey)
            } else if (ytmSync && prefs[SyncedLoginKey] != login) {
                prefs[SyncedLoginKey] = login
                isNewLogin = true
            }
        }
        if (isNewLogin) syncUtils.performFullSync()
    }
}

/** Shows the popup described by the remote announcement.json. */
@Composable
fun AnnouncementPopup() {
    val context = LocalContext.current
    val uriHandler = LocalUriHandler.current
    var announcement by remember { mutableStateOf<Announcement?>(null) }

    LaunchedEffect(Unit) {
        val latest = AnnouncementFetcher.fetch() ?: return@LaunchedEffect
        var seen = false
        context.dataStore.edit { prefs ->
            seen = latest.showOnce && !latest.force && prefs[SeenAnnouncementKey] == latest.id
            prefs[SeenAnnouncementKey] = latest.id
        }
        if (!seen) announcement = latest
    }

    val current = announcement ?: return
    val close = { if (!current.force) announcement = null }

    AlertDialog(
        onDismissRequest = close,
        title = { Text(current.title) },
        text = {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                if (current.imageUrl.startsWith("https://")) {
                    AsyncImage(
                        model = current.imageUrl,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier =
                            Modifier
                                .fillMaxWidth()
                                .height(160.dp)
                                .clip(RoundedCornerShape(16.dp)),
                    )
                }
                Text(text = current.message, modifier = Modifier.padding(top = 12.dp))
            }
        },
        confirmButton = {
            if (current.buttonUrl.isNotEmpty() && current.buttonText.isNotBlank() || current.force) {
                Button(
                    onClick = {
                        runCatching { uriHandler.openUri(current.buttonUrl) }
                        close()
                    },
                ) {
                    Text(current.buttonText.ifBlank { current.title })
                }
            }
        },
        dismissButton = {
            if (!current.force) {
                TextButton(onClick = { close() }) {
                    Text(stringResource(R.string.dismiss))
                }
            }
        },
    )
}
