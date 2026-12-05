package in.swiggy.android.feature.print.viewmodels;

/* JADX INFO: loaded from: classes6.dex */
public final class l extends in.swiggy.android.widget.instamart.grid.di.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.print.data.h f49814a;

    public l(in.swiggy.android.tejas.print.data.h hVar) {
        this.f49814a = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f49814a.equals(((l) obj).f49814a);
    }

    public final int hashCode() {
        return this.f49814a.hashCode();
    }

    public final String toString() {
        return "ToggleBtn(toggleConfig=" + this.f49814a + ")";
    }
}
