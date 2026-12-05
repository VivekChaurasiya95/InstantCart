package in.swiggy.android.compose.search.result;

import com.newrelic.agent.android.logging.MessageValidator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.p0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class b0 {
    public final String A;
    public final String B;
    public final boolean C;
    public final Map D;
    public final boolean E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36559a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.compose.search.contract.n f36560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36561d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f36562e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f36563f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f36564g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f36565h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f36566i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f36567j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final List f36568k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f36569l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f36570m;
    public final String n;
    public final String o;
    public final String p;
    public final String q;
    public final Map r;
    public final String s;
    public final Map t;
    public final Map u;
    public final String v;
    public final Map w;
    public final boolean x;
    public final String y;
    public final String z;

    public /* synthetic */ b0(String str, String str2, in.swiggy.android.compose.search.contract.n nVar, String str3, String str4, String str5, boolean z, String str6, boolean z2, List list, List list2, ListBuilder listBuilder, String str7, String str8, String str9, Map map, String str10, LinkedHashMap linkedHashMap, String str11, String str12, String str13, boolean z3, Map map2, int i2) {
        this(str, str2, nVar, str3, str4, str5, null, z, str6, z2, list, list2, listBuilder, "FOOD", (i2 & 16384) != 0 ? null : str7, (32768 & i2) != 0 ? null : str8, (65536 & i2) != 0 ? null : str9, (131072 & i2) != 0 ? null : map, (262144 & i2) != 0 ? null : str10, (524288 & i2) != 0 ? null : linkedHashMap, null, null, p0.c(), false, (16777216 & i2) != 0 ? null : str11, (33554432 & i2) != 0 ? null : str12, (67108864 & i2) != 0 ? null : str13, (134217728 & i2) != 0 ? null : "SEARCH_SUBMIT_FEEDBACK", (268435456 & i2) != 0 ? false : z3, (i2 & 536870912) != 0 ? null : map2, false);
    }

    public static b0 a(b0 b0Var, String str, in.swiggy.android.compose.search.contract.n nVar, boolean z, List list, ListBuilder listBuilder, String str2, Map map, String str3, Map map2, Map map3, String str4, Map map4, boolean z2, String str5, String str6, String str7, Map map5, boolean z3, int i2) {
        String str8 = b0Var.f36559a;
        String str9 = (i2 & 2) != 0 ? b0Var.b : str;
        in.swiggy.android.compose.search.contract.n nVar2 = (i2 & 4) != 0 ? b0Var.f36560c : nVar;
        String str10 = b0Var.f36561d;
        String str11 = str9;
        in.swiggy.android.compose.search.contract.n nVar3 = nVar2;
        String str12 = b0Var.f36562e;
        String str13 = (i2 & 32) != 0 ? b0Var.f36563f : null;
        String str14 = (i2 & 64) != 0 ? b0Var.f36564g : null;
        boolean z4 = (i2 & 128) != 0 ? b0Var.f36565h : z;
        String str15 = b0Var.f36566i;
        String str16 = str13;
        String str17 = str14;
        boolean z5 = z4;
        boolean z6 = b0Var.f36567j;
        List list2 = (i2 & 1024) != 0 ? b0Var.f36568k : list;
        List list3 = b0Var.f36569l;
        List list4 = (i2 & 4096) != 0 ? b0Var.f36570m : listBuilder;
        String str18 = b0Var.n;
        List list5 = list2;
        List list6 = list4;
        String str19 = b0Var.o;
        String str20 = (i2 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? b0Var.p : str2;
        String str21 = b0Var.q;
        Map map6 = (i2 & 131072) != 0 ? b0Var.r : map;
        String str22 = (i2 & 262144) != 0 ? b0Var.s : str3;
        Map map7 = (i2 & 524288) != 0 ? b0Var.t : map2;
        Map map8 = (i2 & 1048576) != 0 ? b0Var.u : map3;
        String str23 = (i2 & 2097152) != 0 ? b0Var.v : str4;
        Map map9 = (i2 & 4194304) != 0 ? b0Var.w : map4;
        boolean z7 = (i2 & 8388608) != 0 ? b0Var.x : z2;
        String str24 = (i2 & 16777216) != 0 ? b0Var.y : str5;
        String str25 = (i2 & 33554432) != 0 ? b0Var.z : str6;
        String str26 = (i2 & 67108864) != 0 ? b0Var.A : str7;
        String str27 = b0Var.B;
        boolean z8 = b0Var.C;
        Map map10 = (i2 & 536870912) != 0 ? b0Var.D : map5;
        boolean z9 = (i2 & 1073741824) != 0 ? b0Var.E : z3;
        b0Var.getClass();
        str8.getClass();
        str11.getClass();
        nVar3.getClass();
        str10.getClass();
        str12.getClass();
        str15.getClass();
        list5.getClass();
        list3.getClass();
        list6.getClass();
        str18.getClass();
        map9.getClass();
        return new b0(str8, str11, nVar3, str10, str12, str16, str17, z5, str15, z6, list5, list3, list6, str18, str19, str20, str21, map6, str22, map7, map8, str23, map9, z7, str24, str25, str26, str27, z8, map10, z9);
    }

    public final String b() {
        return this.B;
    }

    public final Map c() {
        return this.D;
    }

    public final String d() {
        return this.b;
    }

    public final boolean e() {
        return this.E;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.e(this.f36559a, b0Var.f36559a) && Intrinsics.e(this.b, b0Var.b) && Intrinsics.e(this.f36560c, b0Var.f36560c) && Intrinsics.e(this.f36561d, b0Var.f36561d) && Intrinsics.e(this.f36562e, b0Var.f36562e) && Intrinsics.e(this.f36563f, b0Var.f36563f) && Intrinsics.e(this.f36564g, b0Var.f36564g) && this.f36565h == b0Var.f36565h && Intrinsics.e(this.f36566i, b0Var.f36566i) && this.f36567j == b0Var.f36567j && Intrinsics.e(this.f36568k, b0Var.f36568k) && Intrinsics.e(this.f36569l, b0Var.f36569l) && Intrinsics.e(this.f36570m, b0Var.f36570m) && Intrinsics.e(this.n, b0Var.n) && Intrinsics.e(this.o, b0Var.o) && Intrinsics.e(this.p, b0Var.p) && Intrinsics.e(this.q, b0Var.q) && Intrinsics.e(this.r, b0Var.r) && Intrinsics.e(this.s, b0Var.s) && Intrinsics.e(this.t, b0Var.t) && Intrinsics.e(this.u, b0Var.u) && Intrinsics.e(this.v, b0Var.v) && Intrinsics.e(this.w, b0Var.w) && this.x == b0Var.x && Intrinsics.e(this.y, b0Var.y) && Intrinsics.e(this.z, b0Var.z) && Intrinsics.e(this.A, b0Var.A) && Intrinsics.e(this.B, b0Var.B) && this.C == b0Var.C && Intrinsics.e(this.D, b0Var.D) && this.E == b0Var.E;
    }

    public final int hashCode() {
        int iB = defpackage.w.b(defpackage.w.b((this.f36560c.hashCode() + defpackage.w.b(this.f36559a.hashCode() * 31, 31, this.b)) * 31, 31, this.f36561d), 31, this.f36562e);
        String str = this.f36563f;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f36564g;
        int iB2 = defpackage.w.b(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(defpackage.w.c(defpackage.w.b(defpackage.w.c((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f36565h), 31, this.f36566i), 31, this.f36567j), 31, this.f36568k), 31, this.f36569l), 31, this.f36570m), 31, this.n);
        String str3 = this.o;
        int iHashCode2 = (iB2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.p;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.q;
        int iHashCode4 = (iHashCode3 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Map map = this.r;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        String str6 = this.s;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Map map2 = this.t;
        int iHashCode7 = (iHashCode6 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map map3 = this.u;
        int iHashCode8 = (iHashCode7 + (map3 == null ? 0 : map3.hashCode())) * 31;
        String str7 = this.v;
        int iC = defpackage.w.c(androidx.activity.a.d(this.w, (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31, 31), 31, this.x);
        String str8 = this.y;
        int iHashCode9 = (iC + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.z;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.A;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.B;
        int iC2 = defpackage.w.c((iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31, 31, this.C);
        Map map4 = this.D;
        return Boolean.hashCode(this.E) + ((iC2 + (map4 != null ? map4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbW = defpackage.w.w("SearchResultRequest(query=", this.f36559a, ", tabId=", this.b, ", location=");
        sbW.append(this.f36560c);
        sbW.append(", trackingId=");
        sbW.append(this.f36561d);
        sbW.append(", submitAction=");
        androidx.compose.ui.unit.a.z(sbW, this.f36562e, ", metadata=", this.f36563f, ", suggestionType=");
        androidx.compose.ui.unit.a.A(sbW, this.f36564g, ", sldEnabled=", this.f36565h, ", queryUniqueId=");
        androidx.compose.ui.unit.a.A(sbW, this.f36566i, ", redirection=", this.f36567j, ", supportedTabIds=");
        com.google.android.gms.internal.ads.a.y(sbW, this.f36568k, ", activeMarketplaces=", this.f36569l, ", supportedMarketplaces=");
        androidx.activity.a.B(sbW, this.f36570m, ", categoryPage=", this.n, ", trySpellCorrection=");
        androidx.compose.ui.unit.a.z(sbW, this.o, ", category=", this.p, ", searchOperation=");
        sbW.append(this.q);
        sbW.append(", metadataMap=");
        sbW.append(this.r);
        sbW.append(", entityType=");
        sbW.append(this.s);
        sbW.append(", facets=");
        sbW.append(this.t);
        sbW.append(", secondaryFacets=");
        sbW.append(this.u);
        sbW.append(", sortKey=");
        sbW.append(this.v);
        sbW.append(", deselectedFacets=");
        sbW.append(this.w);
        sbW.append(", isSimilarRxFlow=");
        sbW.append(this.x);
        sbW.append(", userSignalKey=");
        androidx.compose.ui.unit.a.z(sbW, this.y, ", userSignalValue=", this.z, ", rememberUserSignal=");
        androidx.compose.ui.unit.a.z(sbW, this.A, ", collectionId=", this.B, ", aiSearch=");
        sbW.append(this.C);
        sbW.append(", guidedFacets=");
        sbW.append(this.D);
        sbW.append(", isFacetEditRequest=");
        return defpackage.w.q(sbW, this.E, ")");
    }

    public b0(String str, String str2, in.swiggy.android.compose.search.contract.n nVar, String str3, String str4, String str5, String str6, boolean z, String str7, boolean z2, List list, List list2, List list3, String str8, String str9, String str10, String str11, Map map, String str12, Map map2, Map map3, String str13, Map map4, boolean z3, String str14, String str15, String str16, String str17, boolean z4, Map map5, boolean z5) {
        str.getClass();
        nVar.getClass();
        str7.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        this.f36559a = str;
        this.b = str2;
        this.f36560c = nVar;
        this.f36561d = str3;
        this.f36562e = str4;
        this.f36563f = str5;
        this.f36564g = str6;
        this.f36565h = z;
        this.f36566i = str7;
        this.f36567j = z2;
        this.f36568k = list;
        this.f36569l = list2;
        this.f36570m = list3;
        this.n = str8;
        this.o = str9;
        this.p = str10;
        this.q = str11;
        this.r = map;
        this.s = str12;
        this.t = map2;
        this.u = map3;
        this.v = str13;
        this.w = map4;
        this.x = z3;
        this.y = str14;
        this.z = str15;
        this.A = str16;
        this.B = str17;
        this.C = z4;
        this.D = map5;
        this.E = z5;
    }
}
