package ca.hamayatfarooq.guardianreader;

import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * Loads a story URL inside an embedded {@link WebView} so the article can be
 * read without leaving the application.
 *
 * @author Hamayat Farooq
 * @version 1.0
 */
public class ReaderActivity extends BaseActivity {

    /** Intent extra key for the URL to display. */
    public static final String EXTRA_URL = "extra_url";

    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reader);
        helpBodyRes = R.string.help_reader;
        setupToolbar(findViewById(R.id.toolbar), R.string.title_reader);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        webView = findViewById(R.id.reader_web);
        webView.setWebViewClient(new WebViewClient());
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);

        String url = getIntent().getStringExtra(EXTRA_URL);
        if (url != null) {
            webView.loadUrl(url);
        }
    }

    /** Lets the device back button walk the web history before exiting. */
    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }

    /** Makes the toolbar up arrow behave like the system back button. */
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
