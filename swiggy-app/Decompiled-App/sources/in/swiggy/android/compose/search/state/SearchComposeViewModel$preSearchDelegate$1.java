package in.swiggy.android.compose.search.state;

import in.swiggy.android.compose.search.core.f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.q0;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class SearchComposeViewModel$preSearchDelegate$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.compose.search.core.f, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.compose.search.core.f fVar = (in.swiggy.android.compose.search.core.f) obj;
        fVar.getClass();
        q0 q0Var = ((l) this.receiver).Z;
        q0Var.l(null, f1.a((f1) q0Var.getValue(), null, null, false, null, fVar, null, null, null, null, 0L, null, null, false, 32751));
        return Unit.f87273a;
    }
}
