package in.swiggy.koordinates.compass.reverseGeocode.transformer;

import androidx.work.impl.model.p;
import in.swiggy.koordinates.compass.reverseGeocode.api.data.g;
import in.swiggy.koordinates.compass.reverseGeocode.api.data.j;
import in.swiggy.koordinates.compass.reverseGeocode.api.data.m;
import in.swiggy.koordinates.compass.reverseGeocode.api.data.s;
import in.swiggy.koordinates.core.d;
import in.swiggy.koordinates.core.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.collections.a0;
import kotlin.collections.z;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f85038a;
    public final List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f85039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f85040d;

    public c() {
        RgTransformer$NameType rgTransformer$NameType = RgTransformer$NameType.SHORT_NAME;
        this.f85038a = z.c(new Pair(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY, rgTransformer$NameType));
        this.b = a0.j(new Pair("premise", RgTransformer$NameType.LONG_NAME), new Pair(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.SUB_LOC_2, rgTransformer$NameType), new Pair(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.SUB_LOC_3, rgTransformer$NameType), new Pair(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.SUB_LOC_1, rgTransformer$NameType), new Pair("route", rgTransformer$NameType), new Pair(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.NEIGHBOR, rgTransformer$NameType), new Pair("establishment", rgTransformer$NameType), new Pair(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY, rgTransformer$NameType));
        this.f85039c = a0.j(new Pair("sublocality", rgTransformer$NameType), new Pair(in.swiggy.android.tejas.feature.google.googlereversegeocode.model.b.LOCALITY, rgTransformer$NameType));
        this.f85040d = z.c(new Pair("postal_code", rgTransformer$NameType));
    }

    public static ArrayList a(String str, List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m mVar = (m) it.next();
                List listD = mVar.d();
                if (listD != null && listD.contains(str)) {
                    ArrayList arrayList2 = new ArrayList();
                    List<s> listA = mVar.a();
                    if (listA != null) {
                        for (s sVar : listA) {
                            if (sVar.a() != null && sVar.b() != null) {
                                arrayList2.add(new e(sVar.a().doubleValue(), sVar.b().doubleValue()));
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        arrayList.add(new in.swiggy.koordinates.core.geocoding.b(mVar.b(), mVar.c(), arrayList2));
                    }
                }
            }
        }
        return arrayList;
    }

    public static String b(LinkedHashMap linkedHashMap, List list) {
        String strB;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            List<a> list2 = (List) linkedHashMap.get(pair.f87263a);
            if (list2 != null) {
                for (a aVar : list2) {
                    int i2 = b.f85037a[((RgTransformer$NameType) pair.b).ordinal()];
                    if (i2 == 1) {
                        strB = aVar.b();
                    } else {
                        if (i2 != 2) {
                            p.j();
                            return null;
                        }
                        strB = aVar.a();
                    }
                    if (strB != null && strB.length() != 0) {
                        return strB;
                    }
                }
            }
        }
        return "";
    }

    /* JADX WARN: Code duplicated, block: B:94:0x01b6  */
    public final in.swiggy.koordinates.core.c c(e eVar, j jVar) {
        String strB;
        in.swiggy.koordinates.core.geocoding.a aVar;
        in.swiggy.koordinates.core.geocoding.c cVar;
        s sVarA;
        s sVarA2;
        List listA;
        String strC;
        String strA;
        String strA2;
        List<m> listB;
        List listA2 = jVar.a();
        in.swiggy.koordinates.compass.reverseGeocode.api.data.p pVar = listA2 != null ? (in.swiggy.koordinates.compass.reverseGeocode.api.data.p) listA2.get(0) : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (pVar != null && (listB = pVar.b()) != null) {
            for (m mVar : listB) {
                List<String> listD = mVar.d();
                if (listD != null) {
                    for (String str : listD) {
                        List list = (List) linkedHashMap.get(str);
                        a aVar2 = new a(mVar.c(), mVar.b());
                        if (list == null) {
                            linkedHashMap.put(str, a0.l(aVar2));
                        } else {
                            list.add(aVar2);
                        }
                    }
                }
            }
        }
        String strD = pVar != null ? pVar.d() : null;
        String strB2 = b(linkedHashMap, this.b);
        String str2 = (pVar == null || (strA2 = pVar.a()) == null) ? "" : strA2;
        String str3 = (pVar == null || (strA = pVar.a()) == null) ? "" : strA;
        List listB2 = pVar != null ? pVar.b() : null;
        if (listB2 == null) {
            strB = null;
            break;
        }
        Iterator it = listB2.iterator();
        while (true) {
            if (!it.hasNext()) {
                strB = null;
                break;
            }
            m mVar2 = (m) it.next();
            List listD2 = mVar2.d();
            if (listD2 != null && listD2.contains("premise") && (listA = mVar2.a()) != null && !listA.isEmpty() && (strC = mVar2.c()) != null && strC.length() != 0) {
                strB = mVar2.c();
                break;
            }
        }
        if (strB == null) {
            strB = b(linkedHashMap, this.f85039c);
        }
        String str4 = strB;
        String strB3 = b(linkedHashMap, this.f85038a);
        String strB4 = b(linkedHashMap, this.f85040d);
        in.swiggy.koordinates.compass.reverseGeocode.api.data.c cVarC = pVar != null ? pVar.c() : null;
        if (((cVarC == null || (sVarA2 = cVarC.a()) == null) ? null : sVarA2.a()) == null || cVarC.a().b() == null) {
            aVar = null;
        } else {
            g gVarC = cVarC.c();
            if (((gVarC == null || (sVarA = gVarC.a()) == null) ? null : sVarA.a()) == null || cVarC.c().a().b() == null) {
                cVar = null;
            } else {
                s sVarB = cVarC.c().b();
                if ((sVarB != null ? sVarB.a() : null) == null || cVarC.c().b().b() == null) {
                    cVar = null;
                } else {
                    cVar = new in.swiggy.koordinates.core.geocoding.c(new e(cVarC.c().a().a().doubleValue(), cVarC.c().a().b().doubleValue()), new e(cVarC.c().b().a().doubleValue(), cVarC.c().b().b().doubleValue()));
                }
            }
            aVar = new in.swiggy.koordinates.core.geocoding.a(new e(cVarC.a().a().doubleValue(), cVarC.a().b().doubleValue()), cVarC.b(), cVar);
        }
        ArrayList arrayListA = a("nearby", pVar != 0 ? pVar.b() : null);
        ArrayList arrayListA2 = a("premise", pVar != 0 ? pVar.b() : null);
        List listB3 = pVar != 0 ? pVar.b() : null;
        ArrayList arrayList = new ArrayList();
        if (listB3 != null) {
            Iterator it2 = listB3.iterator();
            while (it2.hasNext()) {
                m mVar3 = (m) it2.next();
                ArrayList arrayList2 = new ArrayList();
                List<s> listA3 = mVar3.a();
                if (listA3 != null) {
                    for (s sVar : listA3) {
                        if (sVar.a() != null && sVar.b() != null) {
                            arrayList2.add(new e(sVar.a().doubleValue(), sVar.b().doubleValue()));
                        }
                        it2 = it2;
                        mVar3 = mVar3;
                    }
                }
                Iterator it3 = it2;
                m mVar4 = mVar3;
                String strC2 = mVar4.c();
                String strB5 = mVar4.b();
                List listD3 = mVar4.d();
                if (listD3 == null) {
                    listD3 = EmptyList.f87280a;
                }
                arrayList.add(new d(strC2, strB5, arrayList2, listD3));
                it2 = it3;
            }
        }
        return new in.swiggy.koordinates.core.c(eVar, strD, strB2, str2, str3, str4, strB3, strB4, aVar, arrayListA, arrayListA2, arrayList);
    }
}
