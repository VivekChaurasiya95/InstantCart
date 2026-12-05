package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g0 f8472a;
    public final f0 b;

    public h0(boolean z) {
        this(null, new f0(z));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Intrinsics.e(this.b, h0Var.b) && Intrinsics.e(this.f8472a, h0Var.f8472a);
    }

    public final int hashCode() {
        g0 g0Var = this.f8472a;
        int iHashCode = (g0Var != null ? g0Var.hashCode() : 0) * 31;
        f0 f0Var = this.b;
        return iHashCode + (f0Var != null ? f0Var.hashCode() : 0);
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=" + this.f8472a + ", paragraphSyle=" + this.b + ')';
    }

    public h0(g0 g0Var, f0 f0Var) {
        this.f8472a = g0Var;
        this.b = f0Var;
    }
}
