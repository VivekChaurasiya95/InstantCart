package in.swiggy.android.giftingCart;

import in.swiggy.android.imCart.data.l;
import in.swiggy.android.imCart.listeners.i;
import in.swiggy.android.imCart.p0;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.instamart_base.store.m;
import in.swiggy.android.instamart_base.store.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.b0;
import kotlin.collections.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements in.swiggy.android.imCart.validator.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f51658a;

    public f(k kVar) {
        kVar.getClass();
        this.f51658a = kVar;
    }

    @Override // in.swiggy.android.imCart.validator.a
    public final o a(l lVar, int i2, String str, m mVar, LinkedHashMap linkedHashMap, p pVar, l lVar2) {
        lVar.getClass();
        linkedHashMap.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new in.swiggy.android.instamart_base.store.l("", 200, 38000.0d, 80000.0d, new in.swiggy.android.instamart_base.store.c(200, 15000.0d), null, 480));
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj : arrayList) {
            StoreType storeType = ((in.swiggy.android.instamart_base.store.l) obj).f54250h;
            Object arrayList2 = linkedHashMap2.get(storeType);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap2.put(storeType, arrayList2);
            }
            ((List) arrayList2).add(obj);
        }
        int iA = o0.a(b0.q(arrayList, 10));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA);
        for (Object obj2 : arrayList) {
            linkedHashMap3.put(((in.swiggy.android.instamart_base.store.l) obj2).f54244a, obj2);
        }
        in.swiggy.android.instamart_base.store.l lVar3 = (in.swiggy.android.instamart_base.store.l) b0.r(linkedHashMap2.values()).get(0);
        Variation variation = lVar.f52274c;
        l lVar4 = (l) linkedHashMap.get(variation.getItemId());
        if (lVar4 != null) {
            Collection collectionValues = linkedHashMap.values();
            if (lVar4.b + i2 > variation.getCartConstraintsInfo().getMaxAllowedQuantity()) {
                return new in.swiggy.android.imCart.listeners.c(variation.getCartConstraintsInfo().getQuantityBreachMessage(), false);
            }
            Collection<l> collection = collectionValues;
            Iterator it = collection.iterator();
            int i3 = 0;
            while (it.hasNext()) {
                i3 += ((l) it.next()).b;
            }
            int i4 = i3 + i2;
            int i5 = lVar3.b;
            k kVar = this.f51658a;
            if (i4 > i5) {
                return new in.swiggy.android.imCart.listeners.c(kVar.d(p0.cart_level_quantity_failure_message, String.valueOf(i5)), false);
            }
            int weight = 0;
            for (l lVar5 : collection) {
                weight += lVar5.f52274c.getWeightInfo().getWeight() * lVar5.b;
            }
            double weight2 = (variation.getWeightInfo().getWeight() * i2) + weight;
            double d2 = lVar3.f54245c;
            if (weight2 > d2) {
                return new in.swiggy.android.imCart.listeners.c(kVar.d(p0.cart_level_weight_failure_message, String.valueOf(d2 / 1000.0d)), false);
            }
            int volume = 0;
            for (l lVar6 : collection) {
                volume += lVar6.f52274c.getDimension().getVolume() * lVar6.b;
            }
            if ((variation.getDimension().getVolume() * i2) + volume > lVar3.f54246d) {
                return new in.swiggy.android.imCart.listeners.c(kVar.getString(p0.cart_level_volume_failure_message), false);
            }
        }
        return i.f52387c;
    }
}
