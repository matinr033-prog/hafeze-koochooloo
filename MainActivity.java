package com.example.memorygame;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private WebView webView;
    private static final String GAME_URL = "file:///android_asset/memory-game.html";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        webView = findViewById(R.id.webview);
        WebSettings settings = webView.getSettings();

        // JavaScript is required for the game logic
        settings.setJavaScriptEnabled(true);

        // DOM storage is required so the game's localStorage-based
        // progress saving works correctly
        settings.setDomStorageEnabled(true);

        // Keep navigation inside the WebView instead of opening
        // an external browser
        webView.setWebViewClient(new WebViewClient());

        webView.loadUrl(GAME_URL);
    }

    @Override
    public void onBackPressed() {
        // Let the WebView handle back navigation if it has history,
        // otherwise fall back to default behavior (exit the app)
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.destroy();
        }
        super.onDestroy();
    }
}
