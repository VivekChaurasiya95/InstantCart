package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/g1;", "coordinator", "", "invoke", "(Landroidx/compose/ui/node/g1;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class NodeCoordinator$Companion$onCommitAffectingLayerParams$1 extends Lambda implements Function1<g1, Unit> {
    public static final NodeCoordinator$Companion$onCommitAffectingLayerParams$1 b = new NodeCoordinator$Companion$onCommitAffectingLayerParams$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws Throwable {
        g1 g1Var = (g1) obj;
        f0 f0Var = g1Var.p;
        try {
            if (g1Var.b0()) {
                g1Var.H1(true);
            }
            return Unit.f87273a;
        } catch (Throwable th) {
            f0Var.Z(th);
            throw null;
        }
    }
}
