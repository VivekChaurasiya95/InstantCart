package in.swiggy.android.widget.instamart.item.grid.viewModel;

import android.view.View;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.ObservableInt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.swiggy.im.v1.ItemCollectionCard;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dls.addbutton.ItemEmphasis;
import in.swiggy.android.dls.textview.TextColor;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.Analytics;
import in.swiggy.android.instamart_base.product.Badge;
import in.swiggy.android.instamart_base.product.BadgeType;
import in.swiggy.android.instamart_base.product.CalloutInfo;
import in.swiggy.android.instamart_base.product.CalloutType;
import in.swiggy.android.instamart_base.product.Cta;
import in.swiggy.android.instamart_base.product.CtaCornerRadius;
import in.swiggy.android.instamart_base.product.CtaMetaInfo;
import in.swiggy.android.instamart_base.product.FlashSalePrice;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.LpgCallout;
import in.swiggy.android.instamart_base.product.MaxSaverPrice;
import in.swiggy.android.instamart_base.product.OfferCallout;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.instamart_base.store.StoreType;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.events.grid.model.EntityTileTextContainer;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.dls.common_component_kit.model.CornerRadius;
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
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d extends in.swiggy.android.widget.commons.d implements in.swiggy.android.imCart.listeners.b, in.swiggy.android.imCart.listeners.a, in.swiggy.android.imCart.listeners.n, in.swiggy.android.imCart.listeners.m, in.swiggy.android.widget.instamart.item.kit.interfaces.a {
    public final a A;
    public final in.swiggy.dls.componentkit.tabs.b B;
    public final ObservableInt C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IMProductWithAnalytics f74176a;
    public final AnalyticsData b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Function1 f74177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlin.jvm.functions.d f74178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final in.swiggy.android.imCart.listeners.k f74179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ItemCollectionCard.ViewType f74180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f74181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final in.swiggy.android.analytics.interfaces.a f74182h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final in.swiggy.android.widget.instamart.item.kit.b f74183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Function0 f74184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final in.swiggy.android.listingkit.interfaces.k f74185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Function1 f74186l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f74187m;
    public final boolean n;
    public final boolean o;
    public final in.swiggy.android.widget.instamart.item.dependencies.a p;
    public final ObservableInt q;
    public final ObservableBoolean r;
    public Variation s;
    public final Lazy t;
    public final c u;
    public boolean v;
    public kotlinx.coroutines.u1 w;
    public String x;
    public final ItemType y;
    public final a z;

    public d(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function1 function1, kotlin.jvm.functions.d dVar, in.swiggy.android.imCart.listeners.k kVar, int i2, ItemCollectionCard.ViewType viewType, Map map, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.imCart.g0 g0Var, Function1 function2, ObservableInt observableInt, boolean z, boolean z2, boolean z3, in.swiggy.android.widget.instamart.item.dependencies.a aVar2) {
        iMProductWithAnalytics.getClass();
        function1.getClass();
        dVar.getClass();
        kVar.getClass();
        viewType.getClass();
        aVar.getClass();
        kVar2.getClass();
        observableInt.getClass();
        aVar2.getClass();
        this.f74176a = iMProductWithAnalytics;
        this.b = analyticsData;
        this.f74177c = function1;
        this.f74178d = dVar;
        this.f74179e = kVar;
        this.f74180f = viewType;
        this.f74181g = map;
        this.f74182h = aVar;
        this.f74183i = bVar;
        this.f74184j = function0;
        this.f74185k = kVar2;
        this.f74186l = function2;
        this.f74187m = z;
        this.n = z2;
        this.o = z3;
        this.p = aVar2;
        this.q = new ObservableInt(i2);
        this.r = new ObservableBoolean(((Boolean) g0Var.h().getValue()).booleanValue());
        this.t = LazyKt.lazy(new a(this, 3));
        this.u = new c(this);
        this.x = "";
        this.y = ItemType.SPIN_COLLECTION_ITEM;
        this.z = new a(this, 4);
        this.A = new a(this, 5);
        this.B = new in.swiggy.dls.componentkit.tabs.b(500L);
        this.C = observableInt;
    }

    public final void A1(EventType eventType, OfferCallout offerCallout) {
        Analytics analytics;
        String impressionObjectName;
        String str;
        String str2;
        String str3;
        String strM;
        Map<String, String> extraData;
        eventType.getClass();
        offerCallout.getClass();
        Cta cta = offerCallout.getCta();
        if (cta == null || (analytics = cta.getAnalytics()) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        AnalyticsData analyticsData = this.b;
        if (analyticsData != null && (extraData = analyticsData.getExtraData()) != null) {
            linkedHashMap.putAll(extraData);
        }
        Map<String, String> extraData2 = analytics.getExtraData();
        if (extraData2 != null) {
            linkedHashMap.putAll(extraData2);
        }
        Map<String, String> extraData3 = analytics.getExtraData();
        if (extraData3 != null && (str3 = extraData3.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY)) != null && (strM = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.m(str3)) != null) {
        }
        boolean zL1 = l1();
        in.swiggy.android.widget.instamart.item.kit.b bVar = this.f74183i;
        Map map = this.f74181g;
        if (zL1) {
            in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap, map, BusinessLine.Instamart, bVar.f74366c, bVar.f74367d, bVar.f74365a, bVar.b, this.f74184j);
        } else {
            BusinessLine businessLine = BusinessLine.Instamart;
            int i2 = bVar.f74366c;
            int i3 = bVar.b;
            int i4 = bVar.f74365a;
            GridItemOrdering gridItemOrdering = bVar.f74368e;
            Function0 function0 = this.f74184j;
            businessLine.getClass();
            gridItemOrdering.getClass();
            in.swiggy.android.dovoucher.di.a.C(linkedHashMap, map, businessLine, i2, i3, i4, gridItemOrdering, function0);
        }
        Map map2 = this.f74181g;
        if (map2 != null && (str = (String) map2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS)) != null && (str2 = (String) map2.get("vposw")) != null) {
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, str);
            linkedHashMap.put("vposw", str2);
        }
        linkedHashMap.put("msUnlocked", String.valueOf(this.r.b));
        F0(linkedHashMap);
        com.google.android.play.core.splitinstall.l.h(linkedHashMap, this.f74176a.getItem());
        I0(linkedHashMap);
        int[] iArr = b.f74164a;
        int i5 = iArr[eventType.ordinal()];
        String str4 = (i5 == 1 ? (impressionObjectName = analytics.getImpressionObjectName()) != null : i5 == 2 && (impressionObjectName = analytics.getClickObjectName()) != null) ? impressionObjectName : "-";
        String str5 = this.x;
        String value = (str5 == null || StringsKt.T(str5)) ? analytics.getValue() : this.x;
        String strValueOf = linkedHashMap.containsKey("vposw") ? (String) linkedHashMap.get("vposw") : String.valueOf(bVar.f74366c);
        linkedHashMap.remove("itemId");
        Variation variationR0 = R0();
        if (variationR0 != null) {
            linkedHashMap.put("storeId", variationR0.getStoreId());
        }
        in.swiggy.android.analytics.gtm.c cVarI = this.f74182h.i(analytics.getScreenName(), str4, value == null ? "-" : value, strValueOf, analytics.getContext(), u1(linkedHashMap));
        int i6 = iArr[eventType.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar = this.f74182h;
        if (i6 == 1) {
            aVar.a(cVarI);
        } else {
            aVar.d(cVarI);
        }
    }

    public void B1() {
    }

    public final void D1(int i2, boolean z) {
        if (this.q.b != i2 || z) {
            B1();
        }
    }

    public void E1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
    }

    public final void F0(LinkedHashMap linkedHashMap) {
        Variation variation = (Variation) CollectionsKt.firstOrNull(this.f74176a.getItem().getVariations());
        if (variation == null) {
            return;
        }
        ItemType itemTypeX0 = X0();
        in.swiggy.android.imCart.listeners.k kVar = this.f74179e;
        kVar.getClass();
        itemTypeX0.getClass();
        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
        boolean z = false;
        if (flashSalePrice != null && kVar.W1(variation.getItemId(), variation.getSpinId(), itemTypeX0) < flashSalePrice.getRedemptionUnits()) {
            z = true;
        }
        linkedHashMap.put("flashSale", String.valueOf(z));
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public final Triple G(InstamartProduct instamartProduct, boolean z, boolean z2) {
        instamartProduct.getClass();
        return this.f74179e.G(instamartProduct, z, z2);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0037  */
    public final void I0(LinkedHashMap linkedHashMap) {
        boolean z;
        Price price;
        Price price2;
        MaxSaverPrice maxSaverPrice;
        Price price3;
        FlashSalePrice flashSalePrice;
        Variation variation = (Variation) this.z.invoke();
        boolean z2 = true;
        if (variation != null) {
            ItemType itemTypeX0 = X0();
            in.swiggy.android.imCart.listeners.k kVar = this.f74179e;
            kVar.getClass();
            itemTypeX0.getClass();
            FlashSalePrice flashSalePrice2 = variation.getPrice().getFlashSalePrice();
            if (flashSalePrice2 != null && kVar.W1(variation.getItemId(), variation.getSpinId(), itemTypeX0) < flashSalePrice2.getRedemptionUnits()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        in.swiggy.dls.im.componentkit.items.w wVarV0 = V0(variation);
        String pricePerUnit = null;
        String str = wVarV0 != null ? wVarV0.f84187g : null;
        if (str != null && !StringsKt.T(str)) {
            pricePerUnit = str;
        } else if (z) {
            if (variation != null && (price3 = variation.getPrice()) != null && (flashSalePrice = price3.getFlashSalePrice()) != null) {
                pricePerUnit = flashSalePrice.getNonFlashSaleUnitLevelPrice();
            }
        } else if (this.r.b) {
            if (variation != null && (price2 = variation.getPrice()) != null && (maxSaverPrice = price2.getMaxSaverPrice()) != null) {
                pricePerUnit = maxSaverPrice.getPricePerUnit();
            }
        } else if (variation != null && (price = variation.getPrice()) != null) {
            pricePerUnit = price.getPricePerUnit();
        }
        if (pricePerUnit != null && !StringsKt.T(pricePerUnit)) {
            z2 = false;
        }
        linkedHashMap.put("ppuFlag", !z2 ? "True" : "False");
        if (pricePerUnit == null) {
            pricePerUnit = "";
        }
        linkedHashMap.put("ppu", pricePerUnit);
    }

    public boolean K0() {
        return false;
    }

    public in.swiggy.android.dls.addbutton.n M0() {
        return null;
    }

    public String P0() {
        return null;
    }

    public final in.swiggy.android.dls.addbutton.g Q0(in.swiggy.android.dls.addbutton.w wVar) {
        wVar.getClass();
        IMProductWithAnalytics iMProductWithAnalytics = this.f74176a;
        int size = iMProductWithAnalytics.getItem().getVariations().size();
        ItemCollectionCard.ViewType viewType = this.f74180f;
        in.swiggy.android.dls.addbutton.a aVar = null;
        int i2 = 1;
        String strJ = (size <= 1 || !Intrinsics.e(viewType, ItemCollectionCard.ViewType.VIEW_TYPE_OPEN_ITEM_COLLECTION.INSTANCE)) ? null : androidx.camera.camera2.internal.l.j(iMProductWithAnalytics.getItem().getVariations().size(), "View ", " options");
        int i3 = this.q.b;
        Integer numValueOf = (iMProductWithAnalytics.getItem().getVariations().size() <= 1 || Intrinsics.e(viewType, ItemCollectionCard.ViewType.VIEW_TYPE_YGTI.INSTANCE) || Intrinsics.e(viewType, ItemCollectionCard.ViewType.VIEW_TYPE_OPEN_ITEM_COLLECTION_V2.INSTANCE) || Intrinsics.e(viewType, ItemCollectionCard.ViewType.VIEW_TYPE_OPEN_ITEM_COLLECTION_V3.INSTANCE) || Intrinsics.e(viewType, ItemCollectionCard.ViewType.VIEW_TYPE_OIC_V4.INSTANCE) || Intrinsics.e(viewType, ItemCollectionCard.ViewType.VIEW_TYPE_OIC_V4_PRICE_FIRST.INSTANCE) || Intrinsics.e(viewType, ItemCollectionCard.ViewType.VIEW_TYPE_TOP_N_ITEMS.INSTANCE)) ? null : Integer.valueOf(iMProductWithAnalytics.getItem().getVariations().size());
        if (iMProductWithAnalytics.getItem().getVariations().size() == 1) {
            InstamartProduct item = iMProductWithAnalytics.getItem();
            item.getClass();
            Badge badge = (Badge) CollectionsKt.firstOrNull(item.getBadges());
            if (badge == null || badge.getBadgeType() != BadgeType.BADGE_TYPE_HANDPICKED) {
                badge = null;
            }
            if (badge != null) {
                aVar = new in.swiggy.android.dls.addbutton.a(new in.swiggy.android.dls.addbutton.b(in.swiggy.dls.im.componentkit.f.handpicked_white_thumbs_up), Integer.valueOf(k.a.z(badge.getBackgroundColor(), "#9E1E62")));
            }
        }
        return new in.swiggy.android.dls.addbutton.g(wVar, new a(this, 0), new a(this, i2), new a(this, 2), strJ, i3, numValueOf, ItemEmphasis.LOW, aVar, null, null, null, null, null, null, M0(), null, 195840);
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public final int R() {
        return this.f74183i.f74366c;
    }

    public final Variation R0() {
        Object next;
        Variation variation;
        Variation variation2 = this.s;
        IMProductWithAnalytics iMProductWithAnalytics = this.f74176a;
        if (variation2 == null) {
            Pair pair = (Pair) CollectionsKt.firstOrNull(this.f74179e.B0(iMProductWithAnalytics.getItem().getProductId()));
            Iterator<T> it = iMProductWithAnalytics.getItem().getVariations().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                variation = (Variation) next;
                if (Intrinsics.e(variation.getItemId(), pair != null ? (String) pair.f87263a : null)) {
                    break;
                }
            } while (!Intrinsics.e(variation.getSpinId(), pair != null ? (String) pair.b : null));
            variation2 = (Variation) next;
            if (variation2 == null) {
                InstamartProduct item = iMProductWithAnalytics.getItem();
                if (!in.swiggy.android.dagger.n0.A(item)) {
                    Iterator<T> it2 = item.getVariations().iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            variation2 = item.getVariations().get(0);
                            break;
                        }
                        Variation variation3 = (Variation) it2.next();
                        if (variation3.isListingVariant()) {
                            variation2 = variation3;
                            break;
                        }
                    }
                } else {
                    variation2 = null;
                }
            }
        }
        iMProductWithAnalytics.setFrontSpinId(variation2 != null ? variation2.getSpinId() : null);
        return variation2;
    }

    public in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.p;
    }

    public final String U0(Variation variation) {
        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
        return (flashSalePrice == null || m1(variation)) ? variation.getPrice().getOffer().getDescription() : flashSalePrice.getListingDescription();
    }

    public in.swiggy.dls.im.componentkit.items.w V0(Variation variation) {
        Price price;
        SalePrice salePrice;
        int offerPrice;
        if (variation == null || (price = variation.getPrice()) == null || (salePrice = price.getSalePrice()) == null || (offerPrice = (int) salePrice.getOfferPrice()) >= ((int) variation.getPrice().getDiscounted())) {
            return null;
        }
        Integer numValueOf = Integer.valueOf(offerPrice);
        boolean inStock = variation.getInStock();
        String unitLevelPrice = salePrice.getUnitLevelPrice();
        return new in.swiggy.dls.im.componentkit.items.w(numValueOf, false, null, null, null, inStock, !StringsKt.T(unitLevelPrice) ? unitLevelPrice : null, false, 158);
    }

    public ItemType X0() {
        return this.y;
    }

    @Override // in.swiggy.android.imCart.listeners.a
    public boolean X2(InstamartProduct instamartProduct) {
        instamartProduct.getClass();
        return this.f74179e.X2(instamartProduct);
    }

    public final LpgCallout Y0() {
        Object next;
        Iterator<T> it = this.f74176a.getItem().getCallouts().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((CalloutInfo) next).getType() != CalloutType.CALLOUT_TYPE_LPG);
        CalloutInfo calloutInfo = (CalloutInfo) next;
        if (calloutInfo != null) {
            return calloutInfo.getLpgCallout();
        }
        return null;
    }

    public in.swiggy.dls.im.componentkit.items.a0 a1(Variation variation) {
        if (variation != null) {
            return in.swiggy.android.imCart.utils.a.b(variation, this.r.b, false);
        }
        return null;
    }

    public in.swiggy.dls.im.componentkit.items.productRating.b d1(Variation variation) {
        return com.google.android.play.core.splitinstall.l.s(variation, false);
    }

    @Override // in.swiggy.android.imCart.listeners.n
    public void f(boolean z) {
        ObservableInt observableInt = this.q;
        int i2 = observableInt.b;
        int iIntValue = ((Number) this.A.invoke()).intValue();
        if (i2 != iIntValue) {
            observableInt.f(iIntValue);
        }
        ObservableBoolean observableBoolean = this.r;
        boolean z2 = observableBoolean.b;
        observableBoolean.f(z);
        if (z2 == z || !((Boolean) this.t.getF87262a()).booleanValue()) {
            return;
        }
        D1(i2, true);
    }

    public abstract List f1(View view);

    @Override // in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public final IMProductWithAnalytics getEntity() {
        return this.f74176a;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public String h() {
        return "";
    }

    public boolean h1() {
        return false;
    }

    public final in.swiggy.dls.im.componentkit.items.k1 i1() {
        String text;
        String ctaImage;
        CtaCornerRadius cornerRadius;
        Cta viewSimilarCta = this.f74176a.getItem().getViewSimilarCta();
        CornerRadius cornerRadius2 = null;
        if (viewSimilarCta == null || (text = viewSimilarCta.getText()) == null) {
            return null;
        }
        CtaMetaInfo metaInfo = viewSimilarCta.getMetaInfo();
        TextColor textColorC = in.swiggy.android.dlsutils.e.c(metaInfo != null ? metaInfo.getCtaTextColor() : null, "color_primary");
        CtaMetaInfo metaInfo2 = viewSimilarCta.getMetaInfo();
        if (metaInfo2 == null || (ctaImage = metaInfo2.getCtaImage()) == null) {
            ctaImage = "";
        }
        String str = ctaImage;
        CtaMetaInfo metaInfo3 = viewSimilarCta.getMetaInfo();
        String ctaBgColor = metaInfo3 != null ? metaInfo3.getCtaBgColor() : null;
        CtaMetaInfo metaInfo4 = viewSimilarCta.getMetaInfo();
        if (metaInfo4 != null && (cornerRadius = metaInfo4.getCornerRadius()) != null) {
            cornerRadius2 = new CornerRadius(cornerRadius.getTopLeft(), cornerRadius.getTopRight(), cornerRadius.getBottomLeft(), cornerRadius.getBottomRight());
        }
        return new in.swiggy.dls.im.componentkit.items.k1(text, textColorC, str, ctaBgColor, cornerRadius2, new in.swiggy.android.widget.cart.crouton.compose.p(24, this, viewSimilarCta));
    }

    public void k1(View view) {
        List listF1;
        ArrayList arrayListX = null;
        Map mapZ1 = z1(EventType.CLICK, null);
        BusinessLine businessLine = BusinessLine.Instamart;
        AnalyticsData analyticsData = this.b;
        String screenName = analyticsData != null ? analyticsData.getScreenName() : null;
        businessLine.getClass();
        if (mapZ1 != null) {
            HashMap mapR = androidx.appcompat.widget.a1.r(mapZ1);
            if (screenName != null) {
                mapR.put("screenName", screenName);
            }
            arrayListX = in.swiggy.android.dagger.n0.x(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.WIDGET_ID, in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.REQUEST_ID, "requestId", "bl", mapR);
            mapR.remove("storeId");
            arrayListX.add(mapR);
        }
        if (view == null || (listF1 = f1(view)) == null) {
            listF1 = EmptyList.f87280a;
        }
        this.f74178d.invoke(this.f74176a, arrayListX, listF1, Integer.valueOf(this.f74183i.f74366c));
    }

    @Override // in.swiggy.android.imCart.listeners.m
    public final void l0(int i2, int[] iArr) {
        if (i2 == this.f74183i.f74366c && this.C.b == i2) {
            in.swiggy.android.widget.instamart.item.kit.pdp.a aVar = T0().f74124a;
            Integer numValueOf = Integer.valueOf(iArr[0]);
            Integer numValueOf2 = Integer.valueOf(iArr[1]);
            in.swiggy.android.widget.instamart.item.kit.pdp.b bVar = (in.swiggy.android.widget.instamart.item.kit.pdp.b) aVar.f74444a;
            if (bVar != null) {
                bVar.d(numValueOf, numValueOf2);
            }
        }
    }

    public boolean l1() {
        return false;
    }

    public final boolean m1(Variation variation) {
        if (variation == null) {
            return false;
        }
        ItemType itemTypeX0 = X0();
        in.swiggy.android.imCart.listeners.k kVar = this.f74179e;
        kVar.getClass();
        itemTypeX0.getClass();
        FlashSalePrice flashSalePrice = variation.getPrice().getFlashSalePrice();
        return flashSalePrice != null && kVar.W1(variation.getItemId(), variation.getSpinId(), itemTypeX0) <= flashSalePrice.getRedemptionUnits();
    }

    public void n() {
        q();
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fd  */
    @Override // in.swiggy.android.imCart.listeners.b
    public final void n1(in.swiggy.android.imCart.operations.i iVar) {
        kotlinx.coroutines.u1 u1Var;
        LifecycleOwner lifecycleOwner;
        LifecycleCoroutineScope lifecycleScope;
        iVar.getClass();
        boolean z = iVar instanceof in.swiggy.android.imCart.operations.d;
        u1VarW = null;
        u1VarW = null;
        kotlinx.coroutines.u1 u1VarW = null;
        if (z && ((in.swiggy.android.imCart.operations.d) iVar).f52416a) {
            WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
            if (lifecycleOwner2 != null && (lifecycleOwner = lifecycleOwner2.get()) != null && (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) != null) {
                kotlinx.coroutines.scheduling.e eVar = kotlinx.coroutines.o0.f88175a;
                u1VarW = kotlinx.coroutines.n.w(lifecycleScope, kotlinx.coroutines.scheduling.d.f88225a, null, new BaseInstamartItemViewModel$cartUpdated$1(this, null), 2);
            }
            this.w = u1VarW;
            return;
        }
        boolean z2 = this.f74187m;
        IMProductWithAnalytics iMProductWithAnalytics = this.f74176a;
        a aVar = this.A;
        ObservableInt observableInt = this.q;
        a aVar2 = this.z;
        if ((!z2 || aVar2.invoke() == null) && X0() != ItemType.STEAL_DEAL) {
            int i2 = observableInt.b;
            if (z) {
                observableInt.f(0);
                kotlinx.coroutines.u1 u1Var2 = this.w;
                if (u1Var2 != null) {
                    u1Var2.e(null);
                }
                this.w = null;
                E1(iVar);
                D1(i2, true);
            } else if (iVar instanceof in.swiggy.android.imCart.operations.e) {
                in.swiggy.android.imCart.operations.e eVar2 = (in.swiggy.android.imCart.operations.e) iVar;
                if (Intrinsics.e(eVar2.f52417a, iMProductWithAnalytics.getItem().getProductId())) {
                    observableInt.f(observableInt.b - eVar2.f52419d);
                    E1(iVar);
                    D1(i2, false);
                }
            } else if (iVar instanceof in.swiggy.android.imCart.operations.f) {
                in.swiggy.android.imCart.operations.f fVar = (in.swiggy.android.imCart.operations.f) iVar;
                if (Intrinsics.e(fVar.f52421a, iMProductWithAnalytics.getItem().getProductId())) {
                    if (fVar.f52425f) {
                        kotlinx.coroutines.u1 u1Var3 = this.w;
                        if (u1Var3 != null) {
                            u1Var3.e(null);
                        }
                        this.w = null;
                        observableInt.f(((Number) aVar.invoke()).intValue());
                        E1(iVar);
                        B1();
                    } else {
                        iMProductWithAnalytics.setFrontSpinId(fVar.b.f52274c.getSpinId());
                        E1(iVar);
                        observableInt.f(observableInt.b + fVar.f52422c);
                        D1(i2, false);
                    }
                }
            }
        } else {
            int i3 = observableInt.b;
            if (z) {
                observableInt.f(0);
                kotlinx.coroutines.u1 u1Var4 = this.w;
                if (u1Var4 != null) {
                    u1Var4.e(null);
                }
                this.w = null;
                D1(i3, true);
            } else if (iVar instanceof in.swiggy.android.imCart.operations.e) {
                in.swiggy.android.imCart.operations.e eVar3 = (in.swiggy.android.imCart.operations.e) iVar;
                String str = eVar3.b;
                Variation variation = (Variation) aVar2.invoke();
                if (Intrinsics.e(str, variation != null ? variation.getItemId() : null)) {
                    observableInt.f(observableInt.b - eVar3.f52419d);
                    D1(i3, false);
                } else {
                    String str2 = eVar3.f52418c;
                    Variation variation2 = (Variation) aVar2.invoke();
                    if (Intrinsics.e(str2, variation2 != null ? variation2.getSpinId() : null)) {
                        observableInt.f(observableInt.b - eVar3.f52419d);
                        D1(i3, false);
                    }
                }
            } else if (iVar instanceof in.swiggy.android.imCart.operations.f) {
                in.swiggy.android.imCart.operations.f fVar2 = (in.swiggy.android.imCart.operations.f) iVar;
                Variation variation3 = fVar2.b.f52274c;
                String itemId = variation3.getItemId();
                Variation variation4 = (Variation) aVar2.invoke();
                if (!Intrinsics.e(itemId, variation4 != null ? variation4.getItemId() : null)) {
                    String spinId = variation3.getSpinId();
                    Variation variation5 = (Variation) aVar2.invoke();
                    if (Intrinsics.e(spinId, variation5 != null ? variation5.getSpinId() : null)) {
                        if (fVar2.f52425f) {
                            u1Var = this.w;
                            if (u1Var != null) {
                                u1Var.e(null);
                            }
                            this.w = null;
                            observableInt.f(((Number) aVar.invoke()).intValue());
                            B1();
                        } else {
                            iMProductWithAnalytics.setFrontSpinId(variation3.getSpinId());
                            observableInt.f(observableInt.b + fVar2.f52422c);
                            D1(i3, false);
                        }
                    }
                } else if (fVar2.f52425f) {
                    u1Var = this.w;
                    if (u1Var != null) {
                        u1Var.e(null);
                    }
                    this.w = null;
                    observableInt.f(((Number) aVar.invoke()).intValue());
                    B1();
                } else {
                    iMProductWithAnalytics.setFrontSpinId(variation3.getSpinId());
                    observableInt.f(observableInt.b + fVar2.f52422c);
                    D1(i3, false);
                }
            }
        }
        x1(iVar);
    }

    @Override // in.swiggy.android.mvvm.lifecycle.a, in.swiggy.android.mvvm.base.a
    public void onRelease() {
        this.f74184j = null;
        super.onRelease();
    }

    public String p1() {
        return null;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public void q() {
        Variation variationR0;
        List<OfferCallout> offerCallout;
        if (this.v) {
            return;
        }
        this.v = true;
        z1(EventType.IMPRESSION, null);
        if (!h1() || (variationR0 = R0()) == null || (offerCallout = variationR0.getOfferCallout()) == null) {
            return;
        }
        Iterator<T> it = offerCallout.iterator();
        while (it.hasNext()) {
            A1(EventType.IMPRESSION, (OfferCallout) it.next());
        }
    }

    public final boolean q1(String str, String str2) {
        str.getClass();
        IMProductWithAnalytics iMProductWithAnalytics = this.f74176a;
        if (Intrinsics.e(str, iMProductWithAnalytics.getItem().getProductId())) {
            return str2 == null || str2.equals(iMProductWithAnalytics.getItem().getUniqueItemId());
        }
        return false;
    }

    @Override // in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public final ObservableInt s0() {
        return this.C;
    }

    public final HashMap s1() {
        if (!com.facebook.appevents.j.O(T0().f74126d.getValue("im_media_asset_error_logging"), false)) {
            return null;
        }
        HashMap map = new HashMap();
        IMProductWithAnalytics iMProductWithAnalytics = this.f74176a;
        List listD0 = StringsKt.d0(iMProductWithAnalytics.getItem().getDisplayName(), new char[]{SafeJsonPrimitive.NULL_CHAR});
        String str = (String) CollectionsKt.W(0, listD0);
        if (str == null) {
            str = "";
        }
        String str2 = (String) CollectionsKt.W(1, listD0);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) CollectionsKt.W(2, listD0);
        if (str3 == null) {
            str3 = "";
        }
        String strM = defpackage.w.m(str, str2, str3);
        String strF = T0().f74133k.f(StoreType.PRIMARY);
        map.put("storeId", strF != null ? strF : "");
        map.put(EntityTileTextContainer.TITLE, strM);
        map.put("itemId", iMProductWithAnalytics.getItem().getProductId());
        return map;
    }

    public void x1(in.swiggy.android.imCart.operations.i iVar) {
        iVar.getClass();
    }

    public final void y1(IMProductWithAnalytics iMProductWithAnalytics) {
        iMProductWithAnalytics.getClass();
        if (this.B.a()) {
            return;
        }
        this.f74177c.invoke(iMProductWithAnalytics);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00e5 A[PHI: r10
  0x00e5: PHI (r10v2 in.swiggy.android.listingkit.model.im.EventType) = (r10v1 in.swiggy.android.listingkit.model.im.EventType), (r10v6 in.swiggy.android.listingkit.model.im.EventType) binds: [B:46:0x00ed, B:43:0x00e3] A[DONT_GENERATE, DONT_INLINE]] */
    public Map z1(EventType eventType, String str) {
        EventType eventType2;
        String impressionObjectName;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String strM;
        eventType.getClass();
        AnalyticsData analyticsData = this.b;
        if (analyticsData == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData != null) {
            linkedHashMap.putAll(extraData);
        }
        Map<String, String> extraData2 = analyticsData.getExtraData();
        if (extraData2 != null && (str6 = extraData2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY)) != null && (strM = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.m(str6)) != null) {
        }
        boolean zL1 = l1();
        in.swiggy.android.widget.instamart.item.kit.b bVar = this.f74183i;
        Map map = this.f74181g;
        if (zL1) {
            in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap, map, BusinessLine.Instamart, bVar.f74366c, bVar.f74367d, bVar.f74365a, bVar.b, this.f74184j);
        } else {
            BusinessLine businessLine = BusinessLine.Instamart;
            int i2 = bVar.f74366c;
            int i3 = bVar.b;
            int i4 = bVar.f74365a;
            GridItemOrdering gridItemOrdering = bVar.f74368e;
            Function0 function0 = this.f74184j;
            businessLine.getClass();
            gridItemOrdering.getClass();
            in.swiggy.android.dovoucher.di.a.C(linkedHashMap, map, businessLine, i2, i3, i4, gridItemOrdering, function0);
        }
        Map map2 = this.f74181g;
        if (map2 != null && (str4 = (String) map2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS)) != null && (str5 = (String) map2.get("vposw")) != null) {
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, str4);
            linkedHashMap.put("vposw", str5);
        }
        linkedHashMap.put("msUnlocked", String.valueOf(this.r.b));
        F0(linkedHashMap);
        com.google.android.play.core.splitinstall.l.h(linkedHashMap, this.f74176a.getItem());
        I0(linkedHashMap);
        int[] iArr = b.f74164a;
        int i5 = iArr[eventType.ordinal()];
        if (i5 != 1) {
            if (i5 != 2) {
                String context = analyticsData.getContext();
                if (context == null || !StringsKt.K(context, "adTrackingId", false)) {
                    eventType2 = eventType;
                } else {
                    eventType2 = eventType;
                    if (eventType2 != EventType.CLICK_DEC) {
                        impressionObjectName = androidx.camera.camera2.internal.l.o(eventType2.getObjName(), "-ad");
                    }
                }
                impressionObjectName = eventType2.getObjName();
            } else {
                eventType2 = eventType;
                impressionObjectName = analyticsData.getClickObjectName();
                if (impressionObjectName == null) {
                    str2 = "-";
                }
            }
            str2 = impressionObjectName;
        } else {
            eventType2 = eventType;
            impressionObjectName = analyticsData.getImpressionObjectName();
            if (impressionObjectName == null) {
                str2 = "-";
            } else {
                str2 = impressionObjectName;
            }
        }
        if (str != null) {
            linkedHashMap.put("storeId", str);
            Function1 function1 = this.f74186l;
            if (function1 != null && (str3 = (String) function1.invoke(str)) != null && (!str3.equals("-") || !linkedHashMap.containsKey("storeIDflag"))) {
                linkedHashMap.put("storeIDflag", str3);
            }
        }
        String str7 = this.x;
        String value = (str7 == null || StringsKt.T(str7)) ? analyticsData.getValue() : this.x;
        String strValueOf = linkedHashMap.containsKey("vposw") ? (String) linkedHashMap.get("vposw") : String.valueOf(bVar.f74366c);
        Map mapU1 = u1(linkedHashMap);
        in.swiggy.android.analytics.gtm.c cVarI = this.f74182h.i(analyticsData.getScreenName(), str2, value == null ? "-" : value, strValueOf, analyticsData.getContext(), mapU1);
        int i6 = iArr[eventType2.ordinal()];
        in.swiggy.android.analytics.interfaces.a aVar = this.f74182h;
        if (i6 == 1) {
            aVar.a(cVarI);
            return null;
        }
        aVar.d(cVarI);
        return mapU1;
    }

    public Map u1(LinkedHashMap linkedHashMap) {
        return linkedHashMap;
    }

    public /* synthetic */ d(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, Function1 function1, kotlin.jvm.functions.d dVar, in.swiggy.android.imCart.listeners.k kVar, int i2, ItemCollectionCard.ViewType viewType, Map map, in.swiggy.android.analytics.interfaces.a aVar, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.imCart.y yVar, Function1 function2, ObservableInt observableInt, boolean z, boolean z2, in.swiggy.android.widget.instamart.item.dependencies.a aVar2, int i3) {
        this(iMProductWithAnalytics, analyticsData, function1, dVar, kVar, i2, (i3 & 64) != 0 ? ItemCollectionCard.ViewType.VIEW_TYPE_INVALID.INSTANCE : viewType, map, aVar, bVar, function0, kVar2, (in.swiggy.android.imCart.g0) yVar, function2, observableInt, false, z, z2, aVar2);
    }
}
