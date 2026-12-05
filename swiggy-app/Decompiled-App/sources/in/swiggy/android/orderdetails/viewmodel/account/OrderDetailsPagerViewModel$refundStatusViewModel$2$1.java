package in.swiggy.android.orderdetails.viewmodel.account;

import in.swiggy.android.dash.orderdetails.viewmodels.a0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class OrderDetailsPagerViewModel$refundStatusViewModel$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        l lVar = (l) this.receiver;
        ((a0) lVar.K.getF87262a()).b.f(true);
        lVar.r4();
        lVar.b4().d(lVar.b4().t("order-details", "click-open-refund-box", lVar.F.mOrderId, 9999));
        return Unit.f87273a;
    }
}
