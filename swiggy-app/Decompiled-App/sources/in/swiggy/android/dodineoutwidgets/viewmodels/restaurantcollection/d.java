package in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.b f46910a;
    public final h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final h f46911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h f46912d;

    public d(in.swiggy.android.dodineoutwidgets.viewmodels.bigtile.b bVar, h hVar, h hVar2) {
        this.f46910a = bVar;
        this.b = hVar;
        this.f46911c = hVar2;
        this.f46912d = hVar;
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.f
    public final h S0() {
        return this.f46912d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f46910a == dVar.f46910a && this.b.equals(dVar.b) && Intrinsics.e(this.f46911c, dVar.f46911c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.f46910a.hashCode() * 31)) * 31;
        h hVar = this.f46911c;
        return iHashCode + (hVar == null ? 0 : hVar.hashCode());
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.f
    public final void init() {
        this.f46910a.init();
    }

    @Override // in.swiggy.android.listingkit.interfaces.s, in.swiggy.android.commonsui.analytics.a
    public final void n() {
        this.f46910a.n();
    }

    @Override // in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.f
    public final void onRelease() {
        this.f46910a.onRelease();
    }

    public final String toString() {
        return "Large(viewModel=" + this.f46910a + ", style=" + this.b + ", mediaStyle=" + this.f46911c + ")";
    }
}
