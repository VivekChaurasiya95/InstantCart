package in.swiggy.android.widget.clustercard.itemwidget;

import android.view.View;
import androidx.appcompat.widget.a1;
import androidx.databinding.ObservableField;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.commons.featureFlags.IFeatureFlags;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.n0;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.im.shoppingList.ItemWidgetEntity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public final class m extends v implements in.swiggy.android.imCart.listeners.b, in.swiggy.android.widget.instamart.item.kit.interfaces.a, in.swiggy.android.instamart_widgets_kit.pdp.a {
    public final ObservableField A;
    public final Lazy B;
    public final Lazy C;
    public final ObservableInt D;
    public int E;
    public u1 F;
    public final in.swiggy.android.imCart.y t;
    public final in.swiggy.android.listingkit.handlers.c u;
    public final w v;
    public final ObservableInt w;
    public final ObservableInt x;
    public final in.swiggy.android.widget.instamart.item.dependencies.a y;
    public final boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(int i2, String str, ItemWidgetEntity itemWidgetEntity, in.swiggy.android.commonsui.utils.dls.j jVar, in.swiggy.android.commonsui.utils.dls.i iVar, in.swiggy.android.mvvm.services.k kVar, in.swiggy.android.imCart.listeners.k kVar2, in.swiggy.android.listingkit.interfaces.k kVar3, IFeatureFlags iFeatureFlags, in.swiggy.android.imCart.y yVar, int i3, com.moengage.core.internal.data.reports.j jVar2, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.instamart.repository.k kVar4, HashMap map, in.swiggy.android.listingkit.handlers.c cVar, w wVar, ObservableInt observableInt, ObservableInt observableInt2, in.swiggy.android.widget.instamart.item.dependencies.a aVar2, boolean z) {
        super(i2, str, itemWidgetEntity, jVar, iVar, kVar, kVar2, kVar3, iFeatureFlags, i3, jVar2, aVar, kVar4, map);
        str.getClass();
        jVar.getClass();
        iVar.getClass();
        kVar.getClass();
        kVar2.getClass();
        yVar.getClass();
        aVar.getClass();
        kVar4.getClass();
        observableInt.getClass();
        observableInt2.getClass();
        this.t = yVar;
        this.u = cVar;
        this.v = wVar;
        this.w = observableInt;
        this.x = observableInt2;
        this.y = aVar2;
        this.z = z;
        this.A = new ObservableField();
        this.B = LazyKt.lazy(new l(0, iFeatureFlags));
        this.C = LazyKt.lazy(new l(1, iFeatureFlags));
        this.D = new ObservableInt();
    }

    @Override // in.swiggy.android.widget.clustercard.itemwidget.v
    public final ObservableField F0() {
        return this.A;
    }

    @Override // in.swiggy.android.widget.clustercard.itemwidget.v
    public final LinkedHashMap R0() {
        return X0(EmptyList.f87280a);
    }

    @Override // in.swiggy.android.widget.clustercard.itemwidget.v
    public final void T0(View view) {
        view.getClass();
        if (this.z) {
            X0(EmptyList.f87280a);
        } else {
            X0(kotlin.collections.z.c(new in.swiggy.android.mndutils.model.j(view, "IM_PDP_QUICK_OVERLAY_ENTRY_VIEW")));
        }
    }

    public final LinkedHashMap X0(List list) {
        String screenName;
        ArrayList arrayListX;
        m mVar;
        List list2;
        LinkedHashMap linkedHashMapU0 = U0(EventType.CLICK);
        ItemWidgetEntity itemWidgetEntity = this.f69426c;
        InstamartProduct item = itemWidgetEntity.getData().getItem();
        Variation variationK0 = K0(item);
        if (variationK0 == null) {
            return linkedHashMapU0;
        }
        HashMap mapE = p0.e(new Pair("INSTAMART_PRODUCT", new IMProductWithAnalytics(item, itemWidgetEntity.getData().getAnalyticsData(), variationK0.getSpinId(), null, null, false, 56, null)), new Pair("INSTAMART_PRODUCT_POSITION", Integer.valueOf(this.f69425a)), new Pair("INSTAMART_EXTRA_ANALYTICS_DATA", linkedHashMapU0 == null ? p0.c() : linkedHashMapU0), new Pair("OPEN_IN_FULL_SCREEN", Boolean.valueOf(this.z)), new Pair("QUICK_OVERLAY_SHARED_VIEWS", list));
        BusinessLine businessLine = BusinessLine.Instamart;
        AnalyticsData analyticsData = itemWidgetEntity.getAnalyticsData();
        if (analyticsData == null || (screenName = analyticsData.getScreenName()) == null) {
            screenName = this.b;
        }
        businessLine.getClass();
        if (linkedHashMapU0 != null) {
            HashMap map = new HashMap();
            map.putAll(linkedHashMapU0);
            if (screenName != null) {
                map.put("screenName", screenName);
            }
            arrayListX = n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", map);
            map.remove("storeId");
            arrayListX.add(map);
        } else {
            arrayListX = null;
        }
        w wVar = this.v;
        if (wVar == null || (list2 = (List) wVar.invoke()) == null) {
            mVar = this;
        } else {
            mVar = this;
            in.swiggy.android.instamart_widgets_kit.pdp.a.G3(mVar, list2, "IM_PDP_V2", mapE, true, 0, this.w, this.u, this.x, false, 256);
        }
        mVar.f69431h.h("IM_PDP_V2", null, arrayListX, mapE);
        return linkedHashMapU0;
    }

    public final void Y0(IMProductWithAnalytics iMProductWithAnalytics) {
        String screenName;
        Map<String, String> mapC;
        Pair pair = new Pair("INSTAMART_PRODUCT", iMProductWithAnalytics);
        Boolean bool = (Boolean) this.B.getF87262a();
        bool.getClass();
        HashMap mapE = p0.e(pair, new Pair("INSTAMART_SHOW_MULTI_VARIANT_HC", bool));
        BusinessLine businessLine = BusinessLine.Instamart;
        ArrayList arrayList = this.f69434k.b;
        AnalyticsData analyticsData = iMProductWithAnalytics.getAnalyticsData();
        ArrayList arrayList2 = null;
        Map<String, String> extraData = analyticsData != null ? analyticsData.getExtraData() : null;
        ItemWidgetEntity itemWidgetEntity = this.f69426c;
        AnalyticsData analyticsData2 = itemWidgetEntity.getData().getAnalyticsData();
        if (analyticsData2 == null || (screenName = analyticsData2.getScreenName()) == null) {
            screenName = this.b;
        }
        businessLine.getClass();
        if (extraData != null) {
            HashMap mapR = a1.r(extraData);
            if (screenName != null) {
                mapR.put("screenName", screenName);
            }
            arrayList2 = new ArrayList();
            if (arrayList != null) {
                arrayList2.addAll(arrayList);
            }
            n0.z(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
            mapR.remove("storeId");
            arrayList2.add(mapR);
        }
        ArrayList arrayList3 = arrayList2;
        HashMap map = new HashMap();
        AnalyticsData analyticsData3 = itemWidgetEntity.getData().getAnalyticsData();
        if (analyticsData3 == null || (mapC = analyticsData3.getExtraData()) == null) {
            mapC = p0.c();
        }
        map.putAll(mapC);
        this.f69431h.r("OPEN_VARIANT_SELECTION", null, mapE, arrayList3, map);
    }

    public final void a1() {
        Object bVar;
        if (P0()) {
            int i2 = this.E;
            in.swiggy.android.dls.addbutton.u uVar = in.swiggy.android.dls.addbutton.u.f43985c;
            ItemEmphasis itemEmphasis = ItemEmphasis.LOW;
            AddItemButtonV2Variant addItemButtonV2Variant = AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT;
            final int i3 = 0;
            Function0 function0 = new Function0(this) { // from class: in.swiggy.android.widget.clustercard.itemwidget.k
                public final /* synthetic */ m b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    InstamartProduct item;
                    Variation variationK0;
                    int i4 = i3;
                    m mVar = this.b;
                    switch (i4) {
                        case 0:
                            in.swiggy.android.imCart.listeners.k kVar = mVar.f69430g;
                            ItemWidgetEntity itemWidgetEntity = mVar.f69426c;
                            if (mVar.P0() && (variationK0 = mVar.K0((item = itemWidgetEntity.getData().getItem()))) != null) {
                                if (kVar.X2(item)) {
                                    mVar.U0(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE);
                                    mVar.Y0(new IMProductWithAnalytics(item, itemWidgetEntity.getData().getAnalyticsData(), variationK0.getSpinId(), null, null, false, 56, null));
                                    if (((Boolean) mVar.C.getF87262a()).booleanValue()) {
                                        InstamartProduct item2 = itemWidgetEntity.getData().getItem();
                                        mVar.U0(EventType.CLICK_ADD);
                                        kVar.o(new in.swiggy.android.imCart.operations.f(item2.getProductId(), in.swiggy.android.imCart.utils.a.f(variationK0.copy(((-9) & 1) != 0 ? variationK0.itemId : null, ((-9) & 2) != 0 ? variationK0.spinId : null, ((-9) & 4) != 0 ? variationK0.storeId : null, ((-9) & 8) != 0 ? variationK0.name : item2.getDisplayName(), ((-9) & 16) != 0 ? variationK0.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variationK0.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variationK0.subCategoryType : null, ((-9) & 128) != 0 ? variationK0.brandName : null, ((-9) & 256) != 0 ? variationK0.images : null, ((-9) & 512) != 0 ? variationK0.mediaItems : null, ((-9) & 1024) != 0 ? variationK0.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variationK0.isSuperSaver : false, ((-9) & 4096) != 0 ? variationK0.price : null, ((-9) & 8192) != 0 ? variationK0.category : null, ((-9) & 16384) != 0 ? variationK0.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK0.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK0.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variationK0.weightInfo : null, ((-9) & 262144) != 0 ? variationK0.inStock : false, ((-9) & 524288) != 0 ? variationK0.couponLessOffers : null, ((-9) & 1048576) != 0 ? variationK0.isStockLimited : false, ((-9) & 2097152) != 0 ? variationK0.shipmentId : null, ((-9) & 4194304) != 0 ? variationK0.shortDescription : null, ((-9) & 8388608) != 0 ? variationK0.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variationK0.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variationK0.isRxRequired : false, ((-9) & 67108864) != 0 ? variationK0.isKycRequired : false, ((-9) & 134217728) != 0 ? variationK0.rxTag : null, ((-9) & 268435456) != 0 ? variationK0.healthTag : null, ((-9) & 536870912) != 0 ? variationK0.defaultTag : null, ((-9) & 1073741824) != 0 ? variationK0.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variationK0.attributeTags : null, (131071 & 1) != 0 ? variationK0.isPrintItem : false, (131071 & 2) != 0 ? variationK0.printAttributes : null, (131071 & 4) != 0 ? variationK0.sla : null, (131071 & 8) != 0 ? variationK0.instamartProductRating : null, (131071 & 16) != 0 ? variationK0.isWishListed : false, (131071 & 32) != 0 ? variationK0.aiAttributeTags : null, (131071 & 64) != 0 ? variationK0.emiInfo : null, (131071 & 128) != 0 ? variationK0.offerPanels : null, (131071 & 256) != 0 ? variationK0.offerCallout : null, (131071 & 512) != 0 ? variationK0.stealDealInfo : null, (131071 & 1024) != 0 ? variationK0.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variationK0.obdCallOut : null, (131071 & 4096) != 0 ? variationK0.prebookInfo : null, (131071 & 8192) != 0 ? variationK0.quantityLeftText : null, (131071 & 16384) != 0 ? variationK0.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK0.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK0.styleAttributes : null), item2.getProductId(), false, 0, null, null, item2.getParentProductId(), null, null, 222), 0, mVar.b, false, false, item2.getUniqueItemId(), false, true, null, 1316));
                                    }
                                } else {
                                    if (mVar.E == 0) {
                                        mVar.U0(EventType.CLICK_ADD);
                                    } else {
                                        mVar.U0(EventType.CLICK_INCR);
                                    }
                                    Variation variationK1 = mVar.K0(item);
                                    if (variationK1 != null) {
                                        kVar.o(new in.swiggy.android.imCart.operations.f(item.getProductId(), in.swiggy.android.imCart.utils.a.f(variationK1.copy(((-9) & 1) != 0 ? variationK1.itemId : null, ((-9) & 2) != 0 ? variationK1.spinId : null, ((-9) & 4) != 0 ? variationK1.storeId : null, ((-9) & 8) != 0 ? variationK1.name : item.getDisplayName(), ((-9) & 16) != 0 ? variationK1.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variationK1.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variationK1.subCategoryType : null, ((-9) & 128) != 0 ? variationK1.brandName : null, ((-9) & 256) != 0 ? variationK1.images : null, ((-9) & 512) != 0 ? variationK1.mediaItems : null, ((-9) & 1024) != 0 ? variationK1.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variationK1.isSuperSaver : false, ((-9) & 4096) != 0 ? variationK1.price : null, ((-9) & 8192) != 0 ? variationK1.category : null, ((-9) & 16384) != 0 ? variationK1.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK1.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK1.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variationK1.weightInfo : null, ((-9) & 262144) != 0 ? variationK1.inStock : false, ((-9) & 524288) != 0 ? variationK1.couponLessOffers : null, ((-9) & 1048576) != 0 ? variationK1.isStockLimited : false, ((-9) & 2097152) != 0 ? variationK1.shipmentId : null, ((-9) & 4194304) != 0 ? variationK1.shortDescription : null, ((-9) & 8388608) != 0 ? variationK1.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variationK1.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variationK1.isRxRequired : false, ((-9) & 67108864) != 0 ? variationK1.isKycRequired : false, ((-9) & 134217728) != 0 ? variationK1.rxTag : null, ((-9) & 268435456) != 0 ? variationK1.healthTag : null, ((-9) & 536870912) != 0 ? variationK1.defaultTag : null, ((-9) & 1073741824) != 0 ? variationK1.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variationK1.attributeTags : null, (131071 & 1) != 0 ? variationK1.isPrintItem : false, (131071 & 2) != 0 ? variationK1.printAttributes : null, (131071 & 4) != 0 ? variationK1.sla : null, (131071 & 8) != 0 ? variationK1.instamartProductRating : null, (131071 & 16) != 0 ? variationK1.isWishListed : false, (131071 & 32) != 0 ? variationK1.aiAttributeTags : null, (131071 & 64) != 0 ? variationK1.emiInfo : null, (131071 & 128) != 0 ? variationK1.offerPanels : null, (131071 & 256) != 0 ? variationK1.offerCallout : null, (131071 & 512) != 0 ? variationK1.stealDealInfo : null, (131071 & 1024) != 0 ? variationK1.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variationK1.obdCallOut : null, (131071 & 4096) != 0 ? variationK1.prebookInfo : null, (131071 & 8192) != 0 ? variationK1.quantityLeftText : null, (131071 & 16384) != 0 ? variationK1.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK1.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK1.styleAttributes : null), item.getProductId(), false, 0, null, null, item.getParentProductId(), null, null, 222), 0, mVar.b, false, false, item.getUniqueItemId(), true, false, null, 1828));
                                    }
                                }
                            }
                            break;
                        case 1:
                            ItemWidgetEntity itemWidgetEntity2 = mVar.f69426c;
                            if (mVar.P0()) {
                                InstamartProduct item3 = itemWidgetEntity2.getData().getItem();
                                Triple tripleG = mVar.G(item3, false, false);
                                boolean zBooleanValue = ((Boolean) tripleG.f87271a).booleanValue();
                                Variation variation = (Variation) tripleG.b;
                                if (zBooleanValue) {
                                    mVar.U0(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE);
                                    mVar.Y0(itemWidgetEntity2.getData());
                                } else {
                                    mVar.U0(EventType.CLICK_DEC);
                                    if (variation != null) {
                                        mVar.f69430g.o(new in.swiggy.android.imCart.operations.e(item3.getProductId(), variation.getItemId(), 0, 8, variation.getSpinId(), item3.getUniqueItemId()));
                                    }
                                }
                            }
                            break;
                        default:
                            in.swiggy.android.listingkit.interfaces.k.v(mVar.f69431h, "deeplink", in.swiggy.android.instamart.deeplink.b.a(mVar.f69432i), null, 4);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            final int i4 = 1;
            Function0 function1 = new Function0(this) { // from class: in.swiggy.android.widget.clustercard.itemwidget.k
                public final /* synthetic */ m b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    InstamartProduct item;
                    Variation variationK0;
                    int i5 = i4;
                    m mVar = this.b;
                    switch (i5) {
                        case 0:
                            in.swiggy.android.imCart.listeners.k kVar = mVar.f69430g;
                            ItemWidgetEntity itemWidgetEntity = mVar.f69426c;
                            if (mVar.P0() && (variationK0 = mVar.K0((item = itemWidgetEntity.getData().getItem()))) != null) {
                                if (kVar.X2(item)) {
                                    mVar.U0(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE);
                                    mVar.Y0(new IMProductWithAnalytics(item, itemWidgetEntity.getData().getAnalyticsData(), variationK0.getSpinId(), null, null, false, 56, null));
                                    if (((Boolean) mVar.C.getF87262a()).booleanValue()) {
                                        InstamartProduct item2 = itemWidgetEntity.getData().getItem();
                                        mVar.U0(EventType.CLICK_ADD);
                                        kVar.o(new in.swiggy.android.imCart.operations.f(item2.getProductId(), in.swiggy.android.imCart.utils.a.f(variationK0.copy(((-9) & 1) != 0 ? variationK0.itemId : null, ((-9) & 2) != 0 ? variationK0.spinId : null, ((-9) & 4) != 0 ? variationK0.storeId : null, ((-9) & 8) != 0 ? variationK0.name : item2.getDisplayName(), ((-9) & 16) != 0 ? variationK0.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variationK0.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variationK0.subCategoryType : null, ((-9) & 128) != 0 ? variationK0.brandName : null, ((-9) & 256) != 0 ? variationK0.images : null, ((-9) & 512) != 0 ? variationK0.mediaItems : null, ((-9) & 1024) != 0 ? variationK0.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variationK0.isSuperSaver : false, ((-9) & 4096) != 0 ? variationK0.price : null, ((-9) & 8192) != 0 ? variationK0.category : null, ((-9) & 16384) != 0 ? variationK0.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK0.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK0.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variationK0.weightInfo : null, ((-9) & 262144) != 0 ? variationK0.inStock : false, ((-9) & 524288) != 0 ? variationK0.couponLessOffers : null, ((-9) & 1048576) != 0 ? variationK0.isStockLimited : false, ((-9) & 2097152) != 0 ? variationK0.shipmentId : null, ((-9) & 4194304) != 0 ? variationK0.shortDescription : null, ((-9) & 8388608) != 0 ? variationK0.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variationK0.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variationK0.isRxRequired : false, ((-9) & 67108864) != 0 ? variationK0.isKycRequired : false, ((-9) & 134217728) != 0 ? variationK0.rxTag : null, ((-9) & 268435456) != 0 ? variationK0.healthTag : null, ((-9) & 536870912) != 0 ? variationK0.defaultTag : null, ((-9) & 1073741824) != 0 ? variationK0.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variationK0.attributeTags : null, (131071 & 1) != 0 ? variationK0.isPrintItem : false, (131071 & 2) != 0 ? variationK0.printAttributes : null, (131071 & 4) != 0 ? variationK0.sla : null, (131071 & 8) != 0 ? variationK0.instamartProductRating : null, (131071 & 16) != 0 ? variationK0.isWishListed : false, (131071 & 32) != 0 ? variationK0.aiAttributeTags : null, (131071 & 64) != 0 ? variationK0.emiInfo : null, (131071 & 128) != 0 ? variationK0.offerPanels : null, (131071 & 256) != 0 ? variationK0.offerCallout : null, (131071 & 512) != 0 ? variationK0.stealDealInfo : null, (131071 & 1024) != 0 ? variationK0.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variationK0.obdCallOut : null, (131071 & 4096) != 0 ? variationK0.prebookInfo : null, (131071 & 8192) != 0 ? variationK0.quantityLeftText : null, (131071 & 16384) != 0 ? variationK0.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK0.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK0.styleAttributes : null), item2.getProductId(), false, 0, null, null, item2.getParentProductId(), null, null, 222), 0, mVar.b, false, false, item2.getUniqueItemId(), false, true, null, 1316));
                                    }
                                } else {
                                    if (mVar.E == 0) {
                                        mVar.U0(EventType.CLICK_ADD);
                                    } else {
                                        mVar.U0(EventType.CLICK_INCR);
                                    }
                                    Variation variationK1 = mVar.K0(item);
                                    if (variationK1 != null) {
                                        kVar.o(new in.swiggy.android.imCart.operations.f(item.getProductId(), in.swiggy.android.imCart.utils.a.f(variationK1.copy(((-9) & 1) != 0 ? variationK1.itemId : null, ((-9) & 2) != 0 ? variationK1.spinId : null, ((-9) & 4) != 0 ? variationK1.storeId : null, ((-9) & 8) != 0 ? variationK1.name : item.getDisplayName(), ((-9) & 16) != 0 ? variationK1.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variationK1.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variationK1.subCategoryType : null, ((-9) & 128) != 0 ? variationK1.brandName : null, ((-9) & 256) != 0 ? variationK1.images : null, ((-9) & 512) != 0 ? variationK1.mediaItems : null, ((-9) & 1024) != 0 ? variationK1.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variationK1.isSuperSaver : false, ((-9) & 4096) != 0 ? variationK1.price : null, ((-9) & 8192) != 0 ? variationK1.category : null, ((-9) & 16384) != 0 ? variationK1.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK1.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK1.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variationK1.weightInfo : null, ((-9) & 262144) != 0 ? variationK1.inStock : false, ((-9) & 524288) != 0 ? variationK1.couponLessOffers : null, ((-9) & 1048576) != 0 ? variationK1.isStockLimited : false, ((-9) & 2097152) != 0 ? variationK1.shipmentId : null, ((-9) & 4194304) != 0 ? variationK1.shortDescription : null, ((-9) & 8388608) != 0 ? variationK1.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variationK1.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variationK1.isRxRequired : false, ((-9) & 67108864) != 0 ? variationK1.isKycRequired : false, ((-9) & 134217728) != 0 ? variationK1.rxTag : null, ((-9) & 268435456) != 0 ? variationK1.healthTag : null, ((-9) & 536870912) != 0 ? variationK1.defaultTag : null, ((-9) & 1073741824) != 0 ? variationK1.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variationK1.attributeTags : null, (131071 & 1) != 0 ? variationK1.isPrintItem : false, (131071 & 2) != 0 ? variationK1.printAttributes : null, (131071 & 4) != 0 ? variationK1.sla : null, (131071 & 8) != 0 ? variationK1.instamartProductRating : null, (131071 & 16) != 0 ? variationK1.isWishListed : false, (131071 & 32) != 0 ? variationK1.aiAttributeTags : null, (131071 & 64) != 0 ? variationK1.emiInfo : null, (131071 & 128) != 0 ? variationK1.offerPanels : null, (131071 & 256) != 0 ? variationK1.offerCallout : null, (131071 & 512) != 0 ? variationK1.stealDealInfo : null, (131071 & 1024) != 0 ? variationK1.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variationK1.obdCallOut : null, (131071 & 4096) != 0 ? variationK1.prebookInfo : null, (131071 & 8192) != 0 ? variationK1.quantityLeftText : null, (131071 & 16384) != 0 ? variationK1.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK1.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK1.styleAttributes : null), item.getProductId(), false, 0, null, null, item.getParentProductId(), null, null, 222), 0, mVar.b, false, false, item.getUniqueItemId(), true, false, null, 1828));
                                    }
                                }
                            }
                            break;
                        case 1:
                            ItemWidgetEntity itemWidgetEntity2 = mVar.f69426c;
                            if (mVar.P0()) {
                                InstamartProduct item3 = itemWidgetEntity2.getData().getItem();
                                Triple tripleG = mVar.G(item3, false, false);
                                boolean zBooleanValue = ((Boolean) tripleG.f87271a).booleanValue();
                                Variation variation = (Variation) tripleG.b;
                                if (zBooleanValue) {
                                    mVar.U0(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE);
                                    mVar.Y0(itemWidgetEntity2.getData());
                                } else {
                                    mVar.U0(EventType.CLICK_DEC);
                                    if (variation != null) {
                                        mVar.f69430g.o(new in.swiggy.android.imCart.operations.e(item3.getProductId(), variation.getItemId(), 0, 8, variation.getSpinId(), item3.getUniqueItemId()));
                                    }
                                }
                            }
                            break;
                        default:
                            in.swiggy.android.listingkit.interfaces.k.v(mVar.f69431h, "deeplink", in.swiggy.android.instamart.deeplink.b.a(mVar.f69432i), null, 4);
                            break;
                    }
                    return Unit.f87273a;
                }
            };
            final int i5 = 2;
            bVar = new b(this.E, new in.swiggy.android.dls.addbutton.g(uVar, function0, function1, new Function0(this) { // from class: in.swiggy.android.widget.clustercard.itemwidget.k
                public final /* synthetic */ m b;

                {
                    this.b = this;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    InstamartProduct item;
                    Variation variationK0;
                    int i6 = i5;
                    m mVar = this.b;
                    switch (i6) {
                        case 0:
                            in.swiggy.android.imCart.listeners.k kVar = mVar.f69430g;
                            ItemWidgetEntity itemWidgetEntity = mVar.f69426c;
                            if (mVar.P0() && (variationK0 = mVar.K0((item = itemWidgetEntity.getData().getItem()))) != null) {
                                if (kVar.X2(item)) {
                                    mVar.U0(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE);
                                    mVar.Y0(new IMProductWithAnalytics(item, itemWidgetEntity.getData().getAnalyticsData(), variationK0.getSpinId(), null, null, false, 56, null));
                                    if (((Boolean) mVar.C.getF87262a()).booleanValue()) {
                                        InstamartProduct item2 = itemWidgetEntity.getData().getItem();
                                        mVar.U0(EventType.CLICK_ADD);
                                        kVar.o(new in.swiggy.android.imCart.operations.f(item2.getProductId(), in.swiggy.android.imCart.utils.a.f(variationK0.copy(((-9) & 1) != 0 ? variationK0.itemId : null, ((-9) & 2) != 0 ? variationK0.spinId : null, ((-9) & 4) != 0 ? variationK0.storeId : null, ((-9) & 8) != 0 ? variationK0.name : item2.getDisplayName(), ((-9) & 16) != 0 ? variationK0.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variationK0.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variationK0.subCategoryType : null, ((-9) & 128) != 0 ? variationK0.brandName : null, ((-9) & 256) != 0 ? variationK0.images : null, ((-9) & 512) != 0 ? variationK0.mediaItems : null, ((-9) & 1024) != 0 ? variationK0.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variationK0.isSuperSaver : false, ((-9) & 4096) != 0 ? variationK0.price : null, ((-9) & 8192) != 0 ? variationK0.category : null, ((-9) & 16384) != 0 ? variationK0.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK0.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK0.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variationK0.weightInfo : null, ((-9) & 262144) != 0 ? variationK0.inStock : false, ((-9) & 524288) != 0 ? variationK0.couponLessOffers : null, ((-9) & 1048576) != 0 ? variationK0.isStockLimited : false, ((-9) & 2097152) != 0 ? variationK0.shipmentId : null, ((-9) & 4194304) != 0 ? variationK0.shortDescription : null, ((-9) & 8388608) != 0 ? variationK0.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variationK0.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variationK0.isRxRequired : false, ((-9) & 67108864) != 0 ? variationK0.isKycRequired : false, ((-9) & 134217728) != 0 ? variationK0.rxTag : null, ((-9) & 268435456) != 0 ? variationK0.healthTag : null, ((-9) & 536870912) != 0 ? variationK0.defaultTag : null, ((-9) & 1073741824) != 0 ? variationK0.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variationK0.attributeTags : null, (131071 & 1) != 0 ? variationK0.isPrintItem : false, (131071 & 2) != 0 ? variationK0.printAttributes : null, (131071 & 4) != 0 ? variationK0.sla : null, (131071 & 8) != 0 ? variationK0.instamartProductRating : null, (131071 & 16) != 0 ? variationK0.isWishListed : false, (131071 & 32) != 0 ? variationK0.aiAttributeTags : null, (131071 & 64) != 0 ? variationK0.emiInfo : null, (131071 & 128) != 0 ? variationK0.offerPanels : null, (131071 & 256) != 0 ? variationK0.offerCallout : null, (131071 & 512) != 0 ? variationK0.stealDealInfo : null, (131071 & 1024) != 0 ? variationK0.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variationK0.obdCallOut : null, (131071 & 4096) != 0 ? variationK0.prebookInfo : null, (131071 & 8192) != 0 ? variationK0.quantityLeftText : null, (131071 & 16384) != 0 ? variationK0.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK0.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK0.styleAttributes : null), item2.getProductId(), false, 0, null, null, item2.getParentProductId(), null, null, 222), 0, mVar.b, false, false, item2.getUniqueItemId(), false, true, null, 1316));
                                    }
                                } else {
                                    if (mVar.E == 0) {
                                        mVar.U0(EventType.CLICK_ADD);
                                    } else {
                                        mVar.U0(EventType.CLICK_INCR);
                                    }
                                    Variation variationK1 = mVar.K0(item);
                                    if (variationK1 != null) {
                                        kVar.o(new in.swiggy.android.imCart.operations.f(item.getProductId(), in.swiggy.android.imCart.utils.a.f(variationK1.copy(((-9) & 1) != 0 ? variationK1.itemId : null, ((-9) & 2) != 0 ? variationK1.spinId : null, ((-9) & 4) != 0 ? variationK1.storeId : null, ((-9) & 8) != 0 ? variationK1.name : item.getDisplayName(), ((-9) & 16) != 0 ? variationK1.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variationK1.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variationK1.subCategoryType : null, ((-9) & 128) != 0 ? variationK1.brandName : null, ((-9) & 256) != 0 ? variationK1.images : null, ((-9) & 512) != 0 ? variationK1.mediaItems : null, ((-9) & 1024) != 0 ? variationK1.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variationK1.isSuperSaver : false, ((-9) & 4096) != 0 ? variationK1.price : null, ((-9) & 8192) != 0 ? variationK1.category : null, ((-9) & 16384) != 0 ? variationK1.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK1.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK1.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variationK1.weightInfo : null, ((-9) & 262144) != 0 ? variationK1.inStock : false, ((-9) & 524288) != 0 ? variationK1.couponLessOffers : null, ((-9) & 1048576) != 0 ? variationK1.isStockLimited : false, ((-9) & 2097152) != 0 ? variationK1.shipmentId : null, ((-9) & 4194304) != 0 ? variationK1.shortDescription : null, ((-9) & 8388608) != 0 ? variationK1.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variationK1.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variationK1.isRxRequired : false, ((-9) & 67108864) != 0 ? variationK1.isKycRequired : false, ((-9) & 134217728) != 0 ? variationK1.rxTag : null, ((-9) & 268435456) != 0 ? variationK1.healthTag : null, ((-9) & 536870912) != 0 ? variationK1.defaultTag : null, ((-9) & 1073741824) != 0 ? variationK1.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variationK1.attributeTags : null, (131071 & 1) != 0 ? variationK1.isPrintItem : false, (131071 & 2) != 0 ? variationK1.printAttributes : null, (131071 & 4) != 0 ? variationK1.sla : null, (131071 & 8) != 0 ? variationK1.instamartProductRating : null, (131071 & 16) != 0 ? variationK1.isWishListed : false, (131071 & 32) != 0 ? variationK1.aiAttributeTags : null, (131071 & 64) != 0 ? variationK1.emiInfo : null, (131071 & 128) != 0 ? variationK1.offerPanels : null, (131071 & 256) != 0 ? variationK1.offerCallout : null, (131071 & 512) != 0 ? variationK1.stealDealInfo : null, (131071 & 1024) != 0 ? variationK1.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variationK1.obdCallOut : null, (131071 & 4096) != 0 ? variationK1.prebookInfo : null, (131071 & 8192) != 0 ? variationK1.quantityLeftText : null, (131071 & 16384) != 0 ? variationK1.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK1.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK1.styleAttributes : null), item.getProductId(), false, 0, null, null, item.getParentProductId(), null, null, 222), 0, mVar.b, false, false, item.getUniqueItemId(), true, false, null, 1828));
                                    }
                                }
                            }
                            break;
                        case 1:
                            ItemWidgetEntity itemWidgetEntity2 = mVar.f69426c;
                            if (mVar.P0()) {
                                InstamartProduct item3 = itemWidgetEntity2.getData().getItem();
                                Triple tripleG = mVar.G(item3, false, false);
                                boolean zBooleanValue = ((Boolean) tripleG.f87271a).booleanValue();
                                Variation variation = (Variation) tripleG.b;
                                if (zBooleanValue) {
                                    mVar.U0(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE);
                                    mVar.Y0(itemWidgetEntity2.getData());
                                } else {
                                    mVar.U0(EventType.CLICK_DEC);
                                    if (variation != null) {
                                        mVar.f69430g.o(new in.swiggy.android.imCart.operations.e(item3.getProductId(), variation.getItemId(), 0, 8, variation.getSpinId(), item3.getUniqueItemId()));
                                    }
                                }
                            }
                            break;
                        default:
                            in.swiggy.android.listingkit.interfaces.k.v(mVar.f69431h, "deeplink", in.swiggy.android.instamart.deeplink.b.a(mVar.f69432i), null, 4);
                            break;
                    }
                    return Unit.f87273a;
                }
            }, null, i2, null, itemEmphasis, null, addItemButtonV2Variant, null, null, null, null, null, null, null, 260864));
        } else {
            bVar = e.f69359a;
        }
        this.A.f(bVar);
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public final IMProductWithAnalytics getEntity() {
        ItemWidgetEntity itemWidgetEntity = this.f69426c;
        InstamartProduct item = itemWidgetEntity.getData().getItem();
        Variation variationK0 = K0(item);
        return new IMProductWithAnalytics(item, itemWidgetEntity.getData().getAnalyticsData(), variationK0 != null ? variationK0.getSpinId() : null, null, null, false, 56, null);
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public final String h() {
        return this.f69426c.getData().getItem().getUniqueItemId();
    }

    @Override // in.swiggy.android.mvvm.base.a
    public final void init() {
        Object next;
        LifecycleOwner lifecycleOwner;
        Variation variation;
        ItemWidgetEntity itemWidgetEntity = this.f69426c;
        String productId = itemWidgetEntity.getData().getItem().getProductId();
        in.swiggy.android.imCart.listeners.k kVar = this.f69430g;
        List listB0 = kVar.B0(productId);
        ArrayList arrayList = new ArrayList();
        Iterator it = listB0.iterator();
        while (true) {
            Object obj = null;
            if (!it.hasNext()) {
                break;
            }
            Pair pair = (Pair) it.next();
            String str = (String) pair.f87263a;
            String str2 = (String) pair.b;
            for (Object obj2 : itemWidgetEntity.getData().getItem().getVariations()) {
                Variation variation2 = (Variation) obj2;
                if (Intrinsics.e(variation2.getItemId(), str) && Intrinsics.e(variation2.getSpinId(), str2)) {
                    obj = obj2;
                    break;
                }
            }
            Variation variation3 = (Variation) obj;
            if (variation3 != null) {
                arrayList.add(variation3);
            }
        }
        if (arrayList.isEmpty()) {
            InstamartProduct item = itemWidgetEntity.getData().getItem();
            item.getClass();
            if (!item.getVariations().isEmpty()) {
                Iterator<T> it2 = item.getVariations().iterator();
                do {
                    if (!it2.hasNext()) {
                        variation = item.getVariations().get(0);
                        break;
                    }
                    variation = (Variation) it2.next();
                } while (!variation.isListingVariant());
            } else {
                variation = null;
            }
            this.o = variation;
        } else {
            Iterator it3 = arrayList.iterator();
            do {
                if (!it3.hasNext()) {
                    next = null;
                    break;
                }
                next = it3.next();
            } while (!((Variation) next).isListingVariant());
            Variation variation4 = (Variation) next;
            if (variation4 != null) {
                this.o = variation4;
            } else {
                this.o = (Variation) CollectionsKt.firstOrNull(arrayList);
            }
        }
        this.E = kVar.A3(itemWidgetEntity.getData().getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
        U0(EventType.IMPRESSION);
        V0();
        a1();
        WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
        if (lifecycleOwner2 == null || (lifecycleOwner = lifecycleOwner2.get()) == null) {
            return;
        }
        u1 u1Var = this.F;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.F = kotlinx.coroutines.n.w(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new ItemWidgetOICViewModel$initCartUpdates$1(this, null), 3);
    }

    @Override // in.swiggy.android.widget.clustercard.itemwidget.v, in.swiggy.android.imCart.listeners.m
    public final void l0(int i2, int[] iArr) {
        if (i2 == this.f69425a && this.D.b == i2) {
            in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.y;
            in.swiggy.android.widget.instamart.item.kit.pdp.a aVar2 = aVar != null ? aVar.f74124a : null;
            if (aVar2 != null) {
                Integer numValueOf = Integer.valueOf(iArr[0]);
                Integer numValueOf2 = Integer.valueOf(iArr[1]);
                in.swiggy.android.widget.instamart.item.kit.pdp.b bVar = (in.swiggy.android.widget.instamart.item.kit.pdp.b) aVar2.f74444a;
                if (bVar != null) {
                    bVar.d(numValueOf, numValueOf2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.b;
        in.swiggy.android.imCart.listeners.k kVar = this.f69430g;
        boolean zE = true;
        Object obj = null;
        Object obj2 = null;
        Variation variation = null;
        Variation variation2 = null;
        Object obj3 = null;
        ItemWidgetEntity itemWidgetEntity = this.f69426c;
        if (z) {
            for (Object obj4 : ((in.swiggy.android.imCart.operations.b) iVar).f52410a) {
                if (Intrinsics.e(((in.swiggy.android.imCart.data.l) obj4).f52273a, itemWidgetEntity.getData().getItem().getProductId())) {
                    obj2 = obj4;
                    break;
                }
            }
            in.swiggy.android.imCart.data.l lVar = (in.swiggy.android.imCart.data.l) obj2;
            if (lVar != null) {
                this.o = lVar.f52274c;
            }
            if (lVar == null) {
                zE = false;
            }
        } else if (iVar instanceof in.swiggy.android.imCart.operations.d) {
            InstamartProduct item = itemWidgetEntity.getData().getItem();
            item.getClass();
            if (!item.getVariations().isEmpty()) {
                Iterator<T> it = item.getVariations().iterator();
                do {
                    if (!it.hasNext()) {
                        variation = item.getVariations().get(0);
                        break;
                    }
                    variation = (Variation) it.next();
                } while (!variation.isListingVariant());
            }
            this.o = variation;
            if (this.E <= 0) {
                zE = false;
            }
        } else if (iVar instanceof in.swiggy.android.imCart.operations.e) {
            in.swiggy.android.imCart.operations.e eVar = (in.swiggy.android.imCart.operations.e) iVar;
            String str = eVar.f52417a;
            zE = Intrinsics.e(str, itemWidgetEntity.getData().getItem().getProductId());
            if (zE) {
                if (kVar.W1(str, eVar.f52418c, ItemType.SPIN_COLLECTION_ITEM) == 0) {
                    InstamartProduct item2 = itemWidgetEntity.getData().getItem();
                    item2.getClass();
                    if (!item2.getVariations().isEmpty()) {
                        Iterator<T> it2 = item2.getVariations().iterator();
                        do {
                            if (!it2.hasNext()) {
                                variation2 = item2.getVariations().get(0);
                                break;
                            }
                            variation2 = (Variation) it2.next();
                        } while (!variation2.isListingVariant());
                    }
                } else {
                    for (Object obj5 : itemWidgetEntity.getData().getItem().getVariations()) {
                        if (Intrinsics.e(((Variation) obj5).getItemId(), eVar.b)) {
                            obj3 = obj5;
                            break;
                        }
                    }
                    variation2 = (Variation) obj3;
                }
                this.o = variation2;
            }
        } else if (iVar instanceof in.swiggy.android.imCart.operations.f) {
            in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) iVar;
            zE = Intrinsics.e(fVar.f52421a, itemWidgetEntity.getData().getItem().getProductId());
            if (zE) {
                this.o = fVar.b.f52274c;
            }
        } else {
            if (iVar instanceof in.swiggy.android.imCart.operations.g) {
                for (Object obj6 : ((in.swiggy.android.imCart.operations.g) iVar).f52430a) {
                    if (Intrinsics.e(((in.swiggy.android.imCart.data.l) obj6).f52273a, itemWidgetEntity.getData().getItem().getProductId())) {
                        obj = obj6;
                        break;
                    }
                }
                in.swiggy.android.imCart.data.l lVar2 = (in.swiggy.android.imCart.data.l) obj;
                if (lVar2 != null) {
                    this.o = lVar2.f52274c;
                }
                if (lVar2 == null) {
                }
            } else if (!(iVar instanceof in.swiggy.android.imCart.operations.c) && !(iVar instanceof in.swiggy.android.imCart.operations.h)) {
                androidx.work.impl.model.p.j();
                return;
            }
            zE = false;
        }
        if (zE) {
            this.E = kVar.A3(itemWidgetEntity.getData().getItem().getProductId(), ItemType.SPIN_COLLECTION_ITEM);
            V0();
            a1();
        }
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public final void onRelease() {
        u1 u1Var = this.F;
        if (u1Var != null) {
            u1Var.e(null);
        }
        this.F = null;
        super.onRelease();
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public final void q() {
    }

    @Override // in.swiggy.android.widget.clustercard.itemwidget.v, in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public final ObservableInt s0() {
        return this.D;
    }
}
