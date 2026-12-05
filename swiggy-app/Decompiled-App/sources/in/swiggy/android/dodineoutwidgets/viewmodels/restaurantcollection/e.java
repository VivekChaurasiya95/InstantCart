package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f46913a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f46914c;

    public e(r rVar, h hVar) {
        this.f46913a = rVar;
        this.b = hVar;
        this.f46914c = hVar;
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.f
    public final h S0() {
        return this.f46914c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f46913a == eVar.f46913a && this.b.equals(eVar.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f46913a.hashCode() * 31);
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        this.f46913a.n();
    }

    public final String toString() {
        return "SmallFlat(viewModel=" + this.f46913a + ", style=" + this.b + ")";
    }
}
