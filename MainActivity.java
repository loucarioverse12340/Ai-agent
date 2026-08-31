package com.example.aiagent;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private WebView agentWebView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText inputField = findViewById(R.id.userInput);
        Button sendButton = findViewById(R.id.sendButton);

        agentWebView = new WebView(this);
        WebSettings webSettings = agentWebView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setAllowFileAccess(true);

        agentWebView.addJavascriptInterface(new WebAppInterface(this), "AndroidBridge");
        agentWebView.setWebViewClient(new WebViewClient());
        agentWebView.loadUrl("file:///android_asset/agent.html");

        sendButton.setOnClickListener(v -> {
            String text = inputField.getText().toString();
            agentWebView.evaluateJavascript("javascript:runAgent('" + text + "')", null);
        });
    }
}
