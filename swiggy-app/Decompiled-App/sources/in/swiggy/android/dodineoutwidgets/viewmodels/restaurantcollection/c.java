package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f46908a;
    public final l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f46909c;

    public c(t tVar, l lVar) {
        this.f46908a = tVar;
        this.b = lVar;
        this.f46909c = lVar.f46947a;
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.f
    public final h S0() {
        return this.f46909c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            if (this.f46908a == cVar.f46908a && this.b.equals(cVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f46908a.hashCode() * 31);
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.f
    public final void init() {
        this.f46908a.init();
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        this.f46908a.n();
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.f
    public final void onRelease() {
        this.f46908a.onRelease();
    }

    public final String toString() {
        return "HorizontalSmall(viewModel=" + this.f46908a + ", geometry=" + this.b + ")";
    }
}
