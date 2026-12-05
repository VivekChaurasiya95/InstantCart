package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class ComposeCollectionViewModel$factoryParamsFor$1 extends FunctionReferenceImpl implements Function1<in.swiggy.android.widget.compose.kit.i, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        in.swiggy.android.widget.compose.kit.i iVar = (in.swiggy.android.widget.compose.kit.i) obj;
        iVar.getClass();
        j1 j1Var = (j1) this.receiver;
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.p) {
            j1Var.c1.a(((in.swiggy.android.widget.dish.compose.kit.p) iVar).f70936a);
        }
        if (iVar instanceof in.swiggy.android.widget.meals.compose.kit.a) {
            j1Var.g1.a(((in.swiggy.android.widget.meals.compose.kit.a) iVar).f74882a);
        }
        if (iVar instanceof in.swiggy.android.widget.meals.compose.kit.c) {
            j1Var.W1.a(iVar);
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.n0) {
            j1Var.x1.a(iVar);
        }
        if (iVar instanceof in.swiggy.android.widget.dish.compose.kit.q0) {
            j1Var.A1.a(iVar);
        } else {
            j1Var.getClass();
        }
        return Unit.f87273a;
    }
}
