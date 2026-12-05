package in.swiggy.android.partialcart;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class PartialCartWebCoordinator$observe$3 extends FunctionReferenceImpl implements Function1<b0, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        b0 b0Var = (b0) obj;
        b0Var.getClass();
        y yVar = (y) this.receiver;
        z zVar = yVar.f61724e;
        if (zVar != null) {
            zVar.j(b0Var);
        } else {
            yVar.f61725f = b0Var;
        }
        return Unit.f87273a;
    }
}
