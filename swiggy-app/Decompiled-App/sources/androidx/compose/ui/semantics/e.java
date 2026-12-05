package androidx.compose.ui.semantics;

import androidx.compose.ui.node.x1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class e extends androidx.compose.ui.p implements x1 {
    public boolean o;
    public final boolean p;
    public Function1 q;

    public e(Function1 function1, boolean z, boolean z2) {
        this.o = z;
        this.p = z2;
        this.q = function1;
    }

    @Override // androidx.compose.ui.node.x1
    public final void I0(b0 b0Var) {
        this.q.invoke(b0Var);
    }

    @Override // androidx.compose.ui.node.x1
    public final boolean L0() {
        return this.o;
    }

    @Override // androidx.compose.ui.node.x1
    public final boolean y() {
        return this.p;
    }
}
