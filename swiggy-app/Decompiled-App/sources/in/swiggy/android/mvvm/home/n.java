package in.swiggy.android.mvvm.home;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends c1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f57596a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f57597c;

    public n(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        this.f57596a = str;
        this.b = str2;
        this.f57597c = str3;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.f57596a;
    }

    public final String c() {
        return this.f57597c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.e(this.f57596a, nVar.f57596a) && Intrinsics.e(this.b, nVar.b) && Intrinsics.e(this.f57597c, nVar.f57597c);
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f57596a.hashCode() * 31, 31, this.b);
        String str = this.f57597c;
        return iB + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return androidx.camera.camera2.internal.l.v(defpackage.w.w("HandleTrackCroutonClick(orderId=", this.f57596a, ", businessLine=", this.b, ", returnId="), this.f57597c, ")");
    }
}
