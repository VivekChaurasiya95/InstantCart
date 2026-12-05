package in.swiggy.android.widget.compact.item.v2.compose.kit;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.widget.compose.kit.c2;
import in.swiggy.android.widget.compose.kit.e2;
import in.swiggy.android.widget.compose.kit.l2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.e0;

/* JADX INFO: loaded from: classes8.dex */
public final class j extends c2 {
    public final String A;
    public final e2 B;
    public final l2 C;
    public final String D;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f69822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f69823d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f69824e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h f69825f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CompactItemV2DietaryClassification f69826g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f69827h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f69828i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f69829j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f69830k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f69831l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final f f69832m;
    public final CompactItemV2RatingLayout n;
    public final String o;
    public final String p;
    public final String q;
    public final CompactItemV2OfferKind r;
    public final g s;
    public final e0 t;
    public final boolean u;
    public final String v;
    public final boolean w;
    public final boolean x;
    public final boolean y;
    public final e0 z;

    public j(String str, String str2, String str3, h hVar, CompactItemV2DietaryClassification compactItemV2DietaryClassification, String str4, String str5, boolean z, String str6, String str7, f fVar, CompactItemV2RatingLayout compactItemV2RatingLayout, String str8, String str9, String str10, CompactItemV2OfferKind compactItemV2OfferKind, g gVar, e0 e0Var, boolean z2, String str11, boolean z3, boolean z4, boolean z5, e0 e0Var2, String str12) {
        str2.getClass();
        compactItemV2DietaryClassification.getClass();
        compactItemV2RatingLayout.getClass();
        compactItemV2OfferKind.getClass();
        this.f69822c = str;
        this.f69823d = str2;
        this.f69824e = str3;
        this.f69825f = hVar;
        this.f69826g = compactItemV2DietaryClassification;
        this.f69827h = str4;
        this.f69828i = str5;
        this.f69829j = z;
        this.f69830k = str6;
        this.f69831l = str7;
        this.f69832m = fVar;
        this.n = compactItemV2RatingLayout;
        this.o = str8;
        this.p = str9;
        this.q = str10;
        this.r = compactItemV2OfferKind;
        this.s = gVar;
        this.t = e0Var;
        this.u = z2;
        this.v = str11;
        this.w = z3;
        this.x = z4;
        this.y = z5;
        this.z = e0Var2;
        this.A = str12;
        this.B = new e2(158.0f);
        this.C = l2.b;
        this.D = "compact_item_v2";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return Intrinsics.e(this.f69822c, jVar.f69822c) && Intrinsics.e(this.f69823d, jVar.f69823d) && Intrinsics.e(this.f69824e, jVar.f69824e) && Intrinsics.e(this.f69825f, jVar.f69825f) && this.f69826g == jVar.f69826g && Intrinsics.e(this.f69827h, jVar.f69827h) && Intrinsics.e(this.f69828i, jVar.f69828i) && this.f69829j == jVar.f69829j && Intrinsics.e(this.f69830k, jVar.f69830k) && Intrinsics.e(this.f69831l, jVar.f69831l) && Intrinsics.e(this.f69832m, jVar.f69832m) && this.n == jVar.n && Intrinsics.e(this.o, jVar.o) && Intrinsics.e(this.p, jVar.p) && Intrinsics.e(this.q, jVar.q) && this.r == jVar.r && Intrinsics.e(this.s, jVar.s) && Intrinsics.e(this.t, jVar.t) && this.u == jVar.u && Intrinsics.e(this.v, jVar.v) && this.w == jVar.w && this.x == jVar.x && this.y == jVar.y && Intrinsics.e(this.z, jVar.z) && Intrinsics.e(this.A, jVar.A);
    }

    public final int hashCode() {
        int iB = w.b(w.b(this.f69822c.hashCode() * 31, 31, this.f69823d), 31, this.f69824e);
        h hVar = this.f69825f;
        int iB2 = w.b((this.f69826g.hashCode() + ((iB + (hVar == null ? 0 : hVar.hashCode())) * 31)) * 31, 31, this.f69827h);
        String str = this.f69828i;
        int iC = w.c((iB2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.f69829j);
        String str2 = this.f69830k;
        int iHashCode = (iC + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f69831l;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        f fVar = this.f69832m;
        int iHashCode3 = (this.n.hashCode() + ((iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31)) * 31;
        String str4 = this.o;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.p;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.q;
        int iHashCode6 = (this.r.hashCode() + ((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31)) * 31;
        g gVar = this.s;
        int iC2 = w.c(com.swiggy.gandalf.widgets.v2.h.e(this.t, (iHashCode6 + (gVar == null ? 0 : gVar.hashCode())) * 31, 31), 31, this.u);
        String str7 = this.v;
        return this.A.hashCode() + com.swiggy.gandalf.widgets.v2.h.e(this.z, w.c(w.c(w.c((iC2 + (str7 != null ? str7.hashCode() : 0)) * 31, 31, this.w), 31, this.x), 31, this.y), 31);
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final Object i() {
        return this.D;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a j() {
        return this.C;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final String k() {
        return this.f69822c;
    }

    @Override // in.swiggy.android.widget.compose.kit.c2
    public final in.swiggy.android.widget.griddishfirst.view.di.a m() {
        return this.B;
    }

    public final String toString() {
        StringBuilder sbW = w.w("CompactItemV2UiItem(id=", this.f69822c, ", menuItemId=", this.f69823d, ", name=");
        sbW.append(this.f69824e);
        sbW.append(", image=");
        sbW.append(this.f69825f);
        sbW.append(", dietaryClassification=");
        sbW.append(this.f69826g);
        sbW.append(", price=");
        sbW.append(this.f69827h);
        sbW.append(", struckThroughPrice=");
        androidx.compose.ui.unit.a.A(sbW, this.f69828i, ", showSuperscriptPrice=", this.f69829j, ", rating=");
        androidx.compose.ui.unit.a.z(sbW, this.f69830k, ", ratingCount=", this.f69831l, ", configurableRating=");
        sbW.append(this.f69832m);
        sbW.append(", ratingLayout=");
        sbW.append(this.n);
        sbW.append(", overlayText=");
        androidx.compose.ui.unit.a.z(sbW, this.o, ", offerHeader=", this.p, ", offerSubHeader=");
        sbW.append(this.q);
        sbW.append(", offerKind=");
        sbW.append(this.r);
        sbW.append(", extraOffer=");
        sbW.append(this.s);
        sbW.append(", offerUnlocked=");
        sbW.append(this.t);
        sbW.append(", isAvailable=");
        androidx.compose.ui.unit.a.B(sbW, this.u, ", unavailableMessage=", this.v, ", isCustomisable=");
        com.airbnb.lottie.compose.a.A(sbW, this.w, ", isPop=", this.x, ", showAddButtonDropShadow=");
        sbW.append(this.y);
        sbW.append(", quantity=");
        sbW.append(this.z);
        sbW.append(", accessibilityLabel=");
        return l.v(sbW, this.A, ")");
    }
}
