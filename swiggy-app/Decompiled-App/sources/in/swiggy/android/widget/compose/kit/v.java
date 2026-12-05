package in.swiggy.android.widget.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f69972a;
    public final float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.compose.ui.layout.a0 f69973c;

    public v(float f2, androidx.compose.ui.layout.a0 a0Var, int i2) {
        long j2 = (i2 & 1) != 0 ? 100L : 0L;
        f2 = (i2 & 2) != 0 ? 1.0f : f2;
        a0Var = (i2 & 4) != 0 ? null : a0Var;
        this.f69972a = j2;
        this.b = f2;
        this.f69973c = a0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return this.f69972a == vVar.f69972a && Float.compare(this.b, vVar.b) == 0 && Intrinsics.e(this.f69973c, vVar.f69973c);
    }

    public final int hashCode() {
        int iC = androidx.appcompat.widget.a1.c(this.b, Long.hashCode(this.f69972a) * 31, 31);
        androidx.compose.ui.layout.a0 a0Var = this.f69973c;
        return iC + (a0Var == null ? 0 : a0Var.hashCode());
    }

    public final String toString() {
        return "ImpressionPolicy(minDurationMs=" + this.f69972a + ", minFractionVisible=" + this.b + ", viewportBounds=" + this.f69973c + ")";
    }
}
