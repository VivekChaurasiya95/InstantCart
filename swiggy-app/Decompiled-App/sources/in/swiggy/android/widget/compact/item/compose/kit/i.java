package in.swiggy.android.widget.compact.item.compose.kit;

import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends c2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f69721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f69722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final g f69723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CompactItemDietaryClassification f69724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f69725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f69726i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f69727j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f69728k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f69729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f f69730m;
    public final CompactItemRatingLayout n;
    public final String o;
    public final CompactItemOfferKind p;
    public final boolean q;
    public final String r;
    public final boolean s;
    public final boolean t;
    public final String u;
    public final boolean v;
    public final e0 w;
    public final e2 x;
    public final l2 y;
    public final String z;

    public i(String str, String str2, String str3, g gVar, CompactItemDietaryClassification compactItemDietaryClassification, String str4, String str5, boolean z, String str6, String str7, f fVar, CompactItemRatingLayout compactItemRatingLayout, String str8, CompactItemOfferKind compactItemOfferKind, boolean z2, String str9, boolean z3, boolean z4, String str10, boolean z5, e0 e0Var) {
        str2.getClass();
        compactItemDietaryClassification.getClass();
        compactItemRatingLayout.getClass();
        compactItemOfferKind.getClass();
        this.f69720c = str;
        this.f69721d = str2;
        this.f69722e = str3;
        this.f69723f = gVar;
        this.f69724g = compactItemDietaryClassification;
        this.f69725h = str4;
        this.f69726i = str5;
        this.f69727j = z;
        this.f69728k = str6;
        this.f69729l = str7;
        this.f69730m = fVar;
        this.n = compactItemRatingLayout;
        this.o = str8;
        this.p = compactItemOfferKind;
        this.q = z2;
        this.r = str9;
        this.s = z3;
        this.t = z4;
        this.u = str10;
        this.v = z5;
        this.w = e0Var;
        this.x = new e2(104.0f);
        this.y = l2.b;
        this.z = "compact_item_v1";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Intrinsics.e(this.f69720c, iVar.f69720c) && Intrinsics.e(this.f69721d, iVar.f69721d) && Intrinsics.e(this.f69722e, iVar.f69722e) && Intrinsics.e(this.f69723f, iVar.f69723f) && this.f69724g == iVar.f69724g && Intrinsics.e(this.f69725h, iVar.f69725h) && Intrinsics.e(this.f69726i, iVar.f69726i) && this.f69727j == iVar.f69727j && Intrinsics.e(this.f69728k, iVar.f69728k) && Intrinsics.e(this.f69729l, iVar.f69729l) && Intrinsics.e(this.f69730m, iVar.f69730m) && this.n == iVar.n && Intrinsics.e(this.o, iVar.o) && this.p == iVar.p && this.q == iVar.q && Intrinsics.e(this.r, iVar.r) && this.s == iVar.s && this.t == iVar.t && Intrinsics.e(this.u, iVar.u) && this.v == iVar.v && Intrinsics.e(this.w, iVar.w);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f69720c.hashCode() * 31, 31, this.f69721d), 31, this.f69722e);
        g gVar = this.f69723f;
        int iB2 = w.b((this.f69724g.hashCode() + ((iB + (gVar == null ? 0 : gVar.hashCode())) * 31)) * 31, 31, this.f69725h);
        String str = this.f69726i;
        int iC = w.c((iB2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.f69727j);
        String str2 = this.f69728k;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f69729l;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        f fVar = this.f69730m;
        int iHashCode3 = (this.n.hashCode() + ((iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31)) * 31;
        String str4 = this.o;
        int iC2 = w.c((this.p.hashCode() + ((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31)) * 31, 31, this.q);
        String str5 = this.r;
        int iC3 = w.c(w.c((iC2 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.s), 31, this.t);
        String str6 = this.u;
        return this.w.hashCode() + w.c((iC3 + (str6 != null ? str6.hashCode() : 0)) * 31, 31, this.v);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.z;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.y;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f69720c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.x;
    }

    public final String toString() {
        StringBuilder sbW = w.w("CompactItemUiItem(id=", this.f69720c, ", menuItemId=", this.f69721d, ", name=");
        sbW.append(this.f69722e);
        sbW.append(", image=");
        sbW.append(this.f69723f);
        sbW.append(", dietaryClassification=");
        sbW.append(this.f69724g);
        sbW.append(", price=");
        sbW.append(this.f69725h);
        sbW.append(", struckThroughPrice=");
        androidx.compose.ui.unit.a.A(sbW, this.f69726i, ", showSuperscriptPrice=", this.f69727j, ", rating=");
        androidx.compose.ui.unit.a.z(sbW, this.f69728k, ", ratingCount=", this.f69729l, ", configurableRating=");
        sbW.append(this.f69730m);
        sbW.append(", ratingLayout=");
        sbW.append(this.n);
        sbW.append(", overlayText=");
        sbW.append(this.o);
        sbW.append(", offerKind=");
        sbW.append(this.p);
        sbW.append(", isAvailable=");
        androidx.compose.ui.unit.a.B(sbW, this.q, ", unavailableMessage=", this.r, ", isCustomisable=");
        com.airbnb.lottie.compose.a.A(sbW, this.s, ", isPop=", this.t, ", restaurantTag=");
        androidx.compose.ui.unit.a.A(sbW, this.u, ", showAddButtonDropShadow=", this.v, ", quantity=");
        sbW.append(this.w);
        sbW.append(")");
        return sbW.toString();
    }
}
