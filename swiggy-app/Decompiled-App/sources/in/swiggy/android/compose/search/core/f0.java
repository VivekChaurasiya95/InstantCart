package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36095a;
    public final long b;

    public f0(String str, long j2) {
        str.getClass();
        this.f36095a = str;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        return Intrinsics.e(this.f36095a, f0Var.f36095a) && this.b == f0Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f36095a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "ResultTabSelected(launchId=", this.f36095a, ", sessionId=");
        sbO.append(")");
        return sbO.toString();
    }
}
