package in.swiggy.android.widget.discovery.facets.compose.factory;

import androidx.work.impl.model.p;
import com.newrelic.agent.android.instrumentation.JSONObjectInstrumentation;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import defpackage.w;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.MultiLevelFacetType;
import in.swiggy.android.tejas.feature.listing.facets.model.UIType;
import in.swiggy.android.tejas.feature.listing.facets.model.i;
import in.swiggy.android.tejas.feature.listing.facets.model.k;
import in.swiggy.android.tejas.feature.listing.facets.model.l;
import in.swiggy.android.tejas.feature.listing.facets.model.n;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetChipType;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetSelectionType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.z;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.tejas.feature.listing.facets.model.b f70574a;
    public final in.swiggy.android.widget.discovery.facets.compose.kit.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f70575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f70576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BusinessLine f70577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f70578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f70579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final LinkedHashMap f70580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f70581i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f70582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashMap f70583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ g f70584l;

    public e(g gVar, in.swiggy.android.tejas.feature.listing.facets.model.b bVar, in.swiggy.android.widget.discovery.facets.compose.kit.a aVar, boolean z, String str, BusinessLine businessLine) {
        Object next;
        businessLine.getClass();
        this.f70584l = gVar;
        this.f70574a = bVar;
        this.b = aVar;
        this.f70575c = z;
        this.f70576d = str;
        this.f70577e = businessLine;
        this.f70578f = new ArrayList();
        this.f70579g = new ArrayList();
        this.f70580h = new LinkedHashMap();
        List listL = bVar.a().l();
        if (listL != null) {
            Iterator it = listL.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((n) next).h());
        }
        this.f70581i = 1;
        this.f70582j = 1;
        this.f70583k = new LinkedHashMap();
    }

    public static void c(List list, boolean z) {
        Object obj;
        Object next;
        if (list.isEmpty()) {
            return;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list2) {
            if (((in.swiggy.android.widget.discovery.facets.compose.kit.b) obj2).f70649j == DiscoveryFacetChipType.SortOption) {
                arrayList.add(obj2);
            }
        }
        ArrayList<in.swiggy.android.widget.discovery.facets.compose.kit.b> arrayList2 = new ArrayList();
        for (Object obj3 : list2) {
            if (((in.swiggy.android.widget.discovery.facets.compose.kit.b) obj3).f70649j == DiscoveryFacetChipType.SortMenu) {
                arrayList2.add(obj3);
            }
        }
        ArrayList<in.swiggy.android.widget.discovery.facets.compose.kit.b> arrayList3 = new ArrayList();
        for (Object obj4 : list2) {
            DiscoveryFacetChipType discoveryFacetChipType = ((in.swiggy.android.widget.discovery.facets.compose.kit.b) obj4).f70649j;
            if (discoveryFacetChipType != DiscoveryFacetChipType.SortOption && discoveryFacetChipType != DiscoveryFacetChipType.SortMenu) {
                arrayList3.add(obj4);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int i2 = 0;
        int i3 = 0;
        for (in.swiggy.android.widget.discovery.facets.compose.kit.b bVar : arrayList3) {
            if (g(bVar)) {
                int size = arrayList4.size();
                if (i3 <= size) {
                    size = i3;
                }
                arrayList4.add(size, bVar);
                i3++;
            } else {
                arrayList4.add(bVar);
            }
        }
        arrayList4.addAll(arrayList);
        for (in.swiggy.android.widget.discovery.facets.compose.kit.b bVar2 : arrayList2) {
            if (bVar2.f70645f) {
                int size2 = arrayList4.size();
                if (i3 <= size2) {
                    size2 = i3;
                }
                arrayList4.add(size2, bVar2);
                i3++;
            } else {
                arrayList4.add(bVar2);
            }
        }
        Iterator it = arrayList4.iterator();
        do {
            obj = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((in.swiggy.android.widget.discovery.facets.compose.kit.b) next).f70649j != DiscoveryFacetChipType.Filter);
        in.swiggy.android.widget.discovery.facets.compose.kit.b bVar3 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) next;
        if (bVar3 != null) {
            arrayList4.remove(bVar3);
            arrayList4.add(0, bVar3);
        }
        if (z) {
            for (Object obj5 : arrayList4) {
                if (((in.swiggy.android.widget.discovery.facets.compose.kit.b) obj5).f70649j == DiscoveryFacetChipType.SortMenu) {
                    obj = obj5;
                    break;
                }
            }
            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar4 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj;
            if (bVar4 != null) {
                arrayList4.remove(bVar4);
                int size3 = arrayList4.size();
                if (1 <= size3) {
                    size3 = 1;
                }
                arrayList4.add(size3, bVar4);
            }
        }
        if (!arrayList4.isEmpty()) {
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                if (((in.swiggy.android.widget.discovery.facets.compose.kit.b) it2.next()).f70649j == DiscoveryFacetChipType.Filter) {
                    i2 = 1;
                    break;
                }
            }
        }
        if (!arrayList4.isEmpty()) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                if (((in.swiggy.android.widget.discovery.facets.compose.kit.b) it3.next()).f70649j == DiscoveryFacetChipType.SortMenu) {
                    i2++;
                    break;
                }
            }
        }
        while (i2 < arrayList4.size() && g((in.swiggy.android.widget.discovery.facets.compose.kit.b) arrayList4.get(i2))) {
            i2++;
        }
        list.clear();
        list.addAll(arrayList4);
        h(i2, list);
    }

    public static boolean e(in.swiggy.android.tejas.feature.listing.facets.model.e eVar) {
        l lVarN = eVar.n();
        if (lVarN == null) {
            return false;
        }
        return (Intrinsics.e(lVarN.getSelectedMin(), lVarN.getMin()) && Intrinsics.e(lVarN.getSelectedMax(), lVarN.getMax())) ? false : true;
    }

    public static boolean g(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar) {
        if (!bVar.f70645f) {
            return false;
        }
        int i2 = d.f70573a[bVar.f70649j.ordinal()];
        return i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4;
    }

    public static void h(int i2, List list) {
        if (list.size() <= i2) {
            return;
        }
        List listE0 = CollectionsKt.E0(list.subList(0, i2));
        List listSubList = list.subList(i2, list.size());
        ArrayList arrayList = new ArrayList(b0.q(listSubList, 10));
        int i3 = 0;
        for (Object obj : listSubList) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                a0.p();
                throw null;
            }
            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj;
            arrayList.add(new i(i3 + i2, bVar.f70650k, bVar));
            i3 = i4;
        }
        List listS0 = CollectionsKt.s0(kotlin.comparisons.a.a(new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(6), new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(7), new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(8)), arrayList);
        ArrayList arrayList2 = new ArrayList(b0.q(listS0, 10));
        Iterator it = listS0.iterator();
        while (it.hasNext()) {
            arrayList2.add((in.swiggy.android.widget.discovery.facets.compose.kit.b) ((i) it.next()).c());
        }
        list.clear();
        list.addAll(listE0);
        list.addAll(arrayList2);
    }

    public final void a(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, boolean z) {
        ArrayList arrayList = z ? this.f70578f : this.f70579g;
        arrayList.add(bVar);
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                switch (d.f70573a[((in.swiggy.android.widget.discovery.facets.compose.kit.b) it.next()).f70649j.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                        break;
                    case 6:
                    case 7:
                    case 8:
                        i2++;
                        break;
                    default:
                        p.j();
                        return;
                }
            } else {
                i2 = -1;
            }
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 < 0) {
            numValueOf = null;
        }
        h(numValueOf != null ? numValueOf.intValue() : arrayList.size(), arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00e8 A[PHI: r6
  0x00e8: PHI (r6v2 boolean) = (r6v1 boolean), (r6v4 boolean) binds: [B:10:0x0038, B:33:0x00e6] A[DONT_GENERATE, DONT_INLINE]] */
    public final void b(in.swiggy.android.tejas.feature.listing.facets.model.e eVar) {
        in.swiggy.android.tejas.feature.listing.facets.model.b bVar = this.f70574a;
        k kVarG = bVar.a().g();
        int iD = kVarG != null ? (int) kVarG.d() : Integer.MAX_VALUE;
        boolean z = false;
        int i2 = 0;
        boolean z2 = false;
        for (in.swiggy.android.tejas.feature.listing.facets.model.d dVar : eVar.e()) {
            if (dVar.a().getOpenFilter()) {
                if (i2 == iD && bVar.a().g() != null && !z2) {
                    k kVarG2 = bVar.a().g();
                    if (kVarG2 != null) {
                        Pair pairK = k(kVarG2.b(), z);
                        String strK = w.k("more_", eVar.j());
                        String strB = kVarG2.b();
                        String str = StringsKt.T(strB) ? "More" : strB;
                        String strJ = eVar.j();
                        DiscoveryFacetChipType discoveryFacetChipType = DiscoveryFacetChipType.More;
                        String strB2 = kVarG2.b();
                        a(new in.swiggy.android.widget.discovery.facets.compose.kit.b(strK, str, strJ, null, null, false, false, null, null, discoveryFacetChipType, null, false, null, null, null, null, false, null, d(((Number) pairK.f87263a).intValue(), ((Number) pairK.b).intValue(), StringsKt.T(strB2) ? "More" : strB2, "open filter"), null, null, null, false, null, null, 66584056), z);
                    }
                    z2 = true;
                }
                if (i2 < iD || bVar.a().g() == null || dVar.a().getSelected()) {
                    Facet facetA = dVar.a();
                    if (facetA.getSelected()) {
                        String strJ2 = eVar.j();
                        LinkedHashMap linkedHashMap = this.f70580h;
                        Object arrayList = linkedHashMap.get(strJ2);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(strJ2, arrayList);
                        }
                        ((List) arrayList).add(facetA);
                    }
                    boolean z3 = facetA.getFacetType() == MultiLevelFacetType.FACET_TYPE_FIXED ? true : z;
                    Pair pairK2 = k(facetA.getTitle(), z3);
                    String strN = w.n("facet_", eVar.j(), "_", facetA.getId());
                    String title = facetA.getTitle();
                    String strJ3 = eVar.j();
                    String id = facetA.getId();
                    boolean selected = facetA.getSelected();
                    List listC = z.c(new in.swiggy.android.widget.discovery.facets.compose.kit.d(facetA.getValue(), facetA.getTitle()));
                    DiscoveryFacetChipType discoveryFacetChipType2 = DiscoveryFacetChipType.InlineFacet;
                    int i3 = f.b[eVar.r().ordinal()];
                    DiscoveryFacetSelectionType discoveryFacetSelectionType = i3 != 1 ? i3 != 2 ? DiscoveryFacetSelectionType.MultiSelect : DiscoveryFacetSelectionType.Range : DiscoveryFacetSelectionType.SingleSelect;
                    Integer ranking = facetA.getRanking();
                    int iIntValue = ranking != null ? ranking.intValue() : eVar.o();
                    boolean z4 = bVar.a().o() == UIType.SWIGGY_AI ? true : z;
                    in.swiggy.android.widget.discovery.facets.compose.kit.e eVarJ = j(eVar, facetA);
                    in.swiggy.android.widget.discovery.facets.compose.kit.a aVarD = d(((Number) pairK2.f87263a).intValue(), ((Number) pairK2.b).intValue(), facetA.getTitle(), "filter button");
                    String title2 = facetA.getTitle();
                    String strValueOf = String.valueOf(facetA.getSelected());
                    String id2 = facetA.getId();
                    g gVar = this.f70584l;
                    a(new in.swiggy.android.widget.discovery.facets.compose.kit.b(strN, title, strJ3, id, null, selected, false, null, discoveryFacetSelectionType, discoveryFacetChipType2, Integer.valueOf(iIntValue), z4, listC, null, null, null, false, eVarJ, in.swiggy.android.widget.discovery.facets.compose.kit.a.a(aVarD, null, null, null, null, null, g.g(gVar, title2, strValueOf, id2, 4), gVar.f(facetA.getTitle(), String.valueOf(true ^ facetA.getSelected()), String.valueOf(facetA.getSelected()), facetA.getId()), 127), null, null, null, false, null, null, 66308304), z3);
                    i2++;
                }
            }
            z = false;
        }
    }

    public final in.swiggy.android.widget.discovery.facets.compose.kit.a d(int i2, int i3, String str, String str2) {
        in.swiggy.android.widget.discovery.facets.compose.kit.a aVar = this.b;
        String str3 = aVar.f70633a;
        String str4 = aVar.f70635d;
        Integer num = aVar.f70636e;
        StringBuilder sb = new StringBuilder("{\"filterName\":\"");
        sb.append(g.e(str));
        sb.append("\",\"filterType\":\"");
        sb.append(g.e(str2));
        sb.append("\",\"vPosPill\":");
        return new in.swiggy.android.widget.discovery.facets.compose.kit.a(num, str3, "impression-filters-pill", "click-filter-pill", str4, androidx.compose.ui.unit.a.h(i2, i3, ",\"hPosPill\":", ",\"smartFilter\":\"F\"}", sb), aVar.f70638g);
    }

    public final in.swiggy.android.widget.discovery.facets.compose.kit.a f(int i2, int i3, String str) {
        in.swiggy.android.widget.discovery.facets.compose.kit.a aVar;
        String str2;
        Object failure;
        StringBuilder sb = new StringBuilder("openFilterChipAnalytics: label=");
        sb.append(str);
        sb.append(" bl=");
        BusinessLine businessLine = this.f70577e;
        sb.append(businessLine);
        LogInstrumentation.d("DiscoveryFacets", sb.toString());
        if (businessLine == BusinessLine.Instamart || (str2 = (aVar = this.b).b) == null || StringsKt.T(str2) || aVar.f70637f == null) {
            return d(i2, i3, str, "open filter");
        }
        String str3 = aVar.f70633a;
        String str4 = aVar.b;
        String str5 = aVar.f70634c;
        try {
            kotlin.k kVar = Result.b;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("facetName", str);
            failure = JSONObjectInstrumentation.toString(jSONObject);
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            failure = new Result.Failure(th);
        }
        if (failure instanceof Result.Failure) {
            failure = "-";
        }
        return new in.swiggy.android.widget.discovery.facets.compose.kit.a(Integer.valueOf(i2), str3, str4, str5, (String) failure, aVar.f70637f, aVar.f70638g);
    }

    public final String i(String str, String str2) {
        g gVar = this.f70584l;
        in.swiggy.android.commons.utils.contextservice.c cVar = gVar.f70588d;
        if (str != null) {
            String str3 = !StringsKt.T(str) ? str : null;
            if (str3 != null) {
                in.swiggy.android.commons.utils.contextservice.c cVar2 = gVar.f70588d;
                return in.swiggy.android.commons.utils.contextservice.c.f(cVar2, com.google.android.play.core.appupdate.b.Q(24.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar2).f31949a), com.google.android.play.core.appupdate.b.Q(69.0f, ((in.swiggy.android.commons.utils.contextservice.b) cVar).f31949a), str3, ((in.swiggy.android.commons.utils.contextservice.b) cVar).r(), androidx.compose.ui.unit.a.q("id", str2), 96);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0024  */
    /* JADX WARN: Code duplicated, block: B:29:0x003e  */
    public final in.swiggy.android.widget.discovery.facets.compose.kit.e j(in.swiggy.android.tejas.feature.listing.facets.model.e eVar, Facet facet) {
        String strJ;
        String strI;
        String strP;
        if (facet == null || (strJ = facet.getId()) == null) {
            strJ = eVar.j();
        }
        if (facet == null || (strI = facet.getIcon()) == null) {
            strI = eVar.i();
        } else {
            if (StringsKt.T(strI)) {
                strI = null;
            }
            if (strI == null) {
                strI = eVar.i();
            }
        }
        String str = strI;
        if (facet == null || (strP = facet.getSelectedIcon()) == null) {
            strP = eVar.p();
        } else {
            if (StringsKt.T(strP)) {
                strP = null;
            }
            if (strP == null) {
                strP = eVar.p();
            }
        }
        String str2 = strP;
        String strI2 = i(str, strJ);
        String strI3 = i(str2, strJ);
        String strL = eVar.l();
        String str3 = (strL == null || StringsKt.T(strL)) ? null : strL;
        String strH = eVar.h();
        String str4 = (strH == null || StringsKt.T(strH)) ? null : strH;
        String strS = eVar.s();
        String str5 = (strS == null || StringsKt.T(strS)) ? null : strS;
        String strQ = eVar.q();
        String str6 = (strQ == null || StringsKt.T(strQ)) ? null : strQ;
        String strV = eVar.v();
        return new in.swiggy.android.widget.discovery.facets.compose.kit.e(str, str2, strI2, strI3, str3, str4, str5, str6, (strV == null || StringsKt.T(strV)) ? null : strV, eVar.f(), this.f70575c, null, null, 6144);
    }

    public final Pair k(String str, boolean z) {
        Pair pair;
        LinkedHashMap linkedHashMap = this.f70583k;
        Pair pair2 = (Pair) linkedHashMap.get(str);
        if (pair2 != null) {
            return pair2;
        }
        if (!this.f70574a.a().q()) {
            int i2 = this.f70581i;
            this.f70581i = i2 + 1;
            pair = new Pair(1, Integer.valueOf(i2));
        } else if (z) {
            int i3 = this.f70581i;
            this.f70581i = i3 + 1;
            pair = new Pair(1, Integer.valueOf(i3));
        } else {
            int i4 = this.f70582j;
            this.f70582j = i4 + 1;
            pair = new Pair(2, Integer.valueOf(i4));
        }
        linkedHashMap.put(str, pair);
        return pair;
    }
}
