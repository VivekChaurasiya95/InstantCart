package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import com.swiggy.presentation.food.v2.StackedWidgetLogoCtx;
import com.swiggy.presentation.food.v2.StackedWidgetOfferInfoV3;
import com.swiggy.presentation.food.v2.StackedWidgetOfferPresentationV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferInfoV3;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferPresentationV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/StackedWidgetOfferInfoV3Transformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/food/v2/StackedWidgetOfferInfoV3;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferInfoV3;", "Lcom/swiggy/presentation/food/v2/StackedWidgetLogoCtx;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "logoCtxTransformer", "Lcom/swiggy/presentation/food/v2/StackedWidgetOfferPresentationV2;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferPresentationV2;", "offerPresentationV2Transformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/food/v2/StackedWidgetOfferInfoV3;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferInfoV3;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class StackedWidgetOfferInfoV3Transformer implements c {

    @NotNull
    private final c logoCtxTransformer;

    @NotNull
    private final c offerPresentationV2Transformer;

    public StackedWidgetOfferInfoV3Transformer(@NotNull c cVar, @NotNull c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.logoCtxTransformer = cVar;
        this.offerPresentationV2Transformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public LocalOfferInfoV3 transform(@NotNull StackedWidgetOfferInfoV3 t) {
        t.getClass();
        if (Intrinsics.e(t, new StackedWidgetOfferInfoV3(null, null, null, null, null, 31, null))) {
            return null;
        }
        c cVar = this.logoCtxTransformer;
        StackedWidgetLogoCtx offer_logo = t.getOffer_logo();
        if (offer_logo == null) {
            offer_logo = new StackedWidgetLogoCtx(null, null, null, null, 15, null);
        }
        LogoCtx logoCtx = (LogoCtx) cVar.transform(offer_logo);
        c cVar2 = this.offerPresentationV2Transformer;
        StackedWidgetOfferPresentationV2 vendor_offer = t.getVendor_offer();
        if (vendor_offer == null) {
            vendor_offer = new StackedWidgetOfferPresentationV2(null, null, null, null, null, null, null, 127, null);
        }
        LocalOfferPresentationV2 localOfferPresentationV2 = (LocalOfferPresentationV2) cVar2.transform(vendor_offer);
        if (localOfferPresentationV2 != null) {
            localOfferPresentationV2.setOfferLogo(logoCtx);
        }
        c cVar3 = this.offerPresentationV2Transformer;
        StackedWidgetOfferPresentationV2 coupon_offer = t.getCoupon_offer();
        if (coupon_offer == null) {
            coupon_offer = new StackedWidgetOfferPresentationV2(null, null, null, null, null, null, null, 127, null);
        }
        LocalOfferPresentationV2 localOfferPresentationV3 = (LocalOfferPresentationV2) cVar3.transform(coupon_offer);
        c cVar4 = this.offerPresentationV2Transformer;
        StackedWidgetOfferPresentationV2 payment_offer = t.getPayment_offer();
        if (payment_offer == null) {
            payment_offer = new StackedWidgetOfferPresentationV2(null, null, null, null, null, null, null, 127, null);
        }
        return new LocalOfferInfoV3(localOfferPresentationV2, localOfferPresentationV3, (LocalOfferPresentationV2) cVar4.transform(payment_offer));
    }
}
