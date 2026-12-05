package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.g1;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.runtime.a0 f3771a;
    public final /* synthetic */ d0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f3772c;

    public f(d0 d0Var, boolean z) {
        this.b = d0Var;
        this.f3772c = z;
        this.f3771a = androidx.compose.runtime.t.h(new e(d0Var, 0));
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final float g() {
        d0 d0Var = this.b;
        return (d0Var.f3759e.a() * 500) + d0Var.f3759e.b();
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final int h() {
        d0 d0Var = this.b;
        return (-d0Var.i().f4271l) + d0Var.i().p;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final float i() {
        d0 d0Var = this.b;
        int iA = d0Var.f3759e.a();
        int iB = d0Var.f3759e.b();
        return d0Var.d() ? (iA * 500) + iB + 100.0f : (iA * 500) + iB;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final Object j(int i2, kotlin.coroutines.d dVar) {
        androidx.work.impl.model.e eVar = d0.y;
        Object objK = this.b.k(i2, 0, (ContinuationImpl) dVar);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f87273a;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final androidx.compose.ui.semantics.d k() {
        boolean z = this.f3772c;
        androidx.compose.runtime.a0 a0Var = this.f3771a;
        return z ? new androidx.compose.ui.semantics.d(((Number) a0Var.getValue()).intValue(), 1) : new androidx.compose.ui.semantics.d(1, ((Number) a0Var.getValue()).intValue());
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final int l() {
        d0 d0Var = this.b;
        return (int) (d0Var.i().o == Orientation.Vertical ? d0Var.i().e() & 4294967295L : d0Var.i().e() >> 32);
    }
}
