package com.codewithroni.androtvbrowser;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.text.InputType;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class BrowserActivity extends Activity {
    private EditText address;
    private WebView page;

    @Override
    protected void onCreate(Bundle savedState) {
        super.onCreate(savedState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(16, 28, 43));
        root.setPadding(dp(24), dp(16), dp(24), dp(16));
        setContentView(root);

        try {
            page = new WebView(this);
        } catch (RuntimeException unavailable) {
            TextView message = new TextView(this);
            message.setText(R.string.webview_unavailable);
            root.addView(message);
            return;
        }
        configurePage();

        LinearLayout toolbar = new LinearLayout(this);
        root.addView(toolbar);
        address = new EditText(this);
        address.setSingleLine();
        address.setSelectAllOnFocus(true);
        address.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_URI);
        address.setImeOptions(EditorInfo.IME_ACTION_GO);
        address.setHint(R.string.address_hint);
        address.setContentDescription(getString(R.string.address_hint));
        toolbar.addView(address, new LinearLayout.LayoutParams(0, dp(56), 1));

        Button go = new Button(this);
        go.setText(R.string.go);
        go.setOnClickListener(view -> navigate());
        toolbar.addView(go);
        Button browse = new Button(this);
        browse.setText(R.string.page);
        browse.setOnClickListener(view -> page.requestFocus());
        toolbar.addView(browse);

        address.setOnEditorActionListener((view, action, event) -> {
            boolean enter = event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER;
            if (action != EditorInfo.IME_ACTION_GO && !enter) return false;
            if (!enter || event.getAction() == KeyEvent.ACTION_DOWN) navigate();
            return true;
        });

        root.addView(page, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1));
        if (savedState != null && page.restoreState(savedState) != null) {
            address.setText(page.getUrl());
        }
        address.requestFocus();
    }

    @SuppressLint("SetJavaScriptEnabled")
    private void configurePage() {
        page.getSettings().setJavaScriptEnabled(true);
        page.getSettings().setDomStorageEnabled(true);
        page.getSettings().setAllowFileAccess(false);
        page.getSettings().setAllowContentAccess(false);
        page.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return !isHttps(request.getUrl());
            }

            @Override
            public void onPageFinished(WebView view, String url) {
                if (isHttps(Uri.parse(url))) address.setText(url);
            }
        });
    }

    private void navigate() {
        String input = address.getText().toString().trim();
        if (input.isEmpty()) return;

        boolean explicitUrl = input.contains("://");
        boolean domain = !input.matches(".*\\s.*") && input.split("/", 2)[0].contains(".");
        Uri destination;
        if (explicitUrl || domain) {
            destination = Uri.parse(explicitUrl ? input : "https://" + input);
        } else {
            destination = Uri.parse("https://www.google.com/search").buildUpon()
                    .appendQueryParameter("q", input).build();
        }
        if (!isHttps(destination)) {
            address.setError(getString(R.string.https_only));
            return;
        }

        getSystemService(InputMethodManager.class)
                .hideSoftInputFromWindow(address.getWindowToken(), 0);
        page.loadUrl(destination.toString());
        page.requestFocus();
    }

    private static boolean isHttps(Uri uri) {
        String host = uri.getHost();
        return "https".equalsIgnoreCase(uri.getScheme()) && host != null && !host.isEmpty();
    }

    @Override
    public void onBackPressed() {
        if (page != null && page.canGoBack()) {
            page.goBack();
        } else if (page != null && page.hasFocus()) {
            address.requestFocus();
        } else {
            super.onBackPressed();
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle state) {
        super.onSaveInstanceState(state);
        if (page != null) page.saveState(state);
    }

    @Override
    protected void onDestroy() {
        if (page != null) {
            ((ViewGroup) page.getParent()).removeView(page);
            page.destroy();
        }
        super.onDestroy();
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }
}
