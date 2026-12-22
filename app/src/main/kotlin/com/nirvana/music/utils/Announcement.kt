package com.nirvana.music.utils

import com.nirvana.music.BuildConfig
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import kotlinx.coroutines.CancellationException
import org.json.JSONObject

/** Put the raw link of your own announcement.json here. Nothing is shown until the file loads. */
private const val ANNOUNCEMENT_URL =
    "https://raw.githubusercontent.com/adhyankumar740-cloud/NIRVX/main/announcement.json"

data class Announcement(
    val id: String,
    val title: String,
    val message: String,
    val imageUrl: String,
    val buttonText: String,
    val buttonUrl: String,
    val showOnce: Boolean,
    val force: Boolean,
)

object AnnouncementFetcher {
    private val client by lazy { HttpClient() }

    /** Returns the popup meant for this app version, or null (also on any network or JSON error). */
    suspend fun fetch(): Announcement? =
        try {
            val json = JSONObject(client.get(ANNOUNCEMENT_URL).bodyAsText())
            val maxVersionCode = json.optInt("maxVersionCode", Int.MAX_VALUE)
            val id = json.optString("id")
            if (!json.optBoolean("enabled") || id.isBlank() || BuildConfig.VERSION_CODE > maxVersionCode) {
                null
            } else {
                val url = json.optString("buttonUrl").takeIf { it.startsWith("https://") }.orEmpty()
                Announcement(
                    id = id,
                    title = json.optString("title"),
                    message = json.optString("message"),
                    imageUrl = json.optString("imageUrl"),
                    buttonText = json.optString("buttonText"),
                    buttonUrl = url,
                    showOnce = json.optBoolean("showOnce", true),
                    // A popup that cannot be closed must offer a way forward
                    force = json.optBoolean("force") && url.isNotEmpty(),
                )
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            null
        }
}
