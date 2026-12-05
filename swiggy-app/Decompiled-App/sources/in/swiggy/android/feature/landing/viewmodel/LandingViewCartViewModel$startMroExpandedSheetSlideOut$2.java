package in.swiggy.android.feature.landing.viewmodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class LandingViewCartViewModel$startMroExpandedSheetSlideOut$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public LandingViewCartViewModel$startMroExpandedSheetSlideOut$2(k0 k0Var) {
        super(0, k0Var, k0.class, "completeMroExpandedSheetSlideOut", "completeMroExpandedSheetSlideOut()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        k0 k0Var = (k0) this.receiver;
        k0Var.Z = false;
        k0Var.L.f(false);
        k0Var.Y = false;
        k0Var.V((List) k0Var.T.getValue(), false);
        k0Var.i0();
        k0.I(k0Var, false, null, 3);
        return Unit.f87273a;
    }
}
