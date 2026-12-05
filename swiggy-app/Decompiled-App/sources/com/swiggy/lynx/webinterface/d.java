package com.swiggy.lynx.webinterface;

import android.webkit.JavascriptInterface;
import in.swiggy.android.swiggylynx.ui.SwiggyLynxWebView;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.swiggy.lynx.view.b f27019a;

    public d(com.swiggy.lynx.view.b bVar) {
        this.f27019a = bVar;
        new HashMap();
    }

    @JavascriptInterface
    public final void nativeRequest(@NotNull String str) {
        str.getClass();
        ((SwiggyLynxWebView) this.f27019a).i(str);
    }
}
