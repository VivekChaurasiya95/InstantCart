package in.swiggy.android.widget.stacked.widget.compose.kit;

import defpackage.w;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f78427a;
    public final boolean b;

    public b(boolean z, boolean z2) {
        this.f78427a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f78427a == bVar.f78427a && this.b == bVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + w.c(Boolean.hashCode(this.f78427a) * 31, 31, this.b);
    }

    public final String toString() {
        return "StackedFbtPlacement(isItemAtFirstPlace=" + this.f78427a + ", isItemAtSecondPlace=" + this.b + ", splitCardOverlayEnabled=true)";
    }
}
