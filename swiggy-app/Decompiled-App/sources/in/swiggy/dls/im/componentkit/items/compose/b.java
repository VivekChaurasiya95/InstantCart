package in.swiggy.dls.im.componentkit.items.compose;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f83789a;
    public final boolean b;

    public b(int i2, boolean z) {
        this.f83789a = i2;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f83789a == bVar.f83789a && this.b == bVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.f83789a) * 31);
    }

    public final String toString() {
        return "ImPassPriceState(price=" + this.f83789a + ", isAvailable=" + this.b + ")";
    }
}
