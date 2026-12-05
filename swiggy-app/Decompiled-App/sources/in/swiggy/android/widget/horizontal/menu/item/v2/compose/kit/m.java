package in.swiggy.android.widget.horizontal.menu.item.v2.compose.kit;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes8.dex */
public final class m implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f73331a;

    public m(float f2) {
        this.f73331a = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof m) && Float.compare(this.f73331a, ((m) obj).f73331a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f73331a);
    }

    public final String toString() {
        return a1.j("LegacyXpSolid(ratingValue=", this.f73331a, ")");
    }
}
