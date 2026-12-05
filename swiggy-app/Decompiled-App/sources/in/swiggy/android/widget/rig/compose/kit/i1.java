package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class i1 {
    public final TextColor A;
    public final IconColor B;
    public final int C;
    public final int D;
    public final int E;
    public final int F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77718a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f77719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e f77720d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f77721e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f77722f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f77723g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f77724h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f77725i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RigBaseSlaIcon f77726j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f77727k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final e1 f77728l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final i f77729m;
    public final k1 n;
    public final String o;
    public final String p;
    public final boolean q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final String v;
    public final String w;
    public final l x;
    public final TextStyleV2 y;
    public final TextColor z;

    public i1(String str, String str2, e eVar, e eVar2, boolean z, f fVar, String str3, String str4, String str5, RigBaseSlaIcon rigBaseSlaIcon, e eVar3, e1 e1Var, i iVar, k1 k1Var, String str6, String str7, boolean z2, String str8, String str9, String str10, String str11, String str12, String str13, l lVar, TextStyleV2 textStyleV2, TextColor textColor, TextColor textColor2, IconColor iconColor, int i2, int i3, int i4, int i5) {
        str3.getClass();
        str10.getClass();
        textStyleV2.getClass();
        textColor.getClass();
        textColor2.getClass();
        iconColor.getClass();
        this.f77718a = str;
        this.b = str2;
        this.f77719c = eVar;
        this.f77720d = eVar2;
        this.f77721e = z;
        this.f77722f = fVar;
        this.f77723g = str3;
        this.f77724h = str4;
        this.f77725i = str5;
        this.f77726j = rigBaseSlaIcon;
        this.f77727k = eVar3;
        this.f77728l = e1Var;
        this.f77729m = iVar;
        this.n = k1Var;
        this.o = str6;
        this.p = str7;
        this.q = z2;
        this.r = str8;
        this.s = str9;
        this.t = str10;
        this.u = str11;
        this.v = str12;
        this.w = str13;
        this.x = lVar;
        this.y = textStyleV2;
        this.z = textColor;
        this.A = textColor2;
        this.B = iconColor;
        this.C = i2;
        this.D = i3;
        this.E = i4;
        this.F = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        i1 i1Var = (i1) obj;
        return this.f77718a.equals(i1Var.f77718a) && this.b.equals(i1Var.b) && this.f77719c.equals(i1Var.f77719c) && Intrinsics.e(this.f77720d, i1Var.f77720d) && this.f77721e == i1Var.f77721e && Intrinsics.e(this.f77722f, i1Var.f77722f) && Intrinsics.e(this.f77723g, i1Var.f77723g) && Intrinsics.e(this.f77724h, i1Var.f77724h) && Intrinsics.e(this.f77725i, i1Var.f77725i) && this.f77726j == i1Var.f77726j && Intrinsics.e(this.f77727k, i1Var.f77727k) && Intrinsics.e(this.f77728l, i1Var.f77728l) && Intrinsics.e(this.f77729m, i1Var.f77729m) && Intrinsics.e(this.n, i1Var.n) && Intrinsics.e(this.o, i1Var.o) && Intrinsics.e(this.p, i1Var.p) && this.q == i1Var.q && Intrinsics.e(this.r, i1Var.r) && this.s.equals(i1Var.s) && Intrinsics.e(this.t, i1Var.t) && Intrinsics.e(this.u, i1Var.u) && Intrinsics.e(this.v, i1Var.v) && Intrinsics.e(this.w, i1Var.w) && this.x.equals(i1Var.x) && this.y == i1Var.y && this.z == i1Var.z && this.A == i1Var.A && this.B == i1Var.B && this.C == i1Var.C && this.D == i1Var.D && this.E == i1Var.E && this.F == i1Var.F;
    }

    public final int hashCode() {
        int iHashCode = (this.f77719c.hashCode() + defpackage.w.b(this.f77718a.hashCode() * 31, 31, this.b)) * 31;
        e eVar = this.f77720d;
        int iC = defpackage.w.c((iHashCode + (eVar == null ? 0 : eVar.hashCode())) * 31, 31, this.f77721e);
        f fVar = this.f77722f;
        int iB = defpackage.w.b((iC + (fVar == null ? 0 : fVar.hashCode())) * 31, 31, this.f77723g);
        String str = this.f77724h;
        int iHashCode2 = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f77725i;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        RigBaseSlaIcon rigBaseSlaIcon = this.f77726j;
        int iHashCode4 = (iHashCode3 + (rigBaseSlaIcon == null ? 0 : rigBaseSlaIcon.hashCode())) * 31;
        e eVar2 = this.f77727k;
        int iHashCode5 = (iHashCode4 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        e1 e1Var = this.f77728l;
        int iHashCode6 = (iHashCode5 + (e1Var == null ? 0 : e1Var.hashCode())) * 31;
        i iVar = this.f77729m;
        int iHashCode7 = (iHashCode6 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        k1 k1Var = this.n;
        int iHashCode8 = (iHashCode7 + (k1Var == null ? 0 : k1Var.hashCode())) * 31;
        String str3 = this.o;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.p;
        int iC2 = defpackage.w.c((iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31, 31, this.q);
        String str5 = this.r;
        int iB2 = defpackage.w.b(defpackage.w.b((iC2 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.s), 31, this.t);
        String str6 = this.u;
        int iHashCode10 = (iB2 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.v;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.w;
        return Integer.hashCode(this.F) + androidx.camera.camera2.internal.l.b(this.E, androidx.camera.camera2.internal.l.b(this.D, androidx.camera.camera2.internal.l.b(this.C, (this.B.hashCode() + com.swiggy.assure.v1.x0.c(this.A, com.swiggy.assure.v1.x0.c(this.z, com.swiggy.gandalf.widgets.v2.h.b(this.y, (this.x.hashCode() + ((iHashCode11 + (str8 != null ? str8.hashCode() : 0)) * 31)) * 31, 31), 31), 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("RigThumbnailHeaderUiModel(restaurantName=", this.f77718a, ", restaurantId=", this.b, ", image=");
        sbW.append(this.f77719c);
        sbW.append(", storeLogo=");
        sbW.append(this.f77720d);
        sbW.append(", isPromoted=");
        sbW.append(this.f77721e);
        sbW.append(", marker=");
        sbW.append(this.f77722f);
        sbW.append(", rating=");
        androidx.compose.ui.unit.a.z(sbW, this.f77723g, ", sla=", this.f77724h, ", cuisines=");
        sbW.append(this.f77725i);
        sbW.append(", slaIcon=");
        sbW.append(this.f77726j);
        sbW.append(", externalRatingImage=");
        sbW.append(this.f77727k);
        sbW.append(", offer=");
        sbW.append(this.f77728l);
        sbW.append(", swiggyOne=");
        sbW.append(this.f77729m);
        sbW.append(", inactive=");
        sbW.append(this.n);
        sbW.append(", area=");
        androidx.compose.ui.unit.a.z(sbW, this.o, ", distance=", this.p, ", showMetadataSeparator=");
        androidx.compose.ui.unit.a.B(sbW, this.q, ", orderabilityCommunication=", this.r, ", contentDescription=");
        androidx.compose.ui.unit.a.z(sbW, this.s, ", ratingContentDescription=", this.t, ", slaContentDescription=");
        androidx.compose.ui.unit.a.z(sbW, this.u, ", cuisinesContentDescription=", this.v, ", ratingAssetSubtext=");
        sbW.append(this.w);
        sbW.append(", ratingAsset=");
        sbW.append(this.x);
        sbW.append(", ratingTextStyle=");
        j4.s(this.z, this.y, ", ratingTextColor=", ", slaTextColor=", sbW);
        sbW.append(this.A);
        sbW.append(", slaIconTint=");
        sbW.append(this.B);
        sbW.append(", ratingTopPaddingDp=");
        androidx.camera.camera2.internal.l.B(this.C, this.D, ", ratingTextTopMarginDp=", ", ratingIconStartMarginDp=", sbW);
        return androidx.compose.ui.unit.a.h(this.E, this.F, ", ratingIconEndMarginDp=", ")", sbW);
    }
}
