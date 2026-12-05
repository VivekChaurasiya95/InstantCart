package in.swiggy.android.feature.homevideopopup.model;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f49152a;
    public final int b;

    public b(int i2, int i3) {
        this.f49152a = i2;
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
        return this.f49152a == bVar.f49152a && this.b == bVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f49152a) * 31);
    }

    public final String toString() {
        return w.l("VideoDragConstraints(bottom=", ", right=", this.f49152a, this.b, ")");
    }
}
