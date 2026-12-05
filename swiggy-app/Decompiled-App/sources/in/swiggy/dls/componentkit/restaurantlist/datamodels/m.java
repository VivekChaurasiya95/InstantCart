package in.swiggy.dls.componentkit.restaurantlist.datamodels;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class m {
    public final boolean A;
    public final in.swiggy.dls.componentkit.slot.b B;
    public final boolean C;
    public final boolean D;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f81886a;
    public final com.payu.otpparser.d b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f81887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f81888d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.dls.u f81889e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final d0 f81890f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f0 f81891g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.dls.componentkit.overlay.d f81892h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Boolean f81893i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b0 f81894j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f81895k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f81896l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.dls.imageloading.e f81897m;
    public final l n;
    public final in.swiggy.android.feature.egregiouscart.d o;
    public final in.swiggy.android.dls.c p;
    public final boolean q;
    public final h r;
    public final c0 s;
    public final in.swiggy.android.widget.rxcards.viewmodels.m t;
    public final boolean u;
    public final String v;
    public final LinkedHashMap w;
    public final RestaurantItemExtras x;
    public final in.swiggy.android.widget.rxcards.viewmodels.l y;
    public final i z;

    public m(String str, com.payu.otpparser.d dVar, a aVar, e0 e0Var, in.swiggy.android.dls.u uVar, d0 d0Var, f0 f0Var, in.swiggy.dls.componentkit.overlay.d dVar2, Boolean bool, b0 b0Var, String str2, String str3, in.swiggy.android.dls.imageloading.e eVar, l lVar, in.swiggy.android.feature.egregiouscart.d dVar3, in.swiggy.android.dls.c cVar, boolean z, h hVar, c0 c0Var, in.swiggy.android.widget.rxcards.viewmodels.m mVar, boolean z2, String str4, LinkedHashMap linkedHashMap, RestaurantItemExtras restaurantItemExtras, in.swiggy.android.widget.rxcards.viewmodels.l lVar2, i iVar, boolean z3, in.swiggy.android.widget.horizontal.menu.item.compose.factory.a aVar2, boolean z4, boolean z5) {
        androidx.compose.ui.unit.a.D(str, str2, str3, str4);
        this.f81886a = str;
        this.b = dVar;
        this.f81887c = aVar;
        this.f81888d = e0Var;
        this.f81889e = uVar;
        this.f81890f = d0Var;
        this.f81891g = f0Var;
        this.f81892h = dVar2;
        this.f81893i = bool;
        this.f81894j = b0Var;
        this.f81895k = str2;
        this.f81896l = str3;
        this.f81897m = eVar;
        this.n = lVar;
        this.o = dVar3;
        this.p = cVar;
        this.q = z;
        this.r = hVar;
        this.s = c0Var;
        this.t = mVar;
        this.u = z2;
        this.v = str4;
        this.w = linkedHashMap;
        this.x = restaurantItemExtras;
        this.y = lVar2;
        this.z = iVar;
        this.A = z3;
        this.B = aVar2;
        this.C = z4;
        this.D = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (Intrinsics.e(this.f81886a, mVar.f81886a) && this.b.equals(mVar.b) && this.f81887c.equals(mVar.f81887c) && this.f81888d.equals(mVar.f81888d) && Intrinsics.e(this.f81889e, mVar.f81889e) && this.f81890f.equals(mVar.f81890f) && Intrinsics.e(this.f81891g, mVar.f81891g) && Intrinsics.e(this.f81892h, mVar.f81892h) && this.f81893i.equals(mVar.f81893i) && this.f81894j.equals(mVar.f81894j) && Intrinsics.e(this.f81895k, mVar.f81895k) && Intrinsics.e(this.f81896l, mVar.f81896l) && Intrinsics.e(this.f81897m, mVar.f81897m) && Intrinsics.e(this.n, mVar.n) && Intrinsics.e(this.o, mVar.o) && this.p.equals(mVar.p) && this.q == mVar.q && Intrinsics.e(this.r, mVar.r)) {
                Object obj2 = Boolean.FALSE;
                if (obj2.equals(obj2) && Intrinsics.e(this.s, mVar.s) && this.t == mVar.t && this.u == mVar.u && Intrinsics.e(this.v, mVar.v) && this.w.equals(mVar.w) && this.x.equals(mVar.x) && this.y == mVar.y && this.z.equals(mVar.z) && this.A == mVar.A && Intrinsics.e(this.B, mVar.B) && this.C == mVar.C && this.D == mVar.D) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f81888d.hashCode() + ((this.f81887c.hashCode() + ((this.b.hashCode() + (this.f81886a.hashCode() * 31)) * 31)) * 31)) * 31;
        in.swiggy.android.dls.u uVar = this.f81889e;
        int iHashCode2 = (this.f81890f.hashCode() + ((iHashCode + (uVar == null ? 0 : uVar.hashCode())) * 31)) * 31;
        f0 f0Var = this.f81891g;
        int iHashCode3 = (iHashCode2 + (f0Var == null ? 0 : f0Var.hashCode())) * 31;
        in.swiggy.dls.componentkit.overlay.d dVar = this.f81892h;
        int iB = defpackage.w.b(defpackage.w.b((this.f81894j.hashCode() + ((this.f81893i.hashCode() + ((iHashCode3 + (dVar == null ? 0 : dVar.f81472a.hashCode())) * 31)) * 31)) * 31, 31, this.f81895k), 31, this.f81896l);
        in.swiggy.android.dls.imageloading.e eVar = this.f81897m;
        int iHashCode4 = (iB + (eVar == null ? 0 : eVar.hashCode())) * 31;
        l lVar = this.n;
        int iHashCode5 = (iHashCode4 + (lVar == null ? 0 : lVar.hashCode())) * 31;
        in.swiggy.android.feature.egregiouscart.d dVar2 = this.o;
        int iC = defpackage.w.c((this.p.hashCode() + ((iHashCode5 + (dVar2 == null ? 0 : dVar2.hashCode())) * 31)) * 31, 31, this.q);
        h hVar = this.r;
        int iHashCode6 = (Boolean.FALSE.hashCode() + ((iC + (hVar == null ? 0 : hVar.hashCode())) * 31)) * 31;
        c0 c0Var = this.s;
        int iC2 = defpackage.w.c((this.z.hashCode() + ((this.y.hashCode() + ((this.x.hashCode() + ((this.w.hashCode() + defpackage.w.b(defpackage.w.c((this.t.hashCode() + ((iHashCode6 + (c0Var == null ? 0 : c0Var.hashCode())) * 31)) * 31, 31, this.u), 31, this.v)) * 31)) * 31)) * 31)) * 31, 31, this.A);
        in.swiggy.dls.componentkit.slot.b bVar = this.B;
        return Boolean.hashCode(this.D) + defpackage.w.c((iC2 + (bVar != null ? bVar.hashCode() : 0)) * 31, 31, this.C);
    }

    public final String toString() {
        Boolean bool = Boolean.FALSE;
        StringBuilder sb = new StringBuilder("RestaurantListDataModel(title=");
        sb.append(this.f81886a);
        sb.append(", description1=");
        sb.append(this.b);
        sb.append(", description2Info=");
        sb.append(this.f81887c);
        sb.append(", subtext1=");
        sb.append(this.f81888d);
        sb.append(", subtext2=");
        sb.append(this.f81889e);
        sb.append(", slaInfo=");
        sb.append(this.f81890f);
        sb.append(", preOrderText=");
        sb.append(this.f81891g);
        sb.append(", offerData=");
        sb.append(this.f81892h);
        sb.append(", isPromoted=");
        sb.append(this.f81893i);
        sb.append(", restaurantState=");
        sb.append(this.f81894j);
        sb.append(", accessibilityLabel=");
        androidx.compose.ui.unit.a.z(sb, this.f81895k, ", accessibilityCtaLabel=", this.f81896l, ", imageData=");
        sb.append(this.f81897m);
        sb.append(", restaurantCalloutType=");
        sb.append(this.n);
        sb.append(", logo=");
        sb.append(this.o);
        sb.append(", favoriteInfo=");
        sb.append(this.p);
        sb.append(", isFoodDegradationEnabled=");
        sb.append(this.q);
        sb.append(", extraActionInfo=");
        sb.append(this.r);
        sb.append(", isSpecial=");
        sb.append(bool);
        sb.append(", moreOutletsInfo=");
        sb.append(this.s);
        sb.append(", bundleOffersAnalyticsCallback=");
        sb.append(this.t);
        sb.append(", showBigImages=");
        sb.append(this.u);
        sb.append(", externalRatingsImageUrl=");
        sb.append(this.v);
        sb.append(", xpMetaData=");
        sb.append(this.w);
        sb.append(", restaurantItemExtras=");
        sb.append(this.x);
        sb.append(", validateOffersVisibilityMismatch=");
        sb.append(this.y);
        sb.append(", restaurantBrandingDetails=");
        sb.append(this.z);
        sb.append(", showFavouriteIconAndExtraActionsLayout=");
        sb.append(this.A);
        sb.append(", badgeSlotProvider=");
        sb.append(this.B);
        sb.append(", showWidgetBadgeStrip=");
        sb.append(this.C);
        sb.append(", enableWidgetBadges=");
        return defpackage.w.q(sb, this.D, ")");
    }
}
