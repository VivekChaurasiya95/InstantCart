package in.swiggy.android.commonsui.model;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends in.swiggy.android.widget.grid.meals.view.di.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f32301e;

    public d(in.swiggy.android.dls.imageloading.e eVar) {
        this.f32301e = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && this.f32301e.equals(((d) obj).f32301e);
    }

    public final int hashCode() {
        return this.f32301e.hashCode();
    }

    public final String toString() {
        return "Remote(imageData=" + this.f32301e + ")";
    }
}
