package in.swiggy.android.discovery.usecases;

import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public final class g1 implements kotlinx.coroutines.flow.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h1 f42827a;
    public final /* synthetic */ kotlinx.coroutines.d0 b;

    public g1(h1 h1Var, kotlinx.coroutines.d0 d0Var) {
        this.f42827a = h1Var;
        this.b = d0Var;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, kotlin.coroutines.d dVar) {
        in.swiggy.android.overlays.trackCrouton.logs.d dVar2 = (in.swiggy.android.overlays.trackCrouton.logs.d) obj;
        if (dVar2 != null) {
            h1 h1Var = this.f42827a;
            h1Var.d().f61480l.a(dVar2, h1Var.n, this.b);
        }
        return Unit.f87273a;
    }
}
