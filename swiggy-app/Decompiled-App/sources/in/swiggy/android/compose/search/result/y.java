package in.swiggy.android.compose.search.result;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37212a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g0 f37213c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b0 f37214d;

    public y(String str, long j2, g0 g0Var, b0 b0Var) {
        str.getClass();
        g0Var.getClass();
        b0Var.getClass();
        this.f37212a = str;
        this.b = j2;
        this.f37213c = g0Var;
        this.f37214d = b0Var;
    }

    public static y a(y yVar, String str) {
        long j2 = yVar.b;
        g0 g0Var = yVar.f37213c;
        b0 b0Var = yVar.f37214d;
        yVar.getClass();
        str.getClass();
        g0Var.getClass();
        b0Var.getClass();
        return new y(str, j2, g0Var, b0Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return Intrinsics.e(this.f37212a, yVar.f37212a) && this.b == yVar.b && Intrinsics.e(this.f37213c, yVar.f37213c) && Intrinsics.e(this.f37214d, yVar.f37214d);
    }

    public final int hashCode() {
        return this.f37214d.hashCode() + ((this.f37213c.hashCode() + androidx.camera.camera2.internal.l.c(this.f37212a.hashCode() * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "SearchResultLaunch(launchId=", this.f37212a, ", sessionId=");
        sbO.append(", submission=");
        sbO.append(this.f37213c);
        sbO.append(", initialRequest=");
        sbO.append(this.f37214d);
        sbO.append(")");
        return sbO.toString();
    }
}
