package androidx.compose.ui.input.pointer;

import androidx.compose.ui.platform.i1;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends d {
    @Override // androidx.compose.ui.input.pointer.d
    public final void b1(n nVar) {
        o oVar = (o) androidx.compose.ui.node.c0.a(this, i1.v);
        if (oVar != null) {
            ((androidx.compose.ui.platform.r) oVar).f8125a = nVar;
        }
    }

    @Override // androidx.compose.ui.input.pointer.d
    public final boolean d1(int i2) {
        return a0.b(i2, 3) || a0.b(i2, 4);
    }

    @Override // androidx.compose.ui.node.b2
    public final /* bridge */ /* synthetic */ Object m() {
        return "androidx.compose.ui.input.pointer.StylusHoverIcon";
    }
}
