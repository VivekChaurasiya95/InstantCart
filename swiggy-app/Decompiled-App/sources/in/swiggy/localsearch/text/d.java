package in.swiggy.localsearch.text;

import androidx.work.impl.model.p;
import in.swiggy.android.dish.dishviewmodels.h0;
import in.swiggy.dls.dodigitalmenu.databinding.f;
import in.swiggy.localsearch.searchable.g;
import in.swiggy.localsearch.searchable.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a0;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;
import kotlin.text.x;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f85078a;
    public final in.swiggy.localsearch.config.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f85079c = new LinkedHashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f85080d = new LinkedHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashMap f85081e = new LinkedHashMap();

    public d(f fVar, in.swiggy.dls.componentkit.restaurantlist.usecase.a aVar, in.swiggy.localsearch.config.c cVar) {
        this.f85078a = fVar;
        this.b = cVar;
    }

    public final void a(List list) {
        list.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            h hVar = (h) it.next();
            String itemId = hVar == null ? "" : hVar.getItemId();
            List listI = in.swiggy.dls.componentkit.restaurantlist.usecase.a.i(hVar, hVar != null ? hVar.getWeight() : in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listI) {
                if (obj instanceof b) {
                    arrayList.add(obj);
                }
            }
            this.f85079c.put(itemId, arrayList);
            ArrayList<a> arrayList2 = new ArrayList();
            for (Object obj2 : listI) {
                if (obj2 instanceof a) {
                    arrayList2.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(b0.q(arrayList2, 10));
            for (a aVar : arrayList2) {
                arrayList3.add(Float.valueOf(aVar.f85075a.floatValue() * aVar.b));
            }
            Iterator it2 = arrayList3.iterator();
            float fFloatValue = 1.0f;
            while (it2.hasNext()) {
                fFloatValue *= ((Number) it2.next()).floatValue();
            }
            this.f85080d.put(itemId, Float.valueOf(fFloatValue));
            this.f85081e.put(itemId, hVar);
        }
    }

    public final void b() {
        this.f85079c.clear();
        this.f85081e.clear();
        this.f85080d.clear();
    }

    /* JADX WARN: Code duplicated, block: B:182:0x0241 A[EDGE_INSN: B:182:0x0241->B:75:0x0241 BREAK  A[LOOP:6: B:33:0x011a->B:71:0x022d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x022d A[LOOP:6: B:33:0x011a->B:71:0x022d, LOOP_END] */
    public final ArrayList c(String str, Function1 function1) {
        Object next;
        float f2;
        Iterator it;
        Iterator it2;
        Iterator it3;
        Set set;
        Set set2;
        Iterator it4;
        float f3;
        Iterator it5;
        String str2;
        float fB;
        float f4;
        float fFloatValue;
        float f5 = 1.0f;
        Float fValueOf = Float.valueOf(1.0f);
        str.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it6 = this.f85079c.entrySet().iterator();
        while (true) {
            boolean zHasNext = it6.hasNext();
            LinkedHashMap linkedHashMap2 = this.f85081e;
            if (!zHasNext) {
                List list = this.b.b;
                LinkedHashMap linkedHashMap3 = this.f85080d;
                linkedHashMap3.getClass();
                list.getClass();
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                for (Map.Entry entry : linkedHashMap3.entrySet()) {
                    if (linkedHashMap.containsKey((String) entry.getKey())) {
                        linkedHashMap4.put(entry.getKey(), entry.getValue());
                    }
                }
                Map mapG = in.swiggy.android.discovery.b.G(linkedHashMap4);
                List listR0 = CollectionsKt.r0(list);
                ArrayList arrayList = new ArrayList(b0.q(listR0, 10));
                int i2 = 0;
                for (Object obj : listR0) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        a0.p();
                        throw null;
                    }
                    arrayList.add(new Pair(Integer.valueOf(i3), Float.valueOf(((Number) obj).floatValue())));
                    i2 = i3;
                }
                Map mapL = p0.l(p0.n(arrayList), new Pair(Integer.valueOf(list.size() + 1), fValueOf));
                Map mapG2 = in.swiggy.android.discovery.b.G(linkedHashMap);
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                for (Map.Entry entry2 : ((LinkedHashMap) mapG2).entrySet()) {
                    String str3 = (String) entry2.getKey();
                    float fFloatValue2 = ((Number) entry2.getValue()).floatValue();
                    Iterator it7 = mapL.entrySet().iterator();
                    do {
                        if (!it7.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it7.next();
                    } while (fFloatValue2 > ((Number) ((Map.Entry) next).getValue()).floatValue());
                    Map.Entry entry3 = (Map.Entry) next;
                    int iIntValue = entry3 != null ? ((Number) entry3.getKey()).intValue() : 3;
                    Map linkedHashMap6 = (Map) linkedHashMap5.get(Integer.valueOf(iIntValue));
                    if (linkedHashMap6 == null) {
                        linkedHashMap6 = new LinkedHashMap();
                    }
                    linkedHashMap6.put(str3, Float.valueOf(fFloatValue2));
                    linkedHashMap5.put(Integer.valueOf(iIntValue), linkedHashMap6);
                }
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                for (int size = mapL.size(); size > 0; size--) {
                    Map map = (Map) linkedHashMap5.get(Integer.valueOf(size));
                    if (map != null) {
                        LinkedHashMap linkedHashMap8 = new LinkedHashMap();
                        for (Map.Entry entry4 : map.entrySet()) {
                            if (((Number) entry4.getValue()).floatValue() >= 0.1f) {
                                linkedHashMap8.put(entry4.getKey(), entry4.getValue());
                            }
                        }
                        LinkedHashMap linkedHashMap9 = new LinkedHashMap(o0.a(linkedHashMap8.size()));
                        for (Map.Entry entry5 : linkedHashMap8.entrySet()) {
                            Object key = entry5.getKey();
                            String str4 = (String) entry5.getKey();
                            float fFloatValue3 = ((Number) entry5.getValue()).floatValue();
                            Float f6 = (Float) ((LinkedHashMap) mapG).get(str4);
                            linkedHashMap9.put(key, Float.valueOf(fFloatValue3 * (f6 != null ? f6.floatValue() : 0.0f)));
                        }
                        for (Map.Entry entry6 : CollectionsKt.s0(new in.swiggy.koordinates.addressDefaulting.impl.c(1), linkedHashMap9.entrySet())) {
                            linkedHashMap7.put((String) entry6.getKey(), Float.valueOf(((Number) entry6.getValue()).floatValue()));
                        }
                    }
                }
                Set setKeySet = linkedHashMap7.keySet();
                ArrayList arrayList2 = new ArrayList();
                Iterator it8 = setKeySet.iterator();
                while (it8.hasNext()) {
                    h hVar = (h) linkedHashMap2.get((String) it8.next());
                    if (hVar != null) {
                        arrayList2.add(hVar);
                    }
                }
                return arrayList2;
            }
            Map.Entry entry7 = (Map.Entry) it6.next();
            String str5 = (String) entry7.getKey();
            List list2 = (List) entry7.getValue();
            h hVar2 = (h) linkedHashMap2.get(str5);
            if (hVar2 != null && ((Boolean) function1.invoke(hVar2)).booleanValue()) {
                Iterator it9 = list2.iterator();
                float f7 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                while (it9.hasNext()) {
                    b bVar = (b) it9.next();
                    Lazy lazy = (Lazy) this.f85078a.f83356a;
                    float f8 = f5;
                    String str6 = bVar.f85076a;
                    Set set3 = bVar.f85077c;
                    str6.getClass();
                    set3.getClass();
                    Set setG = f.g(str);
                    Set setG2 = f.g(str6);
                    Iterator it10 = setG.iterator();
                    float f9 = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                    while (it10.hasNext()) {
                        Set set4 = (Set) ((Map) lazy.getF87262a()).get((String) it10.next());
                        if (set4 != null) {
                            Iterator it11 = setG2.iterator();
                            float fMax = in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO;
                            while (true) {
                                if (!it11.hasNext()) {
                                    setG2 = setG2;
                                    it2 = it6;
                                    it3 = it9;
                                    set = set3;
                                    break;
                                }
                                setG2 = setG2;
                                Set set5 = (Set) ((Map) lazy.getF87262a()).get((String) it11.next());
                                if (set5 != null) {
                                    Iterator it12 = set4.iterator();
                                    float f10 = 0.0f;
                                    while (true) {
                                        if (!it12.hasNext()) {
                                            it2 = it6;
                                            it3 = it9;
                                            set = set3;
                                            set2 = set4;
                                            it4 = it11;
                                            f3 = f10;
                                            break;
                                        }
                                        Set<String> set6 = set5;
                                        String str7 = (String) it12.next();
                                        it2 = it6;
                                        float fMax2 = f10;
                                        for (String str8 : set6) {
                                            it3 = it9;
                                            set = set3;
                                            set2 = set4;
                                            it4 = it11;
                                            char c2 = 2;
                                            Iterator it13 = CollectionsKt.s0(new in.swiggy.koordinates.addressDefaulting.impl.c(2), set).iterator();
                                            float fMax3 = 0.0f;
                                            while (true) {
                                                if (!it13.hasNext()) {
                                                    str7 = str7;
                                                    it5 = it12;
                                                    break;
                                                }
                                                char c3 = c2;
                                                g gVar = (g) it13.next();
                                                Float fValueOf2 = Float.valueOf(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO);
                                                Iterator it14 = it13;
                                                if (gVar instanceof in.swiggy.localsearch.searchable.a) {
                                                    if (x.q(str7, str8, true)) {
                                                        fValueOf2 = fValueOf;
                                                    }
                                                    fFloatValue = fValueOf2.floatValue();
                                                    it5 = it12;
                                                } else {
                                                    it5 = it12;
                                                    if (gVar instanceof in.swiggy.localsearch.searchable.c) {
                                                        if (x.x(str8, str7, true)) {
                                                            fValueOf2 = fValueOf;
                                                        }
                                                        fFloatValue = fValueOf2.floatValue();
                                                    } else {
                                                        if (!(gVar instanceof in.swiggy.localsearch.searchable.b)) {
                                                            p.j();
                                                            return null;
                                                        }
                                                        str7.getClass();
                                                        str8.getClass();
                                                        int length = str7.length();
                                                        int length2 = str8.length();
                                                        if (length == 0 || length2 == 0) {
                                                            str7 = str7;
                                                            str2 = str8;
                                                            fB = f8;
                                                        } else {
                                                            CharSequence charSequenceH = kotlin.text.b0.H(str7.length(), str8);
                                                            CharSequence charSequenceH2 = kotlin.text.b0.H(str7.length() - 1, str8);
                                                            CharSequence charSequenceH3 = kotlin.text.b0.H(str7.length() + 1, str8);
                                                            CharSequence charSequenceH4 = kotlin.text.b0.H(str7.length() + 2, str8);
                                                            str2 = str8;
                                                            CharSequence[] charSequenceArr = new CharSequence[5];
                                                            charSequenceArr[0] = str2;
                                                            charSequenceArr[1] = charSequenceH;
                                                            charSequenceArr[c3] = charSequenceH2;
                                                            charSequenceArr[3] = charSequenceH3;
                                                            charSequenceArr[4] = charSequenceH4;
                                                            Iterator it15 = a0.j(charSequenceArr).iterator();
                                                            if (!it15.hasNext()) {
                                                                retrofit2.b.a();
                                                                return null;
                                                            }
                                                            CharSequence charSequence = (CharSequence) it15.next();
                                                            fB = h0.B(charSequence, str7) / Math.max(str7.length(), charSequence.length());
                                                            while (it15.hasNext()) {
                                                                CharSequence charSequence2 = (CharSequence) it15.next();
                                                                String str9 = str7;
                                                                fB = Math.min(fB, h0.B(charSequence2, str7) / Math.max(str9.length(), charSequence2.length()));
                                                                str7 = str9;
                                                            }
                                                            str7 = str7;
                                                        }
                                                        f4 = f8 - fB;
                                                        if (f4 < 0.7f) {
                                                            f4 = 0.0f;
                                                        }
                                                    }
                                                    fMax3 = Math.max(fMax3, f4 * gVar.f85074a);
                                                    if (fMax3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                                        break;
                                                    }
                                                    str8 = str2;
                                                    c2 = c3;
                                                    it13 = it14;
                                                    it12 = it5;
                                                    str7 = str7;
                                                }
                                                f4 = fFloatValue;
                                                str2 = str8;
                                                fMax3 = Math.max(fMax3, f4 * gVar.f85074a);
                                                if (fMax3 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                                                    break;
                                                    break;
                                                }
                                                str8 = str2;
                                                c2 = c3;
                                                it13 = it14;
                                                it12 = it5;
                                                str7 = str7;
                                            }
                                            fMax2 = Math.max(fMax2, fMax3);
                                            if (fMax2 == f8) {
                                                f3 = f8;
                                                break;
                                            }
                                            it9 = it3;
                                            set3 = set;
                                            set4 = set2;
                                            it11 = it4;
                                            it12 = it5;
                                            str7 = str7;
                                        }
                                        f10 = fMax2;
                                        set5 = set6;
                                        it6 = it2;
                                    }
                                    fMax = Math.max(fMax, f3);
                                    if (fMax == f8) {
                                        break;
                                    }
                                    it6 = it2;
                                    it9 = it3;
                                    set3 = set;
                                    set4 = set2;
                                    it11 = it4;
                                }
                            }
                            f9 += fMax;
                            setG2 = setG2;
                            it6 = it2;
                            it9 = it3;
                            set3 = set;
                        }
                    }
                    Iterator it16 = it6;
                    Iterator it17 = it9;
                    if (f9 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                        f7 = (f9 * bVar.b) + f7;
                    }
                    f5 = f8;
                    it6 = it16;
                    it9 = it17;
                }
                f2 = f5;
                it = it6;
                if (f7 > in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO) {
                    linkedHashMap.put(str5, Float.valueOf(f7));
                }
            } else {
                f2 = f5;
                it = it6;
            }
            f5 = f2;
            it6 = it;
        }
    }
}
