package in.swiggy.android.compose.search.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class a0 implements o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36075a;
    public final long b;

    public a0(String str, long j2) {
        str.getClass();
        this.f36075a = str;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return Intrinsics.e(this.f36075a, a0Var.f36075a) && this.b == a0Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (this.f36075a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbO = androidx.compose.ui.unit.a.o(this.b, "ResultChildAvailable(launchId=", this.f36075a, ", sessionId=");
        sbO.append(")");
        return sbO.toString();
    }
}
