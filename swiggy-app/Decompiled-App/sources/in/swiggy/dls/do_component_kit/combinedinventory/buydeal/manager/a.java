package in.swiggy.dls.do_component_kit.combinedinventory.buydeal.manager;

import in.swiggy.android.deeplinks.processor.DineoutDigitalMenuDeeplinkProcessor;
import in.swiggy.android.dls.compose.addbutton.u;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.f;
import in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.g;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.CombinedInventoryDisplayType;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.h;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.DineoutProceedWidget;
import in.swiggy.dls.do_component_kit.combinedinventory.buydeal.ui.dateSlotWidget.date.BuyDealDateSlotWidget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.f0;
import kotlin.collections.p0;

/* JADX INFO: loaded from: classes8.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a f82585a;
    public static in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c f82586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static in.swiggy.dls.common_component_kit.model.e f82587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b f82588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static in.swiggy.dls.common_component_kit.model.e f82589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Boolean f82590g;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static f f82596m;
    public static g n;
    public static f o;
    public static BuyDealDateSlotWidget p;
    public static Integer q;
    public static boolean r;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ArrayList f82591h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ArrayList f82592i = new ArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ArrayList f82593j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final ArrayList f82594k = new ArrayList();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final ArrayList f82595l = new ArrayList();
    public static CombinedInventoryDisplayType s = CombinedInventoryDisplayType.DISPLAY_TYPE_INVALID;

    public static void a(b bVar) {
        ArrayList arrayList = f82593j;
        if (arrayList.contains(bVar)) {
            return;
        }
        arrayList.add(bVar);
    }

    public static void b(DineoutProceedWidget dineoutProceedWidget) {
        ArrayList arrayList = f82591h;
        if (!arrayList.contains(dineoutProceedWidget)) {
            arrayList.add(dineoutProceedWidget);
        }
        Boolean bool = f82590g;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            dineoutProceedWidget.b = bool;
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.b bVar = dineoutProceedWidget.f82603c;
            if (bVar != null) {
                bVar.b = zBooleanValue;
            }
            dineoutProceedWidget.n(bVar);
        }
    }

    public static void c() {
        f82585a = null;
        b = null;
        f82586c = null;
        f82588e = null;
        f82587d = null;
        f82589f = null;
        f82591h.clear();
        f82593j.clear();
        f82592i.clear();
        f82594k.clear();
        f82595l.clear();
        f82596m = null;
        n = null;
        o = null;
        p = null;
        q = null;
        f82590g = null;
    }

    public static int d(String str) {
        h hVar;
        str.getClass();
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar = f82586c;
        if (cVar == null || (hVar = (h) cVar.f82536g.get(str)) == null) {
            return 0;
        }
        return hVar.b;
    }

    public static h e(String str) {
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar = f82586c;
        if (cVar != null) {
            return (h) cVar.f82536g.get(str);
        }
        return null;
    }

    public static int f() {
        in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar = f82585a;
        if (aVar != null) {
            return aVar.f82500g;
        }
        return 0;
    }

    public static void g() {
        n((f() <= 0 || b == null || f82586c == null || f82587d == null) ? false : true);
    }

    public static void h(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar, Integer num) {
        aVar.getClass();
        b = aVar;
        Iterator it = f82593j.iterator();
        while (it.hasNext()) {
            ((b) it.next()).c0(aVar, num);
        }
        f82586c = null;
        Iterator it2 = f82594k.iterator();
        while (it2.hasNext()) {
            ((e) it2.next()).i();
        }
        f82587d = null;
        Iterator it3 = f82595l.iterator();
        while (it3.hasNext()) {
            ((d) it3.next()).J();
        }
        g();
    }

    public static void i(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.a aVar) {
        in.swiggy.dls.common_component_kit.model.e eVar;
        aVar.getClass();
        f82585a = aVar;
        Iterator it = f82592i.iterator();
        while (it.hasNext()) {
            ((c) it.next()).p0(aVar);
        }
        in.swiggy.dls.common_component_kit.model.e eVar2 = f82587d;
        if (eVar2 != null) {
            if (aVar.f82500g > d(eVar2.f79623a)) {
                f82587d = null;
                Iterator it2 = f82595l.iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).J();
                }
            }
        }
        if (f82587d == null && (eVar = f82589f) != null) {
            String str = eVar.f79623a;
            boolean z = e(str) != null;
            int iD = d(str);
            if (z && aVar.f82500g <= iD && iD > 0) {
                j(eVar, null);
                return;
            }
        }
        g();
    }

    public static void j(in.swiggy.dls.common_component_kit.model.e eVar, Integer num) {
        eVar.getClass();
        f82587d = eVar;
        f82589f = eVar;
        Iterator it = f82595l.iterator();
        while (it.hasNext()) {
            ((d) it.next()).P(eVar, num);
        }
        g();
    }

    public static void k(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c cVar, Integer num) {
        if (cVar.equals(f82586c)) {
            return;
        }
        f82586c = cVar;
        f82587d = null;
        Iterator it = f82595l.iterator();
        while (it.hasNext()) {
            ((d) it.next()).J();
        }
        Iterator it2 = f82594k.iterator();
        while (it2.hasNext()) {
            ((e) it2.next()).g(cVar, num);
        }
        g();
    }

    public static void l(in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.b bVar, boolean z) {
        f82588e = bVar;
        f fVar = f82596m;
        if (fVar != null) {
            ArrayList arrayList = bVar.f82529h;
            String strB0 = CollectionsKt.b0(arrayList, ",", null, null, new u(17), 30);
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                f0.u(((in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.c) it.next()).f82536g.keySet(), arrayList2);
            }
            String strB1 = CollectionsKt.b0(arrayList2, ",", null, null, null, 62);
            Pair pair = new Pair(DineoutDigitalMenuDeeplinkProcessor.EXTRA_RESTAURANT_ID, fVar.f45776f);
            Pair pair2 = new Pair("Source", fVar.f45777g);
            Pair pair3 = new Pair("slotDetails", bVar.f82523a);
            Pair pair4 = new Pair("invStatus", Integer.valueOf(bVar.f82527f));
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.dateSlots.a aVar = b;
            HashMap mapE = p0.e(pair, pair2, pair3, pair4, new Pair("dateSelected", aVar != null ? aVar.b : null), new Pair(EntityTileTextContainer.MONTH, aVar != null ? aVar.f82521k : null), new Pair("slotsAvailable", strB0), new Pair("dealId", strB1));
            mapE.put("preSelectedFlag", Integer.valueOf(z ? 1 : 0));
            String strC = in.swiggy.android.tejas.commons.utils.a.a().c(mapE);
            strC.getClass();
            in.swiggy.android.docombinedinventory.viewmodels.combinedinventory.a.K0(fVar, strC, 0, null, null, 14);
        }
    }

    public static void m(String str, String str2, int i2, int i3, String str3) {
        str.getClass();
        g gVar = n;
        if (gVar != null) {
            LinkedHashMap linkedHashMapI = p0.i(new Pair("inventoryLeft", str2), new Pair("offerId", str), new Pair("guestCount", Integer.valueOf(i2)), new Pair("message", str3));
            HashMap mapP0 = gVar.P0();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(mapP0);
            linkedHashMap.putAll(linkedHashMapI);
            String strC = in.swiggy.android.tejas.commons.utils.a.a().c(linkedHashMap);
            strC.getClass();
            gVar.F0(i3, strC, "select-offer-click-toast-message", gVar.f45785e.getValue());
        }
    }

    public static void n(boolean z) {
        f82590g = Boolean.valueOf(z);
        for (DineoutProceedWidget dineoutProceedWidget : f82591h) {
            dineoutProceedWidget.b = Boolean.valueOf(z);
            in.swiggy.dls.do_component_kit.combinedinventory.buydeal.datamodels.b bVar = dineoutProceedWidget.f82603c;
            if (bVar != null) {
                bVar.b = z;
            }
            dineoutProceedWidget.n(bVar);
        }
    }
}
