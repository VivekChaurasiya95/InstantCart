package in.swiggy.android.compose.search.result.filters;

import com.swiggy.assure.v1.x0;
import in.swiggy.android.commonapp_kit.deeplink.BaseLinkProcessor;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetChipType;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetSelectionType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.widget.discovery.facets.compose.kit.l f36726a;
    public final Map b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map f36727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36728d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36729e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f36730f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f36731g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f36732h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f36733i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f36734j;

    public h0(in.swiggy.android.widget.discovery.facets.compose.kit.l lVar, Map map, Map map2, String str, boolean z, boolean z2, Map map3, String str2, String str3, boolean z3) {
        map.getClass();
        map2.getClass();
        this.f36726a = lVar;
        this.b = map;
        this.f36727c = map2;
        this.f36728d = str;
        this.f36729e = z;
        this.f36730f = z2;
        this.f36731g = map3;
        this.f36732h = str2;
        this.f36733i = str3;
        this.f36734j = z3;
    }

    public static h0 a(h0 h0Var, in.swiggy.android.widget.discovery.facets.compose.kit.l lVar, Map map, Map map2, String str, Map map3, String str2, String str3, boolean z, int i2) {
        if ((i2 & 1) != 0) {
            lVar = h0Var.f36726a;
        }
        in.swiggy.android.widget.discovery.facets.compose.kit.l lVar2 = lVar;
        if ((i2 & 2) != 0) {
            map = h0Var.b;
        }
        Map map4 = map;
        Map map5 = (i2 & 4) != 0 ? h0Var.f36727c : map2;
        String str4 = (i2 & 8) != 0 ? h0Var.f36728d : str;
        boolean z2 = (i2 & 16) != 0 ? h0Var.f36729e : false;
        boolean z3 = (i2 & 32) != 0 ? h0Var.f36730f : false;
        Map map6 = (i2 & 64) != 0 ? h0Var.f36731g : map3;
        String str5 = (i2 & 128) != 0 ? h0Var.f36732h : str2;
        String str6 = (i2 & 256) != 0 ? h0Var.f36733i : str3;
        boolean z4 = (i2 & 512) != 0 ? h0Var.f36734j : z;
        h0Var.getClass();
        lVar2.getClass();
        map4.getClass();
        map5.getClass();
        map6.getClass();
        return new h0(lVar2, map4, map5, str4, z2, z3, map6, str5, str6, z4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.ArrayList] */
    public final h0 b(String str) {
        Object next;
        String str2;
        a0 a0Var;
        ?? C;
        str.getClass();
        in.swiggy.android.widget.discovery.facets.compose.kit.l lVarN = this.f36726a;
        in.swiggy.android.widget.discovery.facets.compose.kit.k kVar = lVarN.f70692e;
        if (kVar != null) {
            List<in.swiggy.android.widget.discovery.facets.compose.kit.b> list = kVar.b;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) next;
                if (Intrinsics.e(bVar.f70641a, str) && bVar.f70649j == DiscoveryFacetChipType.InlineFacet) {
                    break;
                }
            }
            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar2 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) next;
            if (bVar2 != null && (str2 = bVar2.f70642c) != null && (a0Var = (a0) this.b.get(str)) != null) {
                String str3 = a0Var.f36666a;
                Map map = this.f36727c;
                Collection collection = (List) map.get(str2);
                if (collection == null) {
                    collection = EmptyList.f87280a;
                }
                Collection collection2 = collection;
                boolean z = false;
                if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                    Iterator it2 = collection2.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (Intrinsics.e(((a0) it2.next()).f36666a, str3)) {
                            z = true;
                            break;
                        }
                    }
                } else {
                    break;
                    break;
                }
                if (z) {
                    C = new ArrayList();
                    for (Object obj : collection2) {
                        if (!Intrinsics.e(((a0) obj).f36666a, str3)) {
                            C.add(obj);
                        }
                    }
                } else {
                    C = bVar2.f70648i == DiscoveryFacetSelectionType.SingleSelect ? kotlin.collections.z.c(a0Var) : CollectionsKt.k0(a0Var, collection);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                String str4 = bVar2.r.f70663e;
                if (str4 == null || str4.length() == 0) {
                    ArrayList arrayList = new ArrayList(kotlin.collections.b0.q(list, 10));
                    for (in.swiggy.android.widget.discovery.facets.compose.kit.b bVarA : list) {
                        if (Intrinsics.e(bVarA.f70641a, str)) {
                            bVarA = in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVarA, null, null, !bVarA.f70645f, null, null, null, null, 67108831);
                        }
                        arrayList.add(bVarA);
                    }
                    lVarN = in.swiggy.android.widget.discovery.facets.compose.kit.l.n(lVarN, null, in.swiggy.android.widget.discovery.facets.compose.kit.k.a(kVar, arrayList, null, 125), BaseLinkProcessor.ACTIVITY_RESULT_CODE_MENU);
                }
                in.swiggy.android.widget.discovery.facets.compose.kit.l lVar = lVarN;
                Map mapO = kotlin.collections.p0.o(linkedHashMap);
                String str5 = bVar2.y;
                Map mapL = this.f36731g;
                if (z && C.isEmpty() && !this.f36729e) {
                    mapL = kotlin.collections.p0.l(mapL, new Pair(str2, collection));
                }
                return a(this, lVar, null, mapO, null, mapL, str5, null, false, 826);
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return this.f36726a.equals(h0Var.f36726a) && Intrinsics.e(this.b, h0Var.b) && Intrinsics.e(this.f36727c, h0Var.f36727c) && Intrinsics.e(this.f36728d, h0Var.f36728d) && this.f36729e == h0Var.f36729e && this.f36730f == h0Var.f36730f && this.f36731g.equals(h0Var.f36731g) && Intrinsics.e(this.f36732h, h0Var.f36732h) && Intrinsics.e(this.f36733i, h0Var.f36733i) && this.f36734j == h0Var.f36734j;
    }

    public final int hashCode() {
        int iD = androidx.activity.a.d(this.f36727c, androidx.activity.a.d(this.b, this.f36726a.hashCode() * 31, 31), 31);
        String str = this.f36728d;
        int iD2 = androidx.activity.a.d(this.f36731g, defpackage.w.c(defpackage.w.c((iD + (str == null ? 0 : str.hashCode())) * 31, 31, this.f36729e), 31, this.f36730f), 31);
        String str2 = this.f36732h;
        int iHashCode = (iD2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f36733i;
        return Boolean.hashCode(this.f36734j) + ((iHashCode + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SearchResultFilterState(uiItem=");
        sb.append(this.f36726a);
        sb.append(", facetsByChipId=");
        sb.append(this.b);
        sb.append(", selectedFacets=");
        sb.append(this.f36727c);
        sb.append(", sortKey=");
        sb.append(this.f36728d);
        sb.append(", isSecondaryFacet=");
        com.airbnb.lottie.compose.a.A(sb, this.f36729e, ", isSimilarRxFlow=", this.f36730f, ", deselectedFacets=");
        sb.append(this.f36731g);
        sb.append(", lastClickedFacetId=");
        sb.append(this.f36732h);
        sb.append(", tooltipChipId=");
        return x0.n(sb, this.f36733i, ", isVisible=", this.f36734j, ")");
    }
}
