package androidx.compose.foundation.text.handwriting;

import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.f;
import androidx.compose.ui.focus.u;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.input.pointer.i0;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.t1;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public final class d extends j implements t1, f, u {
    public Function0 q;
    public boolean r;
    public final i0 s;

    public d(Function0 function0) {
        this.q = function0;
        c cVar = new c(this);
        androidx.compose.ui.input.pointer.j jVar = f0.f7520a;
        i0 i0Var = new i0(null, null, cVar);
        a1(i0Var);
        this.s = i0Var;
    }

    @Override // androidx.compose.ui.focus.f
    public final void O(FocusStateImpl focusStateImpl) {
        this.r = focusStateImpl.isFocused();
    }

    @Override // androidx.compose.ui.node.t1
    public final long Z() {
        return b.f4740a.a(k.j(this).z);
    }

    @Override // androidx.compose.ui.node.t1
    public final void k0() {
        this.s.k0();
    }

    @Override // androidx.compose.ui.node.t1
    public final void x(androidx.compose.ui.input.pointer.j jVar, PointerEventPass pointerEventPass, long j2) {
        this.s.x(jVar, pointerEventPass, j2);
    }
}
