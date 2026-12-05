package androidx.compose.foundation.text.handwriting;

import androidx.compose.ui.input.pointer.c0;
import androidx.compose.ui.node.n;
import androidx.compose.ui.q;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final n f4740a = new n();

    public static final q a(boolean z, boolean z2, Function0 function0) {
        q c0Var = androidx.compose.ui.n.b;
        if (!z || !e.f4742a) {
            return c0Var;
        }
        if (z2) {
            c0Var = new c0(f4740a);
        }
        return c0Var.then(new a(function0));
    }
}
