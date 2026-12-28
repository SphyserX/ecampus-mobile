package io.github.sphyserx.ecampus;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/**
 * Page de connexion d'eCampus dans une WebView dédiée. L'utilisateur tape son mot de passe sur le vrai site ; cette activité
 * ne lit aucun champ et n'injecte aucun script. Elle attend seulement la redirection finale vers moodlemobile://token=…,
 * l'intercepte ici (le schéma n'est pas déclaré dans le manifeste, pour ne pas entrer en conflit avec l'appli Moodle
 * officielle) et la rend à l'appli. Cookies et stockage de la WebView sont effacés en sortant.
 */
public class LoginActivity extends AppCompatActivity {
    static final String EXTRA_URL = "url";
    private WebView web;
    private TextView where;
    private boolean done = false;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        String start = getIntent().getStringExtra(EXTRA_URL);
        if (start == null) { finishWith(null); return; }

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(13, 15, 19));

        LinearLayout bar = new LinearLayout(this);
        bar.setOrientation(LinearLayout.HORIZONTAL);
        bar.setGravity(Gravity.CENTER_VERTICAL);
        bar.setPadding(dp(12), dp(6), dp(4), dp(6));
        where = new TextView(this);
        where.setTextColor(Color.WHITE);
        where.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        where.setSingleLine(true);
        bar.addView(where, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        Button cancel = new Button(this);
        cancel.setText("Annuler");
        cancel.setMinHeight(dp(48));
        cancel.setOnClickListener(v -> finishWith(null));
        bar.addView(cancel);
        root.addView(bar, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        web = new WebView(this);
        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true); // les pages SAML de l'université s'envoient par script
        s.setDomStorageEnabled(true);
        s.setAllowFileAccess(false);
        s.setAllowContentAccess(false);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        s.setSupportMultipleWindows(false);
        web.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return handle(request.getUrl());
            }

            @Override
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                if (url != null && url.startsWith("moodlemobile://")) { finishWith(url); return; }
                show(Uri.parse(url));
            }

            @Override
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                // Certaines versions de la WebView signalent la redirection finale comme une erreur de schéma inconnu.
                if (request.isForMainFrame() && "moodlemobile".equals(request.getUrl().getScheme())) finishWith(request.getUrl().toString());
            }

            @Override
            public boolean onRenderProcessGone(WebView view, RenderProcessGoneDetail detail) {
                // Moteur de la page arrêté (manque de mémoire) : la WebView est inutilisable, la connexion est annulée.
                ((ViewGroup) view.getParent()).removeView(view);
                view.destroy();
                web = null;
                finishWith(null);
                return true;
            }
        });
        LinearLayout.LayoutParams fill = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f);
        root.addView(web, fill);
        setContentView(root);

        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout() | WindowInsetsCompat.Type.ime());
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return WindowInsetsCompat.CONSUMED;
        });
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (web.canGoBack()) web.goBack(); else finishWith(null);
            }
        });

        // Session neuve à chaque connexion : aucun cookie d'une connexion précédente.
        CookieManager.getInstance().removeAllCookies(ok -> web.loadUrl(start));
    }

    /** true : la navigation est arrêtée ici. Seuls http(s) se chargent ; moodlemobile:// termine la connexion. */
    private boolean handle(Uri uri) {
        String scheme = uri.getScheme();
        if ("moodlemobile".equals(scheme)) { finishWith(uri.toString()); return true; }
        return !("https".equals(scheme) || "http".equals(scheme));
    }

    private void show(Uri uri) {
        if (where == null || uri == null || uri.getHost() == null) return;
        where.setText(("https".equals(uri.getScheme()) ? "Connexion sécurisée · " : "NON SÉCURISÉ · ") + uri.getHost());
    }

    private int dp(int v) {
        return Math.round(TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v, getResources().getDisplayMetrics()));
    }

    private void finishWith(String url) {
        if (done) return;
        done = true;
        if (url != null) setResult(Activity.RESULT_OK, new Intent().putExtra(EXTRA_URL, url));
        else setResult(Activity.RESULT_CANCELED);
        CookieManager.getInstance().removeAllCookies(null);
        CookieManager.getInstance().flush();
        WebStorage.getInstance().deleteAllData();
        if (web != null) { web.stopLoading(); web.clearCache(true); web.clearHistory(); }
        finish();
    }

    @Override
    protected void onDestroy() {
        if (web != null) { web.destroy(); web = null; }
        super.onDestroy();
    }
}
