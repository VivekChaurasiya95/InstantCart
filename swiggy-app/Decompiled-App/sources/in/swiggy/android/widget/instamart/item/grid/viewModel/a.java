package in.swiggy.android.widget.instamart.item.grid.viewModel;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class a implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f74150a;
    public final /* synthetic */ d b;

    public /* synthetic */ a(d dVar, int i2) {
        this.f74150a = i2;
        this.b = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        IMProductWithAnalytics iMProductWithAnalytics;
        AnalyticsData analyticsDataCopy$default;
        int iA3;
        String itemId;
        String spinId;
        int i2 = this.f74150a;
        boolean z = true;
        d dVar = this.b;
        switch (i2) {
            case 0:
                boolean z2 = dVar.f74187m;
                in.swiggy.android.imCart.listeners.k kVar = dVar.f74179e;
                a aVar = dVar.A;
                AnalyticsData analyticsData = dVar.b;
                IMProductWithAnalytics iMProductWithAnalytics2 = dVar.f74176a;
                if (z2 || !dVar.X2(iMProductWithAnalytics2.getItem())) {
                    Variation variation = (Variation) CollectionsKt.firstOrNull(iMProductWithAnalytics2.getItem().getVariations());
                    if (((Number) aVar.invoke()).intValue() == 0) {
                        dVar.z1(EventType.CLICK_ADD, variation != null ? variation.getStoreId() : null);
                    } else {
                        dVar.z1(EventType.CLICK_INCR, variation != null ? variation.getStoreId() : null);
                    }
                    if (variation != null) {
                        kVar.o(new in.swiggy.android.imCart.operations.f(iMProductWithAnalytics2.getItem().getProductId(), in.swiggy.android.imCart.utils.a.f(variation.copy(((-9) & 1) != 0 ? variation.itemId : null, ((-9) & 2) != 0 ? variation.spinId : null, ((-9) & 4) != 0 ? variation.storeId : null, ((-9) & 8) != 0 ? variation.name : iMProductWithAnalytics2.getItem().getDisplayName(), ((-9) & 16) != 0 ? variation.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variation.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variation.subCategoryType : null, ((-9) & 128) != 0 ? variation.brandName : null, ((-9) & 256) != 0 ? variation.images : null, ((-9) & 512) != 0 ? variation.mediaItems : null, ((-9) & 1024) != 0 ? variation.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variation.isSuperSaver : false, ((-9) & 4096) != 0 ? variation.price : null, ((-9) & 8192) != 0 ? variation.category : null, ((-9) & 16384) != 0 ? variation.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variation.weightInfo : null, ((-9) & 262144) != 0 ? variation.inStock : false, ((-9) & 524288) != 0 ? variation.couponLessOffers : null, ((-9) & 1048576) != 0 ? variation.isStockLimited : false, ((-9) & 2097152) != 0 ? variation.shipmentId : null, ((-9) & 4194304) != 0 ? variation.shortDescription : null, ((-9) & 8388608) != 0 ? variation.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variation.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variation.isRxRequired : false, ((-9) & 67108864) != 0 ? variation.isKycRequired : false, ((-9) & 134217728) != 0 ? variation.rxTag : null, ((-9) & 268435456) != 0 ? variation.healthTag : null, ((-9) & 536870912) != 0 ? variation.defaultTag : null, ((-9) & 1073741824) != 0 ? variation.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variation.attributeTags : null, (131071 & 1) != 0 ? variation.isPrintItem : false, (131071 & 2) != 0 ? variation.printAttributes : null, (131071 & 4) != 0 ? variation.sla : null, (131071 & 8) != 0 ? variation.instamartProductRating : null, (131071 & 16) != 0 ? variation.isWishListed : false, (131071 & 32) != 0 ? variation.aiAttributeTags : null, (131071 & 64) != 0 ? variation.emiInfo : null, (131071 & 128) != 0 ? variation.offerPanels : null, (131071 & 256) != 0 ? variation.offerCallout : null, (131071 & 512) != 0 ? variation.stealDealInfo : null, (131071 & 1024) != 0 ? variation.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variation.obdCallOut : null, (131071 & 4096) != 0 ? variation.prebookInfo : null, (131071 & 8192) != 0 ? variation.quantityLeftText : null, (131071 & 16384) != 0 ? variation.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.styleAttributes : null), iMProductWithAnalytics2.getItem().getProductId(), false, 0, dVar.p1(), null, iMProductWithAnalytics2.getItem().getParentProductId(), null, dVar.P0(), 86), 0, analyticsData != null ? analyticsData.getScreenName() : null, dVar.K0(), false, iMProductWithAnalytics2.getItem().getUniqueItemId(), true, false, dVar.Y0(), 804));
                    }
                } else {
                    Map mapZ1 = dVar.z1(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, null);
                    InstamartProduct item = iMProductWithAnalytics2.getItem();
                    if (analyticsData != null) {
                        iMProductWithAnalytics = iMProductWithAnalytics2;
                        analyticsDataCopy$default = AnalyticsData.copy$default(analyticsData, null, null, null, null, null, null, null, mapZ1, 127, null);
                    } else {
                        iMProductWithAnalytics = iMProductWithAnalytics2;
                        analyticsDataCopy$default = null;
                    }
                    dVar.y1(new IMProductWithAnalytics(item, analyticsDataCopy$default, iMProductWithAnalytics.getFrontSpinId(), null, null, false, 56, null));
                    Variation variationR0 = dVar.R0();
                    if (dVar.o && dVar.n) {
                        if (((Number) aVar.invoke()).intValue() == 0) {
                            EventType eventType = EventType.CLICK_ITEM_ADD_VARIANT_SELECTOR;
                            Variation variation2 = dVar.s;
                            dVar.z1(eventType, variation2 != null ? variation2.getStoreId() : null);
                        } else {
                            EventType eventType2 = EventType.CLICK_INCR;
                            Variation variation3 = dVar.s;
                            dVar.z1(eventType2, variation3 != null ? variation3.getStoreId() : null);
                        }
                        if (variationR0 != null) {
                            kVar.o(new in.swiggy.android.imCart.operations.f(iMProductWithAnalytics.getItem().getProductId(), in.swiggy.android.imCart.utils.a.f(variationR0.copy(((-9) & 1) != 0 ? variationR0.itemId : null, ((-9) & 2) != 0 ? variationR0.spinId : null, ((-9) & 4) != 0 ? variationR0.storeId : null, ((-9) & 8) != 0 ? variationR0.name : iMProductWithAnalytics.getItem().getDisplayName(), ((-9) & 16) != 0 ? variationR0.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variationR0.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variationR0.subCategoryType : null, ((-9) & 128) != 0 ? variationR0.brandName : null, ((-9) & 256) != 0 ? variationR0.images : null, ((-9) & 512) != 0 ? variationR0.mediaItems : null, ((-9) & 1024) != 0 ? variationR0.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variationR0.isSuperSaver : false, ((-9) & 4096) != 0 ? variationR0.price : null, ((-9) & 8192) != 0 ? variationR0.category : null, ((-9) & 16384) != 0 ? variationR0.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationR0.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationR0.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variationR0.weightInfo : null, ((-9) & 262144) != 0 ? variationR0.inStock : false, ((-9) & 524288) != 0 ? variationR0.couponLessOffers : null, ((-9) & 1048576) != 0 ? variationR0.isStockLimited : false, ((-9) & 2097152) != 0 ? variationR0.shipmentId : null, ((-9) & 4194304) != 0 ? variationR0.shortDescription : null, ((-9) & 8388608) != 0 ? variationR0.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variationR0.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variationR0.isRxRequired : false, ((-9) & 67108864) != 0 ? variationR0.isKycRequired : false, ((-9) & 134217728) != 0 ? variationR0.rxTag : null, ((-9) & 268435456) != 0 ? variationR0.healthTag : null, ((-9) & 536870912) != 0 ? variationR0.defaultTag : null, ((-9) & 1073741824) != 0 ? variationR0.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variationR0.attributeTags : null, (131071 & 1) != 0 ? variationR0.isPrintItem : false, (131071 & 2) != 0 ? variationR0.printAttributes : null, (131071 & 4) != 0 ? variationR0.sla : null, (131071 & 8) != 0 ? variationR0.instamartProductRating : null, (131071 & 16) != 0 ? variationR0.isWishListed : false, (131071 & 32) != 0 ? variationR0.aiAttributeTags : null, (131071 & 64) != 0 ? variationR0.emiInfo : null, (131071 & 128) != 0 ? variationR0.offerPanels : null, (131071 & 256) != 0 ? variationR0.offerCallout : null, (131071 & 512) != 0 ? variationR0.stealDealInfo : null, (131071 & 1024) != 0 ? variationR0.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variationR0.obdCallOut : null, (131071 & 4096) != 0 ? variationR0.prebookInfo : null, (131071 & 8192) != 0 ? variationR0.quantityLeftText : null, (131071 & 16384) != 0 ? variationR0.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationR0.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationR0.styleAttributes : null), iMProductWithAnalytics.getItem().getProductId(), false, 0, dVar.p1(), null, iMProductWithAnalytics.getItem().getParentProductId(), null, dVar.P0(), 86), 0, analyticsData != null ? analyticsData.getScreenName() : null, dVar.K0(), false, iMProductWithAnalytics.getItem().getUniqueItemId(), false, true, dVar.Y0(), 292));
                        }
                    }
                }
                return Unit.f87273a;
            case 1:
                IMProductWithAnalytics iMProductWithAnalytics3 = dVar.f74176a;
                InstamartProduct item2 = iMProductWithAnalytics3.getItem();
                boolean z3 = dVar.f74187m;
                Triple tripleG = dVar.G(item2, z3, dVar.X0() == ItemType.STEAL_DEAL);
                boolean zBooleanValue = ((Boolean) tripleG.f87271a).booleanValue();
                Variation variation4 = (Variation) tripleG.b;
                String str = (String) tripleG.f87272c;
                if (z3 || !zBooleanValue) {
                    dVar.z1(EventType.CLICK_DEC, str);
                    if (variation4 != null) {
                        dVar.f74179e.o(new in.swiggy.android.imCart.operations.e(iMProductWithAnalytics3.getItem().getProductId(), variation4.getItemId(), 0, 8, variation4.getSpinId(), iMProductWithAnalytics3.getItem().getUniqueItemId()));
                    }
                } else {
                    Map mapZ2 = dVar.z1(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, null);
                    InstamartProduct item3 = iMProductWithAnalytics3.getItem();
                    AnalyticsData analyticsData2 = dVar.b;
                    AnalyticsData analyticsDataCopy$default2 = analyticsData2 != null ? AnalyticsData.copy$default(analyticsData2, null, null, null, null, null, null, null, mapZ2, 127, null) : null;
                    Variation variationR1 = dVar.R0();
                    dVar.y1(new IMProductWithAnalytics(item3, analyticsDataCopy$default2, variationR1 != null ? variationR1.getSpinId() : null, null, null, false, 56, null));
                }
                return Unit.f87273a;
            case 2:
                in.swiggy.android.listingkit.interfaces.k kVar2 = dVar.f74185k;
                String strA = in.swiggy.android.instamart.deeplink.b.a(dVar.T0().f74126d);
                Function0 function0 = dVar.f74184j;
                in.swiggy.android.listingkit.interfaces.k.q(kVar2, "deeplink", strA, null, function0 != null ? (ArrayList) function0.invoke() : null, 4);
                return Unit.f87273a;
            case 3:
                List<Variation> variations = dVar.f74176a.getItem().getVariations();
                if ((variations instanceof Collection) && variations.isEmpty()) {
                    z = false;
                } else {
                    Iterator it = variations.iterator();
                    while (it.hasNext()) {
                        if (((Variation) it.next()).getPrice().getMaxSaverPrice() != null) {
                        }
                    }
                    z = false;
                }
                return Boolean.valueOf(z);
            case 4:
                return (Variation) CollectionsKt.W(0, dVar.f74176a.getItem().getVariations());
            case 5:
                boolean z4 = dVar.f74187m;
                in.swiggy.android.imCart.listeners.k kVar3 = dVar.f74179e;
                a aVar2 = dVar.z;
                if (!z4 || aVar2.invoke() == null) {
                    iA3 = kVar3.A3(dVar.f74176a.getItem().getProductId(), dVar.X0());
                } else {
                    Variation variation5 = (Variation) aVar2.invoke();
                    String str2 = "";
                    if (variation5 == null || (itemId = variation5.getItemId()) == null) {
                        itemId = "";
                    }
                    if (variation5 != null && (spinId = variation5.getSpinId()) != null) {
                        str2 = spinId;
                    }
                    iA3 = kVar3.W1(itemId, str2, dVar.X0());
                }
                return Integer.valueOf(iA3);
            default:
                return (in.swiggy.android.widget.instamart.item.kit.helpers.d) dVar.T0().f74125c.get();
        }
    }
}
