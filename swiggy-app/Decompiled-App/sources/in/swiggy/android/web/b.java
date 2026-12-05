package in.swiggy.android.web;

import android.content.SharedPreferences;
import android.net.Uri;
import android.webkit.WebChromeClient;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    /* JADX INFO: renamed from: V0 */
    default boolean getE2() {
        return false;
    }

    void b(boolean z, Uri uri);

    HashMap d0();

    /* JADX INFO: renamed from: h1 */
    default boolean getC2() {
        return true;
    }

    HashMap o();

    void p(String str, String str2, String str3, String str4);

    void r(WebChromeClient.FileChooserParams fileChooserParams, in.swiggy.android.dls.titleBar.delegate.f fVar, i iVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar, String str, in.swiggy.android.analytics.interfaces.a aVar2);
}
