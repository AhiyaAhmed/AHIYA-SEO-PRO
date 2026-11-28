package com.ahiya.seopro

import android.app.Activity
import android.os.Bundle
import android.webkit.*
import android.widget.Toast
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

class MainActivity : Activity() {
    private lateinit var web: WebView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.allowFileAccess = true
        web.settings.allowContentAccess = false
        web.webViewClient = WebViewClient()
        web.addJavascriptInterface(SeoBridge(), "AndroidSEO")
        setContentView(web)
        web.loadUrl("file:///android_asset/index.html")
    }
    inner class SeoBridge {
        @JavascriptInterface fun audit(raw: String) {
            Thread {
                val result = try {
                    val clean = raw.trim().let { if (it.startsWith("http://") || it.startsWith("https://")) it else "https://$it" }
                    val url = URL(clean)
                    require(url.protocol == "https") { "শুধু HTTPS ওয়েবসাইট পরীক্ষা করা হবে।" }
                    val conn = (url.openConnection() as HttpURLConnection).apply {
                        requestMethod = "GET"; connectTimeout = 12000; readTimeout = 15000
                        setRequestProperty("User-Agent", "AHIYA-SEO-PRO/1.0 (site audit)")
                        instanceFollowRedirects = true
                    }
                    val code = conn.responseCode
                    val stream = if (code in 200..399) conn.inputStream else conn.errorStream
                    val html = stream?.bufferedReader()?.use { it.readText().take(1_500_000) } ?: ""
                    conn.disconnect()
                    JSONObject().put("ok", true).put("url", clean).put("status", code).put("html", html)
                } catch (e: Exception) {
                    JSONObject().put("ok", false).put("error", e.message ?: "ওয়েবসাইট লোড করা যায়নি")
                }
                runOnUiThread { web.evaluateJavascript("window.onAuditResult(${JSONObject.quote(result.toString())})", null) }
            }.start()
        }
        @JavascriptInterface fun toast(message: String) { runOnUiThread { Toast.makeText(this@MainActivity, message, Toast.LENGTH_SHORT).show() } }
    }
    override fun onBackPressed() {
        if (web.canGoBack()) web.goBack() else super.onBackPressed()
    }
}
