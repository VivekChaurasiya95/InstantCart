package in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers;

import com.swiggy.presentation.dinersone.v1.LogoCtx;
import com.swiggy.presentation.dinersone.v1.OfferInfoV3;
import com.swiggy.presentation.dinersone.v1.OfferPresentationV2;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferInfoV3;
import in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LocalOfferPresentationV2;
import in.swiggy.android.tejas.commons.transformers.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B1\b\u0007\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0001\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00032\u0006\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000fR \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000f¨\u0006\u0010"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/OfferInfoV3Transformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "Lcom/swiggy/presentation/dinersone/v1/OfferInfoV3;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferInfoV3;", "Lcom/swiggy/presentation/dinersone/v1/LogoCtx;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LogoCtx;", "logoCtxTransformer", "Lcom/swiggy/presentation/dinersone/v1/OfferPresentationV2;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferPresentationV2;", "offerPresentationV2Transformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Lcom/swiggy/presentation/dinersone/v1/OfferInfoV3;)Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/LocalOfferInfoV3;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class OfferInfoV3Transformer implements c {

    @NotNull
    private final c logoCtxTransformer;

    @NotNull
    private final c offerPresentationV2Transformer;

    public OfferInfoV3Transformer(@NotNull c cVar, @NotNull c cVar2) {
        cVar.getClass();
        cVar2.getClass();
        this.logoCtxTransformer = cVar;
        this.offerPresentationV2Transformer = cVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public LocalOfferInfoV3 transform(@NotNull OfferInfoV3 t) {
        t.getClass();
        if (Intrinsics.e(t, new OfferInfoV3(0 == true ? 1 : 0, null, null, null, null, 31, null))) {
            return null;
        }
        c cVar = this.logoCtxTransformer;
        LogoCtx offer_logo = t.getOffer_logo();
        if (offer_logo == null) {
            offer_logo = new LogoCtx(null, null, null, null, null, null, null, 127, null);
        }
        in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx offerLogo = (in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx) cVar.transform(offer_logo);
        c cVar2 = this.offerPresentationV2Transformer;
        OfferPresentationV2 vendor_offer = t.getVendor_offer();
        if (vendor_offer == null) {
            vendor_offer = new OfferPresentationV2(null, null, null, null, null, null, null, 127, null);
        }
        LocalOfferPresentationV2 localOfferPresentationV2 = (LocalOfferPresentationV2) cVar2.transform(vendor_offer);
        if (localOfferPresentationV2 != null) {
            in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx offerLogo2 = localOfferPresentationV2.getOfferLogo();
            String logo = offerLogo2 != null ? offerLogo2.getLogo() : null;
            if (logo != null && logo.length() != 0) {
                offerLogo = localOfferPresentationV2.getOfferLogo();
            }
            localOfferPresentationV2.setOfferLogo(offerLogo);
        }
        c cVar3 = this.offerPresentationV2Transformer;
        OfferPresentationV2 coupon_offer = t.getCoupon_offer();
        if (coupon_offer == null) {
            coupon_offer = new OfferPresentationV2(null, null, null, null, null, null, null, 127, null);
        }
        LocalOfferPresentationV2 localOfferPresentationV3 = (LocalOfferPresentationV2) cVar3.transform(coupon_offer);
        c cVar4 = this.offerPresentationV2Transformer;
        OfferPresentationV2 payment_offer = t.getPayment_offer();
        if (payment_offer == null) {
            payment_offer = new OfferPresentationV2(null, null, null, null, null, null, null, 127, null);
        }
        return new LocalOfferInfoV3(localOfferPresentationV2, localOfferPresentationV3, (LocalOfferPresentationV2) cVar4.transform(payment_offer));
    }
}
