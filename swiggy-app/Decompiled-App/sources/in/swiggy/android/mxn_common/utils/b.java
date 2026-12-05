package in.swiggy.android.mxn_common.utils;

import defpackage.w;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f60173a;
    public final int b;

    public b(int i2, int i3) {
        this.f60173a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f60173a == bVar.f60173a && this.b == bVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + w.c(Integer.hashCode(this.f60173a) * 31, 31, false);
    }

    public final String toString() {
        return w.l("SwiggyLLManagerConfig(orientation=", ", reverseLayout=false, offscreenPageLimit=", this.f60173a, this.b, ")");
    }
}
