package in.swiggy.android.mndutils.model;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f57198a;
    public final int b;

    public f(int i2, int i3) {
        this.f57198a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f57198a == fVar.f57198a && this.b == fVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f57198a) * 31);
    }

    public final String toString() {
        return w.l("GlobalPmmHeaderOffset(x=", ", y=", this.f57198a, this.b, ")");
    }
}
