package app.rive.core;

import androidx.compose.runtime.i0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.m;
import androidx.compose.runtime.y1;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a%\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"", "", "", "trackMap", "", "RebuggerWrapper", "(Ljava/util/Map;Landroidx/compose/runtime/m;I)V", "kotlin_release"}, k = 2, mv = {1, 9, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class RebuggerWrapperKt {
    public static final void RebuggerWrapper(@NotNull final Map<String, ? extends Object> map, m mVar, final int i2) {
        map.getClass();
        i0 i0Var = (i0) mVar;
        i0Var.l0(-1289810294);
        if ((i2 & 1) == 0 && i0Var.I()) {
            i0Var.c0();
        }
        y1 y1VarW = i0Var.w();
        if (y1VarW != null) {
            y1VarW.f6839d = new Function2<m, Integer, Unit>() { // from class: app.rive.core.RebuggerWrapperKt.RebuggerWrapper.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke((m) obj, ((Number) obj2).intValue());
                    return Unit.f87273a;
                }

                public final void invoke(m mVar2, int i3) {
                    RebuggerWrapperKt.RebuggerWrapper(map, mVar2, j.t(i2 | 1));
                }
            };
        }
    }
}
