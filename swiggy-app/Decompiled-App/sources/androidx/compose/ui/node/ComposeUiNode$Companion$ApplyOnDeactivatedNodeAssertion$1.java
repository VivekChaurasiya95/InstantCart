package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/node/g;", "", "invoke", "(Landroidx/compose/ui/node/g;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class ComposeUiNode$Companion$ApplyOnDeactivatedNodeAssertion$1 extends Lambda implements Function1<g, Unit> {
    public static final ComposeUiNode$Companion$ApplyOnDeactivatedNodeAssertion$1 b = new ComposeUiNode$Companion$ApplyOnDeactivatedNodeAssertion$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        g gVar = (g) obj;
        f0 f0Var = gVar instanceof f0 ? (f0) gVar : null;
        if (f0Var != null && f0Var.R) {
            androidx.compose.ui.internal.a.c("Apply is called on deactivated node " + gVar);
        }
        return Unit.f87273a;
    }
}
