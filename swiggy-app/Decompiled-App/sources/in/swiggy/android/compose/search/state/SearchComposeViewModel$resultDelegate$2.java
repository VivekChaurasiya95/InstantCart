package in.swiggy.android.compose.search.state;

import in.swiggy.android.compose.search.core.v0;
import in.swiggy.android.compose.search.result.a0;
import in.swiggy.android.compose.search.result.b0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchComposeViewModel$resultDelegate$2 extends FunctionReferenceImpl implements Function2<b0, a0, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        b0 b0Var = (b0) obj;
        a0 a0Var = (a0) obj2;
        b0Var.getClass();
        a0Var.getClass();
        ((l) this.receiver).x1.g(new v0(b0Var, a0Var));
        return Unit.f87273a;
    }
}
