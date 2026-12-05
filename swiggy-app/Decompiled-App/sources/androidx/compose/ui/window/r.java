package androidx.compose.ui.window;

import android.graphics.Rect;
import kotlin.collections.a0;

/* JADX INFO: loaded from: classes3.dex */
public class r extends t {
    @Override // androidx.compose.ui.window.t
    public final void b(q qVar, int i2, int i3) {
        qVar.setSystemGestureExclusionRects(a0.l(new Rect(0, 0, i2, i3)));
    }
}
