package androidx.compose.ui.platform;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: androidx.compose.ui.platform.ComposableSingletons$Wrapper_androidKt$lambda$-1759434350$1, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "invoke", "(Landroidx/compose/runtime/m;I)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
final class ComposableSingletons$Wrapper_androidKt$lambda$1759434350$1 extends Lambda implements Function2<androidx.compose.runtime.m, Integer, Unit> {
    public static final ComposableSingletons$Wrapper_androidKt$lambda$1759434350$1 b = new ComposableSingletons$Wrapper_androidKt$lambda$1759434350$1(2);

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.m mVar = (androidx.compose.runtime.m) obj;
        int iIntValue = ((Number) obj2).intValue();
        androidx.compose.runtime.i0 i0Var = (androidx.compose.runtime.i0) mVar;
        if (!i0Var.Z(iIntValue & 1, (iIntValue & 3) != 2)) {
            i0Var.c0();
        }
        return Unit.f87273a;
    }
}
