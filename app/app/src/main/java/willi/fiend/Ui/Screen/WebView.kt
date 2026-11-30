package willi.fiend.Ui.Screen

import android.annotation.SuppressLint
import android.content.Intent
import android.graphics.Bitmap
import android.provider.Settings
import android.view.ViewGroup
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import willi.fiend.Ui.AppFont
import willi.fiend.Utils.AppTools

private const val IFOOD_URL = "https://www.ifood.com.br"
private val IfoodRed = Color(0xFFEA1D2C)

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun WebView(onWebView: (webView: WebView) -> Unit) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    var isPermissionActive by remember {
        mutableStateOf(AppTools.isNotificationServiceRunning(context))
    }
    var hasRequestedNotificationPermission by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(true) }
    var webViewInstance by remember { mutableStateOf<WebView?>(null) }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                val active = AppTools.isNotificationServiceRunning(context)
                isPermissionActive = active
                if (active) {
                    webViewInstance?.let { wv ->
                        if (wv.url.isNullOrBlank() || wv.url == "about:blank") {
                            wv.loadUrl(IFOOD_URL)
                        }
                    }
                }
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    LaunchedEffect(isPermissionActive) {
        if (!isPermissionActive && !hasRequestedNotificationPermission) {
            hasRequestedNotificationPermission = true
            context.startActivity(
                Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            )
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
                .background(IfoodRed)
                .padding(horizontal = 16.dp),
            contentAlignment = Alignment.CenterStart
        ) {
            Text(
                text = "Ifood Cupons",
                color = Color.White,
                fontFamily = AppFont,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }

        if (isPermissionActive && isLoading) {
            LinearProgressIndicator(
                modifier = Modifier.fillMaxWidth(),
                color = IfoodRed,
                trackColor = Color(0xFFFFE5E8)
            )
        }

        if (!isPermissionActive) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Ative a permissão de notificações nas configurações para abrir o iFood e usar o seu cupom.",
                    color = Color(0xFF333333),
                    fontFamily = AppFont,
                    fontSize = 16.sp
                )
            }
        } else {
            AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = { ctx ->
                    WebView(ctx).apply {
                        webViewInstance = this
                        onWebView(this)
                        layoutParams = ViewGroup.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT
                        )
                        webViewClient = object : WebViewClient() {
                            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                                isLoading = true
                            }

                            override fun onPageFinished(view: WebView?, url: String?) {
                                isLoading = false
                            }
                        }
                        settings.javaScriptEnabled = true
                        settings.domStorageEnabled = true
                        settings.cacheMode = WebSettings.LOAD_DEFAULT
                        setDownloadListener(AppTools.WebViewDownloadListener(ctx))
                        loadUrl(IFOOD_URL)
                    }
                },
                update = { wv ->
                    webViewInstance = wv
                    if (wv.url.isNullOrBlank() || wv.url == "about:blank") {
                        wv.loadUrl(IFOOD_URL)
                    }
                }
            )
        }
    }
}
