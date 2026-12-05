package in.swiggy.android.widget.horizontal.menu.item.compose.kit;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class o implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f73208a;

    public o(float f2) {
        this.f73208a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o) && Float.compare(this.f73208a, ((o) obj).f73208a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f73208a);
    }

    public final String toString() {
        return a1.j("LegacyXpSolid(ratingValue=", this.f73208a, ")");
    }
}
