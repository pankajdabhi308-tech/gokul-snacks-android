package com.gokulsnacks.history;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebSettings;
import android.webkit.CookieManager;
import android.view.ViewGroup;
import android.net.Uri;
import android.content.Intent;

public class MainActivity extends Activity {
    private WebView web;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        web = new WebView(this);
        web.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WebSettings settings = web.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        CookieManager cookies = CookieManager.getInstance();
        cookies.setAcceptCookie(true);
        cookies.setAcceptThirdPartyCookies(web, true);
        settings.setSupportMultipleWindows(false);
        web.setWebViewClient(new WebViewClient() {
            private boolean openInsideApp(WebView view, String rawUrl) {
                try {
                    Uri uri = Uri.parse(rawUrl);
                    String scheme = uri.getScheme();
                    if (!"http".equalsIgnoreCase(scheme) && !"https".equalsIgnoreCase(scheme)) return true;
                    if (uri.getHost() == null) return true;
                    String url = uri.toString();
                    if (url.toLowerCase().matches(".*\\.pdf([?#].*)?$")) {
                        String viewerUrl = "https://docs.google.com/gview?embedded=1&url=" + Uri.encode(url);
                        view.loadUrl(viewerUrl);
                        return true;
                    }
                    // Open external sites in their native app/browser instead of replacing
                    // the Gokul WebView page. This preserves the home page and fixed
                    // Register / Salary / Payslip / PF bar when the user returns.
                    Intent intent = new Intent(Intent.ACTION_VIEW, uri);
                    startActivity(intent);
                } catch (Exception ignored) { }
                return true;
            }
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return openInsideApp(view, request.getUrl().toString());
            }
            @Override public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return openInsideApp(view, url);
            }
        });
        web.setWebChromeClient(new WebChromeClient());
        setContentView(web);
        web.loadUrl("file:///android_asset/index.html");
    }

    @Override public void onBackPressed() {
        if (web != null && web.canGoBack()) web.goBack();
        else super.onBackPressed();
    }
}
