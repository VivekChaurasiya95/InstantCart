package in.swiggy.android.imCart;

import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;

/* JADX INFO: loaded from: classes6.dex */
public final class u0 extends WebViewClient {
    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        WebViewInstrumentationCallbacks.onPageFinishedCalled(this, webView, str);
        super.onPageFinished(webView, str);
        dagger.a aVar = v0.f52491a;
        v0.f52497h = true;
        v0.f52498i = System.currentTimeMillis();
        dagger.a aVar2 = v0.f52491a;
        v0.d("onPageFinished", null, null);
        if (webView != null) {
            try {
                webView.destroy();
            } catch (Exception e2) {
                in.swiggy.android.commons.utils.w.l("UrlPreheatingManager", e2);
                dagger.a aVar3 = v0.f52491a;
            } finally {
                v0.f52500k = null;
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        dagger.a aVar = v0.f52491a;
        v0.e();
        v0.d("onReceivedError", String.valueOf(webResourceError != null ? webResourceError.getDescription() : null), String.valueOf(webResourceError != null ? Integer.valueOf(webResourceError.getErrorCode()) : null));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (webResourceRequest == null || !webResourceRequest.isForMainFrame()) {
            return;
        }
        dagger.a aVar = v0.f52491a;
        v0.e();
        v0.d("onReceivedHttpError", webResourceResponse != null ? webResourceResponse.getReasonPhrase() : null, String.valueOf(webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i2, String str, String str2) {
        super.onReceivedError(webView, i2, str, str2);
        dagger.a aVar = v0.f52491a;
        v0.e();
        v0.d("onReceivedError", str, String.valueOf(i2));
    }
}
