package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class q {
    public final TextColor A;
    public final TextColor B;
    public final IconColor C;
    public final int D;
    public final int E;
    public final int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RigOptimisedHeaderPresentation f77771a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f77772c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f77773d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f77774e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f77775f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final f f77776g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f77777h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f77778i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f77779j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f77780k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f77781l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f77782m;
    public final RigBaseSlaIcon n;
    public final e o;
    public final String p;
    public final TextColor q;
    public final s r;
    public final t s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;
    public final l y;
    public final TextStyleV2 z;

    public q(RigOptimisedHeaderPresentation rigOptimisedHeaderPresentation, String str, String str2, e eVar, boolean z, boolean z2, f fVar, String str3, float f2, String str4, String str5, String str6, String str7, RigBaseSlaIcon rigBaseSlaIcon, e eVar2, String str8, TextColor textColor, s sVar, t tVar, String str9, String str10, String str11, String str12, String str13, l lVar, TextStyleV2 textStyleV2, TextColor textColor2, TextColor textColor3, IconColor iconColor, int i2, int i3, int i4) {
        rigOptimisedHeaderPresentation.getClass();
        str3.getClass();
        str5.getClass();
        textColor.getClass();
        str10.getClass();
        textStyleV2.getClass();
        textColor2.getClass();
        textColor3.getClass();
        iconColor.getClass();
        this.f77771a = rigOptimisedHeaderPresentation;
        this.b = str;
        this.f77772c = str2;
        this.f77773d = eVar;
        this.f77774e = z;
        this.f77775f = z2;
        this.f77776g = fVar;
        this.f77777h = str3;
        this.f77778i = f2;
        this.f77779j = str4;
        this.f77780k = str5;
        this.f77781l = str6;
        this.f77782m = str7;
        this.n = rigBaseSlaIcon;
        this.o = eVar2;
        this.p = str8;
        this.q = textColor;
        this.r = sVar;
        this.s = tVar;
        this.t = str9;
        this.u = str10;
        this.v = str11;
        this.w = str12;
        this.x = str13;
        this.y = lVar;
        this.z = textStyleV2;
        this.A = textColor2;
        this.B = textColor3;
        this.C = iconColor;
        this.D = i2;
        this.E = i3;
        this.F = i4;
    }

    public final int a() {
        int i2 = p.f77768a[this.f77771a.ordinal()];
        if (i2 == 1) {
            return 19;
        }
        if (i2 == 2) {
            return 21;
        }
        androidx.work.impl.model.p.j();
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return this.f77771a == qVar.f77771a && this.b.equals(qVar.b) && this.f77772c.equals(qVar.f77772c) && Intrinsics.e(this.f77773d, qVar.f77773d) && this.f77774e == qVar.f77774e && this.f77775f == qVar.f77775f && Intrinsics.e(this.f77776g, qVar.f77776g) && Intrinsics.e(this.f77777h, qVar.f77777h) && Float.compare(this.f77778i, qVar.f77778i) == 0 && Intrinsics.e(this.f77779j, qVar.f77779j) && Intrinsics.e(this.f77780k, qVar.f77780k) && Intrinsics.e(this.f77781l, qVar.f77781l) && Intrinsics.e(this.f77782m, qVar.f77782m) && this.n == qVar.n && Intrinsics.e(this.o, qVar.o) && Intrinsics.e(this.p, qVar.p) && this.q == qVar.q && Intrinsics.e(this.r, qVar.r) && Intrinsics.e(this.s, qVar.s) && this.t.equals(qVar.t) && Intrinsics.e(this.u, qVar.u) && Intrinsics.e(this.v, qVar.v) && Intrinsics.e(this.w, qVar.w) && Intrinsics.e(this.x, qVar.x) && this.y.equals(qVar.y) && this.z == qVar.z && this.A == qVar.A && this.B == qVar.B && this.C == qVar.C && this.D == qVar.D && this.E == qVar.E && this.F == qVar.F;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b(this.f77771a.hashCode() * 31, 31, this.b), 31, this.f77772c);
        e eVar = this.f77773d;
        int iC = defpackage.w.c(defpackage.w.c((iB + (eVar == null ? 0 : eVar.hashCode())) * 31, 31, this.f77774e), 31, this.f77775f);
        f fVar = this.f77776g;
        int iC2 = androidx.appcompat.widget.a1.c(this.f77778i, defpackage.w.b((iC + (fVar == null ? 0 : fVar.hashCode())) * 31, 31, this.f77777h), 31);
        String str = this.f77779j;
        int iB2 = defpackage.w.b((iC2 + (str == null ? 0 : str.hashCode())) * 31, 31, this.f77780k);
        String str2 = this.f77781l;
        int iHashCode = (iB2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f77782m;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        RigBaseSlaIcon rigBaseSlaIcon = this.n;
        int iHashCode3 = (iHashCode2 + (rigBaseSlaIcon == null ? 0 : rigBaseSlaIcon.hashCode())) * 31;
        e eVar2 = this.o;
        int iHashCode4 = (iHashCode3 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        String str4 = this.p;
        int iC3 = com.swiggy.assure.v1.x0.c(this.q, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        s sVar = this.r;
        int iHashCode5 = (iC3 + (sVar == null ? 0 : sVar.hashCode())) * 31;
        t tVar = this.s;
        int iB3 = defpackage.w.b(defpackage.w.b((iHashCode5 + (tVar == null ? 0 : tVar.hashCode())) * 31, 31, this.t), 31, this.u);
        String str5 = this.v;
        int iHashCode6 = (iB3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.w;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.x;
        return Integer.hashCode(this.F) + androidx.camera.camera2.internal.l.b(this.E, androidx.camera.camera2.internal.l.b(this.D, androidx.camera.camera2.internal.l.b(4, (this.C.hashCode() + com.swiggy.assure.v1.x0.c(this.B, com.swiggy.assure.v1.x0.c(this.A, com.swiggy.gandalf.widgets.v2.h.b(this.z, (this.y.hashCode() + ((iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31)) * 31, 31), 31), 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RigOptimisedHeaderUiModel(presentation=");
        sb.append(this.f77771a);
        sb.append(", restaurantName=");
        sb.append(this.b);
        sb.append(", restaurantId=");
        sb.append(this.f77772c);
        sb.append(", storeLogo=");
        sb.append(this.f77773d);
        sb.append(", isPromoted=");
        com.airbnb.lottie.compose.a.A(sb, this.f77774e, ", showRestaurantArrow=", this.f77775f, ", marker=");
        sb.append(this.f77776g);
        sb.append(", rating=");
        sb.append(this.f77777h);
        sb.append(", v1RatingValue=");
        sb.append(this.f77778i);
        sb.append(", v1RatingFallback=");
        sb.append(this.f77779j);
        sb.append(", ratingCount=");
        androidx.compose.ui.unit.a.z(sb, this.f77780k, ", sla=", this.f77781l, ", cuisines=");
        sb.append(this.f77782m);
        sb.append(", slaIcon=");
        sb.append(this.n);
        sb.append(", externalRatingImage=");
        sb.append(this.o);
        sb.append(", orderabilityCommunication=");
        sb.append(this.p);
        sb.append(", orderabilityTextColor=");
        sb.append(this.q);
        sb.append(", offer=");
        sb.append(this.r);
        sb.append(", swiggyOne=");
        sb.append(this.s);
        sb.append(", contentDescription=");
        sb.append(this.t);
        sb.append(", ratingContentDescription=");
        androidx.compose.ui.unit.a.z(sb, this.u, ", slaContentDescription=", this.v, ", cuisinesContentDescription=");
        androidx.compose.ui.unit.a.z(sb, this.w, ", ratingAssetSubtext=", this.x, ", ratingAsset=");
        sb.append(this.y);
        sb.append(", ratingTextStyle=");
        sb.append(this.z);
        sb.append(", ratingTextColor=");
        com.swiggy.assure.v1.x0.B(sb, this.A, ", slaTextColor=", this.B, ", slaIconTint=");
        sb.append(this.C);
        sb.append(", ratingTopPaddingDp=4, ratingTextTopMarginDp=");
        sb.append(this.D);
        sb.append(", ratingIconStartMarginDp=");
        return androidx.compose.ui.unit.a.h(this.E, this.F, ", ratingIconEndMarginDp=", ")", sb);
    }
}
