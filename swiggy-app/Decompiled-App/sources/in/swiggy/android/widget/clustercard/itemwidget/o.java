package in.swiggy.android.widget.clustercard.itemwidget;

import com.bumptech.glide.load.engine.BucketKey$BucketKeyValue;
import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.dls.im.componentkit.items.n0;
import in.swiggy.dls.im.componentkit.items.u0;
import java.util.Iterator;
import java.util.Set;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class o implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f69385a;
    public final /* synthetic */ r b;

    public /* synthetic */ o(r rVar, int i2) {
        this.f69385a = i2;
        this.b = rVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String strF1;
        Variation variation;
        int i2 = this.f69385a;
        boolean z = false;
        Variation variation2 = null;
        Object[] objArr = 0;
        r rVar = this.b;
        switch (i2) {
            case 0:
                r rVar2 = this.b;
                if (rVar2.P0() && (strF1 = rVar2.f1()) != null) {
                    Set set = (Set) rVar2.t.c().getValue();
                    boolean zContains = set.contains(strF1);
                    rVar2.F = !zContains;
                    int size = zContains ? set.size() - 1 : set.size() + 1;
                    rVar2.u.a(strF1, set, rVar2.f69430g, new androidx.compose.material.g(rVar2, set, strF1, size, 5));
                    if (!rVar2.J) {
                        rVar2.J = true;
                        rVar2.s1(ItemWidgetReXStoreViewModel$ReXPreselectTooltipKind.INTERACTION, Integer.valueOf(size));
                    }
                }
                return Unit.f87273a;
            case 1:
                in.swiggy.android.widget.instamart.item.dependencies.a aVar = rVar.v;
                if (aVar == null) {
                    return null;
                }
                in.swiggy.android.mvvm.services.k kVar = aVar.f74130h;
                BucketKey$BucketKeyValue bucketKey$BucketKeyValue = in.swiggy.android.instamart_tooltip_kit.u.f54442a;
                return new in.swiggy.android.instamart_tooltip_kit.m(kVar, in.swiggy.android.instamart_tooltip_kit.u.h(aVar.f74131i), (n0) (objArr == true ? 1 : 0), 12);
            case 2:
                u0 u0Var = rVar.A;
                if (u0Var == null) {
                    u0Var = rVar.B;
                }
                if (u0Var != null && u0Var.f84166a && ((Boolean) rVar.x.invoke()).booleanValue()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 3:
                rVar.k1();
                return Unit.f87273a;
            case 4:
                if (rVar.P0()) {
                    if (rVar.h1()) {
                        in.swiggy.android.imCart.listeners.k kVar2 = rVar.f69430g;
                        if (rVar.P0()) {
                            InstamartProduct instamartProductD1 = rVar.d1();
                            if (in.swiggy.android.dagger.n0.A(instamartProductD1)) {
                                variation = variation2;
                            } else {
                                Iterator<T> it = instamartProductD1.getVariations().iterator();
                                do {
                                    if (it.hasNext()) {
                                        variation = (Variation) it.next();
                                    } else {
                                        variation2 = instamartProductD1.getVariations().get(0);
                                        variation = variation2;
                                    }
                                } while (!variation.isListingVariant());
                            }
                            if (variation != null) {
                                if (rVar.X2(rVar.d1())) {
                                    rVar.U0(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE);
                                    rVar.p1(new IMProductWithAnalytics(rVar.d1(), null, variation.getSpinId(), null, null, false, 56, null));
                                    if (((Boolean) rVar.O.getF87262a()).booleanValue()) {
                                        rVar.U0(EventType.CLICK_ADD);
                                        kVar2.o(new in.swiggy.android.imCart.operations.f(rVar.d1().getProductId(), in.swiggy.android.imCart.utils.a.f(variation.copy(((-9) & 1) != 0 ? variation.itemId : null, ((-9) & 2) != 0 ? variation.spinId : null, ((-9) & 4) != 0 ? variation.storeId : null, ((-9) & 8) != 0 ? variation.name : rVar.d1().getDisplayName(), ((-9) & 16) != 0 ? variation.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variation.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variation.subCategoryType : null, ((-9) & 128) != 0 ? variation.brandName : null, ((-9) & 256) != 0 ? variation.images : null, ((-9) & 512) != 0 ? variation.mediaItems : null, ((-9) & 1024) != 0 ? variation.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variation.isSuperSaver : false, ((-9) & 4096) != 0 ? variation.price : null, ((-9) & 8192) != 0 ? variation.category : null, ((-9) & 16384) != 0 ? variation.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variation.weightInfo : null, ((-9) & 262144) != 0 ? variation.inStock : false, ((-9) & 524288) != 0 ? variation.couponLessOffers : null, ((-9) & 1048576) != 0 ? variation.isStockLimited : false, ((-9) & 2097152) != 0 ? variation.shipmentId : null, ((-9) & 4194304) != 0 ? variation.shortDescription : null, ((-9) & 8388608) != 0 ? variation.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variation.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variation.isRxRequired : false, ((-9) & 67108864) != 0 ? variation.isKycRequired : false, ((-9) & 134217728) != 0 ? variation.rxTag : null, ((-9) & 268435456) != 0 ? variation.healthTag : null, ((-9) & 536870912) != 0 ? variation.defaultTag : null, ((-9) & 1073741824) != 0 ? variation.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variation.attributeTags : null, (131071 & 1) != 0 ? variation.isPrintItem : false, (131071 & 2) != 0 ? variation.printAttributes : null, (131071 & 4) != 0 ? variation.sla : null, (131071 & 8) != 0 ? variation.instamartProductRating : null, (131071 & 16) != 0 ? variation.isWishListed : false, (131071 & 32) != 0 ? variation.aiAttributeTags : null, (131071 & 64) != 0 ? variation.emiInfo : null, (131071 & 128) != 0 ? variation.offerPanels : null, (131071 & 256) != 0 ? variation.offerCallout : null, (131071 & 512) != 0 ? variation.stealDealInfo : null, (131071 & 1024) != 0 ? variation.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variation.obdCallOut : null, (131071 & 4096) != 0 ? variation.prebookInfo : null, (131071 & 8192) != 0 ? variation.quantityLeftText : null, (131071 & 16384) != 0 ? variation.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.styleAttributes : null), rVar.d1().getProductId(), false, 0, "RS_X_DEAL", null, rVar.d1().getParentProductId(), null, null, 214), 0, rVar.b, false, false, rVar.d1().getUniqueItemId(), false, true, null, 1316));
                                    }
                                } else {
                                    if (rVar.G == 0) {
                                        rVar.U0(EventType.CLICK_ADD);
                                    } else {
                                        rVar.U0(EventType.CLICK_INCR);
                                    }
                                    Variation variationK0 = rVar.K0(rVar.d1());
                                    if (variationK0 != null) {
                                        kVar2.o(new in.swiggy.android.imCart.operations.f(rVar.d1().getProductId(), in.swiggy.android.imCart.utils.a.f(variationK0.copy(((-9) & 1) != 0 ? variationK0.itemId : null, ((-9) & 2) != 0 ? variationK0.spinId : null, ((-9) & 4) != 0 ? variationK0.storeId : null, ((-9) & 8) != 0 ? variationK0.name : rVar.d1().getDisplayName(), ((-9) & 16) != 0 ? variationK0.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variationK0.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variationK0.subCategoryType : null, ((-9) & 128) != 0 ? variationK0.brandName : null, ((-9) & 256) != 0 ? variationK0.images : null, ((-9) & 512) != 0 ? variationK0.mediaItems : null, ((-9) & 1024) != 0 ? variationK0.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variationK0.isSuperSaver : false, ((-9) & 4096) != 0 ? variationK0.price : null, ((-9) & 8192) != 0 ? variationK0.category : null, ((-9) & 16384) != 0 ? variationK0.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK0.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK0.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variationK0.weightInfo : null, ((-9) & 262144) != 0 ? variationK0.inStock : false, ((-9) & 524288) != 0 ? variationK0.couponLessOffers : null, ((-9) & 1048576) != 0 ? variationK0.isStockLimited : false, ((-9) & 2097152) != 0 ? variationK0.shipmentId : null, ((-9) & 4194304) != 0 ? variationK0.shortDescription : null, ((-9) & 8388608) != 0 ? variationK0.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variationK0.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variationK0.isRxRequired : false, ((-9) & 67108864) != 0 ? variationK0.isKycRequired : false, ((-9) & 134217728) != 0 ? variationK0.rxTag : null, ((-9) & 268435456) != 0 ? variationK0.healthTag : null, ((-9) & 536870912) != 0 ? variationK0.defaultTag : null, ((-9) & 1073741824) != 0 ? variationK0.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variationK0.attributeTags : null, (131071 & 1) != 0 ? variationK0.isPrintItem : false, (131071 & 2) != 0 ? variationK0.printAttributes : null, (131071 & 4) != 0 ? variationK0.sla : null, (131071 & 8) != 0 ? variationK0.instamartProductRating : null, (131071 & 16) != 0 ? variationK0.isWishListed : false, (131071 & 32) != 0 ? variationK0.aiAttributeTags : null, (131071 & 64) != 0 ? variationK0.emiInfo : null, (131071 & 128) != 0 ? variationK0.offerPanels : null, (131071 & 256) != 0 ? variationK0.offerCallout : null, (131071 & 512) != 0 ? variationK0.stealDealInfo : null, (131071 & 1024) != 0 ? variationK0.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variationK0.obdCallOut : null, (131071 & 4096) != 0 ? variationK0.prebookInfo : null, (131071 & 8192) != 0 ? variationK0.quantityLeftText : null, (131071 & 16384) != 0 ? variationK0.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variationK0.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variationK0.styleAttributes : null), rVar.d1().getProductId(), false, 0, "RS_X_DEAL", null, rVar.d1().getParentProductId(), null, null, 214), 0, rVar.b, false, false, rVar.d1().getUniqueItemId(), true, false, null, 1828));
                                    }
                                }
                            }
                        }
                        rVar.F = true;
                    } else {
                        rVar.k1();
                    }
                }
                return Unit.f87273a;
            case 5:
                if (rVar.P0()) {
                    Triple tripleG = rVar.G(rVar.d1(), false, true);
                    boolean zBooleanValue = ((Boolean) tripleG.f87271a).booleanValue();
                    Variation variation3 = (Variation) tripleG.b;
                    if (zBooleanValue) {
                        rVar.U0(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE);
                        rVar.p1(rVar.f69426c.getData());
                    } else {
                        rVar.U0(EventType.CLICK_DEC);
                        if (variation3 != null) {
                            rVar.f69430g.o(new in.swiggy.android.imCart.operations.e(rVar.d1().getProductId(), variation3.getItemId(), 0, 8, variation3.getSpinId(), rVar.d1().getUniqueItemId()));
                        }
                    }
                }
                return Unit.f87273a;
            default:
                in.swiggy.android.listingkit.interfaces.k.v(rVar.f69431h, "deeplink", in.swiggy.android.instamart.deeplink.b.a(rVar.f69432i), null, 4);
                return Unit.f87273a;
        }
    }
}
