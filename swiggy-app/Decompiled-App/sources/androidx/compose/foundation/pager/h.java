package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.g1;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f4381a;
    public final /* synthetic */ boolean b;

    public h(f0 f0Var, boolean z) {
        this.f4381a = f0Var;
        this.b = z;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final float g() {
        return in.swiggy.android.widgetlist.menufooter.di.a.l(this.f4381a);
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final int h() {
        f0 f0Var = this.f4381a;
        return (-f0Var.m().f4443f) + f0Var.m().f4441d;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final float i() {
        f0 f0Var = this.f4381a;
        return k0.a(f0Var.m(), f0Var.n());
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final Object j(int i2, kotlin.coroutines.d dVar) {
        Object objU = f0.u(this.f4381a, i2, (SuspendLambda) dVar);
        return objU == CoroutineSingletons.COROUTINE_SUSPENDED ? objU : Unit.f87273a;
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final androidx.compose.ui.semantics.d k() {
        boolean z = this.b;
        f0 f0Var = this.f4381a;
        return z ? new androidx.compose.ui.semantics.d(f0Var.n(), 1) : new androidx.compose.ui.semantics.d(1, f0Var.n());
    }

    @Override // androidx.compose.foundation.lazy.layout.g1
    public final int l() {
        f0 f0Var = this.f4381a;
        return (int) (f0Var.m().f4442e == Orientation.Vertical ? f0Var.m().e() & 4294967295L : f0Var.m().e() >> 32);
    }
}
