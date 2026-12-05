package androidx.compose.ui.text;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s0 f8706a;
    public final s0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s0 f8707c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s0 f8708d;

    public y0(s0 s0Var, s0 s0Var2, s0 s0Var3, s0 s0Var4) {
        this.f8706a = s0Var;
        this.b = s0Var2;
        this.f8707c = s0Var3;
        this.f8708d = s0Var4;
    }

    public final s0 a() {
        return this.b;
    }

    public final s0 b() {
        return this.f8707c;
    }

    public final s0 c() {
        return this.f8708d;
    }

    public final s0 d() {
        return this.f8706a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        return Intrinsics.e(this.f8706a, y0Var.f8706a) && Intrinsics.e(this.b, y0Var.b) && Intrinsics.e(this.f8707c, y0Var.f8707c) && Intrinsics.e(this.f8708d, y0Var.f8708d);
    }

    public final int hashCode() {
        s0 s0Var = this.f8706a;
        int iHashCode = (s0Var != null ? s0Var.hashCode() : 0) * 31;
        s0 s0Var2 = this.b;
        int iHashCode2 = (iHashCode + (s0Var2 != null ? s0Var2.hashCode() : 0)) * 31;
        s0 s0Var3 = this.f8707c;
        int iHashCode3 = (iHashCode2 + (s0Var3 != null ? s0Var3.hashCode() : 0)) * 31;
        s0 s0Var4 = this.f8708d;
        return iHashCode3 + (s0Var4 != null ? s0Var4.hashCode() : 0);
    }

    public /* synthetic */ y0(s0 s0Var) {
        this(s0Var, null, null, null);
    }
}
