package in.swiggy.android.dls.titleBar.state;

/* JADX INFO: loaded from: classes6.dex */
public final class p extends in.swiggy.android.widget.instamart.grid.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f45309a;

    public p(j jVar) {
        this.f45309a = jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof p) && this.f45309a.equals(((p) obj).f45309a);
    }

    public final int hashCode() {
        return this.f45309a.hashCode();
    }

    public final String toString() {
        return "Custom(icon=" + this.f45309a + ")";
    }
}
