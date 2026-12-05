package in.swiggy.android.widget.clustercard.itemwidget;

import android.view.View;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.imCart.c0;
import in.swiggy.android.imCart.e0;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.shoppingList.ItemWidgetEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Triple;
import kotlin.collections.p0;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class v extends in.swiggy.android.listingkit.widgets.d implements in.swiggy.android.imCart.listeners.a, in.swiggy.android.imCart.listeners.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69425a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ItemWidgetEntity f69426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.j f69427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.commonsui.utils.dls.i f69428e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final in.swiggy.android.mvvm.services.k f69429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final in.swiggy.android.imCart.listeners.k f69430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f69431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final IFeatureFlags f69432i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f69433j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.moengage.core.internal.data.reports.j f69434k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f69435l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final in.swiggy.android.instamart.repository.k f69436m;
    public final HashMap n;
    public Variation o;
    public final Lazy p;
    public final Lazy q;
    public final ObservableInt r;
    public final ObservableField s;

    public v(int i2, String str, ItemWidgetEntity itemWidgetEntity, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.imCart.listeners.k kVar2, in.swiggy.android.listingkit.interfaces.k kVar3, IFeatureFlags iFeatureFlags, int i3, com.moengage.core.internal.data.reports.j jVar2, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.instamart.repository.k kVar4, HashMap map) {
        str.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        aVar.getClass();
        kVar4.getClass();
        this.f69425a = i2;
        this.b = str;
        this.f69426c = itemWidgetEntity;
        this.f69427d = jVar;
        this.f69428e = iVar;
        this.f69429f = kVar;
        this.f69430g = kVar2;
        this.f69431h = kVar3;
        this.f69432i = iFeatureFlags;
        this.f69433j = i3;
        this.f69434k = jVar2;
        this.f69435l = aVar;
        this.f69436m = kVar4;
        this.n = map;
        this.p = LazyKt.lazy(new s(this, 1));
        this.q = LazyKt.lazy(new s(this, 2));
        this.r = new ObservableInt(-1);
        this.s = new ObservableField();
    }

    public abstract ObservableField F0();

    @Override // in.swiggy.android.imCart.listeners.a
    public final Triple G(InstamartProduct instamartProduct, boolean z, boolean z2) {
        instamartProduct.getClass();
        return this.f69430g.G(instamartProduct, false, z2);
    }

    public Map I0() {
        return p0.c();
    }

    public final Variation K0(InstamartProduct instamartProduct) {
        Variation variation;
        instamartProduct.getClass();
        Variation variation2 = this.o;
        if (variation2 != null) {
            return variation2;
        }
        if (n0.A(instamartProduct)) {
            variation = null;
        } else {
            for (Variation variation3 : instamartProduct.getVariations()) {
                if (variation3.isListingVariant()) {
                    variation = variation3;
                }
            }
            variation = instamartProduct.getVariations().get(0);
        }
        this.o = variation;
        return variation;
    }

    public final boolean M0() {
        Boolean bool;
        e0 cart = this.f69430g.getCart();
        c0 c0Var = cart instanceof c0 ? (c0) cart : null;
        if (c0Var == null || (bool = c0Var.f52017a.f52270l) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean P0() {
        InstamartProduct item = this.f69426c.getData().getItem();
        Variation variationK0 = K0(item);
        if (item.getInStock() && item.isAvailable()) {
            if (variationK0 != null ? variationK0.getInStock() : false) {
                return true;
            }
        }
        return false;
    }

    public final void Q0(LinkedHashMap linkedHashMap) {
        FlashSalePrice flashSalePrice;
        Price price;
        Price price2;
        MaxSaverPrice maxSaverPrice;
        FlashSalePrice flashSalePrice2;
        Price price3;
        linkedHashMap.putAll(I0());
        ItemWidgetEntity itemWidgetEntity = this.f69426c;
        Variation variationK0 = K0(itemWidgetEntity.getData().getItem());
        String pricePerUnit = null;
        String storeId = variationK0 != null ? variationK0.getStoreId() : null;
        if (storeId != null) {
            linkedHashMap.put("storeId", storeId);
            String strG = this.f69436m.g(storeId);
            if (strG == null) {
                strG = "-";
            }
            if (!strG.equals("-") || !linkedHashMap.containsKey("storeIDflag")) {
                linkedHashMap.put("storeIDflag", strG);
            }
        }
        Variation variationK1 = K0(itemWidgetEntity.getData().getItem());
        if (variationK1 != null && (price3 = variationK1.getPrice()) != null) {
            linkedHashMap.put("shown_price", String.valueOf(price3.getDiscounted()));
            linkedHashMap.put("actual_price", String.valueOf(price3.getActual()));
        }
        Variation variationK2 = K0(itemWidgetEntity.getData().getItem());
        ItemType itemType = ItemType.SPIN_COLLECTION_ITEM;
        in.swiggy.android.imCart.listeners.k kVar = this.f69430g;
        kVar.getClass();
        itemType.getClass();
        boolean z = true;
        linkedHashMap.put("flashSale", String.valueOf((variationK2 == null || (flashSalePrice = variationK2.getPrice().getFlashSalePrice()) == null || kVar.W1(variationK2.getItemId(), variationK2.getSpinId(), itemType) >= flashSalePrice.getRedemptionUnits()) ? false : true));
        Variation variationK3 = K0(itemWidgetEntity.getData().getItem());
        if (variationK3 != null && (flashSalePrice2 = variationK3.getPrice().getFlashSalePrice()) != null && kVar.W1(variationK3.getItemId(), variationK3.getSpinId(), itemType) < flashSalePrice2.getRedemptionUnits()) {
            FlashSalePrice flashSalePrice3 = variationK3.getPrice().getFlashSalePrice();
            if (flashSalePrice3 != null) {
                pricePerUnit = flashSalePrice3.getNonFlashSaleUnitLevelPrice();
            }
        } else if (M0()) {
            if (variationK3 != null && (price2 = variationK3.getPrice()) != null && (maxSaverPrice = price2.getMaxSaverPrice()) != null) {
                pricePerUnit = maxSaverPrice.getPricePerUnit();
            }
        } else if (variationK3 != null && (price = variationK3.getPrice()) != null) {
            pricePerUnit = price.getPricePerUnit();
        }
        if (pricePerUnit != null && !StringsKt.T(pricePerUnit)) {
            z = false;
        }
        linkedHashMap.put("ppuFlag", !z ? "True" : "False");
        if (pricePerUnit == null) {
            pricePerUnit = "";
        }
        linkedHashMap.put("ppu", pricePerUnit);
        linkedHashMap.put("msUnlocked", String.valueOf(M0()));
    }

    public abstract LinkedHashMap R0();

    public void T0(View view) {
        view.getClass();
        R0();
    }

    public final LinkedHashMap U0(EventType eventType) {
        String impressionObjectName;
        String str;
        String strM;
        eventType.getClass();
        ItemWidgetEntity itemWidgetEntity = this.f69426c;
        AnalyticsData analyticsData = itemWidgetEntity.getData().getAnalyticsData();
        if (analyticsData == null) {
            return null;
        }
        InstamartProduct item = itemWidgetEntity.getData().getItem();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData != null) {
            linkedHashMap.putAll(extraData);
        }
        linkedHashMap.put("bl", "IM");
        int i2 = this.f69425a;
        HashMap map = this.n;
        if (map != null) {
            linkedHashMap.putAll(map);
        } else {
            linkedHashMap.put("vposw", String.valueOf(i2));
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, "0");
        }
        Map<String, String> extraData2 = analyticsData.getExtraData();
        if (extraData2 != null && (str = extraData2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY)) != null && (strM = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.m(str)) != null) {
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f69434k.b;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        arrayList.addAll(arrayList2);
        Iterator it = arrayList.iterator();
        it.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            next.getClass();
            ((HashMap) next).remove("itemId");
        }
        in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.INSTANCE.getClass();
        String strN = in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.n(arrayList);
        String str2 = StringsKt.T(strN) ? null : strN;
        if (str2 != null) {
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY, str2);
        }
        com.google.android.play.core.splitinstall.l.h(linkedHashMap, item);
        int[] iArr = u.f69411a;
        int i3 = iArr[eventType.ordinal()];
        if (i3 == 1) {
            impressionObjectName = analyticsData.getImpressionObjectName();
            if (impressionObjectName == null) {
                impressionObjectName = eventType.getObjName();
            }
        } else if (i3 != 2) {
            String context = analyticsData.getContext();
            impressionObjectName = (context == null || !StringsKt.K(context, "adTrackingId", false) || eventType == EventType.CLICK_DEC) ? eventType.getObjName() : androidx.camera.camera2.internal.l.o(eventType.getObjName(), "-ad");
        } else {
            impressionObjectName = analyticsData.getClickObjectName();
            if (impressionObjectName == null) {
                impressionObjectName = "click";
            }
        }
        linkedHashMap.put("oos-flag", String.valueOf((item.isAvailable() && item.getInStock()) ? false : true));
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_ITEM_POS, String.valueOf(i2 + 1));
        linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.POSITION, String.valueOf(i2));
        String strValueOf = (String) linkedHashMap.get("vposw");
        if (strValueOf == null) {
            strValueOf = String.valueOf(i2);
        }
        String str3 = strValueOf;
        Q0(linkedHashMap);
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        if (value == null) {
            value = "-";
        }
        in.swiggy.android.analytics.gtm.c cVarI = this.f69435l.i(screenName, impressionObjectName, value, str3, analyticsData.getContext(), linkedHashMap);
        int i4 = iArr[eventType.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar = this.f69435l;
        if (i4 == 1) {
            aVar.a(cVarI);
            return linkedHashMap;
        }
        aVar.d(cVarI);
        return linkedHashMap;
    }

    public final void V0() {
        Variation variationK0 = K0(this.f69426c.getData().getItem());
        if (variationK0 == null) {
            return;
        }
        this.s.f(new j(variationK0.getName(), variationK0.getQuantityPrimaryDescription(), new in.swiggy.android.dls.imageloading.e(in.swiggy.android.instamart.utils.b.f(variationK0), (in.swiggy.android.dls.imageloading.h) this.q.getF87262a(), (in.swiggy.android.dls.imageloading.g) this.p.getF87262a()), P0(), new s(this, 0), new t(this), in.swiggy.android.instamart.utils.b.i(variationK0.getPrice().getActual()), in.swiggy.android.instamart.utils.b.i(variationK0.getPrice().getDiscounted()), this.f69433j));
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final boolean X2(InstamartProduct instamartProduct) {
        instamartProduct.getClass();
        return this.f69430g.X2(instamartProduct);
    }

    public ObservableInt s0() {
        return this.r;
    }

    public void l0(int i2, int[] iArr) {
    }
}
