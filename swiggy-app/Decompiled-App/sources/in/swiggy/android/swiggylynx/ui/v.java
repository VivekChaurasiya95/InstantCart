package in.swiggy.android.swiggylynx.ui;

import android.webkit.JavascriptInterface;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f66023a;

    public v(String str) {
        this.f66023a = str;
    }

    @JavascriptInterface
    @NotNull
    public final String getWebViewLastState() {
        return this.f66023a;
    }
}
