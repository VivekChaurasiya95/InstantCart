package in.swiggy.android.tejas.dinersone.feature.dineout.paybill.transformers.offers;

import com.swiggy.gandalf.widgets.v2.TextInfo;
import com.swiggy.gandalf.widgets.v2.TooltipInfo;
import com.swiggy.presentation.dinersone.v1.LogoCtx;
import com.swiggy.presentation.dinersone.v1.PayAtRestaurantOffers;
import com.swiggy.presentation.dinersone.v1.Timer;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers.OfferHeader;
import in.swiggy.android.tejas.commons.feature.dineout.paybill.model.offers.RestaurantOffer;
import in.swiggy.android.tejas.commons.listing.cta.model.ToolTipInfoEntity;
import in.swiggy.android.tejas.commons.model.TextInfoV2;
import in.swiggy.android.tejas.commons.transformers.c;
import in.swiggy.android.tejas.commons.transformers.g;
import in.swiggy.android.tejas.dinersone.feature.dineout.restaurant.transformers.LogoCtxTransformer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b0;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0001\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u0001¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0015R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0016¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/dinersone/feature/dineout/paybill/transformers/offers/PayBillRestaurantOffersTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "", "Lcom/swiggy/presentation/dinersone/v1/PayAtRestaurantOffers$Offer;", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/offers/RestaurantOffer;", "Lin/swiggy/android/tejas/commons/transformers/g;", "textInfoV2Transformer", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/LogoCtxTransformer;", "logoCtxTransformer", "Lcom/swiggy/presentation/dinersone/v1/Timer;", "Lin/swiggy/android/tejas/commons/feature/dineout/widgets/model/Timer;", "offerTimerTransformer", "Lcom/swiggy/gandalf/widgets/v2/TooltipInfo;", "Lin/swiggy/android/tejas/commons/listing/cta/model/ToolTipInfoEntity;", "tooltipInfoTransformer", "<init>", "(Lin/swiggy/android/tejas/commons/transformers/g;Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/LogoCtxTransformer;Lin/swiggy/android/tejas/commons/transformers/c;Lin/swiggy/android/tejas/commons/transformers/c;)V", "t", "transform", "(Ljava/util/List;)Ljava/util/List;", "Lin/swiggy/android/tejas/commons/transformers/g;", "Lin/swiggy/android/tejas/dinersone/feature/dineout/restaurant/transformers/LogoCtxTransformer;", "Lin/swiggy/android/tejas/commons/transformers/c;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class PayBillRestaurantOffersTransformer implements c {

    @NotNull
    private final LogoCtxTransformer logoCtxTransformer;

    @NotNull
    private final c offerTimerTransformer;

    @NotNull
    private final g textInfoV2Transformer;

    @NotNull
    private final c tooltipInfoTransformer;

    public PayBillRestaurantOffersTransformer(@NotNull g gVar, @NotNull LogoCtxTransformer logoCtxTransformer, @NotNull c cVar, @NotNull c cVar2) {
        gVar.getClass();
        logoCtxTransformer.getClass();
        cVar.getClass();
        cVar2.getClass();
        this.textInfoV2Transformer = gVar;
        this.logoCtxTransformer = logoCtxTransformer;
        this.offerTimerTransformer = cVar;
        this.tooltipInfoTransformer = cVar2;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    @NotNull
    public List<RestaurantOffer> transform(@NotNull List<PayAtRestaurantOffers.Offer> t) {
        TextInfo textInfo;
        TextInfo textInfo2;
        RestaurantOffer restaurantOffer;
        t.getClass();
        List<PayAtRestaurantOffers.Offer> list = t;
        ArrayList arrayList = new ArrayList(b0.q(list, 10));
        for (PayAtRestaurantOffers.Offer offer : list) {
            g gVar = this.textInfoV2Transformer;
            TextInfo text = offer.getText();
            if (text == null) {
                text = new TextInfo(null, null, null, false, null, null, null, 127, null);
            }
            TextInfoV2 textInfoV2Transform = gVar.transform(text);
            if (textInfoV2Transform == null) {
                restaurantOffer = null;
            } else {
                g gVar2 = this.textInfoV2Transformer;
                TextInfo subtext = offer.getSubtext();
                if (subtext == null) {
                    subtext = new TextInfo(null, null, null, false, null, null, null, 127, null);
                }
                TextInfoV2 textInfoV2Transform2 = gVar2.transform(subtext);
                LogoCtxTransformer logoCtxTransformer = this.logoCtxTransformer;
                LogoCtx logo_ctx = offer.getLogo_ctx();
                if (logo_ctx == null) {
                    logo_ctx = new LogoCtx(null, null, null, null, null, null, null, 127, null);
                }
                in.swiggy.android.tejas.commons.feature.dineout.widgets.model.LogoCtx logoCtxTransform = logoCtxTransformer.transform(logo_ctx);
                c cVar = this.offerTimerTransformer;
                Timer timer = offer.getTimer();
                if (timer == null) {
                    timer = new Timer(false, 0L, null, null, null, null, 63, null);
                }
                in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Timer timer2 = (in.swiggy.android.tejas.commons.feature.dineout.widgets.model.Timer) cVar.transform(timer);
                c cVar2 = this.tooltipInfoTransformer;
                TooltipInfo expiry_tool_tip = offer.getExpiry_tool_tip();
                if (expiry_tool_tip == null) {
                    expiry_tool_tip = new TooltipInfo(null, null, null, null, 0, 0, null, null, null, 511, null);
                }
                ToolTipInfoEntity toolTipInfoEntity = (ToolTipInfoEntity) cVar2.transform(expiry_tool_tip);
                List<String> offer_ids = offer.getOffer_ids();
                g gVar3 = this.textInfoV2Transformer;
                PayAtRestaurantOffers.Offer.Header header_ = offer.getHeader_();
                if (header_ == null || (textInfo = header_.getDefault()) == null) {
                    textInfo = new TextInfo(null, null, null, false, null, null, null, 127, null);
                }
                TextInfoV2 textInfoV2Transform3 = gVar3.transform(textInfo);
                g gVar4 = this.textInfoV2Transformer;
                PayAtRestaurantOffers.Offer.Header header_2 = offer.getHeader_();
                if (header_2 == null || (textInfo2 = header_2.getExpired()) == null) {
                    textInfo2 = new TextInfo(null, null, null, false, null, null, null, 127, null);
                }
                restaurantOffer = new RestaurantOffer(textInfoV2Transform, textInfoV2Transform2, logoCtxTransform, timer2, toolTipInfoEntity, offer_ids, new OfferHeader(textInfoV2Transform3, gVar4.transform(textInfo2)));
            }
            arrayList.add(restaurantOffer);
        }
        return CollectionsKt.S(arrayList);
    }
}
