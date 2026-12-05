package in.swiggy.android.feature.web.service;

import android.webkit.WebChromeClient;
import android.webkit.WebView;
import in.swiggy.android.apputils.web.CallerContext;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends WebChromeClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f50675a;

    public c(e eVar) {
        this.f50675a = eVar;
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        e eVar = this.f50675a;
        if (eVar.f50682j.J.equals(CallerContext.DELIVERY_INSTRUCTIONS)) {
            return;
        }
        eVar.f50682j.F.Z.h(webView.getTitle());
    }
}
