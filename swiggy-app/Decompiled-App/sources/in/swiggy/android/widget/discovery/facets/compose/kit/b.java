package in.swiggy.android.widget.discovery.facets.compose.kit;

import defpackage.w;
import in.swiggy.android.widget.multisizemxn.item.n;
import io.michaelrocks.paranoid.DeobfuscatorHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f70641a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f70642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f70644e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f70645f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f70646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f70647h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final DiscoveryFacetSelectionType f70648i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DiscoveryFacetChipType f70649j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Integer f70650k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f70651l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f70652m;
    public final List n;
    public final String o;
    public final String p;
    public final boolean q;
    public final e r;
    public final a s;
    public final Set t;
    public final String u;
    public final String v;
    public final boolean w;
    public final n x;
    public final String y;

    public b(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, Integer num, DiscoveryFacetSelectionType discoveryFacetSelectionType, DiscoveryFacetChipType discoveryFacetChipType, Integer num2, boolean z3, List list, List list2, String str6, String str7, boolean z4, e eVar, a aVar, Set set, String str8, String str9, boolean z5, in.swiggy.android.dls.compose.filterchip.model.f fVar, String str10, int i2) {
        this(str, str2, (i2 & 4) != 0 ? null : str3, (i2 & 8) != 0 ? null : str4, (i2 & 16) != 0 ? null : str5, (i2 & 32) != 0 ? false : z, (i2 & 64) != 0 ? false : z2, (i2 & 128) != 0 ? null : num, (i2 & 256) != 0 ? DiscoveryFacetSelectionType.MultiSelect : discoveryFacetSelectionType, (i2 & 512) != 0 ? DiscoveryFacetChipType.InlineFacet : discoveryFacetChipType, (i2 & 1024) != 0 ? null : num2, (i2 & 4096) != 0 ? false : z3, (i2 & 8192) != 0 ? EmptyList.f87280a : list, (i2 & 16384) != 0 ? EmptyList.f87280a : list2, (32768 & i2) != 0 ? null : str6, (65536 & i2) != 0 ? null : str7, (131072 & i2) != 0 ? false : z4, (262144 & i2) != 0 ? new e(null, null, null, null, null, null, null, null, null, false, false, null, null, DeobfuscatorHelper.MAX_CHUNK_LENGTH) : eVar, (524288 & i2) != 0 ? null : aVar, (1048576 & i2) != 0 ? null : set, (2097152 & i2) != 0 ? null : str8, (4194304 & i2) != 0 ? null : str9, (8388608 & i2) != 0 ? true : z5, (16777216 & i2) != 0 ? null : fVar, (i2 & 33554432) != 0 ? null : str10);
    }

    public static b a(b bVar, String str, String str2, boolean z, Integer num, ArrayList arrayList, ArrayList arrayList2, String str3, int i2) {
        String str4 = (i2 & 1) != 0 ? bVar.f70641a : "more_filter";
        String str5 = (i2 & 2) != 0 ? bVar.b : str;
        String str6 = bVar.f70642c;
        String str7 = bVar.f70643d;
        String str8 = (i2 & 16) != 0 ? bVar.f70644e : str2;
        boolean z2 = (i2 & 32) != 0 ? bVar.f70645f : z;
        boolean z3 = bVar.f70646g;
        Integer num2 = (i2 & 128) != 0 ? bVar.f70647h : num;
        DiscoveryFacetSelectionType discoveryFacetSelectionType = bVar.f70648i;
        DiscoveryFacetChipType discoveryFacetChipType = bVar.f70649j;
        Integer num3 = bVar.f70650k;
        bVar.getClass();
        boolean z4 = bVar.f70651l;
        List list = (i2 & 8192) != 0 ? bVar.f70652m : arrayList;
        List list2 = (i2 & 16384) != 0 ? bVar.n : arrayList2;
        String str9 = bVar.o;
        String str10 = bVar.p;
        boolean z5 = bVar.q;
        e eVar = bVar.r;
        a aVar = bVar.s;
        Set set = bVar.t;
        String str11 = bVar.u;
        String str12 = bVar.v;
        boolean z6 = bVar.w;
        n nVar = bVar.x;
        String str13 = (i2 & 33554432) != 0 ? bVar.y : str3;
        bVar.getClass();
        str4.getClass();
        str5.getClass();
        discoveryFacetSelectionType.getClass();
        discoveryFacetChipType.getClass();
        list.getClass();
        list2.getClass();
        eVar.getClass();
        return new b(str4, str5, str6, str7, str8, z2, z3, num2, discoveryFacetSelectionType, discoveryFacetChipType, num3, z4, list, list2, str9, str10, z5, eVar, aVar, set, str11, str12, z6, nVar, str13);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return Intrinsics.e(this.f70641a, bVar.f70641a) && Intrinsics.e(this.b, bVar.b) && Intrinsics.e(this.f70642c, bVar.f70642c) && Intrinsics.e(this.f70643d, bVar.f70643d) && Intrinsics.e(this.f70644e, bVar.f70644e) && this.f70645f == bVar.f70645f && this.f70646g == bVar.f70646g && Intrinsics.e(this.f70647h, bVar.f70647h) && this.f70648i == bVar.f70648i && this.f70649j == bVar.f70649j && Intrinsics.e(this.f70650k, bVar.f70650k) && this.f70651l == bVar.f70651l && Intrinsics.e(this.f70652m, bVar.f70652m) && Intrinsics.e(this.n, bVar.n) && Intrinsics.e(this.o, bVar.o) && Intrinsics.e(this.p, bVar.p) && this.q == bVar.q && Intrinsics.e(this.r, bVar.r) && Intrinsics.e(this.s, bVar.s) && Intrinsics.e(this.t, bVar.t) && Intrinsics.e(this.u, bVar.u) && Intrinsics.e(this.v, bVar.v) && this.w == bVar.w && Intrinsics.e(this.x, bVar.x) && Intrinsics.e(this.y, bVar.y);
    }

    public final int hashCode() {
        int iB = w.b(this.f70641a.hashCode() * 31, 31, this.b);
        String str = this.f70642c;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f70643d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f70644e;
        int iC = w.c(w.c((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.f70645f), 31, this.f70646g);
        Integer num = this.f70647h;
        int iHashCode3 = (this.f70649j.hashCode() + ((this.f70648i.hashCode() + ((iC + (num == null ? 0 : num.hashCode())) * 31)) * 31)) * 31;
        Integer num2 = this.f70650k;
        int iD = androidx.camera.camera2.internal.l.d(androidx.camera.camera2.internal.l.d(w.c(w.c((iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31, 31, false), 31, this.f70651l), 31, this.f70652m), 31, this.n);
        String str4 = this.o;
        int iHashCode4 = (iD + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.p;
        int iHashCode5 = (this.r.hashCode() + w.c((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31, 31, this.q)) * 31;
        a aVar = this.s;
        int iHashCode6 = (iHashCode5 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        Set set = this.t;
        int iHashCode7 = (iHashCode6 + (set == null ? 0 : set.hashCode())) * 31;
        String str6 = this.u;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.v;
        int iC2 = w.c((iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31, 31, this.w);
        n nVar = this.x;
        int iHashCode9 = (iC2 + (nVar == null ? 0 : nVar.hashCode())) * 31;
        String str8 = this.y;
        return iHashCode9 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbW = w.w("DiscoveryFacetChipUiModel(id=", this.f70641a, ", title=", this.b, ", groupId=");
        androidx.compose.ui.unit.a.z(sbW, this.f70642c, ", facetId=", this.f70643d, ", sortKey=");
        androidx.compose.ui.unit.a.A(sbW, this.f70644e, ", selected=", this.f70645f, ", defaultSelection=");
        sbW.append(this.f70646g);
        sbW.append(", selectedCount=");
        sbW.append(this.f70647h);
        sbW.append(", selectionType=");
        sbW.append(this.f70648i);
        sbW.append(", chipType=");
        sbW.append(this.f70649j);
        sbW.append(", ranking=");
        sbW.append(this.f70650k);
        sbW.append(", isDeselectionDisabled=false, isSmartFilter=");
        sbW.append(this.f70651l);
        sbW.append(", requestSelections=");
        com.google.android.gms.internal.ads.a.y(sbW, this.f70652m, ", dropdownOptions=", this.n, ", dropdownActionText=");
        androidx.compose.ui.unit.a.z(sbW, this.o, ", placeholderTitle=", this.p, ", applyDefaultSelectionOnFirstTap=");
        sbW.append(this.q);
        sbW.append(", visual=");
        sbW.append(this.r);
        sbW.append(", analytics=");
        sbW.append(this.s);
        sbW.append(", defaultSortKeys=");
        sbW.append(this.t);
        sbW.append(", contentDescription=");
        androidx.compose.ui.unit.a.z(sbW, this.u, ", actionLabel=", this.v, ", selectedSortTextIsPrimary=");
        sbW.append(this.w);
        sbW.append(", inlineLogo=");
        sbW.append(this.x);
        sbW.append(", xmlScrollId=");
        return androidx.camera.camera2.internal.l.v(sbW, this.y, ")");
    }

    public b(String str, String str2, String str3, String str4, String str5, boolean z, boolean z2, Integer num, DiscoveryFacetSelectionType discoveryFacetSelectionType, DiscoveryFacetChipType discoveryFacetChipType, Integer num2, boolean z3, List list, List list2, String str6, String str7, boolean z4, e eVar, a aVar, Set set, String str8, String str9, boolean z5, n nVar, String str10) {
        str.getClass();
        str2.getClass();
        discoveryFacetSelectionType.getClass();
        discoveryFacetChipType.getClass();
        list.getClass();
        list2.getClass();
        eVar.getClass();
        this.f70641a = str;
        this.b = str2;
        this.f70642c = str3;
        this.f70643d = str4;
        this.f70644e = str5;
        this.f70645f = z;
        this.f70646g = z2;
        this.f70647h = num;
        this.f70648i = discoveryFacetSelectionType;
        this.f70649j = discoveryFacetChipType;
        this.f70650k = num2;
        this.f70651l = z3;
        this.f70652m = list;
        this.n = list2;
        this.o = str6;
        this.p = str7;
        this.q = z4;
        this.r = eVar;
        this.s = aVar;
        this.t = set;
        this.u = str8;
        this.v = str9;
        this.w = z5;
        this.x = nVar;
        this.y = str10;
    }
}
