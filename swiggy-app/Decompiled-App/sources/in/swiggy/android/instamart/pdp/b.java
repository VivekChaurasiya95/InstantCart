package in.swiggy.android.instamart.pdp;

import defpackage.w;

/* JADX INFO: loaded from: classes6.dex */
public final class b extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f54030a;
    public final int b;

    public b(int i2, int i3) {
        this.f54030a = i2;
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
        return this.f54030a == bVar.f54030a && this.b == bVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f54030a) * 31);
    }

    public final String toString() {
        return w.l("CartChange(preCount=", ", newCount=", this.f54030a, this.b, ")");
    }
}
