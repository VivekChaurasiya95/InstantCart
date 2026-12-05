package in.swiggy.android.menupage.deeplinks.processor;

import androidx.camera.camera2.internal.l;
import defpackage.w;
import in.swiggy.android.deeplinkactivity.MenuComposeKillSwitchReason;
import in.swiggy.android.tejas.feature.menu.FlowContext;
import in.swiggy.android.tejas.feature.menu.PostableMenuRequest;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public final String A;
    public final String B;
    public final boolean C;
    public final String D;
    public final String E;
    public final String F;
    public final Long G;
    public final String H;
    public final String I;
    public final List J;
    public final Long K;
    public final Long L;
    public final Long M;
    public final String N;
    public final FlowContext O;
    public final String P;
    public final List Q;
    public final HashMap R;
    public final PostableMenuRequest S;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f56220a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final MenuComposeKillSwitchReason f56221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f56222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f56223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f56224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f56225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f56226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f56227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f56228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f56229k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f56230l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f56231m;
    public final String n;
    public final String o;
    public final String p;
    public final boolean q;
    public final String r;
    public final String s;
    public final String t;
    public final String u;
    public final Integer v;
    public final String w;
    public final String x;
    public final String y;
    public final String z;

    public a(Class cls, boolean z, MenuComposeKillSwitchReason menuComposeKillSwitchReason, boolean z2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z3, String str13, String str14, String str15, String str16, Integer num, String str17, String str18, String str19, String str20, String str21, String str22, boolean z4, String str23, String str24, String str25, Long l2, String str26, String str27, List list, Long l3, Long l4, Long l5, String str28, FlowContext flowContext, String str29, List list2, HashMap map, PostableMenuRequest postableMenuRequest) {
        cls.getClass();
        list.getClass();
        str29.getClass();
        list2.getClass();
        this.f56220a = cls;
        this.b = z;
        this.f56221c = menuComposeKillSwitchReason;
        this.f56222d = z2;
        this.f56223e = str;
        this.f56224f = str2;
        this.f56225g = str3;
        this.f56226h = str4;
        this.f56227i = str5;
        this.f56228j = str6;
        this.f56229k = str7;
        this.f56230l = str8;
        this.f56231m = str9;
        this.n = str10;
        this.o = str11;
        this.p = str12;
        this.q = z3;
        this.r = str13;
        this.s = str14;
        this.t = str15;
        this.u = str16;
        this.v = num;
        this.w = str17;
        this.x = str18;
        this.y = str19;
        this.z = str20;
        this.A = str21;
        this.B = str22;
        this.C = z4;
        this.D = str23;
        this.E = str24;
        this.F = str25;
        this.G = l2;
        this.H = str26;
        this.I = str27;
        this.J = list;
        this.K = l3;
        this.L = l4;
        this.M = l5;
        this.N = str28;
        this.O = flowContext;
        this.P = str29;
        this.Q = list2;
        this.R = map;
        this.S = postableMenuRequest;
    }

    public final String A() {
        return this.o;
    }

    public final String B() {
        return this.u;
    }

    public final String C() {
        return this.r;
    }

    public final boolean D() {
        return this.b;
    }

    public final String E() {
        return this.f56225g;
    }

    public final String F() {
        return this.f56223e;
    }

    public final String G() {
        return this.f56224f;
    }

    public final Long H() {
        return this.K;
    }

    public final String I() {
        return this.p;
    }

    public final String J() {
        return this.f56230l;
    }

    public final String K() {
        return this.f56231m;
    }

    public final String L() {
        return this.s;
    }

    public final String M() {
        return this.f56228j;
    }

    public final List N() {
        return this.Q;
    }

    public final Class O() {
        return this.f56220a;
    }

    public final boolean P() {
        return this.C;
    }

    public final boolean Q() {
        return this.q;
    }

    public final boolean R() {
        return this.f56222d;
    }

    public final String a() {
        return this.f56227i;
    }

    public final String b() {
        return this.x;
    }

    public final String c() {
        return this.E;
    }

    public final Long d() {
        return this.G;
    }

    public final String e() {
        return this.D;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return Intrinsics.e(this.f56220a, aVar.f56220a) && this.b == aVar.b && this.f56221c == aVar.f56221c && this.f56222d == aVar.f56222d && Intrinsics.e(this.f56223e, aVar.f56223e) && Intrinsics.e(this.f56224f, aVar.f56224f) && Intrinsics.e(this.f56225g, aVar.f56225g) && Intrinsics.e(this.f56226h, aVar.f56226h) && Intrinsics.e(this.f56227i, aVar.f56227i) && Intrinsics.e(this.f56228j, aVar.f56228j) && Intrinsics.e(this.f56229k, aVar.f56229k) && Intrinsics.e(this.f56230l, aVar.f56230l) && Intrinsics.e(this.f56231m, aVar.f56231m) && Intrinsics.e(this.n, aVar.n) && Intrinsics.e(this.o, aVar.o) && Intrinsics.e(this.p, aVar.p) && this.q == aVar.q && Intrinsics.e(this.r, aVar.r) && Intrinsics.e(this.s, aVar.s) && Intrinsics.e(this.t, aVar.t) && Intrinsics.e(this.u, aVar.u) && Intrinsics.e(this.v, aVar.v) && Intrinsics.e(this.w, aVar.w) && Intrinsics.e(this.x, aVar.x) && Intrinsics.e(this.y, aVar.y) && Intrinsics.e(this.z, aVar.z) && Intrinsics.e(this.A, aVar.A) && Intrinsics.e(this.B, aVar.B) && this.C == aVar.C && Intrinsics.e(this.D, aVar.D) && Intrinsics.e(this.E, aVar.E) && Intrinsics.e(this.F, aVar.F) && Intrinsics.e(this.G, aVar.G) && Intrinsics.e(this.H, aVar.H) && Intrinsics.e(this.I, aVar.I) && Intrinsics.e(this.J, aVar.J) && Intrinsics.e(this.K, aVar.K) && Intrinsics.e(this.L, aVar.L) && Intrinsics.e(this.M, aVar.M) && Intrinsics.e(this.N, aVar.N) && Intrinsics.e(this.O, aVar.O) && Intrinsics.e(this.P, aVar.P) && Intrinsics.e(this.Q, aVar.Q) && Intrinsics.e(this.R, aVar.R) && this.S == aVar.S;
        }
        return false;
    }

    public final String f() {
        return this.F;
    }

    public final String g() {
        return this.B;
    }

    public final Long h() {
        return this.L;
    }

    public final int hashCode() {
        int iC = w.c(this.f56220a.hashCode() * 31, 31, this.b);
        MenuComposeKillSwitchReason menuComposeKillSwitchReason = this.f56221c;
        int iC2 = w.c((iC + (menuComposeKillSwitchReason == null ? 0 : menuComposeKillSwitchReason.hashCode())) * 31, 31, this.f56222d);
        String str = this.f56223e;
        int iHashCode = (iC2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f56224f;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f56225g;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f56226h;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f56227i;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f56228j;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f56229k;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f56230l;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f56231m;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.n;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.o;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.p;
        int iC3 = w.c((iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31, 31, this.q);
        String str13 = this.r;
        int iHashCode12 = (iC3 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.s;
        int iHashCode13 = (iHashCode12 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.t;
        int iHashCode14 = (iHashCode13 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.u;
        int iHashCode15 = (iHashCode14 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Integer num = this.v;
        int iHashCode16 = (iHashCode15 + (num == null ? 0 : num.hashCode())) * 31;
        String str17 = this.w;
        int iHashCode17 = (iHashCode16 + (str17 == null ? 0 : str17.hashCode())) * 31;
        String str18 = this.x;
        int iHashCode18 = (iHashCode17 + (str18 == null ? 0 : str18.hashCode())) * 31;
        String str19 = this.y;
        int iHashCode19 = (iHashCode18 + (str19 == null ? 0 : str19.hashCode())) * 31;
        String str20 = this.z;
        int iHashCode20 = (iHashCode19 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.A;
        int iHashCode21 = (iHashCode20 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.B;
        int iC4 = w.c((iHashCode21 + (str22 == null ? 0 : str22.hashCode())) * 31, 31, this.C);
        String str23 = this.D;
        int iHashCode22 = (iC4 + (str23 == null ? 0 : str23.hashCode())) * 31;
        String str24 = this.E;
        int iHashCode23 = (iHashCode22 + (str24 == null ? 0 : str24.hashCode())) * 31;
        String str25 = this.F;
        int iHashCode24 = (iHashCode23 + (str25 == null ? 0 : str25.hashCode())) * 31;
        Long l2 = this.G;
        int iHashCode25 = (iHashCode24 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str26 = this.H;
        int iHashCode26 = (iHashCode25 + (str26 == null ? 0 : str26.hashCode())) * 31;
        String str27 = this.I;
        int iD = l.d((iHashCode26 + (str27 == null ? 0 : str27.hashCode())) * 31, 31, this.J);
        Long l3 = this.K;
        int iHashCode27 = (iD + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.L;
        int iHashCode28 = (iHashCode27 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.M;
        int iHashCode29 = (iHashCode28 + (l5 == null ? 0 : l5.hashCode())) * 31;
        String str28 = this.N;
        int iHashCode30 = (iHashCode29 + (str28 == null ? 0 : str28.hashCode())) * 31;
        FlowContext flowContext = this.O;
        int iD2 = l.d(w.b((iHashCode30 + (flowContext == null ? 0 : flowContext.hashCode())) * 31, 31, this.P), 31, this.Q);
        HashMap map = this.R;
        return this.S.hashCode() + ((iD2 + (map != null ? map.hashCode() : 0)) * 31);
    }

    public final String i() {
        return this.N;
    }

    public final FlowContext j() {
        return this.O;
    }

    public final String k() {
        return this.I;
    }

    public final String l() {
        return this.H;
    }

    public final String m() {
        return this.f56226h;
    }

    public final Integer n() {
        return this.v;
    }

    public final String o() {
        return this.P;
    }

    public final String p() {
        return this.t;
    }

    public final String q() {
        return this.y;
    }

    public final String r() {
        return this.z;
    }

    public final String s() {
        return this.n;
    }

    public final HashMap t() {
        return this.R;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MenuDeepLinkParams(targetActivity=");
        sb.append(this.f56220a);
        sb.append(", showChrome=");
        sb.append(this.b);
        sb.append(", isComposeBlockedByKillSwitch=");
        sb.append(this.f56221c);
        sb.append(", isSld=");
        sb.append(this.f56222d);
        sb.append(", source=");
        androidx.compose.ui.unit.a.z(sb, this.f56223e, ", sourceRequestId=", this.f56224f, ", slug=");
        androidx.compose.ui.unit.a.z(sb, this.f56225g, ", id=", this.f56226h, ", brandId=");
        androidx.compose.ui.unit.a.z(sb, this.f56227i, ", tab=", this.f56228j, ", query=");
        androidx.compose.ui.unit.a.z(sb, this.f56229k, ", submitAction=", this.f56230l, ", suggestType=");
        androidx.compose.ui.unit.a.z(sb, this.f56231m, ", metaData=", this.n, ", restId=");
        androidx.compose.ui.unit.a.z(sb, this.o, ", subSource=", this.p, ", isPromoted=");
        androidx.compose.ui.unit.a.B(sb, this.q, ", sessionRef=", this.r, ", suggestionTitle=");
        androidx.compose.ui.unit.a.z(sb, this.s, ", launchedFromMagicCart=", this.t, ", restaurantMetaData=");
        androidx.activity.a.y(this.v, this.u, ", kidsCategoryFrequencyCapping=", ", offerIds=", sb);
        androidx.compose.ui.unit.a.z(sb, this.w, ", collectionId=", this.x, ", menuItemId=");
        androidx.compose.ui.unit.a.z(sb, this.y, ", menuScrollIdentifierId=", this.z, ", qrEnabled=");
        androidx.compose.ui.unit.a.z(sb, this.A, ", ctxJson=", this.B, ", isFromReorderWidget=");
        androidx.compose.ui.unit.a.B(sb, this.C, ", comparisonFixtureFile=", this.D, ", comparisonCrossSellFixtureFile=");
        androidx.compose.ui.unit.a.z(sb, this.E, ", comparisonFixtureId=", this.F, ", comparisonFixtureDelayMs=");
        sb.append(this.G);
        sb.append(", groupCartId=");
        sb.append(this.H);
        sb.append(", groupCartHost=");
        androidx.activity.a.A(sb, this.I, ", requestContexts=", this.J, ", startTime=");
        sb.append(this.K);
        sb.append(", endTime=");
        sb.append(this.L);
        sb.append(", offsetTime=");
        sb.append(this.M);
        sb.append(", flow=");
        sb.append(this.N);
        sb.append(", flowContext=");
        sb.append(this.O);
        sb.append(", launchSource=");
        sb.append(this.P);
        sb.append(", tabs=");
        sb.append(this.Q);
        sb.append(", navigationMetaMap=");
        sb.append(this.R);
        sb.append(", postableMenuRequest=");
        sb.append(this.S);
        sb.append(")");
        return sb.toString();
    }

    public final String u() {
        return this.w;
    }

    public final Long v() {
        return this.M;
    }

    public final PostableMenuRequest w() {
        return this.S;
    }

    public final String x() {
        return this.A;
    }

    public final String y() {
        return this.f56229k;
    }

    public final List z() {
        return this.J;
    }
}
