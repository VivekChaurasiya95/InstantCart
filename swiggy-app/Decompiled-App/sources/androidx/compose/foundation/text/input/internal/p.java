package androidx.compose.foundation.text.input.internal;

import androidx.compose.foundation.text.i1;
import androidx.compose.foundation.text.selection.p0;
import androidx.compose.runtime.h1;
import androidx.compose.runtime.w2;
import androidx.compose.ui.node.g1;

/* JADX INFO: loaded from: classes.dex */
public final class p extends androidx.compose.ui.p implements androidx.compose.ui.node.h, androidx.compose.ui.node.p, androidx.compose.ui.node.i {
    public b o;
    public i1 p;
    public p0 q;
    public final h1 r = androidx.compose.runtime.t.p(null);

    public p(b bVar, i1 i1Var, p0 p0Var) {
        this.o = bVar;
        this.p = i1Var;
        this.q = p0Var;
    }

    @Override // androidx.compose.ui.node.p
    public final void M0(g1 g1Var) {
        ((w2) this.r).setValue(g1Var);
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        b bVar = this.o;
        if (bVar.f4791a != null) {
            androidx.compose.foundation.internal.a.c("Expected textInputModifierNode to be null");
        }
        bVar.f4791a = this;
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        this.o.k(this);
    }
}
