package com.wibmo.threeds2.sdk.ui;

import android.app.Activity;
import android.graphics.Bitmap;
import android.net.http.SslError;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.payu.threeDS2.constants.LoggingConstants;
import com.payu.threedsbase.constants.PayU3DS2ErrorConstants;
import defpackage.w;
import in.juspay.hyperpayu.PayUBridge;
import kotlin.jvm.internal.Ref$LongRef;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final class b extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f27244a = false;
    public final /* synthetic */ ChallengeHtmlActivity b;

    public b(ChallengeHtmlActivity challengeHtmlActivity) {
        this.b = challengeHtmlActivity;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        if (str.startsWith("data:")) {
            super.onLoadResource(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        WebViewInstrumentationCallbacks.onPageFinishedCalled(this, webView, str);
        str.startsWith("data:");
        if (this.f27244a) {
            LogInstrumentation.w("wibmo.3dssdk.ChHtml", "Stop loading already done");
        } else {
            if (str.startsWith("data:") || !str.toLowerCase().startsWith("https://emv3ds/challenge")) {
                return;
            }
            this.f27244a = true;
            webView.stopLoading();
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        if (str.startsWith("data:") || !str.toLowerCase().startsWith("https://emv3ds/challenge")) {
            super.onPageStarted(webView, str, bitmap);
            return;
        }
        this.f27244a = true;
        webView.stopLoading();
        ChallengeHtmlActivity.O0(this.b, str);
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) throws JSONException {
        sslErrorHandler.cancel();
        in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = a.w.f27232g;
        PayUBridge.AnonymousClass1 anonymousClass1 = (PayUBridge.AnonymousClass1) aVar.f73384d;
        Ref$LongRef ref$LongRef = (Ref$LongRef) aVar.f73383c;
        com.google.android.gms.internal.ads.a.n(ref$LongRef.f87428a, (Activity) aVar.b, LoggingConstants.THREE_DS_CHALLENGE_FLOW, w.k(LoggingConstants.THREE_DS_SDK_CHALLENGE_RESPONSE, PayU3DS2ErrorConstants.ERROR_WHILE_LOADING_PAGE));
        anonymousClass1.onError(6, PayU3DS2ErrorConstants.ERROR_WHILE_LOADING_PAGE);
        this.b.finish();
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!str.toLowerCase().startsWith("https://emv3ds/challenge")) {
            return false;
        }
        ChallengeHtmlActivity.O0(this.b, str);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        webResourceRequest.getUrl().toString();
        return shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
    }
}
