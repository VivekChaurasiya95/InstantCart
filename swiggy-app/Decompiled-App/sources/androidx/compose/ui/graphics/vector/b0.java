package androidx.compose.ui.graphics.vector;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Function1 f7258a;

    public abstract void a(androidx.compose.ui.graphics.drawscope.d dVar);

    public Function1 b() {
        return this.f7258a;
    }

    public final void c() {
        Function1 function1B = b();
        if (function1B != null) {
            function1B.invoke(this);
        }
    }

    public void d(Function1 function1) {
        this.f7258a = function1;
    }
}
