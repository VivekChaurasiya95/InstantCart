package in.swiggy.android.dagger;

import android.webkit.WebView;
import androidx.appcompat.app.AppCompatActivity;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;

/* JADX INFO: loaded from: classes4.dex */
public final class m8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WebView f40007a;
    public final /* synthetic */ AppCompatActivity b;

    public m8(AppCompatActivity appCompatActivity) {
        this.b = appCompatActivity;
    }

    public final void a() {
        try {
            WebView webView = this.f40007a;
            if (webView == null) {
                webView = new WebView(this.b);
                this.f40007a = webView;
            }
            WebViewInstrumentationCallbacks.loadUrlCalled(webView);
            webView.loadUrl("https://payments.swiggy.com/connect");
        } catch (Exception e2) {
            in.swiggy.android.commons.utils.w.l("MenuCartPreheater", e2);
        }
    }
}
