package in.swiggy.android.mxn.instamart.shoppingList.state;

import androidx.work.impl.model.p;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.mxn.instamart.model.b;
import in.swiggy.android.mxn.instamart.shoppingList.c;
import in.swiggy.android.mxn.instamart.shoppingList.d;
import in.swiggy.android.mxn.instamart.shoppingList.e;
import in.swiggy.android.mxn.instamart.shoppingList.f;
import in.swiggy.android.mxn.instamart.shoppingList.g;
import in.swiggy.android.mxn.instamart.shoppingList.h;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import kotlin.collections.o0;
import kotlin.collections.p0;
import kotlinx.coroutines.flow.j0;
import kotlinx.coroutines.flow.k;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f59992a = new LinkedHashMap();
    public final LinkedHashMap b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j0 f59993c = k.b(1, 0, null, 6);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j0 f59994d = k.b(1, 0, null, 6);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f59995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f59996f;

    public final void a(IMProductWithAnalytics iMProductWithAnalytics, String str, int i2) {
        String productId = iMProductWithAnalytics.getItem().getProductId();
        LinkedHashMap linkedHashMap = this.f59992a;
        b bVar = (b) linkedHashMap.get(productId);
        if (bVar == null) {
            linkedHashMap.put(iMProductWithAnalytics.getItem().getProductId(), new b(iMProductWithAnalytics, p0.i(new Pair(str, Integer.valueOf(i2)))));
        } else {
            bVar.b.put(str, Integer.valueOf(i2));
            linkedHashMap.put(iMProductWithAnalytics.getItem().getProductId(), bVar);
        }
        this.f59993c.a(iMProductWithAnalytics.getItem().getProductId());
        this.f59994d.a(str);
    }

    public final List b() {
        return CollectionsKt.E0(this.f59992a.values());
    }

    public final void c(h hVar) {
        Integer num;
        int iIntValue;
        b bVar;
        boolean z = hVar instanceof c;
        LinkedHashMap linkedHashMap = this.f59992a;
        if (!z) {
            if (hVar instanceof d) {
                d dVar = (d) hVar;
                a(dVar.f59953a, dVar.b, 1);
                return;
            }
            if (hVar instanceof g) {
                g gVar = (g) hVar;
                String str = gVar.f59956a;
                String str2 = gVar.b;
                b bVar2 = (b) linkedHashMap.get(str);
                if (bVar2 != null) {
                    Map map = bVar2.b;
                    map.remove(str2);
                    if (map.isEmpty()) {
                        linkedHashMap.remove(str);
                    }
                }
                this.f59993c.a(str);
                this.f59994d.a(str2);
                return;
            }
            if (hVar instanceof e) {
                e eVar = (e) hVar;
                String str3 = eVar.f59954a;
                String str4 = eVar.b;
                b bVar3 = (b) linkedHashMap.get(str3);
                if (bVar3 == null || (num = (Integer) bVar3.b.get(str4)) == null || (iIntValue = num.intValue() - 1) < 1) {
                    return;
                }
                a(bVar3.f59887a, str4, iIntValue);
                return;
            }
            if (!(hVar instanceof f)) {
                p.j();
                return;
            }
            f fVar = (f) hVar;
            String str5 = fVar.f59955a;
            String str6 = fVar.b;
            b bVar4 = (b) linkedHashMap.get(str5);
            if (bVar4 == null) {
                return;
            }
            Integer num2 = (Integer) bVar4.b.get(str6);
            a(bVar4.f59887a, str6, (num2 != null ? num2.intValue() : 0) + 1);
            return;
        }
        c cVar = (c) hVar;
        ArrayList<IMProductWithAnalytics> arrayList = cVar.b;
        String str7 = cVar.f59951c;
        List list = cVar.f59952d;
        this.f59995e = str7;
        this.f59996f = list;
        linkedHashMap.clear();
        LinkedHashMap linkedHashMap2 = this.b;
        linkedHashMap2.clear();
        for (IMProductWithAnalytics iMProductWithAnalytics : arrayList) {
            boolean z2 = iMProductWithAnalytics.isAvailableAtStore() && (iMProductWithAnalytics.getItem().getInStock() && iMProductWithAnalytics.getItem().isAvailable());
            Integer shoppingListQuantity = iMProductWithAnalytics.getShoppingListQuantity();
            if (shoppingListQuantity != null) {
                String productId = iMProductWithAnalytics.getItem().getProductId();
                b bVar5 = z2 ? (b) linkedHashMap.get(productId) : (b) linkedHashMap2.get(productId);
                if (bVar5 == null) {
                    List<Variation> variations = iMProductWithAnalytics.getItem().getVariations();
                    int iA = o0.a(b0.q(variations, 10));
                    if (iA < 16) {
                        iA = 16;
                    }
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA);
                    Iterator<T> it = variations.iterator();
                    while (it.hasNext()) {
                        linkedHashMap3.put(((Variation) it.next()).getSpinId(), shoppingListQuantity);
                    }
                    bVar = new b(iMProductWithAnalytics, new LinkedHashMap(linkedHashMap3));
                } else {
                    Map map2 = bVar5.b;
                    ArrayList arrayListJ0 = CollectionsKt.j0(iMProductWithAnalytics.getItem().getVariations(), bVar5.f59887a.getItem().getVariations());
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : arrayListJ0) {
                        if (hashSet.add(((Variation) obj).getSpinId())) {
                            arrayList2.add(obj);
                        }
                    }
                    Iterator<Variation> it2 = iMProductWithAnalytics.getItem().getVariations().iterator();
                    while (it2.hasNext()) {
                        map2.put(it2.next().getSpinId(), shoppingListQuantity);
                    }
                    IMProductWithAnalytics iMProductWithAnalyticsCopy$default = IMProductWithAnalytics.copy$default(iMProductWithAnalytics, InstamartProduct.copy$default(iMProductWithAnalytics.getItem(), null, null, null, null, arrayList2, null, null, false, false, false, null, null, null, null, null, null, null, 131055, null), null, null, null, null, false, 62, null);
                    iMProductWithAnalyticsCopy$default.getClass();
                    bVar = new b(iMProductWithAnalyticsCopy$default, map2);
                }
                if (z2) {
                    linkedHashMap.put(productId, bVar);
                } else {
                    linkedHashMap2.put(productId, bVar);
                }
            }
        }
    }
}
