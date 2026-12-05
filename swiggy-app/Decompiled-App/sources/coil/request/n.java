package coil.request;

import android.content.Context;
import android.graphics.Bitmap;
import coil.size.Scale;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers;

/* JADX INFO: loaded from: classes3.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f13364a;
    public final Bitmap.Config b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final coil.size.f f13365c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Scale f13366d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f13367e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f13368f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13369g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f13370h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Headers f13371i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final t f13372j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final q f13373k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final CachePolicy f13374l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CachePolicy f13375m;
    public final CachePolicy n;

    public n(Context context, Bitmap.Config config, coil.size.f fVar, Scale scale, boolean z, boolean z2, boolean z3, String str, Headers headers, t tVar, q qVar, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3) {
        this.f13364a = context;
        this.b = config;
        this.f13365c = fVar;
        this.f13366d = scale;
        this.f13367e = z;
        this.f13368f = z2;
        this.f13369g = z3;
        this.f13370h = str;
        this.f13371i = headers;
        this.f13372j = tVar;
        this.f13373k = qVar;
        this.f13374l = cachePolicy;
        this.f13375m = cachePolicy2;
        this.n = cachePolicy3;
    }

    public static n a(n nVar) {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Context context = nVar.f13364a;
        nVar.getClass();
        coil.size.f fVar = nVar.f13365c;
        Scale scale = nVar.f13366d;
        boolean z = nVar.f13367e;
        boolean z2 = nVar.f13368f;
        boolean z3 = nVar.f13369g;
        String str = nVar.f13370h;
        Headers headers = nVar.f13371i;
        t tVar = nVar.f13372j;
        q qVar = nVar.f13373k;
        CachePolicy cachePolicy = nVar.f13374l;
        CachePolicy cachePolicy2 = nVar.f13375m;
        CachePolicy cachePolicy3 = nVar.n;
        nVar.getClass();
        return new n(context, config, fVar, scale, z, z2, z3, str, headers, tVar, qVar, cachePolicy, cachePolicy2, cachePolicy3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f13364a, nVar.f13364a) && this.b == nVar.b && Intrinsics.e(this.f13365c, nVar.f13365c) && this.f13366d == nVar.f13366d && this.f13367e == nVar.f13367e && this.f13368f == nVar.f13368f && this.f13369g == nVar.f13369g && Intrinsics.e(this.f13370h, nVar.f13370h) && Intrinsics.e(this.f13371i, nVar.f13371i) && Intrinsics.e(this.f13372j, nVar.f13372j) && Intrinsics.e(this.f13373k, nVar.f13373k) && this.f13374l == nVar.f13374l && this.f13375m == nVar.f13375m && this.n == nVar.n;
    }

    public final int hashCode() {
        int iC = defpackage.w.c(defpackage.w.c(defpackage.w.c((this.f13366d.hashCode() + ((this.f13365c.hashCode() + ((this.b.hashCode() + (this.f13364a.hashCode() * 31)) * 961)) * 31)) * 31, 31, this.f13367e), 31, this.f13368f), 31, this.f13369g);
        String str = this.f13370h;
        return this.n.hashCode() + ((this.f13375m.hashCode() + ((this.f13374l.hashCode() + androidx.activity.a.d(this.f13373k.f13378a, androidx.activity.a.d(this.f13372j.f13385a, (this.f13371i.hashCode() + ((iC + (str == null ? 0 : str.hashCode())) * 31)) * 31, 31), 31)) * 31)) * 31);
    }
}
