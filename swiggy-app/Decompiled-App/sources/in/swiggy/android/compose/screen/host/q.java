package in.swiggy.android.compose.screen.host;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes5.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0 f35423a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35424c;

    public q(kotlinx.coroutines.d0 d0Var, kotlinx.coroutines.reactive.f fVar, h1 h1Var, Function0 function0) {
        d0Var.getClass();
        this.f35423a = function0;
        kotlinx.coroutines.n.w(d0Var, null, null, new CollectionContextRefreshController$1(fVar, this, null), 3);
        kotlinx.coroutines.n.w(d0Var, null, null, new CollectionContextRefreshController$2(h1Var, this, null), 3);
    }
}
