package in.swiggy.android.discovery.viewmodels;

/* JADX INFO: loaded from: classes6.dex */
public final class t implements in.swiggy.android.commonsui.rv.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f43304a;

    public t(String str) {
        this.f43304a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof t) && this.f43304a.equals(((t) obj).f43304a);
    }

    public final int hashCode() {
        return this.f43304a.hashCode();
    }

    public final String toString() {
        return defpackage.w.D("FiltersData(identifier=", this.f43304a, ")");
    }
}
