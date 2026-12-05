package in.swiggy.android.clusterwidget.datamodel;

import defpackage.w;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31171a;
    public final int b;

    public k(int i2, int i3) {
        this.f31171a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.f31171a == kVar.f31171a && this.b == kVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f31171a) * 31);
    }

    public final String toString() {
        return w.l("MastheadDimension(width=", ", height=", this.f31171a, this.b, ")");
    }
}
