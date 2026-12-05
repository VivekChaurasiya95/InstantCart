package in.swiggy.koordinates.core;

import androidx.appcompat.widget.a1;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f85046a;
    public final float b;

    public b(float f2, float f3) {
        this.f85046a = f2;
        this.b = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(this.f85046a, bVar.f85046a) == 0 && Float.compare(this.b, bVar.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.f85046a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AddressSortingWeights(locationWeight=");
        sb.append(this.f85046a);
        sb.append(", recencyWeight=");
        return a1.k(sb, this.b, ')');
    }
}
