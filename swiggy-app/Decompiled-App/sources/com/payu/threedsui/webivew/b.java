package com.payu.threedsui.webivew;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Message;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f25310a;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        switch (this.f25310a) {
            case 0:
                return false;
            case 1:
            default:
                return super.onCreateWindow(webView, z, z2, message);
            case 2:
                String extra = webView.getHitTestResult().getExtra();
                Context context = webView.getContext();
                if (extra != null) {
                    context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(extra)));
                }
                return false;
        }
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        switch (this.f25310a) {
            case 0:
                if (jsResult == null) {
                    return true;
                }
                jsResult.confirm();
                return true;
            default:
                return super.onJsBeforeUnload(webView, str, str2, jsResult);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i2) {
        switch (this.f25310a) {
            case 1:
                break;
            default:
                super.onProgressChanged(webView, i2);
                break;
        }
    }

    private final void a(WebView webView, int i2) {
    }
}
