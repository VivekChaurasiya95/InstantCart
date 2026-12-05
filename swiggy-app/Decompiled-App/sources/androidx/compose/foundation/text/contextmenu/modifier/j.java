package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.runtime.h1;
import androidx.compose.runtime.t;
import androidx.compose.runtime.w0;
import androidx.compose.runtime.w2;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.input.pointer.i0;
import androidx.compose.ui.node.g1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class j extends androidx.compose.ui.node.j implements androidx.compose.ui.node.h, androidx.compose.ui.node.p {
    public Function2 q;
    public final h1 r = t.o(null, w0.f6820c);

    public j(Function2 function2) {
        this.q = function2;
        h hVar = new h(this);
        androidx.compose.ui.input.pointer.j jVar = f0.f7520a;
        a1(new i0(null, null, hVar));
    }

    @Override // androidx.compose.ui.node.p
    public final void M0(g1 g1Var) {
        ((w2) this.r).setValue(g1Var);
    }
}
