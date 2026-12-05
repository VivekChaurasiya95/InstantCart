package androidx.compose.ui.draw;

import androidx.compose.ui.node.h0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class e extends androidx.compose.ui.p implements androidx.compose.ui.node.o {
    public Function1 o;

    @Override // androidx.compose.ui.node.o
    public final void c(h0 h0Var) {
        this.o.invoke(h0Var);
        h0Var.a();
    }
}
