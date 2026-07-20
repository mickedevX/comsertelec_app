package com.comsertelec.app;

import android.view.KeyEvent;
import android.webkit.WebView;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    @Override
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        if (keyCode == KeyEvent.KEYCODE_BACK) {
            WebView webView = bridge.getWebView();
            if (webView != null) {
                String url = webView.getUrl();
                boolean isHome = false;
                if (url != null) {
                    String cleanUrl = url.split("\\?")[0].split("#")[0];
                    if (cleanUrl.endsWith("/comsertelec/s") || 
                        cleanUrl.endsWith("/comsertelec/s/") || 
                        cleanUrl.endsWith("/comsertelec") || 
                        cleanUrl.endsWith("/comsertelec/") ||
                        cleanUrl.endsWith("/comsertelec/s/home")) {
                        isHome = true;
                    }
                }
                
                if (!isHome && webView.canGoBack()) {
                    webView.goBack();
                    return true;
                } else {
                    this.finish();
                    return true;
                }
            }
        }
        return super.onKeyUp(keyCode, event);
    }
}
