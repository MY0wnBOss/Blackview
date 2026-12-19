package ai.receptionist.app

import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import org.json.JSONObject

class ApiClient(
    private val baseUrl: String,
    private val deviceKey: String? = null
) {
    private val client = OkHttpClient()
    fun assistantReply(text: String): String {
        val body = JSONObject().put("text", text).toString()
            .toRequestBody("application/json".toMediaType())
        val request = Request.Builder().url("$baseUrl/api/assistant/reply")
            .post(body).apply { deviceKey?.let { header("x-device-key", it) } }.build()
        client.newCall(request).execute().use { response ->
            if (!response.isSuccessful) error("Assistant unavailable (${response.code})")
            return JSONObject(response.body?.string() ?: "{}").optString("text")
        }
    }
}
