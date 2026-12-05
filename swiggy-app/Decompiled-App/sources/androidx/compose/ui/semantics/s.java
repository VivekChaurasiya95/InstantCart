package androidx.compose.ui.semantics;

import androidx.compose.ui.node.x1;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class s extends androidx.compose.ui.p implements x1 {
    public final /* synthetic */ Function1 o;

    public s(Function1 function1) {
        this.o = function1;
    }

    @Override // androidx.compose.ui.node.x1
    public final void I0(b0 b0Var) {
        this.o.invoke(b0Var);
    }
}
