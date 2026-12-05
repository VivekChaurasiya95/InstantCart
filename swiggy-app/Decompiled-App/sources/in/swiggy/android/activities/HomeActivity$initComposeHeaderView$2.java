package in.swiggy.android.activities;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class HomeActivity$initComposeHeaderView$2 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    public HomeActivity$initComposeHeaderView$2(in.swiggy.android.mvvm.home.viewmodel.c0 c0Var) {
        super(2, c0Var, in.swiggy.android.mvvm.home.viewmodel.c0.class, "onGlobalPmmHeaderPositioned", "onGlobalPmmHeaderPositioned(II)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        kotlinx.coroutines.flow.q0 q0Var = ((in.swiggy.android.mvvm.home.viewmodel.c0) this.receiver).H;
        in.swiggy.android.mndutils.model.f fVar = new in.swiggy.android.mndutils.model.f(iIntValue, iIntValue2);
        q0Var.getClass();
        q0Var.l(null, fVar);
        return Unit.f87273a;
    }
}
