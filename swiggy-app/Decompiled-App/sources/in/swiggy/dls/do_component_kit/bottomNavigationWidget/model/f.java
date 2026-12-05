package in.swiggy.dls.do_component_kit.bottomNavigationWidget.model;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f82402a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f82403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f82404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f82405e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AssetType f82406f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f82407g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f82408h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f82409i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f82410j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f82411k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f82412l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f82413m;
    public final String n;
    public final String o;
    public final String p;
    public final int q;
    public final int r;
    public final c s;
    public final e t;
    public final d u;
    public final String v;

    public f(String str, String str2, String str3, String str4, String str5, AssetType assetType, String str6, String str7, String str8, String str9, String str10, boolean z, boolean z2, String str11, String str12, String str13, int i2, int i3, c cVar, e eVar, d dVar, String str14) {
        assetType.getClass();
        this.f82402a = str;
        this.b = str2;
        this.f82403c = str3;
        this.f82404d = str4;
        this.f82405e = str5;
        this.f82406f = assetType;
        this.f82407g = str6;
        this.f82408h = str7;
        this.f82409i = str8;
        this.f82410j = str9;
        this.f82411k = str10;
        this.f82412l = z;
        this.f82413m = z2;
        this.n = str11;
        this.o = str12;
        this.p = str13;
        this.q = i2;
        this.r = i3;
        this.s = cVar;
        this.t = eVar;
        this.u = dVar;
        this.v = str14;
    }

    public static f a(f fVar, c cVar, int i2) {
        String str = fVar.f82402a;
        String str2 = fVar.b;
        String str3 = fVar.f82403c;
        String str4 = fVar.f82404d;
        String str5 = fVar.f82405e;
        AssetType assetType = fVar.f82406f;
        String str6 = fVar.f82407g;
        String str7 = fVar.f82408h;
        String str8 = fVar.f82409i;
        String str9 = fVar.f82410j;
        String str10 = fVar.f82411k;
        boolean z = fVar.f82412l;
        boolean z2 = fVar.f82413m;
        String str11 = fVar.n;
        String str12 = fVar.o;
        String str13 = fVar.p;
        int i3 = fVar.q;
        int i4 = fVar.r;
        if ((i2 & 524288) != 0) {
            cVar = fVar.s;
        }
        e eVar = fVar.t;
        d dVar = (i2 & 2097152) != 0 ? fVar.u : null;
        String str14 = fVar.v;
        assetType.getClass();
        return new f(str, str2, str3, str4, str5, assetType, str6, str7, str8, str9, str10, z, z2, str11, str12, str13, i3, i4, cVar, eVar, dVar, str14);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.e(this.f82402a, fVar.f82402a) && Intrinsics.e(this.b, fVar.b) && Intrinsics.e(this.f82403c, fVar.f82403c) && Intrinsics.e(this.f82404d, fVar.f82404d) && Intrinsics.e(this.f82405e, fVar.f82405e) && this.f82406f == fVar.f82406f && Intrinsics.e(this.f82407g, fVar.f82407g) && Intrinsics.e(this.f82408h, fVar.f82408h) && Intrinsics.e(this.f82409i, fVar.f82409i) && Intrinsics.e(this.f82410j, fVar.f82410j) && Intrinsics.e(this.f82411k, fVar.f82411k) && this.f82412l == fVar.f82412l && this.f82413m == fVar.f82413m && Intrinsics.e(this.n, fVar.n) && Intrinsics.e(this.o, fVar.o) && Intrinsics.e(this.p, fVar.p) && this.q == fVar.q && this.r == fVar.r && Intrinsics.e(this.s, fVar.s) && Intrinsics.e(this.t, fVar.t) && Intrinsics.e(this.u, fVar.u) && Intrinsics.e(this.v, fVar.v);
    }

    public final int hashCode() {
        String str = this.f82402a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f82403c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f82404d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f82405e;
        int iHashCode5 = (this.f82406f.hashCode() + ((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31)) * 31;
        String str6 = this.f82407g;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f82408h;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f82409i;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f82410j;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f82411k;
        int iC = w.c(w.c((iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31, 31, this.f82412l), 31, this.f82413m);
        String str11 = this.n;
        int iHashCode10 = (iC + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.o;
        int iHashCode11 = (iHashCode10 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.p;
        int iC2 = w.c(l.b(this.r, l.b(this.q, (iHashCode11 + (str13 == null ? 0 : str13.hashCode())) * 31, 31), 31), 31, true);
        c cVar = this.s;
        int iHashCode12 = (iC2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        e eVar = this.t;
        int iHashCode13 = (iHashCode12 + (eVar == null ? 0 : eVar.hashCode())) * 31;
        d dVar = this.u;
        int iHashCode14 = (iHashCode13 + (dVar == null ? 0 : dVar.hashCode())) * 31;
        String str14 = this.v;
        return iHashCode14 + (str14 != null ? str14.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("ComposeBottomNavItem(id=", this.f82402a, ", title=", this.b, ", subtitle=");
        androidx.compose.ui.unit.a.z(sbW, this.f82403c, ", selectedIconUrl=", this.f82404d, ", unselectedIconUrl=");
        sbW.append(this.f82405e);
        sbW.append(", assetType=");
        sbW.append(this.f82406f);
        sbW.append(", selectedAssetId=");
        androidx.compose.ui.unit.a.z(sbW, this.f82407g, ", unselectedAssetId=", this.f82408h, ", selectedTextColor=");
        androidx.compose.ui.unit.a.z(sbW, this.f82409i, ", unselectedTextColor=", this.f82410j, ", deeplink=");
        androidx.compose.ui.unit.a.A(sbW, this.f82411k, ", isDefault=", this.f82412l, ", isPreSelected=");
        androidx.compose.ui.unit.a.B(sbW, this.f82413m, ", analyticsId=", this.n, ", blIdentifier=");
        androidx.compose.ui.unit.a.z(sbW, this.o, ", contentDescription=", this.p, ", selectedLottieRepeatCount=");
        l.B(this.q, this.r, ", unselectedLottieRepeatCount=", ", scaleOnClick=true, overlay=", sbW);
        sbW.append(this.s);
        sbW.append(", analytics=");
        sbW.append(this.t);
        sbW.append(", tooltipV2=");
        sbW.append(this.u);
        sbW.append(", selectedPlaceholderImageId=");
        sbW.append(this.v);
        sbW.append(")");
        return sbW.toString();
    }
}
