package in.swiggy.android.compose.screen.host.composable.model;

import defpackage.w;
import in.swiggy.android.commonapp.search.compose.result.r;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f34769a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f34770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f34771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f34772e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f34773f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f34774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f34775h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f34776i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f34777j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f34778k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final r f34779l;

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z, boolean z2, String str9, r rVar) {
        this.f34769a = str;
        this.b = str2;
        this.f34770c = str3;
        this.f34771d = str4;
        this.f34772e = str5;
        this.f34773f = str6;
        this.f34774g = str7;
        this.f34775h = str8;
        this.f34776i = z;
        this.f34777j = z2;
        this.f34778k = str9;
        this.f34779l = rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return this.f34769a.equals(aVar.f34769a) && this.b.equals(aVar.b) && this.f34770c.equals(aVar.f34770c) && this.f34771d.equals(aVar.f34771d) && this.f34772e.equals(aVar.f34772e) && this.f34773f.equals(aVar.f34773f) && this.f34774g.equals(aVar.f34774g) && this.f34775h.equals(aVar.f34775h) && this.f34776i == aVar.f34776i && this.f34777j == aVar.f34777j && this.f34778k.equals(aVar.f34778k) && this.f34779l == aVar.f34779l;
        }
        return false;
    }

    public final int hashCode() {
        return this.f34779l.hashCode() + w.b(w.c(w.c(w.b(w.b(w.b(w.b(w.b(w.b(w.b(this.f34769a.hashCode() * 31, 31, this.b), 31, this.f34770c), 31, this.f34771d), 31, this.f34772e), 31, this.f34773f), 31, this.f34774g), 31, this.f34775h), 31, this.f34776i), 31, this.f34777j), 31, this.f34778k);
    }

    public final String toString() {
        StringBuilder sbW = w.w("SwiggyOnePlanComposeModel(planBadgeText=", this.f34769a, ", planDuration=", this.b, ", planAmount=");
        androidx.compose.ui.unit.a.z(sbW, this.f34770c, ", planSubAmount=", this.f34771d, ", planPriceComms=");
        androidx.compose.ui.unit.a.z(sbW, this.f34772e, ", planOfferText=", this.f34773f, ", planOfferTextColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f34774g, ", planOfferTextBackgroundColor=", this.f34775h, ", showDiscountIcon=");
        com.airbnb.lottie.compose.a.A(sbW, this.f34776i, ", isSelected=", this.f34777j, ", badgeType=");
        sbW.append(this.f34778k);
        sbW.append(", onPlanClicked=");
        sbW.append(this.f34779l);
        sbW.append(")");
        return sbW.toString();
    }
}
