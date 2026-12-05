package in.swiggy.android.compose.screen.host.model;

import defpackage.w;
import in.swiggy.android.commonapp.search.compose.result.r;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35273a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f35274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f35275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f35276e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f35277f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f35278g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f35279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f35280i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f35281j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final r f35282k;

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, String str9, r rVar) {
        this.f35273a = str;
        this.b = str2;
        this.f35274c = str3;
        this.f35275d = str4;
        this.f35276e = str5;
        this.f35277f = str6;
        this.f35278g = str7;
        this.f35279h = str8;
        this.f35280i = z;
        this.f35281j = str9;
        this.f35282k = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f35273a.equals(aVar.f35273a) && this.b.equals(aVar.b) && this.f35274c.equals(aVar.f35274c) && this.f35275d.equals(aVar.f35275d) && this.f35276e.equals(aVar.f35276e) && this.f35277f.equals(aVar.f35277f) && this.f35278g.equals(aVar.f35278g) && this.f35279h.equals(aVar.f35279h) && this.f35280i == aVar.f35280i && this.f35281j.equals(aVar.f35281j) && this.f35282k == aVar.f35282k;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35282k.hashCode() + w.b(w.c(w.c(w.b(w.b(w.b(w.b(w.b(w.b(w.b(this.f35273a.hashCode() * 31, 31, this.b), 31, this.f35274c), 31, this.f35275d), 31, this.f35276e), 31, this.f35277f), 31, this.f35278g), 31, this.f35279h), 31, this.f35280i), 31, false), 31, this.f35281j);
    }

    public final String toString() {
        StringBuilder sbW = w.w("Plan(planBadgeText=", this.f35273a, ", planDuration=", this.b, ", planAmount=");
        androidx.compose.ui.unit.a.z(sbW, this.f35274c, ", planSubAmount=", this.f35275d, ", planPriceComms=");
        androidx.compose.ui.unit.a.z(sbW, this.f35276e, ", planOfferText=", this.f35277f, ", planOfferTextColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f35278g, ", planOfferTextBackgroundColor=", this.f35279h, ", showDiscountIcon=");
        androidx.compose.ui.unit.a.B(sbW, this.f35280i, ", isSelected=false, badgeType=", this.f35281j, ", onClick=");
        sbW.append(this.f35282k);
        sbW.append(")");
        return sbW.toString();
    }
}
