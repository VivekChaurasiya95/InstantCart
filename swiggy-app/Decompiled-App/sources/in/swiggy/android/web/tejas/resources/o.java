package in.swiggy.android.web.tejas.resources;

import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f68634a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f68635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f68636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f68637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f68638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f68639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f68640h;

    public o(int i2, long j2, String str, String str2, String str3, boolean z) {
        str.getClass();
        this.f68634a = str;
        this.b = str2;
        this.f68635c = str3;
        this.f68636d = i2;
        this.f68637e = j2;
        this.f68638f = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return Intrinsics.e(this.f68634a, oVar.f68634a) && this.b.equals(oVar.b) && this.f68635c.equals(oVar.f68635c) && this.f68636d == oVar.f68636d && this.f68637e == oVar.f68637e && this.f68638f == oVar.f68638f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f68638f) + w.c(androidx.camera.camera2.internal.l.c(androidx.camera.camera2.internal.l.b(this.f68636d, w.b(w.b(this.f68634a.hashCode() * 31, 31, this.b), 961, this.f68635c), 31), 31, this.f68637e), 31, false);
    }

    public final String toString() {
        StringBuilder sbW = w.w("WebResourceRequest(url=", this.f68634a, ", packageName=", this.b, ", hash=");
        androidx.compose.ui.unit.a.y(sbW, this.f68635c, ", context=null, retryCount=", this.f68636d, ", delayInRequest=");
        sbW.append(this.f68637e);
        sbW.append(", instamaxAvailable=false, instamartAvailable=");
        sbW.append(this.f68638f);
        sbW.append(")");
        return sbW.toString();
    }
}
