package in.swiggy.android.mndutils.navigation;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b3 extends u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57234a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f57235c;

    public b3(int i2, String str, long j2) {
        str.getClass();
        this.f57234a = i2;
        this.b = str;
        this.f57235c = j2;
    }

    public final int a() {
        return this.f57234a;
    }

    public final long b() {
        return this.f57235c;
    }

    public final String c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3)) {
            return false;
        }
        b3 b3Var = (b3) obj;
        return this.f57234a == b3Var.f57234a && Intrinsics.e(this.b, b3Var.b) && this.f57235c == b3Var.f57235c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f57235c) + defpackage.w.b(Integer.hashCode(this.f57234a) * 31, 31, this.b);
    }

    public final String toString() {
        return defpackage.w.i(this.f57235c, ")", androidx.compose.ui.unit.a.n(this.f57234a, "ShowBlPathwaysTooltip(anchorHIndex=", ", text=", this.b, ", autoDismissalTimeInMs="));
    }
}
