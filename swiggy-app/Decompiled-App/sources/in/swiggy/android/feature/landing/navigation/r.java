package in.swiggy.android.feature.landing.navigation;

import in.swiggy.android.tejas.commons.listing.cta.model.CTA;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.superV2.collection.g f49289a;
    public final CTA b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f49290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f49291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.repositories.interfaces.a f49292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.analytics.impl.a f49293f;

    public r(in.swiggy.android.tejas.superV2.collection.g gVar, CTA cta, String str, String str2, in.swiggy.android.repositories.interfaces.a aVar, in.swiggy.android.analytics.impl.a aVar2) {
        this.f49289a = gVar;
        this.b = cta;
        this.f49290c = str;
        this.f49291d = str2;
        this.f49292e = aVar;
        this.f49293f = aVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Intrinsics.e(this.f49289a, rVar.f49289a) && this.b.equals(rVar.b) && Intrinsics.e(this.f49290c, rVar.f49290c) && Intrinsics.e(this.f49291d, rVar.f49291d) && this.f49292e.equals(rVar.f49292e) && this.f49293f.equals(rVar.f49293f);
    }

    public final int hashCode() {
        in.swiggy.android.tejas.superV2.collection.g gVar = this.f49289a;
        int iHashCode = (this.b.hashCode() + ((gVar == null ? 0 : gVar.hashCode()) * 31)) * 31;
        String str = this.f49290c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f49291d;
        return this.f49293f.hashCode() + ((this.f49292e.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OnSuperPlanBuyNow(selectedPlan=");
        sb.append(this.f49289a);
        sb.append(", cta=");
        sb.append(this.b);
        sb.append(", cityId=");
        androidx.compose.ui.unit.a.z(sb, this.f49290c, ", postPaymentRedirectionLink=", this.f49291d, ", user=");
        sb.append(this.f49292e);
        sb.append(", mSwiggyEventLogger=");
        sb.append(this.f49293f);
        sb.append(")");
        return sb.toString();
    }
}
