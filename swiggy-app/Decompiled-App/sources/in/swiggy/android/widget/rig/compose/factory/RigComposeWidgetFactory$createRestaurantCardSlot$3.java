package in.swiggy.android.widget.rig.compose.factory;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class RigComposeWidgetFactory$createRestaurantCardSlot$3 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        b0 b0Var = (b0) this.receiver;
        if (!b0Var.B) {
            b0Var.B = true;
            io.reactivex.disposables.b bVar = b0Var.F;
            if (bVar != null) {
                bVar.dispose();
            }
            b0Var.F = null;
            io.reactivex.disposables.b bVar2 = b0Var.G;
            if (bVar2 != null) {
                bVar2.dispose();
            }
            b0Var.G = null;
            b0Var.v.e();
        }
        return Unit.f87273a;
    }
}
