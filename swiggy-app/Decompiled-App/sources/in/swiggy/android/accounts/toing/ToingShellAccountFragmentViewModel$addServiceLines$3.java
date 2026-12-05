package in.swiggy.android.accounts.toing;

import in.swiggy.android.tejas.feature.edm.model.EdmRatingType;
import in.swiggy.android.tejas.oldapi.models.order.Order;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ToingShellAccountFragmentViewModel$addServiceLines$3 extends FunctionReferenceImpl implements kotlin.jvm.functions.c {
    @Override // kotlin.jvm.functions.c
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Order order = (Order) obj;
        order.getClass();
        ((i) this.receiver).k5(order, (EdmRatingType) obj2, (Integer) obj3);
        return Unit.f87273a;
    }
}
