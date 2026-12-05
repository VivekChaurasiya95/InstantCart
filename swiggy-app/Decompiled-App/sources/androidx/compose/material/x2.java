package androidx.compose.material;

/* JADX INFO: loaded from: classes3.dex */
public final class x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f6072a = androidx.compose.ui.graphics.a0.f7015k;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x2) {
            return androidx.compose.ui.graphics.a0.d(this.f6072a, ((x2) obj).f6072a);
        }
        return false;
    }

    public final int hashCode() {
        int i2 = androidx.compose.ui.graphics.a0.f7016l;
        kotlin.u uVar = kotlin.v.b;
        return Long.hashCode(this.f6072a) * 31;
    }

    public final String toString() {
        return "RippleConfiguration(color=" + ((Object) androidx.compose.ui.graphics.a0.j(this.f6072a)) + ", rippleAlpha=null)";
    }
}
