package com.moe.pushlibrary.activities;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.camera.camera2.internal.l;
import androidx.compose.foundation.contextmenu.j;
import androidx.fragment.app.FragmentActivity;
import com.moengage.core.f;
import com.moengage.core.h;
import com.moengage.core.internal.logger.g;
import com.moengage.core.internal.utils.d;
import com.newrelic.agent.android.api.v2.TraceFieldInterface;
import com.newrelic.agent.android.background.ApplicationStateMonitor;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.tracing.Trace;
import com.newrelic.agent.android.tracing.TraceMachine;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0015R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moe/pushlibrary/activities/MoEActivity;", "Landroidx/fragment/app/FragmentActivity;", "<init>", "()V", "tag", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
@Instrumented
public final class MoEActivity extends FragmentActivity implements TraceFieldInterface {
    public Trace _nr_trace;

    @NotNull
    private final String tag = "Core_MoEActivity";

    /* JADX INFO: renamed from: com.moe.pushlibrary.activities.MoEActivity$onCreate$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/moe/pushlibrary/activities/MoEActivity$onCreate$4", "Landroid/webkit/WebViewClient;", "shouldOverrideUrlLoading", "", "view", "Landroid/webkit/WebView;", PaymentConstants.URL, "", "core_defaultRelease"}, k = 1, mv = {2, 0, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    @Instrumented
    public static final class AnonymousClass4 extends WebViewClient {
        final /* synthetic */ boolean $isEmbedded;
        final /* synthetic */ MoEActivity this$0;

        public AnonymousClass4(boolean z, MoEActivity moEActivity) {
            this.$isEmbedded = z;
            this.this$0 = moEActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String shouldOverrideUrlLoading$lambda$0(MoEActivity moEActivity, String str) {
            return moEActivity.tag + " shouldOverrideUrlLoading() : Url: " + str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String shouldOverrideUrlLoading$lambda$1(MoEActivity moEActivity) {
            return moEActivity.tag + " shouldOverrideUrlLoading() : ";
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            view.getClass();
            url.getClass();
            try {
                Lazy lazy = g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new androidx.activity.compose.g(13, this.this$0, url), 7);
                Uri uri = Uri.parse(url);
                String scheme = uri.getScheme();
                if (!this.$isEmbedded || (!"http".equals(scheme) && !"https".equals(scheme))) {
                    this.this$0.startActivity(new Intent("android.intent.action.VIEW", uri));
                    return true;
                }
                return false;
            } catch (Throwable th) {
                Lazy lazy2 = g.f24176c;
                com.moengage.firebase.a.q(1, th, null, new a(this.this$0, 4), 4);
                return false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$0(MoEActivity moEActivity) {
        return l.v(new StringBuilder(), moEActivity.tag, " onCreate() : Web View disabled");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$1(MoEActivity moEActivity) {
        return l.v(new StringBuilder(), moEActivity.tag, " onCreate() : Rich landing url is empty, finishing activity.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$2(MoEActivity moEActivity, boolean z) {
        return moEActivity.tag + " onCreate() : is embedded web view? " + z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$3(MoEActivity moEActivity) {
        return l.v(new StringBuilder(), moEActivity.tag, " onCreate() : ");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onCreate$lambda$4(MoEActivity moEActivity) {
        return l.v(new StringBuilder(), moEActivity.tag, " onCreate() : Could not load web view, finishing activity");
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled"})
    public void onCreate(Bundle savedInstanceState) {
        TraceMachine.startTracing("MoEActivity");
        try {
            TraceMachine.enterMethod(this._nr_trace, "MoEActivity#onCreate", null);
        } catch (NoSuchFieldError unused) {
            TraceMachine.enterMethod(null, "MoEActivity#onCreate", null);
        }
        super.onCreate(savedInstanceState);
        int i2 = 3;
        int i3 = 0;
        int i4 = 1;
        try {
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            if (!d.a(applicationContext)) {
                Lazy lazy = g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new a(this, i3), 7);
                finish();
                TraceMachine.exitMethod();
                return;
            }
            setContentView(h.activity_moe_rich_landing);
            WebView webView = (WebView) findViewById(f.moeRichLandingWebView);
            Bundle extras = getIntent().getExtras();
            if (extras != null && extras.containsKey("gcm_webUrl")) {
                String string = extras.getString("gcm_webUrl");
                if (string != null && !StringsKt.T(string)) {
                    boolean z = extras.getBoolean("isEmbeddedWebView", false);
                    Lazy lazy2 = g.f24176c;
                    com.moengage.firebase.a.q(0, null, null, new j(this, z, i2), 7);
                    WebViewInstrumentationCallbacks.loadUrlCalled(webView);
                    webView.loadUrl(string);
                    WebSettings settings = webView.getSettings();
                    com.moengage.core.internal.global.a.f24115e.getClass();
                    settings.setJavaScriptEnabled(true);
                    webView.getSettings().setBuiltInZoomControls(true);
                    webView.setWebViewClient(new AnonymousClass4(z, this));
                    TraceMachine.exitMethod();
                    return;
                }
                Lazy lazy3 = g.f24176c;
                com.moengage.firebase.a.q(0, null, null, new a(this, i4), 7);
                finish();
                TraceMachine.exitMethod();
                return;
            }
            finish();
            TraceMachine.exitMethod();
        } catch (Throwable th) {
            Lazy lazy4 = g.f24176c;
            com.moengage.firebase.a.q(1, th, null, new a(this, 2), 4);
            com.moengage.firebase.a.q(0, null, null, new a(this, i2), 7);
            finish();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ApplicationStateMonitor.getInstance().activityStarted();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ApplicationStateMonitor.getInstance().activityStopped(isChangingConfigurations());
    }
}
