package in.swiggy.android.feature.print.viewmodels;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends in.swiggy.android.widget.instamart.grid.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.print.data.g f49811a;

    public i(in.swiggy.android.tejas.print.data.g gVar) {
        this.f49811a = gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && this.f49811a.equals(((i) obj).f49811a);
    }

    public final int hashCode() {
        return this.f49811a.hashCode();
    }

    public final String toString() {
        return "AddButton(addBtnDataConfig=" + this.f49811a + ")";
    }
}
