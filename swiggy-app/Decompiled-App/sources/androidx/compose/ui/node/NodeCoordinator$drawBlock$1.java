package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/compose/ui/graphics/y;", "canvas", "Landroidx/compose/ui/graphics/layer/b;", "parentLayer", "", "invoke", "(Landroidx/compose/ui/graphics/y;Landroidx/compose/ui/graphics/layer/b;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class NodeCoordinator$drawBlock$1 extends Lambda implements Function2<androidx.compose.ui.graphics.y, androidx.compose.ui.graphics.layer.b, Unit> {
    public final /* synthetic */ g1 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function0 f7747c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NodeCoordinator$drawBlock$1(g1 g1Var, Function0 function0) {
        super(2);
        this.b = g1Var;
        this.f7747c = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.ui.graphics.y yVar = (androidx.compose.ui.graphics.y) obj;
        androidx.compose.ui.graphics.layer.b bVar = (androidx.compose.ui.graphics.layer.b) obj2;
        g1 g1Var = this.b;
        f0 f0Var = g1Var.p;
        if (f0Var.I()) {
            g1Var.K = yVar;
            g1Var.J = bVar;
            q1 snapshotObserver = i0.a(f0Var).getSnapshotObserver();
            Function1 function1 = g1.Q;
            snapshotObserver.f7864a.d(this.f7747c, g1Var, NodeCoordinator$Companion$onCommitAffectingLayer$1.b);
            g1Var.N = false;
        } else {
            g1Var.N = true;
        }
        return Unit.f87273a;
    }
}
