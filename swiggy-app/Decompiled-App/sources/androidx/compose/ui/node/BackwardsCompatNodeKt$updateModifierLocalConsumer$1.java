package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/c;", "it", "", "invoke", "(Landroidx/compose/ui/node/c;)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class BackwardsCompatNodeKt$updateModifierLocalConsumer$1 extends Lambda implements Function1<c, Unit> {
    public static final BackwardsCompatNodeKt$updateModifierLocalConsumer$1 b = new BackwardsCompatNodeKt$updateModifierLocalConsumer$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        final c cVar = (c) obj;
        if (cVar.n) {
            cVar.p.clear();
            q1 snapshotObserver = k.k(cVar).getSnapshotObserver();
            Function1 function1 = d.f7788a;
            snapshotObserver.f7864a.d(new Function0<Unit>() { // from class: androidx.compose.ui.node.BackwardsCompatNode$updateModifierLocalConsumer$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    cVar.o.getClass();
                    throw new ClassCastException();
                }
            }, cVar, b);
        }
        return Unit.f87273a;
    }
}
