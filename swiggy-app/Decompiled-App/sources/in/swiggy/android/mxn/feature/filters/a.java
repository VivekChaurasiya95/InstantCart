package in.swiggy.android.mxn.feature.filters;

import in.swiggy.android.tejas.feature.listing.facets.model.Facet;
import in.swiggy.android.tejas.feature.listing.facets.model.FacetSelectionRequest;
import in.swiggy.android.tejas.feature.listing.facets.model.l;
import in.swiggy.android.tejas.feature.search.request.srp.f;
import in.swiggy.android.tejas.oldapi.models.listing.b;
import in.swiggy.android.tejas.oldapi.models.listing.c;
import in.swiggy.android.tejas.oldapi.models.listing.e;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    public static final HashMap a(Map map) {
        map.getClass();
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            Iterable<Facet> iterable = (Iterable) entry.getValue();
            ArrayList arrayList = new ArrayList(b0.q(iterable, 10));
            for (Facet facet : iterable) {
                arrayList.add(new FacetSelectionRequest(facet.getValue(), facet.getTitle()));
            }
            map2.put(key, arrayList);
        }
        return map2;
    }

    public static final HashMap b(List list) {
        HashMap map = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                ArrayList arrayList = new ArrayList();
                List<c> optionList = bVar.getOptionList();
                if (optionList != null) {
                    for (c cVar : optionList) {
                        if (cVar.h() && cVar.g()) {
                            String id = cVar.getId();
                            String str = id == null ? "" : id;
                            String option = cVar.getOption();
                            String id2 = cVar.getId();
                            arrayList.add(new Facet(id2 == null ? "" : id2, str, 2008, option, true));
                        }
                    }
                }
                String key = bVar.getKey();
                if (key != null && !arrayList.isEmpty()) {
                    map.put(key, arrayList);
                }
            }
        }
        return map;
    }

    public static final String c(b bVar) {
        List<c> optionList = bVar.getOptionList();
        String str = "";
        if (optionList != null) {
            for (c cVar : optionList) {
                if (cVar.h() && cVar.g()) {
                    str = ((Object) str) + cVar.getOption() + ";";
                }
            }
        }
        if (str.length() <= 0) {
            return str;
        }
        StringsKt.Z(str, ";");
        return bVar.getKey() + ":" + ((Object) str);
    }

    public static final ArrayList d(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                List<c> optionList = bVar.getOptionList();
                String str = "";
                if (optionList != null) {
                    for (c cVar : optionList) {
                        if (cVar.h() && cVar.g()) {
                            str = ((Object) str) + cVar.getOption() + ";";
                        }
                    }
                }
                if (str.length() > 0) {
                    StringsKt.Z(str, ";");
                    arrayList2.add(bVar.getKey() + ":" + ((Object) str));
                }
            }
        }
        return arrayList2;
    }

    public static Pair e(ArrayList arrayList) {
        l range;
        if (arrayList == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            String type = bVar.getType();
            b.INSTANCE.getClass();
            if (Intrinsics.e(type, b.TYPE_RANGE) && (range = bVar.getRange()) != null && (!Intrinsics.e(range.getSelectedMin(), range.getMin()) || !Intrinsics.e(range.getSelectedMax(), range.getMax()))) {
                Long selectedMin = range.getSelectedMin();
                Long selectedMax = range.getSelectedMax();
                if (selectedMin != null && selectedMax != null) {
                    f fVar = new f(selectedMin.longValue(), selectedMax.longValue());
                    String key = bVar.getKey();
                    if (key != null) {
                        return new Pair(key, fVar);
                    }
                    return null;
                }
            }
        }
        return null;
    }

    public static final String f(List list) {
        list.getClass();
        Iterator it = list.iterator();
        String strF = "";
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (eVar.i() && eVar.h()) {
                strF = eVar.getKey();
            }
        }
        return strF;
    }

    public static final HashMap g(List list, List list2) {
        list.getClass();
        list2.getClass();
        HashMap map = new HashMap();
        if (list.size() == list2.size()) {
            int i2 = 0;
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    a0.p();
                    throw null;
                }
                b bVar = (b) obj;
                ArrayList arrayList = new ArrayList();
                b bVar2 = (b) list2.get(i2);
                int i4 = 0;
                for (Object obj2 : bVar.getOptionList()) {
                    int i5 = i4 + 1;
                    if (i4 < 0) {
                        a0.p();
                        throw null;
                    }
                    c cVar = (c) bVar2.getOptionList().get(i4);
                    if (((c) obj2).g() && !cVar.g()) {
                        String id = cVar.getId();
                        String str = id == null ? "" : id;
                        String option = cVar.getOption();
                        boolean zG = cVar.g();
                        String id2 = cVar.getId();
                        arrayList.add(new Facet(id2 == null ? "" : id2, str, 2008, option, zG));
                    }
                    i4 = i5;
                }
                String key = bVar.getKey();
                if (key != null && !arrayList.isEmpty()) {
                    map.put(key, arrayList);
                }
                i2 = i3;
            }
        }
        return map;
    }

    public static final boolean h(ArrayList arrayList) {
        arrayList.getClass();
        Iterator it = arrayList.iterator();
        e eVar = null;
        e eVar2 = null;
        while (it.hasNext()) {
            e eVar3 = (e) it.next();
            if (eVar3.i()) {
                if (eVar3.getDefaultSelection()) {
                    eVar = eVar3;
                }
                if (eVar3.h()) {
                    eVar2 = eVar3;
                }
            }
        }
        return Intrinsics.e(eVar, eVar2);
    }
}
