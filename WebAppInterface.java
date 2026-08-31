package com.example.aiagent;

import android.content.Context;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import android.content.Intent;
import android.provider.MediaStore;

public class WebAppInterface {
    Context mContext;

    WebAppInterface(Context c) {
        mContext = c;
    }

    @JavascriptInterface
    public void executeNativeAction(String action) {
        if ("open_camera".equals(action)) {
            Toast.makeText(mContext, "AI triggered native camera!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            mContext.startActivity(intent);
        }
    }

    @JavascriptInterface
    public void onAgentResponse(String response) {
        Toast.makeText(mContext, "AI Response: " + response, Toast.LENGTH_LONG).show();
    }

    @JavascriptInterface
    public void onError(String error) {
        Toast.makeText(mContext, "Agent Error: " + error, Toast.LENGTH_LONG).show();
    }
}
