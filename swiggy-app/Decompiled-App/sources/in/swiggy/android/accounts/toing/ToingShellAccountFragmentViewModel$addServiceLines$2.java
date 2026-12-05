package in.swiggy.android.accounts.toing;

import in.swiggy.android.tejas.oldapi.models.order.Order;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ToingShellAccountFragmentViewModel$addServiceLines$2 extends FunctionReferenceImpl implements Function2<Order, Integer, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Order order = (Order) obj;
        int iIntValue = ((Number) obj2).intValue();
        order.getClass();
        ((i) this.receiver).l5(order, iIntValue);
        return Unit.f87273a;
    }
}
