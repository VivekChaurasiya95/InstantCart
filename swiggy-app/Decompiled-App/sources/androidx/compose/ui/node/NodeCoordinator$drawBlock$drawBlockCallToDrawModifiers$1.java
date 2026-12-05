package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {2, 1, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
final class NodeCoordinator$drawBlock$drawBlockCallToDrawModifiers$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ g1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NodeCoordinator$drawBlock$drawBlockCallToDrawModifiers$1(g1 g1Var) {
        super(0);
        this.b = g1Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        g1 g1Var = this.b;
        androidx.compose.ui.graphics.y yVar = g1Var.K;
        yVar.getClass();
        g1Var.b1(yVar, g1Var.J);
        return Unit.f87273a;
    }
}
