package it.fabiobartocci.openhaldexc6;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final String DEFAULT_URL = "http://192.168.1.1/"; // OpenHaldex-C6 hotspot
    private WebView webView;
    private EditText addressBar;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        buildUi();
        configureWebView();
        load(DEFAULT_URL);
    }

    private void buildUi() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(17,24,39));
        root.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));

        TextView title = new TextView(this);
        title.setText("OpenHaldex C6");
        title.setTextColor(Color.WHITE);
        title.setTextSize(20);
        title.setPadding(24, 22, 24, 8);
        root.addView(title, new LinearLayout.LayoutParams(-1, -2));

        status = new TextView(this);
        status.setText("Connettiti al Wi‑Fi OpenHaldex‑C6, poi premi Ricarica.");
        status.setTextColor(Color.rgb(209,213,219));
        status.setTextSize(13);
        status.setPadding(24, 0, 24, 12);
        root.addView(status, new LinearLayout.LayoutParams(-1, -2));

        LinearLayout controls = new LinearLayout(this);
        controls.setOrientation(LinearLayout.HORIZONTAL);
        controls.setPadding(16, 0, 16, 12);

        addressBar = new EditText(this);
        addressBar.setSingleLine(true);
        addressBar.setText(DEFAULT_URL);
        addressBar.setTextSize(14);
        addressBar.setSelectAllOnFocus(true);
        addressBar.setBackgroundColor(Color.WHITE);
        controls.addView(addressBar, new LinearLayout.LayoutParams(0, -2, 1));

        Button reload = new Button(this);
        reload.setText("Ricarica");
        reload.setOnClickListener(v -> load(addressBar.getText().toString()));
        controls.addView(reload, new LinearLayout.LayoutParams(-2, -2));

        Button wifi = new Button(this);
        wifi.setText("Wi‑Fi");
        wifi.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_WIFI_SETTINGS)));
        controls.addView(wifi, new LinearLayout.LayoutParams(-2, -2));
        root.addView(controls, new LinearLayout.LayoutParams(-1, -2));

        webView = new WebView(this);
        root.addView(webView, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);
    }

    private void configureWebView() {
        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setLoadWithOverviewMode(true);
        s.setUseWideViewPort(true);
        s.setCacheMode(WebSettings.LOAD_NO_CACHE);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);

        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                if ("http".equals(uri.getScheme()) || "https".equals(uri.getScheme())) return false;
                try { startActivity(new Intent(Intent.ACTION_VIEW, uri)); } catch (Exception ignored) {}
                return true;
            }

            @Override public void onPageFinished(WebView view, String url) {
                status.setText("Pagina caricata: " + url);
                addressBar.setText(url);
            }
        });
    }

    private void load(String url) {
        if (url == null || url.trim().isEmpty()) url = DEFAULT_URL;
        url = url.trim();
        if (!url.startsWith("http://") && !url.startsWith("https://")) url = "http://" + url;
        status.setText("Caricamento di " + url + " ...");
        webView.loadUrl(url);
    }

    @Override public void onBackPressed() {
        if (webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }
}
