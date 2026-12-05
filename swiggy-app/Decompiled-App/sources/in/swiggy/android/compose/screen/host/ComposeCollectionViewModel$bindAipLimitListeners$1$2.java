package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ComposeCollectionViewModel$bindAipLimitListeners$1$2 extends FunctionReferenceImpl implements Function1<String, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = (String) obj;
        str.getClass();
        j1 j1Var = (j1) this.receiver;
        j1Var.getClass();
        if (!StringsKt.T(str)) {
            kotlinx.coroutines.flow.q0 q0Var = j1Var.c3;
            p0 p0Var = new p0(str, Integer.valueOf(in.swiggy.android.compose.landing.collection.a.ic_meal_limit_warning));
            q0Var.getClass();
            q0Var.l(null, p0Var);
        }
        return Unit.f87273a;
    }
}
