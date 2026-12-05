package androidx.compose.foundation.text.contextmenu.modifier;

import androidx.compose.ui.node.c0;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p f4669a;
    public ToolbarHandlerState b;

    public final void a() {
        androidx.compose.foundation.text.contextmenu.provider.f fVar;
        if (this.b == ToolbarHandlerState.Uninitialized) {
            androidx.compose.foundation.internal.a.c("ToolbarRequester is not initialized.");
        }
        p pVar = this.f4669a;
        if (pVar == null || !pVar.n) {
            return;
        }
        u1 u1Var = pVar.u;
        if ((u1Var == null || !u1Var.a()) && (fVar = (androidx.compose.foundation.text.contextmenu.provider.f) c0.a(pVar, androidx.compose.foundation.text.contextmenu.provider.g.b)) != null) {
            pVar.u = kotlinx.coroutines.n.w(pVar.O0(), null, CoroutineStart.UNDISPATCHED, new TextContextMenuToolbarHandlerNode$show$1(pVar, fVar, null), 1);
        }
    }
}
