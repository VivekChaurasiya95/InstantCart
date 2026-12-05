package androidx.core.provider;

import android.net.Uri;
import in.swiggy.android.tejas.r;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f9828a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9830d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9831e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9832f;

    public h(String str, String str2) {
        this.f9828a = new Uri.Builder().scheme("systemfont").authority(str).build();
        this.b = 0;
        this.f9829c = r.ERROR_CODE_BAD_REQUEST;
        this.f9830d = false;
        this.f9831e = str2;
        this.f9832f = 0;
    }

    public h(Uri uri, int i2, int i3, boolean z, int i4) {
        uri.getClass();
        this.f9828a = uri;
        this.b = i2;
        this.f9829c = i3;
        this.f9830d = z;
        this.f9831e = null;
        this.f9832f = i4;
    }
}
