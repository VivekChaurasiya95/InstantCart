package in.swiggy.android.tejas.payment.transformer;

import in.swiggy.android.tejas.payment.model.payment.models.PaymentMethodModel;
import in.swiggy.android.tejas.payment.model.payment.response.PaymentMethod;
import in.swiggy.android.tejas.payment.model.placeorder.PaymentBottomSheetDataModel;
import in.swiggy.android.tejas.payment.model.placeorder.d;
import in.swiggy.android.tejas.payment.model.placeorder.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class c implements in.swiggy.android.tejas.commons.transformers.c {

    @NotNull
    private final in.swiggy.android.tejas.commons.transformers.c paymentMethodTransformer;

    public c(in.swiggy.android.tejas.commons.transformers.c cVar) {
        cVar.getClass();
        this.paymentMethodTransformer = cVar;
    }

    @Override // in.swiggy.android.tejas.commons.transformers.c
    public final Object transform(Object obj) {
        List paymentMethods;
        d dVar = (d) obj;
        dVar.getClass();
        ArrayList arrayList = new ArrayList();
        in.swiggy.android.tejas.payment.model.placeorder.c paymentFallBack = dVar.getPaymentFallBack();
        if (paymentFallBack != null && (paymentMethods = paymentFallBack.getPaymentMethods()) != null) {
            Iterator it = paymentMethods.iterator();
            while (it.hasNext()) {
                PaymentMethodModel paymentMethodModel = (PaymentMethodModel) this.paymentMethodTransformer.transform((PaymentMethod) it.next());
                if (paymentMethodModel != null) {
                    arrayList.add(paymentMethodModel);
                }
            }
        }
        in.swiggy.android.tejas.payment.model.placeorder.c paymentFallBack2 = dVar.getPaymentFallBack();
        return new e(paymentFallBack2 != null ? new PaymentBottomSheetDataModel(paymentFallBack2.getTitle(), paymentFallBack2.getMessage(), paymentFallBack2.getIcon(), arrayList, paymentFallBack2.getPaymentAmountWithSplitpay(), paymentFallBack2.getPaymentAmountWithSplitpayWithoutDiscount(), paymentFallBack2.getSwiggyPayEligibleBalance(), paymentFallBack2.getSplitPay()) : null, dVar.getOrderFallback(), dVar.getOrder(), dVar.getDashOrders(), dVar.getInvalidCouponResponseData(), dVar.getInventoryInsufficientResponseData(), dVar.getRetryDelayTime(), dVar.getRetryCount());
    }
}
