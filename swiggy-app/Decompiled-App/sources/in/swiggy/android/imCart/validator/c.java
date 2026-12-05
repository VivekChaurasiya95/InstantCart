package in.swiggy.android.imCart.validator;

import in.swiggy.android.fragments.j;
import in.swiggy.android.imCart.data.l;
import in.swiggy.android.imCart.listeners.d;
import in.swiggy.android.imCart.listeners.e;
import in.swiggy.android.imCart.listeners.f;
import in.swiggy.android.imCart.listeners.g;
import in.swiggy.android.imCart.listeners.h;
import in.swiggy.android.imCart.listeners.i;
import in.swiggy.android.imCart.p0;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.store.m;
import in.swiggy.android.instamart_base.store.p;
import in.swiggy.android.mvvm.services.k;
import in.swiggy.android.tejas.im.configs.r;
import in.swiggy.android.tejas.im.feature.model.cartdata.MetaDetails;
import in.swiggy.android.tejas.im.feature.model.cartdata.instamartitem.QuantityThresholdHalfCard;
import in.swiggy.android.widget.rxcards.viewmodels.rig.o;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f52502a;
    public final in.swiggy.android.analytics.newrelic.b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final in.swiggy.android.imCart.shipment.a f52503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f52504d;

    public c(k kVar, in.swiggy.android.analytics.newrelic.b bVar, in.swiggy.android.imCart.shipment.a aVar, in.swiggy.android.instamart.repository.k kVar2) {
        this.f52502a = kVar;
        this.b = bVar;
        this.f52503c = aVar;
        this.f52504d = kVar2;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a4 A[EDGE_INSN: B:43:0x00a4->B:42:0x00a2 BREAK  A[LOOP:0: B:37:0x0087->B:103:?]] */
    @Override // in.swiggy.android.imCart.validator.a
    public final o a(l lVar, int i2, String str, m mVar, LinkedHashMap linkedHashMap, p pVar, l lVar2) {
        int iD;
        double dC;
        double dB;
        boolean z;
        in.swiggy.android.imCart.shipment.b bVar;
        MetaDetails metaDetailsA;
        String title;
        lVar.getClass();
        linkedHashMap.getClass();
        in.swiggy.android.instamart_base.store.l lVarA = mVar != null ? mVar.a(lVar.h()) : null;
        if (lVarA != null) {
            iD = lVarA.d();
        } else {
            iD = pVar != null ? pVar.d() : 200;
        }
        if (lVarA != null) {
            dC = lVarA.c();
        } else {
            dC = pVar != null ? pVar.c() : 38000.0d;
        }
        if (lVarA != null) {
            dB = lVarA.b();
        } else {
            dB = pVar != null ? pVar.b() : 100000.0d;
        }
        String str2 = "";
        if (lVarA == null && pVar == null) {
            g(lVar.h(), mVar, str == null ? "" : str);
        }
        if (!Intrinsics.e(str, "review_cart")) {
            z = false;
            break;
        }
        Collection collectionValues = linkedHashMap.values();
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                if (!Intrinsics.e(((l) it.next()).h(), lVar.h())) {
                    z = true;
                    break;
                }
            }
        } else {
            z = false;
            break;
        }
        boolean z2 = z;
        String shipmentIdV2 = lVar.i().getShipmentIdV2();
        if (shipmentIdV2 != null && (bVar = (in.swiggy.android.imCart.shipment.b) this.f52503c.f52449c.get(shipmentIdV2)) != null && (metaDetailsA = bVar.a()) != null && (title = metaDetailsA.getTitle()) != null) {
            str2 = title;
        }
        if (!lVar.i().isPrintItem()) {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                Iterator it3 = it2;
                if (Intrinsics.e(((l) entry.getValue()).h(), lVar.h())) {
                    linkedHashMap2.put(entry.getKey(), entry.getValue());
                }
                it2 = it3;
            }
            Collection collectionValues2 = linkedHashMap2.values();
            if (f(lVar2, i2, lVar, str)) {
                return new in.swiggy.android.imCart.listeners.c(lVar.i().getCartConstraintsInfo().getQuantityBreachMessage());
            }
            boolean zB = b(collectionValues2, i2, str, iD);
            k kVar = this.f52502a;
            if (zB) {
                return new in.swiggy.android.imCart.listeners.c(z2 ? kVar.d(p0.multi_cart_level_quantity_failure_message, str2, String.valueOf(iD)) : kVar.d(p0.cart_level_quantity_failure_message, String.valueOf(iD)));
            }
            double d2 = dC;
            if (d(collectionValues2, i2, lVar, str, d2)) {
                String strValueOf = String.valueOf(d2 / 1000.0d);
                return new in.swiggy.android.imCart.listeners.c(z2 ? kVar.d(p0.multi_cart_level_weight_failure_message, str2, strValueOf) : kVar.d(p0.cart_level_weight_failure_message, strValueOf));
            }
            if (c(collectionValues2, i2, lVar, str, dB)) {
                return new in.swiggy.android.imCart.listeners.c(z2 ? kVar.d(p0.multi_cart_level_volume_failure_message, str2) : kVar.getString(p0.cart_level_volume_failure_message));
            }
            if (e(collectionValues2, i2, lVar, str)) {
                return d.f52376c;
            }
            h hVarH = h(i2, lVar, lVar2);
            if (hVarH != null) {
                return hVarH;
            }
        }
        return i.f52387c;
    }

    public final boolean b(Collection collection, int i2, String str, int i3) {
        Iterator it = collection.iterator();
        int iF = 0;
        while (it.hasNext()) {
            iF += ((l) it.next()).f();
        }
        int i4 = iF + i2;
        if (i4 <= i3) {
            return false;
        }
        this.b.a("im-cart-quantity-exceeded", kotlin.collections.p0.i(new Pair("max_allowed_quantity", String.valueOf(i3)), new Pair("current_quantity", String.valueOf(i4)), new Pair("screen_name", String.valueOf(str))));
        return true;
    }

    public final boolean c(Collection collection, int i2, l lVar, String str, double d2) {
        Iterator it = collection.iterator();
        int volume = 0;
        while (it.hasNext()) {
            l lVar2 = (l) it.next();
            volume += lVar2.i().getDimension().getVolume() * lVar2.f();
        }
        int volume2 = (lVar.i().getDimension().getVolume() * i2) + volume;
        if (volume2 <= d2) {
            return false;
        }
        this.b.a("im-cart-volume-exceeded", kotlin.collections.p0.i(new Pair("max_allowed_volume", String.valueOf(d2)), new Pair("current_volume", String.valueOf(volume2)), new Pair("screen_name", String.valueOf(str))));
        return true;
    }

    public final boolean d(Collection collection, int i2, l lVar, String str, double d2) {
        Iterator it = collection.iterator();
        int weight = 0;
        while (it.hasNext()) {
            l lVar2 = (l) it.next();
            weight += lVar2.i().getWeightInfo().getWeight() * lVar2.f();
        }
        int weight2 = (lVar.i().getWeightInfo().getWeight() * i2) + weight;
        if (weight2 <= d2) {
            return false;
        }
        this.b.a("im-cart-weight-exceeded", kotlin.collections.p0.i(new Pair("max_allowed_weight", String.valueOf(d2)), new Pair("current_weight", String.valueOf(weight2)), new Pair("screen_name", String.valueOf(str))));
        return true;
    }

    public final boolean e(Collection collection, int i2, l lVar, String str) {
        Object next;
        FlashSalePrice flashSalePrice;
        Price price = lVar.i().getPrice();
        int redemptionUnits = (price == null || (flashSalePrice = price.getFlashSalePrice()) == null) ? 0 : flashSalePrice.getRedemptionUnits();
        if (redemptionUnits > 0) {
            Iterator it = collection.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((l) next).i().getItemId(), lVar.i().getItemId()));
            l lVar2 = (l) next;
            int iF = lVar2 != null ? lVar2.f() : 0;
            if (i2 > 0 && iF == redemptionUnits) {
                String strH = lVar.h();
                String strE = lVar.e();
                strH.getClass();
                strE.getClass();
                this.b.a("im-flash-sale-quantity-exceeded", kotlin.collections.p0.i(new Pair("variant_store_id", strH), new Pair("product_id", strE), new Pair("redemption_limit", String.valueOf(redemptionUnits)), new Pair("screen_name", String.valueOf(str))));
                return true;
            }
        }
        return false;
    }

    public final boolean f(l lVar, int i2, l lVar2, String str) {
        int maxAllowedQuantity;
        if (lVar == null || lVar.f() + i2 <= (maxAllowedQuantity = lVar2.i().getCartConstraintsInfo().getMaxAllowedQuantity())) {
            return false;
        }
        this.b.a("im-item-quantity-exceeded", kotlin.collections.p0.i(new Pair("max_allowed_quantity", String.valueOf(maxAllowedQuantity)), new Pair("current_quantity", String.valueOf(lVar.f() + i2)), new Pair("screen_name", String.valueOf(str))));
        return true;
    }

    public final void g(String str, m mVar, String str2) {
        String strB0;
        str.getClass();
        if (mVar != null) {
            strB0 = mVar.d() ? "empty" : CollectionsKt.b0(mVar.b(), ",", null, null, new j(15), 30);
        } else {
            strB0 = "null";
        }
        this.b.a("instmart-store-id-not-present", kotlin.collections.p0.i(new Pair("store_ids", strB0), new Pair("variant_store_id", str), new Pair("screen_name", str2)));
    }

    public final h h(int i2, l lVar, l lVar2) {
        Object next;
        if (i2 > 0) {
            int iF = lVar2 != null ? lVar2.f() : 0;
            String spinId = lVar.i().getSpinId();
            spinId.getClass();
            Iterator it = this.f52504d.f54097g.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.e(((r) next).e(), spinId));
            r rVar = (r) next;
            if (rVar != null) {
                int iC = rVar.c() - rVar.d();
                int i3 = iC < 0 ? 0 : iC;
                if (i3 > 0 && iF == i3) {
                    return new e(lVar.e(), lVar.i().getItemId(), i3, rVar.b(), rVar.a());
                }
            }
            QuantityThresholdHalfCard quantityThresholdHalfCardG = lVar.g();
            if (quantityThresholdHalfCardG == null) {
                quantityThresholdHalfCardG = lVar2 != null ? lVar2.g() : null;
            }
            Integer quantityThreshold = quantityThresholdHalfCardG != null ? quantityThresholdHalfCardG.getQuantityThreshold() : null;
            if (quantityThreshold != null && quantityThreshold.intValue() > 0 && iF == quantityThreshold.intValue()) {
                return f.f52382c;
            }
            Price price = lVar.i().getPrice();
            SalePrice salePrice = price != null ? price.getSalePrice() : null;
            if (salePrice != null && salePrice.getMaxAllowedQuantity() > 0 && iF == salePrice.getMaxAllowedQuantity()) {
                return new g(salePrice.getHalfCardText(), lVar.e(), lVar.i().getItemId(), salePrice.getMaxAllowedQuantity());
            }
        }
        return null;
    }
}
