package in.swiggy.android.compose.screen.host;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final /* synthetic */ class MenuSearchUiKt$MenuSearchPage$2$4$1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        pb pbVar = (pb) this.receiver;
        kotlinx.coroutines.flow.q0 q0Var = pbVar.i2;
        String string = StringsKt.u0(((vf) q0Var.getValue()).b).toString();
        qf qfVar = ((vf) q0Var.getValue()).f35814f;
        if ((!Intrinsics.e(qfVar, nf.f35315a) || !Intrinsics.e(string, pbVar.Z2)) && (!Intrinsics.e(qfVar, pf.f35398a) || !Intrinsics.e(string, pbVar.a3))) {
            pbVar.s4(false);
        }
        return Unit.f87273a;
    }
}
