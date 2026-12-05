package in.swiggy.android.imCart.crouton.compose;

import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.widget.cart.crouton.compose.kit.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f52084a;
    public final in.swiggy.dls.im.componentkit.croutons.cart.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.widget.cart.crouton.compose.kit.g f52085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.widget.cart.crouton.compose.kit.e f52086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.cart.crouton.compose.kit.e f52087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.widget.cart.crouton.compose.kit.d f52088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final l f52089g;

    public e(i iVar, in.swiggy.dls.im.componentkit.croutons.cart.a aVar, in.swiggy.android.widget.cart.crouton.compose.kit.g gVar, in.swiggy.android.widget.cart.crouton.compose.kit.e eVar, in.swiggy.android.widget.cart.crouton.compose.kit.e eVar2, in.swiggy.android.widget.cart.crouton.compose.kit.d dVar, l lVar) {
        this.f52084a = iVar;
        this.b = aVar;
        this.f52085c = gVar;
        this.f52086d = eVar;
        this.f52087e = eVar2;
        this.f52088f = dVar;
        this.f52089g = lVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return Intrinsics.e(this.f52084a, eVar.f52084a) && Intrinsics.e(this.b, eVar.b) && Intrinsics.e(this.f52085c, eVar.f52085c) && Intrinsics.e(this.f52086d, eVar.f52086d) && Intrinsics.e(this.f52087e, eVar.f52087e) && Intrinsics.e(this.f52088f, eVar.f52088f) && this.f52089g.equals(eVar.f52089g);
    }

    public final int hashCode() {
        i iVar = this.f52084a;
        int iHashCode = (iVar == null ? 0 : iVar.hashCode()) * 31;
        in.swiggy.dls.im.componentkit.croutons.cart.a aVar = this.b;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        in.swiggy.android.widget.cart.crouton.compose.kit.g gVar = this.f52085c;
        int iHashCode3 = (iHashCode2 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        in.swiggy.android.widget.cart.crouton.compose.kit.e eVar = this.f52086d;
        int iHashCode4 = (iHashCode3 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        in.swiggy.android.widget.cart.crouton.compose.kit.e eVar2 = this.f52087e;
        int iHashCode5 = (iHashCode4 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        in.swiggy.android.widget.cart.crouton.compose.kit.d dVar = this.f52088f;
        return this.f52089g.hashCode() + ((iHashCode5 + (dVar != null ? dVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "CroutonAccumulator(lastOperation=" + this.f52084a + ", lastNudge=" + this.b + ", offerToast=" + this.f52085c + ", genericToast=" + this.f52086d + ", errorToast=" + this.f52087e + ", couponLessNudge=" + this.f52088f + ", state=" + this.f52089g + ")";
    }
}
