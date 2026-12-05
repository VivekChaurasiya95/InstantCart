package in.swiggy.android.widget.rig.compose.kit;

import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.icon.IconColor;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.dls.textview.TextStyleV2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class t1 {
    public final int A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f77809a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e f77810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f77811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f77812e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f f77813f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f77814g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f77815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f77816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RigBaseSlaIcon f77817j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final e f77818k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f77819l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final TextColor f77820m;
    public final w1 n;
    public final String o;
    public final String p;
    public final String q;
    public final String r;
    public final String s;
    public final l t;
    public final TextStyleV2 u;
    public final TextColor v;
    public final TextColor w;
    public final IconColor x;
    public final int y;
    public final int z;

    public t1(String str, String str2, e eVar, boolean z, boolean z2, f fVar, String str3, String str4, String str5, RigBaseSlaIcon rigBaseSlaIcon, e eVar2, String str6, TextColor textColor, w1 w1Var, String str7, String str8, String str9, String str10, String str11, l lVar, TextStyleV2 textStyleV2, TextColor textColor2, TextColor textColor3, IconColor iconColor, int i2, int i3, int i4) {
        str3.getClass();
        textColor.getClass();
        str8.getClass();
        textStyleV2.getClass();
        textColor2.getClass();
        textColor3.getClass();
        iconColor.getClass();
        this.f77809a = str;
        this.b = str2;
        this.f77810c = eVar;
        this.f77811d = z;
        this.f77812e = z2;
        this.f77813f = fVar;
        this.f77814g = str3;
        this.f77815h = str4;
        this.f77816i = str5;
        this.f77817j = rigBaseSlaIcon;
        this.f77818k = eVar2;
        this.f77819l = str6;
        this.f77820m = textColor;
        this.n = w1Var;
        this.o = str7;
        this.p = str8;
        this.q = str9;
        this.r = str10;
        this.s = str11;
        this.t = lVar;
        this.u = textStyleV2;
        this.v = textColor2;
        this.w = textColor3;
        this.x = iconColor;
        this.y = i2;
        this.z = i3;
        this.A = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return this.f77809a.equals(t1Var.f77809a) && this.b.equals(t1Var.b) && Intrinsics.e(this.f77810c, t1Var.f77810c) && this.f77811d == t1Var.f77811d && this.f77812e == t1Var.f77812e && Intrinsics.e(this.f77813f, t1Var.f77813f) && Intrinsics.e(this.f77814g, t1Var.f77814g) && Intrinsics.e(this.f77815h, t1Var.f77815h) && Intrinsics.e(this.f77816i, t1Var.f77816i) && this.f77817j == t1Var.f77817j && Intrinsics.e(this.f77818k, t1Var.f77818k) && Intrinsics.e(this.f77819l, t1Var.f77819l) && this.f77820m == t1Var.f77820m && Intrinsics.e(this.n, t1Var.n) && this.o.equals(t1Var.o) && Intrinsics.e(this.p, t1Var.p) && Intrinsics.e(this.q, t1Var.q) && Intrinsics.e(this.r, t1Var.r) && Intrinsics.e(this.s, t1Var.s) && this.t.equals(t1Var.t) && this.u == t1Var.u && this.v == t1Var.v && this.w == t1Var.w && this.x == t1Var.x && this.y == t1Var.y && this.z == t1Var.z && this.A == t1Var.A;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(this.f77809a.hashCode() * 31, 31, this.b);
        e eVar = this.f77810c;
        int iC = defpackage.w.c(defpackage.w.c((iB + (eVar == null ? 0 : eVar.hashCode())) * 31, 31, this.f77811d), 31, this.f77812e);
        f fVar = this.f77813f;
        int iB2 = defpackage.w.b((iC + (fVar == null ? 0 : fVar.hashCode())) * 31, 31, this.f77814g);
        String str = this.f77815h;
        int iHashCode = (iB2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f77816i;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        RigBaseSlaIcon rigBaseSlaIcon = this.f77817j;
        int iHashCode3 = (iHashCode2 + (rigBaseSlaIcon == null ? 0 : rigBaseSlaIcon.hashCode())) * 31;
        e eVar2 = this.f77818k;
        int iHashCode4 = (iHashCode3 + (eVar2 == null ? 0 : eVar2.hashCode())) * 31;
        String str3 = this.f77819l;
        int iC2 = com.swiggy.assure.v1.x0.c(this.f77820m, (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        w1 w1Var = this.n;
        int iB3 = defpackage.w.b(defpackage.w.b((iC2 + (w1Var == null ? 0 : w1Var.f77843a.hashCode())) * 31, 31, this.o), 31, this.p);
        String str4 = this.q;
        int iHashCode5 = (iB3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.r;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.s;
        return Integer.hashCode(this.A) + androidx.camera.camera2.internal.l.b(this.z, androidx.camera.camera2.internal.l.b(this.y, androidx.camera.camera2.internal.l.b(4, (this.x.hashCode() + com.swiggy.assure.v1.x0.c(this.w, com.swiggy.assure.v1.x0.c(this.v, com.swiggy.gandalf.widgets.v2.h.b(this.u, (this.t.hashCode() + ((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31)) * 31, 31), 31), 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("RigToingHeaderUiModel(restaurantName=", this.f77809a, ", restaurantId=", this.b, ", storeLogo=");
        sbW.append(this.f77810c);
        sbW.append(", showAdTag=");
        sbW.append(this.f77811d);
        sbW.append(", showRestaurantArrow=");
        sbW.append(this.f77812e);
        sbW.append(", marker=");
        sbW.append(this.f77813f);
        sbW.append(", rating=");
        androidx.compose.ui.unit.a.z(sbW, this.f77814g, ", sla=", this.f77815h, ", cuisines=");
        sbW.append(this.f77816i);
        sbW.append(", slaIcon=");
        sbW.append(this.f77817j);
        sbW.append(", externalRatingImage=");
        sbW.append(this.f77818k);
        sbW.append(", orderabilityCommunication=");
        sbW.append(this.f77819l);
        sbW.append(", orderabilityTextColor=");
        sbW.append(this.f77820m);
        sbW.append(", offer=");
        sbW.append(this.n);
        sbW.append(", contentDescription=");
        androidx.compose.ui.unit.a.z(sbW, this.o, ", ratingContentDescription=", this.p, ", slaContentDescription=");
        androidx.compose.ui.unit.a.z(sbW, this.q, ", cuisinesContentDescription=", this.r, ", ratingAssetSubtext=");
        sbW.append(this.s);
        sbW.append(", ratingAsset=");
        sbW.append(this.t);
        sbW.append(", ratingTextStyle=");
        j4.s(this.v, this.u, ", ratingTextColor=", ", slaTextColor=", sbW);
        sbW.append(this.w);
        sbW.append(", slaIconTint=");
        sbW.append(this.x);
        sbW.append(", ratingTopPaddingDp=4, ratingTextTopMarginDp=");
        androidx.camera.camera2.internal.l.B(this.y, this.z, ", ratingIconStartMarginDp=", ", ratingIconEndMarginDp=", sbW);
        return androidx.camera.camera2.internal.l.r(sbW, this.A, ")");
    }
}
