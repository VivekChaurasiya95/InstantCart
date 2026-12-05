package in.swiggy.android.dodineoutwidgets.bindingadapters;

import in.swiggy.android.dodineoutwidgets.viewmodels.restaurantcollection.t;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.util.b f46538a;
    public final t b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.browser.customtabs.d f46539c;

    public d(in.swiggy.dls.componentkit.util.b bVar, t tVar, androidx.browser.customtabs.d dVar) {
        this.f46538a = bVar;
        this.b = tVar;
        this.f46539c = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f46538a == dVar.f46538a && Intrinsics.e(this.b, dVar.b) && Intrinsics.e(this.f46539c, dVar.f46539c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f46538a.hashCode() * 31;
        t tVar = this.b;
        int iHashCode2 = (iHashCode + (tVar == null ? 0 : tVar.hashCode())) * 31;
        androidx.browser.customtabs.d dVar = this.f46539c;
        return iHashCode2 + (dVar != null ? dVar.hashCode() : 0);
    }

    public final String toString() {
        return "DineoutSmallTileFavoriteViewBinding(favIconHelper=" + this.f46538a + ", viewModel=" + this.b + ", stateBinding=" + this.f46539c + ")";
    }
}
