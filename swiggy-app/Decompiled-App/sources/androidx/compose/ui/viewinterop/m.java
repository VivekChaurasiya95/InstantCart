package androidx.compose.ui.viewinterop;

import androidx.compose.foundation.lazy.layout.x0;
import androidx.compose.ui.focus.z;
import androidx.compose.ui.layout.q1;
import androidx.compose.ui.node.c0;
import androidx.compose.ui.node.j1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes3.dex */
public final class m extends androidx.compose.ui.node.j implements j1, androidx.compose.ui.node.h {
    public final z q;
    public x0 r;

    public m() {
        z zVar = new z(0, 9, new FocusTargetInteropNode$focusTargetNode$1(2, this, m.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0));
        a1(zVar);
        this.q = zVar;
    }

    @Override // androidx.compose.ui.node.j1
    public final void Q() {
        x0 x0Var;
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        c0.g(this, new FocusTargetInteropNode$retrievePinnableContainer$1(ref$ObjectRef, this));
        q1 q1Var = (q1) ref$ObjectRef.f87429a;
        if (this.q.f1().isFocused()) {
            x0 x0Var2 = this.r;
            if (x0Var2 != null) {
                x0Var2.b();
            }
            if (q1Var != null) {
                x0Var = (x0) q1Var;
                x0Var.a();
            } else {
                x0Var = null;
            }
            this.r = x0Var;
        }
    }
}
