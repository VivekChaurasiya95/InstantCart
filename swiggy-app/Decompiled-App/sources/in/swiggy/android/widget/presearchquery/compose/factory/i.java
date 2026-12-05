package in.swiggy.android.widget.presearchquery.compose.factory;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76204a;
    public final int b;

    public i(int i2, int i3) {
        this.f76204a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f76204a == iVar.f76204a && this.b == iVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f76204a) * 31);
    }

    public final String toString() {
        return w.l("RecentSearchConfig(maximumLines=", ", maximumItems=", this.f76204a, this.b, ")");
    }
}
