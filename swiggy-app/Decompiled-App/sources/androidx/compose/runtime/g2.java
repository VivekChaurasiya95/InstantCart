package androidx.compose.runtime;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes3.dex */
public final class g2 extends kotlin.coroutines.a implements kotlinx.coroutines.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.runtime.tooling.e f6532a;
    public final /* synthetic */ h2 b;

    /* JADX WARN: Illegal instructions before constructor call */
    public g2(androidx.compose.runtime.tooling.e eVar, h2 h2Var) {
        kotlinx.coroutines.a0 a0Var = kotlinx.coroutines.a0.f87708a;
        this.f6532a = eVar;
        this.b = h2Var;
        super(a0Var);
    }

    @Override // kotlinx.coroutines.b0
    public final void I(Throwable th, CoroutineContext coroutineContext) throws Throwable {
        androidx.compose.runtime.tooling.e eVar = this.f6532a;
        h2 h2Var = this.b;
        in.swiggy.android.instamart_widgets.di.b.g0(th, new androidx.activity.compose.g(10, eVar, h2Var));
        CoroutineContext coroutineContext2 = h2Var.b;
        kotlinx.coroutines.a0 a0Var = kotlinx.coroutines.a0.f87708a;
        kotlinx.coroutines.b0 b0Var = (kotlinx.coroutines.b0) coroutineContext2.get(a0Var);
        if (b0Var != null) {
            b0Var.I(th, coroutineContext);
            return;
        }
        kotlinx.coroutines.b0 b0Var2 = (kotlinx.coroutines.b0) h2Var.f6535a.get(a0Var);
        if (b0Var2 == null) {
            throw th;
        }
        b0Var2.I(th, coroutineContext);
    }
}
