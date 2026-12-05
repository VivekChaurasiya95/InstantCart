package in.swiggy.android.imCart.crouton.compose;

import defpackage.w;
import in.swiggy.android.imCart.operations.i;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.toast.OfferToastInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f52090a;
    public final in.swiggy.dls.im.componentkit.croutons.cart.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OfferToastInfo f52091c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f52092d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.widget.cart.crouton.compose.kit.e f52093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f52094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.widget.cart.crouton.compose.kit.d f52095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f52096h;

    public f(i iVar, in.swiggy.dls.im.componentkit.croutons.cart.a aVar, OfferToastInfo offerToastInfo, in.swiggy.android.widget.cart.crouton.compose.kit.e eVar, in.swiggy.android.widget.cart.crouton.compose.kit.d dVar, int i2) {
        iVar = (i2 & 1) != 0 ? null : iVar;
        aVar = (i2 & 2) != 0 ? null : aVar;
        offerToastInfo = (i2 & 4) != 0 ? null : offerToastInfo;
        boolean z = (i2 & 8) == 0;
        eVar = (i2 & 16) != 0 ? null : eVar;
        boolean z2 = (i2 & 32) == 0;
        dVar = (i2 & 64) != 0 ? null : dVar;
        boolean z3 = (i2 & 128) == 0;
        this.f52090a = iVar;
        this.b = aVar;
        this.f52091c = offerToastInfo;
        this.f52092d = z;
        this.f52093e = eVar;
        this.f52094f = z2;
        this.f52095g = dVar;
        this.f52096h = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f52090a, fVar.f52090a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f52091c, fVar.f52091c) && this.f52092d == fVar.f52092d && Intrinsics.e(this.f52093e, fVar.f52093e) && this.f52094f == fVar.f52094f && Intrinsics.e(this.f52095g, fVar.f52095g) && this.f52096h == fVar.f52096h;
    }

    public final int hashCode() {
        i iVar = this.f52090a;
        int iHashCode = (iVar == null ? 0 : iVar.hashCode()) * 31;
        in.swiggy.dls.im.componentkit.croutons.cart.a aVar = this.b;
        int iHashCode2 = (iHashCode + (aVar == null ? 0 : aVar.hashCode())) * 31;
        OfferToastInfo offerToastInfo = this.f52091c;
        int iC = w.c((iHashCode2 + (offerToastInfo == null ? 0 : offerToastInfo.hashCode())) * 31, 31, this.f52092d);
        in.swiggy.android.widget.cart.crouton.compose.kit.e eVar = this.f52093e;
        int iC2 = w.c((iC + (eVar == null ? 0 : eVar.hashCode())) * 31, 31, this.f52094f);
        in.swiggy.android.widget.cart.crouton.compose.kit.d dVar = this.f52095g;
        return Boolean.hashCode(this.f52096h) + ((iC2 + (dVar != null ? dVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "CroutonTrigger(operation=" + this.f52090a + ", nudge=" + this.b + ", toast=" + this.f52091c + ", hasToastUpdate=" + this.f52092d + ", errorToast=" + this.f52093e + ", hasErrorToastUpdate=" + this.f52094f + ", couponLessNudge=" + this.f52095g + ", hasCouponLessNudgeUpdate=" + this.f52096h + ")";
    }
}
