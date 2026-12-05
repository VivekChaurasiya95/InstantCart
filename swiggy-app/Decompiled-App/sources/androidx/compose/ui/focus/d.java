package androidx.compose.ui.focus;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d extends androidx.compose.ui.p implements f {
    public Function1 o;
    public FocusStateImpl p;

    @Override // androidx.compose.ui.focus.f
    public final void O(FocusStateImpl focusStateImpl) {
        if (Intrinsics.e(this.p, focusStateImpl)) {
            return;
        }
        this.p = focusStateImpl;
        this.o.invoke(focusStateImpl);
    }
}
