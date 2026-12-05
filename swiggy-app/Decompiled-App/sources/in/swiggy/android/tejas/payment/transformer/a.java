package in.swiggy.android.tejas.payment.transformer;

import in.swiggy.android.tejas.payment.model.payment.models.CardData;
import in.swiggy.android.tejas.payment.model.payment.models.PaymentMetaModel;
import in.swiggy.android.tejas.payment.model.payment.response.PaymentMeta;

/* JADX INFO: loaded from: classes.dex */
public final class a implements in.swiggy.android.tejas.commons.transformers.c {
    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PaymentMeta paymentMeta = (PaymentMeta) obj;
        paymentMeta.getClass();
        PaymentMetaModel paymentMetaModel = new PaymentMetaModel(paymentMeta.getMCode(), new CardData(paymentMeta.getMCardToken(), paymentMeta.getMCardReference(), paymentMeta.getMCardNumber(), paymentMeta.getMCardISIN(), paymentMeta.getMCardExpiryYear(), paymentMeta.getMCardExpiryMonth(), paymentMeta.getMCardType(), paymentMeta.getMCardBrand(), paymentMeta.getMCardIssuer(), paymentMeta.getMNameOnCard(), Boolean.valueOf(paymentMeta.getMIsCVVMandatory()), paymentMeta.getCardBalance(), Boolean.valueOf(paymentMeta.getIsFoodCard()), paymentMeta.getMCardFingerPrint(), paymentMeta.getMNickName(), paymentMeta.getIsSecured(), paymentMeta.getTokenizeSupport()));
        paymentMetaModel.g(paymentMeta.getMIconUrl());
        paymentMetaModel.i(paymentMeta.getMPromoMessage());
        paymentMetaModel.d(paymentMeta.getInfoText());
        paymentMetaModel.f(paymentMeta.getMDisableMessage());
        paymentMetaModel.e(paymentMeta.getMCodAssuredMessage());
        paymentMetaModel.h(paymentMeta.getMPopupMessage());
        paymentMetaModel.n(paymentMeta.getPaymentDate());
        paymentMetaModel.c(paymentMeta.getMDefaultLogos());
        paymentMetaModel.b(paymentMeta.getCtaMsg());
        paymentMetaModel.a(paymentMeta.getBannerMessage());
        paymentMetaModel.l(paymentMeta.getOptInMessage());
        paymentMetaModel.m(paymentMeta.getOptOutMessage());
        paymentMetaModel.k(paymentMeta.getNonEligibleBins());
        paymentMetaModel.j(paymentMeta.getNonEligibilityReason());
        return paymentMetaModel;
    }
}
