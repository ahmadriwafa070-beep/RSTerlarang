package com.riffz.rumahsakit
import android.app.Activity
import android.os.Bundle
import android.view.View
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {
    private lateinit var web: WebView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
        web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.settings.mediaPlaybackRequiresUserGesture = false
        web.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView, url: String) {
                view.evaluateJavascript("""
                    var s=document.createElement('style');
                    s.innerHTML='*{backdrop-filter:none!important;-webkit-backdrop-filter:none!important} button{pointer-events:auto!important}';
                    document.head.appendChild(s);
                    Element.prototype.requestFullscreen=function(){return Promise.resolve()};
                    document.addEventListener('touchend',function(e){
                        var t=e.target.closest('button,a,[onclick],.btn');
                        if(t){ e.preventDefault(); t.click(); }
                    },{passive:false});
                """.trimIndent(), null)
            }
        }
        setContentView(web)
        web.loadUrl("file:///android_asset/index.html")
    }
    override fun onBackPressed() {
        if (web.canGoBack()) web.goBack() else super.onBackPressed()
    }
}
