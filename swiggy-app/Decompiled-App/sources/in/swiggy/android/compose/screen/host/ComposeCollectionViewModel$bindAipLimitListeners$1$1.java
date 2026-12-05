package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ComposeCollectionViewModel$bindAipLimitListeners$1$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        j1 j1Var = (j1) this.receiver;
        String strD = j1Var.q.d(in.swiggy.android.compose.landing.collection.c.aip_max_restaurant_limit_message, Integer.valueOf(iIntValue));
        kotlinx.coroutines.flow.q0 q0Var = j1Var.c3;
        p0 p0Var = new p0(strD, Integer.valueOf(in.swiggy.android.compose.landing.collection.a.ic_meal_limit_warning));
        q0Var.getClass();
        q0Var.l(null, p0Var);
        return Unit.f87273a;
    }
}
