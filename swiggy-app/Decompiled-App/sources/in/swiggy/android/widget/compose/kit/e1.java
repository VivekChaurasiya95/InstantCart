package in.swiggy.android.widget.compose.kit;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class e1 extends a2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.superV2.collection.g f69869a;
    public final CTA b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69870c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f69871d;

    public e1(in.swiggy.android.tejas.superV2.collection.g gVar, CTA cta, String str, String str2) {
        this.f69869a = gVar;
        this.b = cta;
        this.f69870c = str;
        this.f69871d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1)) {
            return false;
        }
        e1 e1Var = (e1) obj;
        return Intrinsics.e(this.f69869a, e1Var.f69869a) && this.b.equals(e1Var.b) && Intrinsics.e(this.f69870c, e1Var.f69870c) && Intrinsics.e(this.f69871d, e1Var.f69871d);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.superV2.collection.g gVar = this.f69869a;
        int iHashCode = (this.b.hashCode() + ((gVar == null ? 0 : gVar.hashCode()) * 31)) * 31;
        String str = this.f69870c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f69871d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BuySwiggyOnePlan(selectedPlan=");
        sb.append(this.f69869a);
        sb.append(", cta=");
        sb.append(this.b);
        sb.append(", cityId=");
        return androidx.camera.camera2.internal.l.w(sb, this.f69870c, ", postPaymentRedirectionLink=", this.f69871d, ")");
    }
}
