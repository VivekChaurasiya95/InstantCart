package in.swiggy.android.widget.grid.rxcards.factory;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f72939a;
    public final int b;

    public a(int i2, int i3) {
        this.f72939a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f72939a == aVar.f72939a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f72939a) * 31);
    }

    public final String toString() {
        return w.l("GridCardStyle(width=", ", height=", this.f72939a, this.b, ")");
    }
}
