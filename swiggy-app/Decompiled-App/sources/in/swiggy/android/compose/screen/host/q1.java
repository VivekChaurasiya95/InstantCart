package in.swiggy.android.compose.screen.host;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35433a;
    public final ComposeHostRoute b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f35434c;

    public q1(String str, ComposeHostRoute composeHostRoute, long j2) {
        str.getClass();
        this.f35433a = str;
        this.b = composeHostRoute;
        this.f35434c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q1)) {
            return false;
        }
        q1 q1Var = (q1) obj;
        return Intrinsics.e(this.f35433a, q1Var.f35433a) && Intrinsics.e(this.b, q1Var.b) && this.f35434c == q1Var.f35434c;
    }

    public final int hashCode() {
        int iHashCode = this.f35433a.hashCode() * 31;
        ComposeHostRoute composeHostRoute = this.b;
        return Long.hashCode(this.f35434c) + ((iHashCode + (composeHostRoute == null ? 0 : composeHostRoute.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Published(instanceId=");
        sb.append(this.f35433a);
        sb.append(", activeRoot=");
        sb.append(this.b);
        sb.append(", publishedAtMillis=");
        return defpackage.w.i(this.f35434c, ")", sb);
    }
}
