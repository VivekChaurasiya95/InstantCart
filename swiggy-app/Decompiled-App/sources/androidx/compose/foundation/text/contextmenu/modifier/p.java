package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.foundation.text.a0;
import androidx.compose.runtime.t;
import androidx.compose.ui.layout.c0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class p extends androidx.compose.ui.node.j implements androidx.compose.ui.node.h, androidx.compose.foundation.text.contextmenu.provider.e {
    public q q;
    public Function1 r;
    public Function1 s;
    public a0 t;
    public u1 u;
    public final androidx.compose.runtime.a0 v = t.h(new androidx.compose.foundation.relocation.b(this, 4));
    public androidx.compose.ui.geometry.c w = androidx.compose.ui.geometry.c.f6992e;

    public p(q qVar, Function1 function1, Function1 function2, a0 a0Var) {
        this.q = qVar;
        this.r = function1;
        this.s = function2;
        this.t = a0Var;
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.e
    public final androidx.compose.ui.geometry.c D0(c0 c0Var) {
        if (!this.n) {
            return this.w;
        }
        androidx.compose.ui.geometry.c cVar = (androidx.compose.ui.geometry.c) this.t.invoke(c0Var);
        if (cVar == null) {
            return this.w;
        }
        this.w = cVar;
        return cVar;
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.e
    public final androidx.compose.foundation.text.contextmenu.data.c G() {
        return (androidx.compose.foundation.text.contextmenu.data.c) this.v.getValue();
    }

    @Override // androidx.compose.foundation.text.contextmenu.provider.e
    public final long J0(c0 c0Var) {
        return D0(c0Var).d();
    }

    @Override // androidx.compose.ui.p
    public final void S0() {
        q qVar = this.q;
        qVar.b = ToolbarHandlerState.Attached;
        qVar.f4669a = this;
    }

    @Override // androidx.compose.ui.p
    public final void T0() {
        q qVar = this.q;
        qVar.b = ToolbarHandlerState.Detached;
        qVar.f4669a = null;
    }
}
