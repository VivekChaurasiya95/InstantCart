package in.swiggy.android.compose.screen.host;

import kotlin.Result;

/* JADX INFO: loaded from: classes5.dex */
public final class f0 implements in.swiggy.android.repositories.cart.interfaces.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f34890a;

    public f0(g0 g0Var) {
        this.f34890a = g0Var;
    }

    @Override // in.swiggy.android.repositories.cart.interfaces.a
    public final void onCartChanged() {
        g0 g0Var = this.f34890a;
        g0Var.b().removeOnCartChangedListener(this);
        try {
            kotlin.k kVar = Result.b;
            g0Var.b().wipe();
        } catch (Throwable th) {
            kotlin.k kVar2 = Result.b;
            new Result.Failure(th);
        }
    }
}
