package androidx.compose.ui;

import androidx.compose.ui.layout.a1;
import androidx.compose.ui.layout.b1;
import androidx.compose.ui.layout.s1;
import androidx.compose.ui.layout.t1;
import androidx.compose.ui.layout.y0;
import kotlin.Unit;
import kotlin.collections.p0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
public final class y extends p implements androidx.compose.ui.node.w {
    public float o;

    @Override // androidx.compose.ui.node.w
    public final a1 i(b1 b1Var, y0 y0Var, long j2) {
        final t1 t1VarR = y0Var.R(j2);
        return b1Var.c0(t1VarR.f7711a, t1VarR.b, p0.c(), new Function1<s1, Unit>() { // from class: androidx.compose.ui.ZIndexNode$measure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ((s1) obj).f(t1VarR, 0, 0, this.o);
                return Unit.f87273a;
            }
        });
    }

    public final String toString() {
        return androidx.appcompat.widget.a1.k(new StringBuilder("ZIndexModifier(zIndex="), this.o, ')');
    }
}
