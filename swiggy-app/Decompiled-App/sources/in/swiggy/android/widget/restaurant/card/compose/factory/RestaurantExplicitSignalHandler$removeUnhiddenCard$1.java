package in.swiggy.android.widget.restaurant.card.compose.factory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RestaurantExplicitSignalHandler$removeUnhiddenCard$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        r rVar = (r) this.receiver;
        if (((Boolean) rVar.f76914h.invoke()).booleanValue()) {
            r.d(rVar, true, new p(rVar, 1), new p(rVar, 2));
        }
        return Unit.f87273a;
    }
}
