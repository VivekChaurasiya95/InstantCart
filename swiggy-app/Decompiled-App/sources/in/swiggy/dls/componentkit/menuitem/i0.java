package in.swiggy.dls.componentkit.menuitem;

/* JADX INFO: loaded from: classes8.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f81074a;
    public final boolean b;

    public i0(int i2, boolean z) {
        this.f81074a = i2;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0)) {
            return false;
        }
        i0 i0Var = (i0) obj;
        return this.f81074a == i0Var.f81074a && this.b == i0Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.f81074a) * 31);
    }

    public final String toString() {
        return "UpdateItemQuantityDataModel(quantity=" + this.f81074a + ", shouldAnimate=" + this.b + ")";
    }
}
