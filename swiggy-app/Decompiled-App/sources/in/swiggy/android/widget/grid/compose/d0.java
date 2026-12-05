package in.swiggy.android.widget.grid.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class d0 implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f71553a;
    public final h0 b;

    public d0(b bVar, h0 h0Var) {
        bVar.getClass();
        h0Var.getClass();
        this.f71553a = bVar;
        this.b = h0Var;
    }

    @Override // in.swiggy.android.widget.grid.compose.g0
    public final h0 a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Intrinsics.e(this.f71553a, d0Var.f71553a) && Intrinsics.e(this.b, d0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f71553a.hashCode() * 31);
    }

    public final String toString() {
        return "Dots(data=" + this.f71553a + ", padding=" + this.b + ")";
    }
}
