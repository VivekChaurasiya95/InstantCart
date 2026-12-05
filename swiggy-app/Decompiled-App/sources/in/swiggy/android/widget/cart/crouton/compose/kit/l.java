package in.swiggy.android.widget.cart.crouton.compose.kit;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f69199a;
    public final androidx.compose.ui.text.h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f69200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f69201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f69202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d f69203f;

    public l(k kVar, androidx.compose.ui.text.h hVar, g gVar, e eVar, e eVar2, d dVar) {
        this.f69199a = kVar;
        this.b = hVar;
        this.f69200c = gVar;
        this.f69201d = eVar;
        this.f69202e = eVar2;
        this.f69203f = dVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.e(this.f69199a, lVar.f69199a) && Intrinsics.e(this.b, lVar.b) && Intrinsics.e(this.f69200c, lVar.f69200c) && Intrinsics.e(this.f69201d, lVar.f69201d) && Intrinsics.e(this.f69202e, lVar.f69202e) && Intrinsics.e(this.f69203f, lVar.f69203f);
    }

    public final int hashCode() {
        k kVar = this.f69199a;
        int iHashCode = (kVar == null ? 0 : kVar.hashCode()) * 31;
        androidx.compose.ui.text.h hVar = this.b;
        int iHashCode2 = (iHashCode + (hVar == null ? 0 : hVar.hashCode())) * 31;
        g gVar = this.f69200c;
        int iHashCode3 = (iHashCode2 + (gVar == null ? 0 : gVar.hashCode())) * 31;
        e eVar = this.f69201d;
        int iHashCode4 = (iHashCode3 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        e eVar2 = this.f69202e;
        int iHashCode5 = (iHashCode4 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        d dVar = this.f69203f;
        return iHashCode5 + (dVar != null ? dVar.hashCode() : 0);
    }

    public final String toString() {
        return "CartCroutonUiState(crouton=" + this.f69199a + ", preNudgeText=" + ((Object) this.b) + ", offerToast=" + this.f69200c + ", genericToast=" + this.f69201d + ", errorToast=" + this.f69202e + ", couponLessNudge=" + this.f69203f + ")";
    }

    public /* synthetic */ l(int i2) {
        this(null, null, null, null, null, null);
    }
}
