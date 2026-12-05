package in.swiggy.android.swiggylynx.network.dns;

import android.webkit.JavascriptInterface;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b {

    @NotNull
    public static final a Companion = new a();
    public static String b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.swiggylynx.webviewclient.e f64920a;

    public b(in.swiggy.android.swiggylynx.webviewclient.e eVar) {
        this.f64920a = eVar;
    }

    @JavascriptInterface
    public final void customFetch(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.f64920a.v.put(str, str2);
    }
}
