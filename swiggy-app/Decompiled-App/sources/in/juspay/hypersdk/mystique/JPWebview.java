package in.juspay.hypersdk.mystique;

import android.content.Context;
import android.graphics.Bitmap;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import in.juspay.hypersdk.core.DuiCallback;
import in.juspay.hypersdk.utils.Utils;

/* JADX INFO: loaded from: classes5.dex */
public class JPWebview extends FrameLayout {
    private final DuiCallback duiCallback;
    private WebView webView;
    private String webviewEventCB;

    public JPWebview(Context context, DuiCallback duiCallback) {
        super(context);
        this.webviewEventCB = null;
        this.duiCallback = duiCallback;
        init(context);
    }

    private void init(Context context) {
        WebView webView = new WebView(context);
        this.webView = webView;
        webView.setWebViewClient(new WebViewClient() { // from class: in.juspay.hypersdk.mystique.JPWebview.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                WebViewInstrumentationCallbacks.onPageFinishedCalled(this, webView2, str);
                if (JPWebview.this.webviewEventCB != null) {
                    JPWebview.this.duiCallback.addJsToWebView("window.callUICallback(\"" + JPWebview.this.webviewEventCB + "\", {\"event\":\"onPageFinished\",\"url\":" + Utils.encodeUtfAndWrapDecode(str, getClass().toString()) + ",\"description\":\"\"});");
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView2, String str, Bitmap bitmap) {
                if (JPWebview.this.webviewEventCB != null) {
                    JPWebview.this.duiCallback.addJsToWebView("window.callUICallback(\"" + JPWebview.this.webviewEventCB + "\", {\"event\":\"onPageStarted\",\"url\":" + Utils.encodeUtfAndWrapDecode(str, getClass().toString()) + ",\"description\":\"\"});");
                }
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView2, int i2, String str, String str2) {
                if (JPWebview.this.webviewEventCB != null) {
                    JPWebview.this.duiCallback.addJsToWebView("window.callUICallback(\"" + JPWebview.this.webviewEventCB + "\", {\"event\":\"onReceivedError\",\"url\":" + Utils.encodeUtfAndWrapDecode(str2, getClass().toString()) + ",\"description\":" + Utils.encodeUtfAndWrapDecode(str, getClass().toString()) + "});");
                }
            }

            @Override // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView webView2, RenderProcessGoneDetail renderProcessGoneDetail) {
                if (JPWebview.this.webviewEventCB == null) {
                    return true;
                }
                JPWebview.this.duiCallback.addJsToWebView("window.callUICallback(\"" + JPWebview.this.webviewEventCB + "\", {\"event\":\"onRenderProcessGone\",\"description\":" + Utils.encodeUtfAndWrapDecode(renderProcessGoneDetail.toString(), getClass().toString()) + ",\"url\":\"\"});");
                return true;
            }
        });
        addView(this.webView);
    }

    public void destroyWebView() {
        this.webView.stopLoading();
        this.webView.clearHistory();
        this.webView.removeAllViews();
        this.webView.destroy();
    }

    public WebView getWebView() {
        return this.webView;
    }

    public void setWebviewEventCB(String str) {
        this.webviewEventCB = str;
    }
}
