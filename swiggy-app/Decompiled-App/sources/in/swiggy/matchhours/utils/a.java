package in.swiggy.matchhours.utils;

import com.swiggy.gandalf.widgets.v2.IplFloatyWidget;
import in.swiggy.android.tejas.commons.feature.home.model.pageconfig.HomeConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.b0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
public abstract class a {
    public static Set a(List list) {
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return EmptySet.f87282a;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            HomeConfig homeConfig = (HomeConfig) it.next();
            String strA = null;
            if (homeConfig instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a) {
                IplFloatyWidget.FloatyType floatyTypeF = ((in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.a) homeConfig).f();
                if (Intrinsics.e(floatyTypeF, IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID.INSTANCE)) {
                    strA = b.a(IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL.INSTANCE);
                } else if (floatyTypeF != null) {
                    strA = b.a(floatyTypeF);
                }
                if (strA != null) {
                    linkedHashSet.add(strA);
                }
            } else if (homeConfig instanceof in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.c) {
                IplFloatyWidget.FloatyType floatyTypeD = ((in.swiggy.android.tejas.feature.home.model.pageconfig.matchhour.c) homeConfig).d();
                if (Intrinsics.e(floatyTypeD, IplFloatyWidget.FloatyType.FLOATY_TYPE_INVALID.INSTANCE)) {
                    strA = b.a(IplFloatyWidget.FloatyType.FLOATY_TYPE_IPL.INSTANCE);
                } else if (floatyTypeD != null) {
                    strA = b.a(floatyTypeD);
                }
                if (strA != null) {
                    linkedHashSet.add(strA);
                }
            }
        }
        return linkedHashSet;
    }

    public static void b(c cVar, String str, List list) {
        cVar.getClass();
        str.getClass();
        Set setA = a(list);
        setA.getClass();
        synchronized (cVar.f85307a) {
            try {
                boolean zIsEmpty = setA.isEmpty();
                LinkedHashMap linkedHashMap = cVar.f85307a;
                if (zIsEmpty) {
                    linkedHashMap.remove(str);
                } else {
                    linkedHashMap.put(str, setA);
                }
                cVar.b = CollectionsKt.I0(b0.r(cVar.f85307a.values()));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
