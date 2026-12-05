package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/k1;", "it", "", "invoke", "(Landroidx/compose/ui/node/k1;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class ObserverNodeOwnerScope$Companion$OnObserveReadsChanged$1 extends Lambda implements Function1<k1, Unit> {
    public static final ObserverNodeOwnerScope$Companion$OnObserveReadsChanged$1 b = new ObserverNodeOwnerScope$Companion$OnObserveReadsChanged$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        k1 k1Var = (k1) obj;
        if (k1Var.b0()) {
            k1Var.f7832a.Q();
        }
        return Unit.f87273a;
    }
}
