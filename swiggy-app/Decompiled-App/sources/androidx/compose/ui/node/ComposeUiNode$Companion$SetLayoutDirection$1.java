package androidx.compose.ui.node;

import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/g;", "Landroidx/compose/ui/unit/LayoutDirection;", "it", "", "invoke", "(Landroidx/compose/ui/node/g;Landroidx/compose/ui/unit/LayoutDirection;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class ComposeUiNode$Companion$SetLayoutDirection$1 extends Lambda implements Function2<g, LayoutDirection, Unit> {
    public static final ComposeUiNode$Companion$SetLayoutDirection$1 b = new ComposeUiNode$Companion$SetLayoutDirection$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LayoutDirection layoutDirection = (LayoutDirection) obj2;
        f0 f0Var = (f0) ((g) obj);
        if (f0Var.A != layoutDirection) {
            f0Var.A = layoutDirection;
            f0Var.E();
            f0 f0VarV = f0Var.v();
            if (f0VarV != null) {
                f0VarV.C();
            } else {
                o1 o1Var = f0Var.o;
                if (o1Var != null) {
                    ((androidx.compose.ui.platform.u) o1Var).invalidate();
                }
            }
            f0Var.D();
            for (androidx.compose.ui.p pVar = (androidx.compose.ui.p) f0Var.G.f7783g; pVar != null; pVar = pVar.f7915f) {
                pVar.H();
            }
        }
        return Unit.f87273a;
    }
}
