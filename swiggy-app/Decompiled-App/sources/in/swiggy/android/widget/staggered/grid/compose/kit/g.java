package in.swiggy.android.widget.staggered.grid.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class g implements in.swiggy.android.widget.compose.kit.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f78703a;

    public g(String str) {
        this.f78703a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g) && this.f78703a.equals(((g) obj).f78703a);
    }

    public final int hashCode() {
        return this.f78703a.hashCode();
    }

    public final String toString() {
        return w.D("TileTap(tileId=", this.f78703a, ")");
    }
}
