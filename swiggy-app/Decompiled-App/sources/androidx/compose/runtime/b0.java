package androidx.compose.runtime;

import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function1 f6279a;
    public c0 b;

    public b0(Function1 function1) {
        this.f6279a = function1;
    }

    @Override // androidx.compose.runtime.f2
    public final void b() {
        this.b = (c0) this.f6279a.invoke(j.f6594c);
    }

    @Override // androidx.compose.runtime.f2
    public final void f() {
    }

    @Override // androidx.compose.runtime.f2
    public final void g() {
        c0 c0Var = this.b;
        if (c0Var != null) {
            c0Var.dispose();
        }
        this.b = null;
    }
}
