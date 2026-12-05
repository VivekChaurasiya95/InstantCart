package in.swiggy.android.analytics.appsflyer;

import android.content.Context;
import android.webkit.JavascriptInterface;
import com.facebook.internal.x;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f29972a;

    @JavascriptInterface
    public final void trackEvent(@NotNull String str, String str2) {
        str.getClass();
        x.E(new j(str2, this, str), io.reactivex.schedulers.f.f86927c);
    }
}
