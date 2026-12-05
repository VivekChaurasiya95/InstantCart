package in.swiggy.dls.componentkit.restaurantlist.datamodels;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81882a;

    public j(String str) {
        this.f81882a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && this.f81882a.equals(((j) obj).f81882a);
    }

    public final int hashCode() {
        return this.f81882a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("FreeDelCallout(text=", this.f81882a, ")");
    }
}
