package in.swiggy.dls.im.componentkit.croutons.cart;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f83528a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f83529c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f83530d;

    public f0(int i2, String str, String str2, String str3) {
        this.f83528a = str;
        this.b = str2;
        this.f83529c = i2;
        this.f83530d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return this.f83528a.equals(f0Var.f83528a) && this.b.equals(f0Var.b) && this.f83529c == f0Var.f83529c && Intrinsics.e(this.f83530d, f0Var.f83530d);
    }

    public final int hashCode() {
        int iB = androidx.camera.camera2.internal.l.b(this.f83529c, defpackage.w.b(this.f83528a.hashCode() * 31, 31, this.b), 31);
        String str = this.f83530d;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return com.google.android.gms.internal.ads.a.h(defpackage.w.w("PostNudge(title=", this.f83528a, ", subtitle=", this.b, ", timeout="), this.f83529c, ", type=", this.f83530d, ")");
    }
}
