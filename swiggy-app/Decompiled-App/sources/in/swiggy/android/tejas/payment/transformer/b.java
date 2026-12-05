package in.swiggy.android.tejas.payment.transformer;

import in.swiggy.android.tejas.payment.model.payment.models.PaymentMetaModel;
import in.swiggy.android.tejas.payment.model.payment.models.PaymentMethodModel;
import in.swiggy.android.tejas.payment.model.payment.response.PaymentMeta;
import in.swiggy.android.tejas.payment.model.payment.response.PaymentMethod;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class b implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c paymentMetaTransformer;

    public b(in.swiggy.android.tejas.commons.transformers.c cVar) {
        this.paymentMetaTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        PaymentMethod paymentMethod = (PaymentMethod) obj;
        paymentMethod.getClass();
        in.swiggy.android.tejas.payment.model.payment.models.a aVar = in.swiggy.android.tejas.payment.model.payment.models.a.INSTANCE;
        String mPaymentCode = paymentMethod.getMPaymentCode();
        String mName = paymentMethod.getMName();
        aVar.getClass();
        if (in.swiggy.android.tejas.payment.model.payment.models.a.a(mPaymentCode, mName).equals("none")) {
            return null;
        }
        String mName2 = paymentMethod.getMName();
        String strA = in.swiggy.android.tejas.payment.model.payment.models.a.a(paymentMethod.getMPaymentCode(), paymentMethod.getMName());
        String mDisplayName = paymentMethod.getMDisplayName();
        boolean mEnabled = paymentMethod.getMEnabled();
        boolean mCouponApplicable = paymentMethod.getMCouponApplicable();
        String mPaymentCode2 = paymentMethod.getMPaymentCode();
        PaymentMeta mPaymentMeta = paymentMethod.getMPaymentMeta();
        PaymentMetaModel paymentMetaModel = mPaymentMeta != null ? (PaymentMetaModel) this.paymentMetaTransformer.transform(mPaymentMeta) : null;
        double dA = paymentMethod.a();
        double dB = paymentMethod.b();
        Boolean splitPayEnabled = paymentMethod.getSplitPayEnabled();
        return new PaymentMethodModel(mName2, strA, mDisplayName, mEnabled, mCouponApplicable, mPaymentCode2, paymentMetaModel, dA, dB, splitPayEnabled != null ? splitPayEnabled.booleanValue() : false);
    }
}
