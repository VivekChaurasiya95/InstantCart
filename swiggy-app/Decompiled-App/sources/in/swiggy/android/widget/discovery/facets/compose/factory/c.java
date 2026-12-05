package in.swiggy.android.widget.discovery.facets.compose.factory;

import androidx.work.impl.model.p;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import in.swiggy.android.widget.compose.kit.UiEvent$DiscoveryFacetPopupType;
import in.swiggy.android.widget.compose.kit.b2;
import in.swiggy.android.widget.compose.kit.i1;
import in.swiggy.android.widget.compose.kit.j1;
import in.swiggy.android.widget.compose.kit.o;
import in.swiggy.android.widget.compose.kit.o1;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetChipType;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetSelectionType;
import in.swiggy.android.widget.discovery.facets.compose.kit.DiscoveryFacetsRowType;
import in.swiggy.android.widget.discovery.facets.compose.kit.k;
import in.swiggy.android.widget.discovery.facets.compose.kit.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.b0;
import kotlin.collections.f0;
import kotlin.collections.o0;
import kotlin.collections.w;
import kotlin.collections.z;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.s;
import kotlin.text.StringsKt;
import kotlin.text.x;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.p0;
import kotlinx.coroutines.flow.q0;

/* JADX INFO: loaded from: classes8.dex */
public final class c extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f70563a;
    public final b2 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f70564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q0 f70565d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final q0 f70566e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final e0 f70567f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e0 f70568g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q0 f70569h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final e0 f70570i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f70571j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final LinkedHashSet f70572k;

    public c(l lVar, in.swiggy.android.analytics.interfaces.a aVar, b2 b2Var) {
        aVar.getClass();
        b2Var.getClass();
        this.f70563a = aVar;
        this.b = b2Var;
        this.f70564c = p(lVar);
        q0 q0VarA = i.a(new in.swiggy.android.widget.discovery.facets.compose.kit.i());
        this.f70565d = q0VarA;
        q0 q0VarA2 = i.a(new in.swiggy.android.widget.discovery.facets.compose.kit.i());
        this.f70566e = q0VarA2;
        this.f70567f = i.d(q0VarA);
        this.f70568g = i.d(q0VarA2);
        q0 q0VarA3 = i.a(y(lVar));
        this.f70569h = q0VarA3;
        this.f70570i = i.d(q0VarA3);
        this.f70572k = new LinkedHashSet();
    }

    public static in.swiggy.android.widget.discovery.facets.compose.kit.b i(l lVar, DiscoveryFacetsRowType discoveryFacetsRowType, String str) {
        k kVar;
        List list;
        int i2 = b.b[discoveryFacetsRowType.ordinal()];
        Object obj = null;
        if (i2 == 1) {
            kVar = lVar.f70691d;
        } else {
            if (i2 != 2) {
                p.j();
                return null;
            }
            kVar = lVar.f70692e;
        }
        if (kVar == null || (list = kVar.b) == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.e(((in.swiggy.android.widget.discovery.facets.compose.kit.b) obj2).f70641a, str)) {
                obj = obj2;
                break;
            }
        }
        return (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj;
    }

    public static k o(k kVar, Function1 function1) {
        List list = kVar.b;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(function1.invoke(it.next()));
        }
        return k.a(kVar, arrayList, null, 125);
    }

    public static LinkedHashMap p(l lVar) {
        k kVar = lVar.f70691d;
        List list = kVar != null ? kVar.b : null;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        List list2 = list;
        k kVar2 = lVar.f70692e;
        List list3 = kVar2 != null ? kVar2.b : null;
        if (list3 == null) {
            list3 = EmptyList.f87280a;
        }
        kotlin.sequences.i iVarF = s.f(new w(CollectionsKt.j0(list3, list2), 1), new in.swiggy.android.widget.didyoumean.v3.compose.factory.a(4));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        kotlin.sequences.f fVar = new kotlin.sequences.f(iVarF);
        while (fVar.hasNext()) {
            Object next = fVar.next();
            String str = ((in.swiggy.android.widget.discovery.facets.compose.kit.b) next).f70642c;
            if (str == null) {
                com.google.gson.internal.c.t("Required value was null.");
                return null;
            }
            Object arrayList = linkedHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(str, arrayList);
            }
            ((List) arrayList).add(next);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(o0.a(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            List list4 = (List) entry.getValue();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list4.iterator();
            while (it.hasNext()) {
                List<in.swiggy.android.widget.discovery.facets.compose.kit.d> list5 = ((in.swiggy.android.widget.discovery.facets.compose.kit.b) it.next()).f70652m;
                ArrayList arrayList3 = new ArrayList(b0.q(list5, 10));
                for (in.swiggy.android.widget.discovery.facets.compose.kit.d dVar : list5) {
                    arrayList3.add(new i1(dVar.f70659a, dVar.b));
                }
                f0.u(arrayList3, arrayList2);
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj : arrayList2) {
                if (hashSet.add(((i1) obj).f69908a)) {
                    arrayList4.add(obj);
                }
            }
            linkedHashMap2.put(key, arrayList4);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!((List) entry2.getValue()).isEmpty()) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        return linkedHashMap3;
    }

    public static l v(l lVar, Function1 function1) {
        k kVar = lVar.f70691d;
        k kVarO = kVar != null ? o(kVar, function1) : null;
        k kVar2 = lVar.f70692e;
        return l.n(lVar, kVarO, kVar2 != null ? o(kVar2, function1) : null, 121);
    }

    public static in.swiggy.android.widget.discovery.facets.compose.kit.b w(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, Set set) {
        List list = bVar.n;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        Iterator it = list.iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            in.swiggy.android.widget.discovery.facets.compose.kit.c cVar = (in.swiggy.android.widget.discovery.facets.compose.kit.c) it.next();
            if (!set.contains(cVar.f70653a) && (!set.isEmpty() || !cVar.f70656e)) {
                z = false;
            }
            arrayList.add(in.swiggy.android.widget.discovery.facets.compose.kit.c.a(cVar, z));
        }
        ArrayList<in.swiggy.android.widget.discovery.facets.compose.kit.c> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (set.contains(((in.swiggy.android.widget.discovery.facets.compose.kit.c) obj).f70653a)) {
                arrayList2.add(obj);
            }
        }
        boolean z2 = !arrayList2.isEmpty();
        int size = arrayList2.size();
        Integer numValueOf = Integer.valueOf(size);
        if (size <= 0) {
            numValueOf = null;
        }
        Integer num = numValueOf;
        ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
        for (in.swiggy.android.widget.discovery.facets.compose.kit.c cVar2 : arrayList2) {
            arrayList3.add(new in.swiggy.android.widget.discovery.facets.compose.kit.d(cVar2.f70657f, cVar2.b));
        }
        return in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar, null, null, z2, num, arrayList3, arrayList, null, 67084127);
    }

    public static String x(String str, ArrayList arrayList) {
        String strD = defpackage.w.D("\"filterElementArray\":\"", x.t(x.t(arrayList.toString(), "\\", "\\\\", false), "\"", "\\\"", false), "\"");
        String string = str != null ? StringsKt.u0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (!x.x(string, "{", false) || !x.p(string, "}", false)) {
            return defpackage.w.D("{", strD, "}");
        }
        String strE = kotlin.text.b0.E(1, string);
        return strE.concat(strE.length() > 1 ? defpackage.w.D(",", strD, "}") : strD.concat("}"));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final p0 b() {
        return this.f70570i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x01f4 A[LOOP:3: B:95:0x01d8->B:100:0x01f4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:102:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:111:0x020a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x020c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0212  */
    /* JADX WARN: Code duplicated, block: B:116:0x0219  */
    /* JADX WARN: Code duplicated, block: B:120:0x0235  */
    /* JADX WARN: Code duplicated, block: B:213:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0203 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x01ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x010b  */
    /* JADX WARN: Code duplicated, block: B:51:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x0111  */
    /* JADX WARN: Code duplicated, block: B:53:0x012a  */
    /* JADX WARN: Code duplicated, block: B:54:0x012e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0134 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0137  */
    /* JADX WARN: Code duplicated, block: B:59:0x0142  */
    /* JADX WARN: Code duplicated, block: B:60:0x0145  */
    /* JADX WARN: Code duplicated, block: B:61:0x0148  */
    /* JADX WARN: Code duplicated, block: B:62:0x0153  */
    /* JADX WARN: Code duplicated, block: B:64:0x015a  */
    /* JADX WARN: Code duplicated, block: B:65:0x0162  */
    /* JADX WARN: Code duplicated, block: B:67:0x016b  */
    /* JADX WARN: Code duplicated, block: B:68:0x016e  */
    /* JADX WARN: Code duplicated, block: B:70:0x0171  */
    /* JADX WARN: Code duplicated, block: B:73:0x0179  */
    /* JADX WARN: Code duplicated, block: B:74:0x017c  */
    /* JADX WARN: Code duplicated, block: B:76:0x017f  */
    /* JADX WARN: Code duplicated, block: B:80:0x0191  */
    /* JADX WARN: Code duplicated, block: B:82:0x019f  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ab A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:97:0x01de  */
    @Override // in.swiggy.android.widget.compose.kit.o
    public final void c(in.swiggy.android.widget.compose.kit.b bVar) {
        Object next;
        in.swiggy.android.widget.discovery.facets.compose.kit.a aVar;
        Object next2;
        boolean z;
        String str;
        LinkedHashSet linkedHashSet;
        k kVar;
        List list;
        k kVar2;
        List list2;
        LinkedHashSet linkedHashSet2;
        int i2;
        String str2;
        List list3;
        Iterator it;
        String str3;
        l lVarV;
        bVar.getClass();
        boolean z2 = bVar instanceof in.swiggy.android.widget.discovery.facets.compose.kit.f;
        final int i3 = 0;
        final int i4 = 1;
        q0 q0Var = this.f70569h;
        if (!z2) {
            if (!(bVar instanceof in.swiggy.android.widget.discovery.facets.compose.kit.g)) {
                if (bVar instanceof in.swiggy.android.widget.discovery.facets.compose.kit.h) {
                    in.swiggy.android.widget.discovery.facets.compose.kit.h hVar = (in.swiggy.android.widget.discovery.facets.compose.kit.h) bVar;
                    int i5 = hVar.b;
                    if (i5 < 0) {
                        i5 = 0;
                    }
                    int i6 = hVar.f70678c;
                    in.swiggy.android.widget.discovery.facets.compose.kit.i iVar = new in.swiggy.android.widget.discovery.facets.compose.kit.i(i5, i6 >= 0 ? i6 : 0, hVar.f70679d);
                    int i7 = b.b[hVar.f70677a.ordinal()];
                    if (i7 == 1) {
                        q0 q0Var2 = this.f70565d;
                        if (Intrinsics.e(q0Var2.getValue(), iVar)) {
                            return;
                        }
                        q0Var2.l(null, iVar);
                        return;
                    }
                    if (i7 != 2) {
                        p.j();
                        return;
                    }
                    q0 q0Var3 = this.f70566e;
                    if (Intrinsics.e(q0Var3.getValue(), iVar)) {
                        return;
                    }
                    q0Var3.l(null, iVar);
                    return;
                }
                return;
            }
            in.swiggy.android.widget.discovery.facets.compose.kit.g gVar = (in.swiggy.android.widget.discovery.facets.compose.kit.g) bVar;
            Object value = q0Var.getValue();
            l lVar = value instanceof l ? (l) value : null;
            if (lVar == null) {
                return;
            }
            DiscoveryFacetsRowType discoveryFacetsRowType = gVar.f70674a;
            List list4 = gVar.f70675c;
            in.swiggy.android.widget.discovery.facets.compose.kit.b bVarI = i(lVar, discoveryFacetsRowType, gVar.b);
            if (bVarI == null) {
                return;
            }
            DiscoveryFacetChipType discoveryFacetChipType = bVarI.f70649j;
            int i8 = b.f70562a[discoveryFacetChipType.ordinal()];
            l lVarV2 = i8 != 6 ? i8 != 7 ? lVar : v(lVar, new in.swiggy.android.header_widget.c((String) CollectionsKt.firstOrNull(list4), 13)) : v(lVar, new in.swiggy.android.dls.compose.filterchip.dropdown.a(bVarI, this, CollectionsKt.I0(list4), bVarI.f70642c));
            if (!lVarV2.equals(lVar)) {
                List<in.swiggy.android.widget.discovery.facets.compose.kit.c> list5 = bVarI.n;
                if (discoveryFacetChipType == DiscoveryFacetChipType.SortMenu) {
                    Iterator it2 = list5.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!list4.contains(((in.swiggy.android.widget.discovery.facets.compose.kit.c) next).f70653a));
                    in.swiggy.android.widget.discovery.facets.compose.kit.c cVar = (in.swiggy.android.widget.discovery.facets.compose.kit.c) next;
                    if (cVar != null && (aVar = cVar.f70658g) != null) {
                        s(aVar);
                    }
                } else {
                    in.swiggy.android.widget.discovery.facets.compose.kit.a aVar2 = bVarI.s;
                    if (aVar2 != null) {
                        Set setI0 = CollectionsKt.I0(list4);
                        if (!bVarI.q) {
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list5) {
                                if (setI0.contains(((in.swiggy.android.widget.discovery.facets.compose.kit.c) obj).f70653a)) {
                                    arrayList.add(obj);
                                }
                            }
                            ArrayList arrayList2 = new ArrayList(b0.q(arrayList, 10));
                            Iterator it3 = arrayList.iterator();
                            while (it3.hasNext()) {
                                arrayList2.add(((in.swiggy.android.widget.discovery.facets.compose.kit.c) it3.next()).b);
                            }
                            s(in.swiggy.android.widget.discovery.facets.compose.kit.a.a(aVar2, null, "click-filter-dropdown-element", null, x(aVar2.f70637f, arrayList2), null, null, null, 475));
                        } else if (setI0.isEmpty()) {
                            s(in.swiggy.android.widget.discovery.facets.compose.kit.a.a(aVar2, null, "click-clear-all-filter", null, null, kotlin.collections.p0.c(), null, null, 131));
                        } else {
                            for (in.swiggy.android.widget.discovery.facets.compose.kit.c cVar2 : list5) {
                                boolean zContains = setI0.contains(cVar2.f70653a);
                                boolean z3 = cVar2.f70654c;
                                if (z3 != zContains) {
                                    String str4 = cVar2.f70653a;
                                    s(in.swiggy.android.widget.discovery.facets.compose.kit.a.a(aVar2, null, "click-one-benefit-drop-down-item", str4, String.valueOf(z3), null, null, str4, 195));
                                }
                            }
                        }
                    }
                }
            }
            q0Var.l(null, y(lVarV2));
            if (lVarV2.equals(lVar)) {
                return;
            }
            g(lVarV2, gVar.f70676d);
            return;
        }
        in.swiggy.android.widget.discovery.facets.compose.kit.f fVar = (in.swiggy.android.widget.discovery.facets.compose.kit.f) bVar;
        Object value2 = q0Var.getValue();
        l lVar2 = value2 instanceof l ? (l) value2 : null;
        if (lVar2 == null) {
            return;
        }
        DiscoveryFacetsRowType discoveryFacetsRowType2 = fVar.f70672a;
        boolean z4 = fVar.f70673c;
        final in.swiggy.android.widget.discovery.facets.compose.kit.b bVarI2 = i(lVar2, discoveryFacetsRowType2, fVar.b);
        if (bVarI2 == null) {
            return;
        }
        DiscoveryFacetChipType discoveryFacetChipType2 = bVarI2.f70649j;
        in.swiggy.android.widget.discovery.facets.compose.kit.a aVar3 = bVarI2.s;
        boolean z5 = bVarI2.q;
        List list6 = bVarI2.n;
        boolean z6 = bVarI2.f70645f;
        List<in.swiggy.android.widget.discovery.facets.compose.kit.c> list7 = list6;
        Iterator it4 = list7.iterator();
        do {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it4.next();
        } while (!((in.swiggy.android.widget.discovery.facets.compose.kit.c) next2).f70656e);
        in.swiggy.android.widget.discovery.facets.compose.kit.c cVar3 = (in.swiggy.android.widget.discovery.facets.compose.kit.c) next2;
        if (cVar3 == null || !z5 || z6) {
            cVar3 = null;
        }
        if (cVar3 == null) {
            if (aVar3 != null) {
                s(aVar3);
            }
            if (discoveryFacetChipType2 == DiscoveryFacetChipType.Dropdown && aVar3 != null) {
                if (z5) {
                    z = z6;
                    t(in.swiggy.android.widget.discovery.facets.compose.kit.a.a(aVar3, "impression-one-benefit-drop-down", null, null, null, null, null, null, 325));
                    for (in.swiggy.android.widget.discovery.facets.compose.kit.c cVar4 : list7) {
                        String str5 = cVar4.f70653a;
                        t(in.swiggy.android.widget.discovery.facets.compose.kit.a.a(aVar3, "impression-one-benefit-drop-down-item", null, str5, String.valueOf(cVar4.f70654c), null, str5, null, 325));
                    }
                } else {
                    z = z6;
                    String str6 = aVar3.f70637f;
                    ArrayList arrayList3 = new ArrayList(b0.q(list7, 10));
                    Iterator it5 = list7.iterator();
                    while (it5.hasNext()) {
                        arrayList3.add(((in.swiggy.android.widget.discovery.facets.compose.kit.c) it5.next()).b);
                    }
                    t(in.swiggy.android.widget.discovery.facets.compose.kit.a.a(aVar3, "impression-filter-dropdown-element", null, null, x(str6, arrayList3), null, null, null, 477));
                }
            }
            switch (b.f70562a[discoveryFacetChipType2.ordinal()]) {
                case 1:
                    boolean z7 = !z;
                    str = bVarI2.f70642c;
                    if (str == null) {
                        linkedHashSet2 = new LinkedHashSet();
                    } else {
                        linkedHashSet = new LinkedHashSet();
                        kVar = lVar2.f70691d;
                        if (kVar != null) {
                            list = kVar.b;
                        } else {
                            list = null;
                        }
                        if (list == null) {
                            list = EmptyList.f87280a;
                        }
                        List list8 = list;
                        kVar2 = lVar2.f70692e;
                        if (kVar2 != null) {
                            list2 = kVar2.b;
                        } else {
                            list2 = null;
                        }
                        if (list2 == null) {
                            list2 = EmptyList.f87280a;
                        }
                        for (in.swiggy.android.widget.discovery.facets.compose.kit.b bVar2 : CollectionsKt.j0(list2, list8)) {
                            if (Intrinsics.e(bVar2.f70642c, str)) {
                                i2 = b.f70562a[bVar2.f70649j.ordinal()];
                                if (i2 != i4) {
                                    if (i2 != 6) {
                                        for (in.swiggy.android.widget.discovery.facets.compose.kit.c cVar5 : bVar2.n) {
                                            list3 = bVar2.f70652m;
                                            if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                                                it = list3.iterator();
                                                while (it.hasNext()) {
                                                    if (Intrinsics.e(((in.swiggy.android.widget.discovery.facets.compose.kit.d) it.next()).f70659a, cVar5.f70657f)) {
                                                        linkedHashSet.add(cVar5.f70653a);
                                                    }
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                } else if (!bVar2.f70645f && (str2 = bVar2.f70643d) != null) {
                                    linkedHashSet.add(str2);
                                }
                            }
                            i4 = 1;
                        }
                        linkedHashSet2 = linkedHashSet;
                    }
                    str3 = bVarI2.f70643d;
                    if (str3 != null) {
                        if (z) {
                            linkedHashSet2.remove(str3);
                        } else {
                            if (bVarI2.f70648i == DiscoveryFacetSelectionType.SingleSelect) {
                                linkedHashSet2.clear();
                            }
                            linkedHashSet2.add(str3);
                        }
                    }
                    lVarV = v(lVar2, new androidx.compose.foundation.text.selection.a(str, bVarI2, z7, linkedHashSet2, this));
                    q0Var.l(null, y(lVarV));
                    if (!lVarV.equals(lVar2)) {
                        g(lVarV, z4);
                    }
                    break;
                case 2:
                    lVarV = v(lVar2, new Function1() { // from class: in.swiggy.android.widget.discovery.facets.compose.factory.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            int i9 = i3;
                            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar3 = bVarI2;
                            switch (i9) {
                                case 0:
                                    in.swiggy.android.widget.discovery.facets.compose.kit.b bVar4 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj2;
                                    bVar4.getClass();
                                    int i10 = b.f70562a[bVar4.f70649j.ordinal()];
                                    if (i10 != 2) {
                                        return i10 != 7 ? bVar4 : in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar4, bVar3.b, bVar3.f70644e, !bVar3.f70646g, null, null, null, null, 67108813);
                                    }
                                    return in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar4, null, null, Intrinsics.e(bVar4.f70641a, bVar3.f70641a), null, null, null, null, 67108831);
                                default:
                                    in.swiggy.android.widget.discovery.facets.compose.kit.b bVar5 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj2;
                                    bVar5.getClass();
                                    return Intrinsics.e(bVar5.f70641a, bVar3.f70641a) ? in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar5, null, null, false, null, null, null, null, 67108703) : bVar5;
                            }
                        }
                    });
                    q0Var.l(null, y(lVarV));
                    if (!lVarV.equals(lVar2)) {
                        g(lVarV, z4);
                    }
                    break;
                case 3:
                    if (z) {
                        if (!z) {
                            lVarV = v(lVar2, new Function1() { // from class: in.swiggy.android.widget.discovery.facets.compose.factory.a
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i9 = i4;
                                    in.swiggy.android.widget.discovery.facets.compose.kit.b bVar3 = bVarI2;
                                    switch (i9) {
                                        case 0:
                                            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar4 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj2;
                                            bVar4.getClass();
                                            int i10 = b.f70562a[bVar4.f70649j.ordinal()];
                                            if (i10 != 2) {
                                                return i10 != 7 ? bVar4 : in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar4, bVar3.b, bVar3.f70644e, !bVar3.f70646g, null, null, null, null, 67108813);
                                            }
                                            return in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar4, null, null, Intrinsics.e(bVar4.f70641a, bVar3.f70641a), null, null, null, null, 67108831);
                                        default:
                                            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar5 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj2;
                                            bVar5.getClass();
                                            return Intrinsics.e(bVar5.f70641a, bVar3.f70641a) ? in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar5, null, null, false, null, null, null, null, 67108703) : bVar5;
                                    }
                                }
                            });
                        }
                        q0Var.l(null, y(lVarV));
                        if (!lVarV.equals(lVar2)) {
                            g(lVarV, z4);
                        }
                    } else {
                        h(bVarI2, z4);
                    }
                    lVarV = lVar2;
                    q0Var.l(null, y(lVarV));
                    if (!lVarV.equals(lVar2)) {
                        g(lVarV, z4);
                    }
                    break;
                case 4:
                    h(bVarI2, z4);
                    lVarV = lVar2;
                    q0Var.l(null, y(lVarV));
                    if (!lVarV.equals(lVar2)) {
                        g(lVarV, z4);
                    }
                    break;
                case 5:
                    h(bVarI2, z4);
                    lVarV = lVar2;
                    q0Var.l(null, y(lVarV));
                    if (!lVarV.equals(lVar2)) {
                        g(lVarV, z4);
                    }
                    break;
                case 6:
                    if (cVar3 != null) {
                        lVarV = v(lVar2, new in.swiggy.android.dls.compose.filterchip.dropdown.a(bVarI2, this, CollectionsKt.I0(z.c(cVar3.f70653a)), bVarI2.f70642c));
                    } else {
                        lVarV = lVar2;
                    }
                    q0Var.l(null, y(lVarV));
                    if (!lVarV.equals(lVar2)) {
                        g(lVarV, z4);
                    }
                    break;
                case 7:
                case 8:
                    lVarV = lVar2;
                    q0Var.l(null, y(lVarV));
                    if (!lVarV.equals(lVar2)) {
                        g(lVarV, z4);
                    }
                    break;
                default:
                    p.j();
                    break;
            }
        }
        in.swiggy.android.widget.discovery.facets.compose.kit.a aVar4 = cVar3.f70658g;
        if (aVar4 != null) {
            s(aVar4);
        }
        z = z6;
        switch (b.f70562a[discoveryFacetChipType2.ordinal()]) {
            case 1:
                boolean z8 = !z;
                str = bVarI2.f70642c;
                if (str == null) {
                    linkedHashSet2 = new LinkedHashSet();
                } else {
                    linkedHashSet = new LinkedHashSet();
                    kVar = lVar2.f70691d;
                    if (kVar != null) {
                        list = kVar.b;
                    } else {
                        list = null;
                    }
                    if (list == null) {
                        list = EmptyList.f87280a;
                    }
                    List list9 = list;
                    kVar2 = lVar2.f70692e;
                    if (kVar2 != null) {
                        list2 = kVar2.b;
                    } else {
                        list2 = null;
                    }
                    if (list2 == null) {
                        list2 = EmptyList.f87280a;
                    }
                    while (r8.hasNext()) {
                        if (Intrinsics.e(bVar2.f70642c, str)) {
                            i2 = b.f70562a[bVar2.f70649j.ordinal()];
                            if (i2 != i4) {
                                if (i2 != 6) {
                                    while (r12.hasNext()) {
                                        list3 = bVar2.f70652m;
                                        if (!(list3 instanceof Collection)) {
                                            it = list3.iterator();
                                            while (it.hasNext()) {
                                                if (Intrinsics.e(((in.swiggy.android.widget.discovery.facets.compose.kit.d) it.next()).f70659a, cVar5.f70657f)) {
                                                    linkedHashSet.add(cVar5.f70653a);
                                                }
                                            }
                                        } else {
                                            it = list3.iterator();
                                            while (it.hasNext()) {
                                                if (Intrinsics.e(((in.swiggy.android.widget.discovery.facets.compose.kit.d) it.next()).f70659a, cVar5.f70657f)) {
                                                    linkedHashSet.add(cVar5.f70653a);
                                                }
                                            }
                                        }
                                        break;
                                    }
                                }
                            } else if (!bVar2.f70645f) {
                            }
                        }
                        i4 = 1;
                    }
                    linkedHashSet2 = linkedHashSet;
                }
                str3 = bVarI2.f70643d;
                if (str3 != null) {
                    if (z) {
                        if (bVarI2.f70648i == DiscoveryFacetSelectionType.SingleSelect) {
                            linkedHashSet2.clear();
                        }
                        linkedHashSet2.add(str3);
                    } else {
                        linkedHashSet2.remove(str3);
                    }
                }
                lVarV = v(lVar2, new androidx.compose.foundation.text.selection.a(str, bVarI2, z8, linkedHashSet2, this));
                q0Var.l(null, y(lVarV));
                if (!lVarV.equals(lVar2)) {
                    g(lVarV, z4);
                }
                break;
            case 2:
                lVarV = v(lVar2, new Function1() { // from class: in.swiggy.android.widget.discovery.facets.compose.factory.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        int i9 = i3;
                        in.swiggy.android.widget.discovery.facets.compose.kit.b bVar3 = bVarI2;
                        switch (i9) {
                            case 0:
                                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar4 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj2;
                                bVar4.getClass();
                                int i10 = b.f70562a[bVar4.f70649j.ordinal()];
                                if (i10 != 2) {
                                    return i10 != 7 ? bVar4 : in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar4, bVar3.b, bVar3.f70644e, !bVar3.f70646g, null, null, null, null, 67108813);
                                }
                                return in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar4, null, null, Intrinsics.e(bVar4.f70641a, bVar3.f70641a), null, null, null, null, 67108831);
                            default:
                                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar5 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj2;
                                bVar5.getClass();
                                return Intrinsics.e(bVar5.f70641a, bVar3.f70641a) ? in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar5, null, null, false, null, null, null, null, 67108703) : bVar5;
                        }
                    }
                });
                q0Var.l(null, y(lVarV));
                if (!lVarV.equals(lVar2)) {
                    g(lVarV, z4);
                }
                break;
            case 3:
                if (z) {
                    if (!z) {
                        lVarV = v(lVar2, new Function1() { // from class: in.swiggy.android.widget.discovery.facets.compose.factory.a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int i9 = i4;
                                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar3 = bVarI2;
                                switch (i9) {
                                    case 0:
                                        in.swiggy.android.widget.discovery.facets.compose.kit.b bVar4 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj2;
                                        bVar4.getClass();
                                        int i10 = b.f70562a[bVar4.f70649j.ordinal()];
                                        if (i10 != 2) {
                                            return i10 != 7 ? bVar4 : in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar4, bVar3.b, bVar3.f70644e, !bVar3.f70646g, null, null, null, null, 67108813);
                                        }
                                        return in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar4, null, null, Intrinsics.e(bVar4.f70641a, bVar3.f70641a), null, null, null, null, 67108831);
                                    default:
                                        in.swiggy.android.widget.discovery.facets.compose.kit.b bVar5 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) obj2;
                                        bVar5.getClass();
                                        return Intrinsics.e(bVar5.f70641a, bVar3.f70641a) ? in.swiggy.android.widget.discovery.facets.compose.kit.b.a(bVar5, null, null, false, null, null, null, null, 67108703) : bVar5;
                                }
                            }
                        });
                    }
                    q0Var.l(null, y(lVarV));
                    if (!lVarV.equals(lVar2)) {
                        g(lVarV, z4);
                    }
                } else {
                    h(bVarI2, z4);
                }
                lVarV = lVar2;
                q0Var.l(null, y(lVarV));
                if (!lVarV.equals(lVar2)) {
                    g(lVarV, z4);
                }
                break;
            case 4:
                h(bVarI2, z4);
                lVarV = lVar2;
                q0Var.l(null, y(lVarV));
                if (!lVarV.equals(lVar2)) {
                    g(lVarV, z4);
                }
                break;
            case 5:
                h(bVarI2, z4);
                lVarV = lVar2;
                q0Var.l(null, y(lVarV));
                if (!lVarV.equals(lVar2)) {
                    g(lVarV, z4);
                }
                break;
            case 6:
                if (cVar3 != null) {
                    lVarV = v(lVar2, new in.swiggy.android.dls.compose.filterchip.dropdown.a(bVarI2, this, CollectionsKt.I0(z.c(cVar3.f70653a)), bVarI2.f70642c));
                } else {
                    lVarV = lVar2;
                }
                q0Var.l(null, y(lVarV));
                if (!lVarV.equals(lVar2)) {
                    g(lVarV, z4);
                }
                break;
            case 7:
            case 8:
                lVarV = lVar2;
                q0Var.l(null, y(lVarV));
                if (!lVarV.equals(lVar2)) {
                    g(lVarV, z4);
                }
                break;
            default:
                p.j();
                break;
        }
    }

    public final void g(l lVar, boolean z) {
        String str;
        Object next;
        Object next2;
        String str2;
        LinkedHashMap linkedHashMapP = p(lVar);
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f70564c.entrySet().iterator();
        while (true) {
            str = null;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str3 = (String) entry.getKey();
            List list = (List) entry.getValue();
            Iterable iterable = (List) linkedHashMapP.get(str3);
            if (iterable == null) {
                iterable = EmptyList.f87280a;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = iterable.iterator();
            while (it2.hasNext()) {
                linkedHashSet.add(((i1) it2.next()).f69908a);
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (!linkedHashSet.contains(((i1) obj).f69908a)) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList2 = null;
            }
            Pair pair = arrayList2 != null ? new Pair(str3, arrayList2) : null;
            if (pair != null) {
                arrayList.add(pair);
            }
        }
        Map mapN = kotlin.collections.p0.n(arrayList);
        k kVar = lVar.f70691d;
        List list2 = kVar != null ? kVar.b : null;
        if (list2 == null) {
            list2 = EmptyList.f87280a;
        }
        List list3 = list2;
        k kVar2 = lVar.f70692e;
        List list4 = kVar2 != null ? kVar2.b : null;
        if (list4 == null) {
            list4 = EmptyList.f87280a;
        }
        ArrayList arrayListJ0 = CollectionsKt.j0(list4, list3);
        Iterator it3 = arrayListJ0.iterator();
        do {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
        } while (((in.swiggy.android.widget.discovery.facets.compose.kit.b) next).f70649j != DiscoveryFacetChipType.SortMenu);
        in.swiggy.android.widget.discovery.facets.compose.kit.b bVar = (in.swiggy.android.widget.discovery.facets.compose.kit.b) next;
        if (bVar == null || (str2 = bVar.f70644e) == null) {
            Iterator it4 = arrayListJ0.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                in.swiggy.android.widget.discovery.facets.compose.kit.b bVar2 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) next2;
                if (bVar2.f70649j == DiscoveryFacetChipType.SortOption && bVar2.f70645f) {
                    break;
                }
            }
            in.swiggy.android.widget.discovery.facets.compose.kit.b bVar3 = (in.swiggy.android.widget.discovery.facets.compose.kit.b) next2;
            if (bVar3 != null) {
                str = bVar3.f70644e;
            }
        } else {
            str = str2;
        }
        this.b.f69854a.a(new j1(linkedHashMapP, mapN, str, z));
    }

    public final void h(in.swiggy.android.widget.discovery.facets.compose.kit.b bVar, boolean z) {
        UiEvent$DiscoveryFacetPopupType uiEvent$DiscoveryFacetPopupType;
        int i2 = b.f70562a[bVar.f70649j.ordinal()];
        if (i2 == 3) {
            uiEvent$DiscoveryFacetPopupType = UiEvent$DiscoveryFacetPopupType.FacetGroup;
        } else if (i2 != 4) {
            if (i2 != 5) {
                return;
            }
            uiEvent$DiscoveryFacetPopupType = UiEvent$DiscoveryFacetPopupType.FacetGroup;
        } else {
            uiEvent$DiscoveryFacetPopupType = UiEvent$DiscoveryFacetPopupType.AllFilters;
        }
        String str = bVar.f70642c;
        in.swiggy.android.widget.discovery.facets.compose.kit.a aVar = bVar.s;
        this.b.f69854a.a(new o1(uiEvent$DiscoveryFacetPopupType, str, aVar != null ? aVar.f70638g : null, z));
    }

    @Override // in.swiggy.android.widget.compose.kit.o
    public final void n() {
        in.swiggy.android.widget.discovery.facets.compose.kit.a aVar;
        Object value = this.f70569h.getValue();
        l lVar = value instanceof l ? (l) value : null;
        if (lVar == null) {
            return;
        }
        if (!this.f70571j) {
            in.swiggy.android.widget.discovery.facets.compose.kit.a aVar2 = lVar.f70693f;
            if (aVar2 != null) {
                t(aVar2);
            }
            this.f70571j = true;
        }
        k kVar = lVar.f70691d;
        List list = kVar != null ? kVar.b : null;
        if (list == null) {
            list = EmptyList.f87280a;
        }
        List list2 = list;
        k kVar2 = lVar.f70692e;
        List list3 = kVar2 != null ? kVar2.b : null;
        if (list3 == null) {
            list3 = EmptyList.f87280a;
        }
        for (in.swiggy.android.widget.discovery.facets.compose.kit.b bVar : CollectionsKt.j0(list3, list2)) {
            if (this.f70572k.add(bVar.f70641a) && (aVar = bVar.s) != null) {
                t(aVar);
            }
        }
    }

    public final void s(in.swiggy.android.widget.discovery.facets.compose.kit.a aVar) {
        String str = aVar.f70633a;
        String str2 = aVar.f70634c;
        String str3 = aVar.f70640i;
        if (str3 == null) {
            str3 = aVar.f70635d;
        }
        String str4 = str3;
        Integer num = aVar.f70636e;
        int iIntValue = num != null ? num.intValue() : 9999;
        String str5 = aVar.f70637f;
        if (str5 == null) {
            str5 = "-";
        }
        this.f70563a.d(this.f70563a.s(str, str2, str4, iIntValue, str5, aVar.f70638g));
    }

    public final void t(in.swiggy.android.widget.discovery.facets.compose.kit.a aVar) {
        String str = aVar.b;
        String str2 = aVar.f70635d;
        String str3 = aVar.f70639h;
        LogInstrumentation.d("DiscoveryFacets", "sendImpression: name=" + str + " value=" + (str3 == null ? str2 : str3));
        String str4 = aVar.f70633a;
        String str5 = aVar.b;
        String str6 = str3 == null ? str2 : str3;
        Integer num = aVar.f70636e;
        int iIntValue = num != null ? num.intValue() : 9999;
        String str7 = aVar.f70637f;
        if (str7 == null) {
            str7 = "-";
        }
        this.f70563a.a(this.f70563a.s(str4, str5, str6, iIntValue, str7, aVar.f70638g));
    }

    public final l y(l lVar) {
        k kVar = lVar.f70691d;
        k kVarA = kVar != null ? k.a(kVar, null, this.f70567f, 111) : null;
        k kVar2 = lVar.f70692e;
        return l.n(lVar, kVarA, kVar2 != null ? k.a(kVar2, null, this.f70568g, 111) : null, 121);
    }
}
