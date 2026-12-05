package in.swiggy.android.widget.instamart.item.grid.viewModel;

import androidx.databinding.ObservableInt;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import in.swiggy.android.commons.utils.imageutil.BusinessLine;
import in.swiggy.android.dagger.j4;
import in.swiggy.android.dls.addbutton.AddItemButtonV2Variant;
import in.swiggy.android.dls.textview.TextStyleV2;
import in.swiggy.android.instamart_base.product.CustomizationItemType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.ItemCustomization;
import in.swiggy.android.instamart_base.product.Offer;
import in.swiggy.android.instamart_base.product.OfferHighlights;
import in.swiggy.android.instamart_base.product.Price;
import in.swiggy.android.instamart_base.product.SalePrice;
import in.swiggy.android.instamart_base.product.SlotInfo;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import in.swiggy.android.tejas.commons.listing.grid.model.GridItemOrdering;
import in.swiggy.android.viewmodelfactoryutils.model.WidgetVariant;
import in.swiggy.dls.im.componentkit.items.Position;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class k1 extends q1 {
    public final BusinessLine k2;
    public final in.swiggy.android.widget.instamart.item.dependencies.a l2;
    public Boolean m2;
    public boolean n2;
    public final Lazy o2;
    public final Lazy p2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k1(IMProductWithAnalytics iMProductWithAnalytics, AnalyticsData analyticsData, in.swiggy.android.imCart.listeners.k kVar, int i2, int i3, in.swiggy.android.analytics.interfaces.a aVar, String str, Map map, BusinessLine businessLine, in.swiggy.android.widget.instamart.item.kit.b bVar, Function0 function0, in.swiggy.android.widget.instamart.item.kit.model.a aVar2, in.swiggy.android.commonsui.exoplayerpool.c cVar, in.swiggy.android.imCart.y yVar, in.swiggy.android.listingkit.interfaces.k kVar2, in.swiggy.android.listingkit.handlers.c cVar2, Function1 function1, ObservableInt observableInt, in.swiggy.android.widget.instamart.item.dependencies.a aVar3, boolean z, boolean z2, boolean z3) {
        super(iMProductWithAnalytics, analyticsData, new in.swiggy.android.widget.grid.open.item.v4.compose.a(5), new androidx.compose.animation.graphics.res.e(17), null, kVar, i2, i3, aVar, str, map, businessLine, bVar, function0, aVar2, cVar, WidgetVariant.DEFAULT, yVar, kVar2, cVar2, function1, observableInt, aVar3, z, z2, z3);
        j4.t(iMProductWithAnalytics, kVar, aVar, str, businessLine);
        cVar.getClass();
        kVar2.getClass();
        observableInt.getClass();
        aVar3.getClass();
        this.k2 = businessLine;
        this.l2 = aVar3;
        this.o2 = LazyKt.lazy(new androidx.compose.foundation.pager.h0(i3, this, 18));
        this.p2 = LazyKt.lazy(new i1(this, 0));
    }

    public final boolean R2() {
        ItemCustomization itemCustomization = this.j2.getItemCustomization();
        String ctaLink = itemCustomization != null ? itemCustomization.getCtaLink() : null;
        return !(ctaLink == null || StringsKt.T(ctaLink));
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final in.swiggy.android.widget.instamart.item.dependencies.a T0() {
        return this.l2;
    }

    public final boolean U2() {
        return R2() && this.q.b > 0;
    }

    public final void V2(EventType eventType) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String strM;
        Variation variationR0 = R0();
        if (variationR0 == null) {
            return;
        }
        int i2 = j1.f74225a[eventType.ordinal()];
        if (i2 == 1) {
            str = "impression-egift-customize";
        } else if (i2 != 2) {
            return;
        } else {
            str = "click-egift-customize";
        }
        String str6 = str;
        String storeId = variationR0.getStoreId();
        String itemId = variationR0.getItemId();
        AnalyticsData analyticsData = this.b;
        if (analyticsData == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> extraData = analyticsData.getExtraData();
        if (extraData != null) {
            linkedHashMap.putAll(extraData);
        }
        Map<String, String> extraData2 = analyticsData.getExtraData();
        if (extraData2 != null && (str5 = extraData2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_PARENT_DATA_KEY)) != null && (strM = in.swiggy.android.widget_grid_dinersone_restaurant.items.view.di.a.m(str5)) != null) {
            linkedHashMap.put("l1NodeVal", strM);
        }
        boolean zL1 = l1();
        in.swiggy.android.widget.instamart.item.kit.b bVar = this.f74183i;
        Map map = this.f74181g;
        if (zL1) {
            in.swiggy.android.widget.instamart.item.kit.a.d(linkedHashMap, map, BusinessLine.Instamart, bVar.f74366c, bVar.f74367d, bVar.f74365a, bVar.b, this.f74184j);
        } else {
            BusinessLine businessLine = BusinessLine.Instamart;
            int i3 = bVar.f74366c;
            int i4 = bVar.b;
            int i5 = bVar.f74365a;
            GridItemOrdering gridItemOrdering = bVar.f74368e;
            Function0 function0 = this.f74184j;
            businessLine.getClass();
            gridItemOrdering.getClass();
            in.swiggy.android.dovoucher.di.a.C(linkedHashMap, map, businessLine, i3, i4, i5, gridItemOrdering, function0);
        }
        Map map2 = this.f74181g;
        if (map2 != null && (str3 = (String) map2.get(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS)) != null && (str4 = (String) map2.get("vposw")) != null) {
            linkedHashMap.put(in.swiggy.android.tejas.commons.feature.listing.analytics.helpers.a.PARAM_HORIZONTAL_POS, str3);
            linkedHashMap.put("vposw", str4);
        }
        linkedHashMap.put("msUnlocked", String.valueOf(this.r.b));
        F0(linkedHashMap);
        com.google.android.play.core.splitinstall.l.h(linkedHashMap, this.f74176a.getItem());
        I0(linkedHashMap);
        if (storeId != null) {
            linkedHashMap.put("storeId", storeId);
            Function1 function1 = this.f74186l;
            if (function1 != null && (str2 = (String) function1.invoke(storeId)) != null && (!str2.equals("-") || !linkedHashMap.containsKey("storeIDflag"))) {
                linkedHashMap.put("storeIDflag", str2);
            }
        }
        if (itemId != null) {
            linkedHashMap.put("itemId", itemId);
        }
        String strValueOf = (String) linkedHashMap.get("vposw");
        if (strValueOf == null) {
            strValueOf = String.valueOf(bVar.f74366c);
        }
        String screenName = analyticsData.getScreenName();
        String value = analyticsData.getValue();
        in.swiggy.android.analytics.gtm.c cVarI = this.f74182h.i(screenName, str6, value != null ? value : "-", strValueOf, analyticsData.getContext(), linkedHashMap);
        EventType eventType2 = EventType.IMPRESSION;
        in.swiggy.android.analytics.interfaces.a aVar = this.f74182h;
        if (eventType == eventType2) {
            aVar.a(cVarI);
        } else {
            aVar.d(cVarI);
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final boolean h1() {
        return false;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1, in.swiggy.android.widget.instamart.item.grid.viewModel.w1, in.swiggy.android.widget.commons.d, in.swiggy.android.mvvm.base.a
    public final void init() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        WeakReference<LifecycleOwner> lifecycleOwner2 = getLifecycleOwner();
        if (lifecycleOwner2 != null && (lifecycleOwner = lifecycleOwner2.get()) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        this.g2 = this.q.b;
        if (R2()) {
            this.m2 = Boolean.valueOf(U2());
        }
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0168  */
    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final in.swiggy.dls.im.componentkit.items.n0 l2() {
        List<OfferHighlights> offerHighlights;
        Price price;
        Offer offer;
        String str;
        String string;
        Price price2;
        SalePrice salePrice;
        SlotInfo slotInfo;
        in.swiggy.dls.im.componentkit.items.e eVar;
        Variation variationR0 = R0();
        String strF = in.swiggy.android.instamart.utils.b.f(variationR0);
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.l2;
        int i2 = 1;
        in.swiggy.android.dls.imageloading.e eVar2 = new in.swiggy.android.dls.imageloading.e(strF, in.swiggy.android.commonsui.utils.dls.j.a(aVar.f74128f, this.k2, Integer.valueOf(v2()), Integer.valueOf(t2()), false, false, 882), in.swiggy.android.commonsui.utils.dls.i.e(aVar.f74129g, in.swiggy.dls.im.componentkit.c.im_ck_placeholder_grey, true, BucketKey$BucketKeyValue.MODERATE_HIGH, BusinessLine.Instamart));
        in.swiggy.android.widget.instamart.item.kit.model.a aVar2 = this.M;
        in.swiggy.dls.im.componentkit.items.x0 x0Var = aVar2 != null ? new in.swiggy.dls.im.componentkit.items.x0(aVar2.f74437a, aVar2.b, aVar2.f74439d, aVar2.f74438c, aVar2.f74441f) : null;
        in.swiggy.dls.im.componentkit.items.a0 a0VarA1 = a1(variationR0);
        in.swiggy.dls.im.componentkit.items.a0 a0VarA = a0VarA1 != null ? in.swiggy.dls.im.componentkit.items.a0.a(a0VarA1, false, true, null, 2015) : null;
        boolean zM1 = m1(variationR0);
        in.swiggy.dls.im.componentkit.items.w wVarV0 = V0(variationR0);
        this.A1 = new in.swiggy.dls.im.componentkit.items.e();
        InstamartProduct instamartProduct = this.j2;
        ItemCustomization itemCustomization = instamartProduct.getItemCustomization();
        boolean zU2 = U2();
        if (zU2 && (eVar = this.A1) != null) {
            eVar.n = TextStyleV2.BODY3_NEUTRAL_BOLD;
        }
        List listP1 = P1(variationR0, this.V, this.W);
        String brand = instamartProduct.getBrand();
        String strQ2 = q2(variationR0, a0VarA, zM1);
        String strI2 = I2(variationR0, a0VarA, zM1);
        boolean z = instamartProduct.isAvailable() && instamartProduct.getInStock();
        int iV2 = v2();
        int iT2 = t2();
        in.swiggy.android.dls.addbutton.g gVarA = in.swiggy.android.dls.addbutton.g.a(Q0(K1()), null, 0, AddItemButtonV2Variant.PRIMARY_STROKE_GRADIENT, 261119);
        OpenCollectionItemV4LiteViewModel$buildDataModel$2 openCollectionItemV4LiteViewModel$buildDataModel$2 = new OpenCollectionItemV4LiteViewModel$buildDataModel$2(1, this, k1.class, "onToolTipTargetsLocked", "onToolTipTargetsLocked(Ljava/util/List;)V", 0);
        boolean zIsSuperSaver = variationR0 != null ? variationR0.isSuperSaver() : false;
        boolean zIsAvailable = (variationR0 == null || (slotInfo = variationR0.getSlotInfo()) == null) ? false : slotInfo.isAvailable();
        boolean z2 = instamartProduct.getVariations().size() > 1;
        String strB2 = B2(variationR0, a0VarA, zM1, wVarV0 != null ? wVarV0.f84187g : null);
        in.swiggy.dls.im.componentkit.items.a aVarL2 = L2(variationR0);
        boolean zH = ((in.swiggy.android.commons.utils.contextservice.b) aVar.b).H();
        if (variationR0 == null || (price2 = variationR0.getPrice()) == null || (salePrice = price2.getSalePrice()) == null || (offerHighlights = salePrice.getOfferHighlights()) == null) {
            offerHighlights = (variationR0 == null || (price = variationR0.getPrice()) == null || (offer = price.getOffer()) == null) ? null : offer.getOfferHighlights();
        }
        List listX2 = x2(variationR0, a0VarA, offerHighlights);
        String strU2 = u2(variationR0);
        if (zU2) {
            if (itemCustomization == null || (string = itemCustomization.getCtaText()) == null) {
                string = aVar.f74130h.getString(in.swiggy.android.widget_instamart_item.g.im_ck_customise_cta);
            } else {
                if (StringsKt.T(string)) {
                    string = null;
                }
                if (string == null) {
                    string = aVar.f74130h.getString(in.swiggy.android.widget_instamart_item.g.im_ck_customise_cta);
                }
            }
            str = string;
        } else {
            str = null;
        }
        return new in.swiggy.dls.im.componentkit.items.n0(eVar2, null, null, null, listP1, brand, x0Var, null, null, null, strQ2, strI2, z, null, iV2, iT2, in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, gVarA, null, null, openCollectionItemV4LiteViewModel$buildDataModel$2, null, null, true, new i1(this, i2), null, z2, str, new in.swiggy.android.widget.cart.crouton.compose.p(25, this, itemCustomization), false, false, null, zIsAvailable, null, aVarL2, a0VarA, zM1, false, zH, null, null, null, listX2, null, zIsSuperSaver, strB2, null, null, strU2, false, wVarV0, null, false, null, null, 341647886, -1345459013, 15);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00db  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:71:0x010a  */
    /* JADX WARN: Code duplicated, block: B:73:0x010e  */
    /* JADX WARN: Code duplicated, block: B:75:0x011a A[RETURN] */
    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final int p2(in.swiggy.dls.im.componentkit.items.n0 n0Var) {
        in.swiggy.dls.im.componentkit.items.e eVar;
        int iN2;
        int iN;
        in.swiggy.dls.im.componentkit.items.e eVar2;
        n0Var.getClass();
        Function0 function0 = n0Var.y;
        in.swiggy.dls.im.componentkit.items.a0 a0Var = n0Var.N;
        int iN3 = 0;
        if (function0 == null || (eVar = (in.swiggy.dls.im.componentkit.items.e) function0.invoke()) == null) {
            return 0;
        }
        int iT2 = t2();
        TextStyleV2 textStyleV2 = eVar.f83809g;
        in.swiggy.android.widget.instamart.item.dependencies.a aVar = this.l2;
        if (textStyleV2 != null) {
            int iN4 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_17dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_19dp);
            in.swiggy.dls.im.componentkit.items.a aVar2 = n0Var.L;
            iT2 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp) + ((aVar2 == null || !aVar2.f83747f) ? iN4 + iT2 : Math.max(iN4 + (aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_3dp) * 2), aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_18dp)) + iT2);
        }
        in.swiggy.dls.im.componentkit.items.w wVar = n0Var.j0;
        boolean z = (wVar != null ? wVar.f84182a.intValue() : 0) > 0;
        if (eVar.f83812j != null || eVar.b != null || eVar.f83805c != null || z || a0Var != null || eVar.f83813k != null) {
            iT2 += aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp);
        }
        if (eVar.f83812j != null) {
            iT2 += N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_15dp);
        }
        if (a0Var == null && !z) {
            int iN5 = eVar.b != null ? N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_17dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_18dp) : 0;
            in.swiggy.dls.im.componentkit.items.b1 b1Var = eVar.f83805c;
            if (b1Var != null && b1Var.f83764a != null) {
                iN3 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp);
            }
            int iMax = Math.max(iN5, iN3);
            iT2 += iMax;
            in.swiggy.dls.im.componentkit.items.b1 b1Var2 = eVar.f83805c;
            if ((b1Var2 != null ? b1Var2.f83765c : null) == Position.BOTTOM) {
                iT2 += iN3;
            }
            if (iMax > 0) {
                iN2 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_2dp);
            }
            if (eVar.n != null) {
                int i2 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp;
                iT2 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp) + N2(i2, i2) + iT2;
            }
            if (eVar.f83813k == null || eVar.f83814l != null) {
                iT2 += N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp);
            }
            iN = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp) + iT2;
            eVar2 = this.A1;
            if ((eVar2 != null ? eVar2.f83815m : null) != null) {
                return (N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp) / 2) + iN;
            }
            return iN;
        }
        iN2 = N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_33dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_31dp);
        iT2 += iN2;
        if (eVar.n != null) {
            int i3 = in.swiggy.dls.im.componentkit.b.im_ck_dimen_16dp;
            iT2 = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_8dp) + N2(i3, i3) + iT2;
        }
        if (eVar.f83813k == null) {
            iT2 += N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp);
        } else {
            iT2 += N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp);
        }
        iN = aVar.f74130h.n(in.swiggy.dls.im.componentkit.b.im_ck_dimen_12dp) + iT2;
        eVar2 = this.A1;
        if ((eVar2 != null ? eVar2.f83815m : null) != null) {
            return (N2(in.swiggy.dls.im.componentkit.b.im_ck_dimen_13dp, in.swiggy.dls.im.componentkit.b.im_ck_dimen_14dp) / 2) + iN;
        }
        return iN;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d, in.swiggy.android.widget.instamart.item.kit.interfaces.a
    public final void q() {
        super.q();
        if (!U2() || this.n2) {
            return;
        }
        V2(EventType.IMPRESSION);
        this.n2 = true;
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final int t2() {
        return ((Number) this.p2.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1
    public final int v2() {
        return ((Number) this.o2.getF87262a()).intValue();
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.q1, in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final void x1(in.swiggy.android.imCart.operations.i iVar) {
        in.swiggy.android.widget.cart.crouton.compose.p pVar;
        iVar.getClass();
        super.x1(iVar);
        if (R2()) {
            boolean zU2 = U2();
            if (Intrinsics.e(this.m2, Boolean.valueOf(zU2))) {
                return;
            }
            this.m2 = Boolean.valueOf(zU2);
            if (!zU2) {
                this.n2 = false;
            }
            ItemCustomization itemCustomization = this.j2.getItemCustomization();
            if ((itemCustomization != null ? itemCustomization.getItemType() : null) == CustomizationItemType.DIGITAL_GIFT_CARD) {
                this.e2 = null;
                this.f2 = -1;
            }
            this.U.f(y2());
            in.swiggy.android.widget.instamart.item.kit.model.a aVar = this.M;
            if (aVar != null && (pVar = aVar.f74443h) != null) {
                pVar.invoke();
            }
            if (zU2 && U2() && !this.n2) {
                V2(EventType.IMPRESSION);
                this.n2 = true;
            }
        }
    }

    @Override // in.swiggy.android.widget.instamart.item.grid.viewModel.d
    public final Map z1(EventType eventType, String str) {
        eventType.getClass();
        return eventType == EventType.CLICK_ADD ? super.z1(EventType.CLICK_ITEM_ADD_VARIANT_SELECTOR, str) : super.z1(eventType, str);
    }
}
