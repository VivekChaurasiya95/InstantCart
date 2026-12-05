package in.swiggy.dls.componentkit.restaurantlist.datamodels;

/* JADX INFO: loaded from: classes8.dex */
public final class a0 extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f81851a;

    public a0(n nVar) {
        this.f81851a = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a0) && this.f81851a.equals(((a0) obj).f81851a);
    }

    public final int hashCode() {
        return this.f81851a.hashCode();
    }

    public final String toString() {
        return "Inactive(info=" + this.f81851a + ")";
    }
}
