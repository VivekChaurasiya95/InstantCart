package in.swiggy.android.fragments.quickoverlay;

import com.google.mlkit.vision.barcode.common.Barcode;
import com.newrelic.agent.android.logging.MessageValidator;
import com.newrelic.agent.android.util.Streams;
import in.swiggy.android.imCart.quantity.ItemType;
import in.swiggy.android.instamart_base.product.InstamartProduct;
import in.swiggy.android.instamart_base.product.Variation;
import in.swiggy.android.listingkit.model.im.EventType;
import in.swiggy.android.tejas.commons.instamart.analytics.IMProductWithAnalytics;
import in.swiggy.android.tejas.commons.listing.analytics.model.AnalyticsData;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class l implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51486a = 1;
    public final /* synthetic */ v b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InstamartProduct f51487c;

    public /* synthetic */ l(v vVar, InstamartProduct instamartProduct) {
        this.b = vVar;
        this.f51487c = instamartProduct;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        AnalyticsData analyticsData;
        int i2 = this.f51486a;
        String screenName = null;
        InstamartProduct instamartProduct = this.f51487c;
        v vVar = this.b;
        switch (i2) {
            case 0:
                Variation variation = (Variation) CollectionsKt.firstOrNull(instamartProduct.getVariations());
                if (vVar.l4().X2(instamartProduct)) {
                    vVar.K5(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, null);
                    IMProductWithAnalytics iMProductWithAnalytics = vVar.e1;
                    if (iMProductWithAnalytics != null) {
                        vVar.b6(iMProductWithAnalytics);
                    }
                } else {
                    if (vVar.l4().A3(instamartProduct.getProductId(), ItemType.SPIN_COLLECTION_ITEM) == 0) {
                        vVar.K5(EventType.CLICK_ADD, variation != null ? variation.getStoreId() : null);
                    } else {
                        vVar.K5(EventType.CLICK_INCR, variation != null ? variation.getStoreId() : null);
                    }
                    if (variation != null) {
                        in.swiggy.android.imCart.listeners.k kVarL4 = vVar.l4();
                        String productId = instamartProduct.getProductId();
                        in.swiggy.android.imCart.data.l lVarF = in.swiggy.android.imCart.utils.a.f(variation.copy(((-9) & 1) != 0 ? variation.itemId : null, ((-9) & 2) != 0 ? variation.spinId : null, ((-9) & 4) != 0 ? variation.storeId : null, ((-9) & 8) != 0 ? variation.name : instamartProduct.getDisplayName(), ((-9) & 16) != 0 ? variation.quantityPrimaryDescription : null, ((-9) & 32) != 0 ? variation.quantitySecondaryDescription : null, ((-9) & 64) != 0 ? variation.subCategoryType : null, ((-9) & 128) != 0 ? variation.brandName : null, ((-9) & 256) != 0 ? variation.images : null, ((-9) & 512) != 0 ? variation.mediaItems : null, ((-9) & 1024) != 0 ? variation.isListingVariant : false, ((-9) & Barcode.FORMAT_PDF417) != 0 ? variation.isSuperSaver : false, ((-9) & 4096) != 0 ? variation.price : null, ((-9) & 8192) != 0 ? variation.category : null, ((-9) & 16384) != 0 ? variation.dimension : null, ((-9) & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.slotInfo : null, ((-9) & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.cartConstraintsInfo : null, ((-9) & 131072) != 0 ? variation.weightInfo : null, ((-9) & 262144) != 0 ? variation.inStock : false, ((-9) & 524288) != 0 ? variation.couponLessOffers : null, ((-9) & 1048576) != 0 ? variation.isStockLimited : false, ((-9) & 2097152) != 0 ? variation.shipmentId : null, ((-9) & 4194304) != 0 ? variation.shortDescription : null, ((-9) & 8388608) != 0 ? variation.shipmentIdV2 : null, ((-9) & 16777216) != 0 ? variation.externalPharmacyItem : false, ((-9) & 33554432) != 0 ? variation.isRxRequired : false, ((-9) & 67108864) != 0 ? variation.isKycRequired : false, ((-9) & 134217728) != 0 ? variation.rxTag : null, ((-9) & 268435456) != 0 ? variation.healthTag : null, ((-9) & 536870912) != 0 ? variation.defaultTag : null, ((-9) & 1073741824) != 0 ? variation.vegClassifier : null, ((-9) & Integer.MIN_VALUE) != 0 ? variation.attributeTags : null, (131071 & 1) != 0 ? variation.isPrintItem : false, (131071 & 2) != 0 ? variation.printAttributes : null, (131071 & 4) != 0 ? variation.sla : null, (131071 & 8) != 0 ? variation.instamartProductRating : null, (131071 & 16) != 0 ? variation.isWishListed : false, (131071 & 32) != 0 ? variation.aiAttributeTags : null, (131071 & 64) != 0 ? variation.emiInfo : null, (131071 & 128) != 0 ? variation.offerPanels : null, (131071 & 256) != 0 ? variation.offerCallout : null, (131071 & 512) != 0 ? variation.stealDealInfo : null, (131071 & 1024) != 0 ? variation.superCategory : null, (131071 & Barcode.FORMAT_PDF417) != 0 ? variation.obdCallOut : null, (131071 & 4096) != 0 ? variation.prebookInfo : null, (131071 & 8192) != 0 ? variation.quantityLeftText : null, (131071 & 16384) != 0 ? variation.isSwitchItem : false, (131071 & MessageValidator.MAX_MESSAGE_LEN) != 0 ? variation.switchStyleAttributes : null, (131071 & Streams.DEFAULT_BUFFER_SIZE) != 0 ? variation.styleAttributes : null), instamartProduct.getProductId(), false, 0, null, null, instamartProduct.getParentProductId(), null, null, 222);
                        IMProductWithAnalytics iMProductWithAnalytics2 = vVar.e1;
                        if (iMProductWithAnalytics2 != null && (analyticsData = iMProductWithAnalytics2.getAnalyticsData()) != null) {
                            screenName = analyticsData.getScreenName();
                        }
                        kVarL4.o(new in.swiggy.android.imCart.operations.f(productId, lVarF, 0, screenName, true, false, null, true, false, null, 1892));
                    }
                }
                break;
            default:
                Triple tripleG = vVar.l4().G(instamartProduct, false, false);
                boolean zBooleanValue = ((Boolean) tripleG.f87271a).booleanValue();
                Variation variation2 = (Variation) tripleG.b;
                String str = (String) tripleG.f87272c;
                if (zBooleanValue) {
                    vVar.K5(EventType.CLICK_ITEM_ADD_CUSTOMIZABLE, null);
                    IMProductWithAnalytics iMProductWithAnalytics3 = vVar.e1;
                    if (iMProductWithAnalytics3 != null) {
                        vVar.b6(iMProductWithAnalytics3);
                    }
                } else {
                    vVar.K5(EventType.CLICK_DEC, str);
                    if (variation2 != null) {
                        vVar.l4().o(new in.swiggy.android.imCart.operations.e(instamartProduct.getProductId(), variation2.getItemId(), 0, 24, variation2.getSpinId(), null));
                    }
                }
                break;
        }
        return Unit.f87273a;
    }

    public /* synthetic */ l(InstamartProduct instamartProduct, v vVar) {
        this.f51487c = instamartProduct;
        this.b = vVar;
    }
}
