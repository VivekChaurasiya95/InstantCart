package in.swiggy.android.widget.grid.restaurant.collection.item.compose;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.dls.onelabel.f f72863a;
    public final in.swiggy.dls.componentkit.overlay.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f72864c;

    public e(in.swiggy.android.dls.onelabel.f fVar, in.swiggy.dls.componentkit.overlay.d dVar, Boolean bool) {
        this.f72863a = fVar;
        this.b = dVar;
        this.f72864c = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!Intrinsics.e(this.f72863a, eVar.f72863a) || !Intrinsics.e(this.b, eVar.b) || !this.f72864c.equals(eVar.f72864c)) {
            return false;
        }
        Object obj2 = Boolean.FALSE;
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        in.swiggy.android.dls.onelabel.f fVar = this.f72863a;
        int iHashCode = (fVar == null ? 0 : fVar.hashCode()) * 31;
        in.swiggy.dls.componentkit.overlay.d dVar = this.b;
        return Boolean.FALSE.hashCode() + ((this.f72864c.hashCode() + ((iHashCode + (dVar != null ? dVar.f81472a.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "OfferOverlayDetails(oneLabel=" + this.f72863a + ", offerData=" + this.b + ", isPromoted=" + this.f72864c + ", isSpecial=" + Boolean.FALSE + ")";
    }
}
