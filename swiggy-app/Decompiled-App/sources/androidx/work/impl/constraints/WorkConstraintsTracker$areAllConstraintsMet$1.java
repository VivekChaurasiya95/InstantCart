package androidx.work.impl.constraints;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/work/impl/constraints/controllers/d;", "it", "", "invoke", "(Landroidx/work/impl/constraints/controllers/d;)Ljava/lang/CharSequence;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class WorkConstraintsTracker$areAllConstraintsMet$1 extends Lambda implements Function1<androidx.work.impl.constraints.controllers.d, CharSequence> {
    public static final WorkConstraintsTracker$areAllConstraintsMet$1 b = new WorkConstraintsTracker$areAllConstraintsMet$1(1);

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        androidx.work.impl.constraints.controllers.d dVar = (androidx.work.impl.constraints.controllers.d) obj;
        dVar.getClass();
        return dVar.getClass().getSimpleName();
    }
}
