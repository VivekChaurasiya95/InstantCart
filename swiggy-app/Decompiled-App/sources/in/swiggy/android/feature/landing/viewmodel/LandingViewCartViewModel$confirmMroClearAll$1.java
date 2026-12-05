package in.swiggy.android.feature.landing.viewmodel;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingViewCartViewModel$confirmMroClearAll$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public LandingViewCartViewModel$confirmMroClearAll$1(k0 k0Var) {
        super(0, k0Var, k0.class, "clearAllMroCarts", "clearAllMroCarts()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        k0 k0Var = (k0) this.receiver;
        kotlinx.coroutines.n.w(k0Var.C1, null, null, new LandingViewCartViewModel$clearAllMroCarts$1(k0Var, null), 3);
        return Unit.f87273a;
    }
}
