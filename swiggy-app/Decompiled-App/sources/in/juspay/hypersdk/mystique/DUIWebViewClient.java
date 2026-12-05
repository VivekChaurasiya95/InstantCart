package in.juspay.hypersdk.mystique;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;

/* JADX INFO: loaded from: classes5.dex */
@Instrumented
public class DUIWebViewClient extends WebViewClient {
    private WebClientCallback callback;

    public DUIWebViewClient(WebClientCallback webClientCallback) {
        this.callback = webClientCallback;
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        this.callback.onRenderProcessGone(webView);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        WebViewInstrumentationCallbacks.loadUrlCalled(webView);
        webView.loadUrl(str);
        return true;
    }
}
