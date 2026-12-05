package in.swiggy.android.widget.rdg.compose.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f76645a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f76646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f76647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f76648e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f76649f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f76650g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f76651h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f76652i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f76653j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f76654k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f76655l;

    public i(String str, boolean z, String str2, String str3, String str4, String str5, boolean z2, boolean z3, String str6, String str7, String str8, String str9) {
        this.f76645a = str;
        this.b = z;
        this.f76646c = str2;
        this.f76647d = str3;
        this.f76648e = str4;
        this.f76649f = str5;
        this.f76650g = z2;
        this.f76651h = z3;
        this.f76652i = str6;
        this.f76653j = str7;
        this.f76654k = str8;
        this.f76655l = str9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f76645a.equals(iVar.f76645a) && this.b == iVar.b && Intrinsics.e(this.f76646c, iVar.f76646c) && Intrinsics.e(this.f76647d, iVar.f76647d) && Intrinsics.e(this.f76648e, iVar.f76648e) && Intrinsics.e(this.f76649f, iVar.f76649f) && this.f76650g == iVar.f76650g && this.f76651h == iVar.f76651h && Intrinsics.e(this.f76652i, iVar.f76652i) && Intrinsics.e(this.f76653j, iVar.f76653j) && Intrinsics.e(this.f76654k, iVar.f76654k) && Intrinsics.e(this.f76655l, iVar.f76655l);
    }

    public final int hashCode() {
        int iC = w.c(this.f76645a.hashCode() * 31, 31, this.b);
        String str = this.f76646c;
        int iHashCode = (iC + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f76647d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f76648e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f76649f;
        int iC2 = w.c(w.c((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.f76650g), 31, this.f76651h);
        String str5 = this.f76652i;
        int iHashCode4 = (iC2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f76653j;
        int iHashCode5 = (iHashCode4 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f76654k;
        int iHashCode6 = (iHashCode5 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f76655l;
        return iHashCode6 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbR = com.airbnb.lottie.compose.a.r("RdgHeaderUiData(restaurantName=", this.f76645a, ", showAdLabel=", this.b, ", ratingText=");
        androidx.compose.ui.unit.a.z(sbR, this.f76646c, ", slaText=", this.f76647d, ", offerText=");
        androidx.compose.ui.unit.a.z(sbR, this.f76648e, ", freeDeliveryText=", this.f76649f, ", showOneBenefits=");
        com.airbnb.lottie.compose.a.A(sbR, this.f76650g, ", isOneBlack=", this.f76651h, ", oneOfferText=");
        androidx.compose.ui.unit.a.z(sbR, this.f76652i, ", oneLogoText=", this.f76653j, ", viewItemsText=");
        return l.w(sbR, this.f76654k, ", orderabilityMessage=", this.f76655l, ")");
    }
}
