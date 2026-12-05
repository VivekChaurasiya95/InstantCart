package in.swiggy.android.partialcart;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PartialCartWebCoordinator$delegate$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        y yVar = (y) this.receiver;
        b0 b0Var = yVar.f61725f;
        if (b0Var == null && (b0Var = (b0) yVar.b.invoke()) == null) {
            b0Var = new b0("loading", null, null);
        }
        yVar.f61725f = null;
        z zVar = yVar.f61724e;
        if (zVar != null) {
            zVar.j(b0Var);
        }
        return Unit.f87273a;
    }
}
