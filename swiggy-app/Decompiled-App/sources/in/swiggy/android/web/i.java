package in.swiggy.android.web;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.SharedPreferences;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public abstract class i extends WebChromeClient {

    @NotNull
    public static final h Companion = new h();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f68543a;
    public final SharedPreferences b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IFeatureFlags f68544c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f68545d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.contextservice.c f68546e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.commons.utils.a f68547f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f68548g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f68549h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ValueCallback f68550i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final in.swiggy.android.dls.titleBar.delegate.f f68551j;

    public i(b bVar, SharedPreferences sharedPreferences, IFeatureFlags iFeatureFlags, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.commons.utils.contextservice.c cVar, in.swiggy.android.commons.utils.a aVar, String str, in.swiggy.android.analytics.interfaces.a aVar2) {
        kVar.getClass();
        str.getClass();
        this.f68543a = bVar;
        this.b = sharedPreferences;
        this.f68544c = iFeatureFlags;
        this.f68545d = kVar;
        this.f68546e = cVar;
        this.f68547f = aVar;
        this.f68548g = str;
        this.f68549h = aVar2;
        this.f68551j = new in.swiggy.android.dls.titleBar.delegate.f((byte) 0, 21);
    }

    public abstract void a(int i2, int i3, Intent intent);

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        i iVar;
        ValueCallback valueCallback2 = this.f68550i;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
            this.f68550i = null;
        }
        this.f68550i = valueCallback;
        if (fileChooserParams == null) {
            return true;
        }
        try {
            iVar = this;
            try {
                this.f68543a.r(fileChooserParams, this.f68551j, iVar, this.b, this.f68544c, this.f68545d, this.f68546e, this.f68547f, this.f68548g, this.f68549h);
                return true;
            } catch (ActivityNotFoundException unused) {
                iVar.f68550i = null;
                return false;
            }
        } catch (ActivityNotFoundException unused2) {
            iVar = this;
        }
    }
}
