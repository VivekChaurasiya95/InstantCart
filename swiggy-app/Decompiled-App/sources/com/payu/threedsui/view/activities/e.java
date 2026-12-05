package com.payu.threedsui.view.activities;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.newrelic.agent.android.webView.WebViewInstrumentationCallbacks;
import com.payu.threedsbase.constants.APIConstants;
import in.swiggy.android.discovery.viewmodels.l;
import kotlinx.coroutines.n;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends WebViewClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FallbackActivity f25308a;

    public e(FallbackActivity fallbackActivity) {
        this.f25308a = fallbackActivity;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        WebViewInstrumentationCallbacks.onPageFinishedCalled(this, webView, str);
        super.onPageFinished(webView, str);
        int i2 = FallbackActivity.r;
        FallbackActivity fallbackActivity = this.f25308a;
        fallbackActivity.D0(APIConstants.CHECK_SUBMIT_BUTTON_AVAILABILITY, null);
        l.j(fallbackActivity);
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        FallbackActivity fallbackActivity = this.f25308a;
        l.j(fallbackActivity);
        Uri uri = Uri.parse(str);
        Uri uri2 = fallbackActivity.p;
        boolean z = false;
        boolean z2 = uri2 != null && uri2.compareTo(uri) == 0;
        Uri uri3 = fallbackActivity.q;
        if (uri3 != null && uri3.compareTo(uri) == 0) {
            z = true;
        }
        if (z2 || z) {
            n.w(fallbackActivity.o, null, null, new b(fallbackActivity, null, z2), 3);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        if (sslErrorHandler != null) {
            sslErrorHandler.cancel();
        }
        this.f25308a.finish();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016  */
    /* JADX WARN: Code duplicated, block: B:12:0x001a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x001c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0021  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        if (r1.compareTo(r3) == 0) goto L17;
     */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri uri;
        Uri url;
        Bundle extras;
        FallbackActivity fallbackActivity = this.f25308a;
        Uri uri2 = fallbackActivity.p;
        if (uri2 == null) {
            uri = fallbackActivity.q;
            if (uri != null) {
                if (webResourceRequest != null) {
                    url = webResourceRequest.getUrl();
                } else {
                    url = null;
                }
            }
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        if (uri2.compareTo(webResourceRequest != null ? webResourceRequest.getUrl() : null) != 0) {
            uri = fallbackActivity.q;
            if (uri != null) {
                if (webResourceRequest != null) {
                    url = webResourceRequest.getUrl();
                } else {
                    url = null;
                }
            }
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        Intent intent = fallbackActivity.getIntent();
        boolean z = false;
        if (((intent == null || (extras = intent.getExtras()) == null) ? 0 : extras.getInt(APIConstants.MERCHANT_RESPONSE_TIMEOUT)) > 0) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        Uri url2 = webResourceRequest != null ? webResourceRequest.getUrl() : null;
        Uri uri3 = fallbackActivity.p;
        boolean z2 = uri3 != null && uri3.compareTo(url2) == 0;
        Uri uri4 = fallbackActivity.q;
        if (uri4 != null && uri4.compareTo(url2) == 0) {
            z = true;
        }
        if (!z2 && !z) {
            return true;
        }
        n.w(fallbackActivity.o, null, null, new b(fallbackActivity, null, z2), 3);
        return true;
    }
}
