package in.swiggy.android.compose.mrocart;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MroCartViewModel$confirmMroClearAll$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        x xVar = (x) this.receiver;
        kotlinx.coroutines.n.w(xVar.f33825j, null, null, new MroCartViewModel$clearAllMroCarts$1(xVar, null), 3);
        return Unit.f87273a;
    }
}
