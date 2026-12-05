package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes3.dex */
public final class t0 implements androidx.compose.ui.unit.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ androidx.compose.ui.unit.d f3467a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3468c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.sync.c f3469d = new kotlinx.coroutines.sync.c(false);

    public t0(androidx.compose.ui.unit.d dVar) {
        this.f3467a = dVar;
    }

    @Override // androidx.compose.ui.unit.d
    public final long B(float f2) {
        return this.f3467a.B(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final int B0(long j2) {
        return this.f3467a.B0(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long H0(long j2) {
        return this.f3467a.H0(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final int S(float f2) {
        return this.f3467a.S(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float U(long j2) {
        return this.f3467a.U(j2);
    }

    public final void a() {
        this.f3468c = true;
        kotlinx.coroutines.sync.c cVar = this.f3469d;
        if (cVar.d()) {
            cVar.e(null);
        }
    }

    public final void b() {
        this.b = true;
        kotlinx.coroutines.sync.c cVar = this.f3469d;
        if (cVar.d()) {
            cVar.e(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ContinuationImpl continuationImpl) {
        PressGestureScopeImpl$reset$1 pressGestureScopeImpl$reset$1;
        if (continuationImpl instanceof PressGestureScopeImpl$reset$1) {
            pressGestureScopeImpl$reset$1 = (PressGestureScopeImpl$reset$1) continuationImpl;
            int i2 = pressGestureScopeImpl$reset$1.f3195c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pressGestureScopeImpl$reset$1.f3195c = i2 - Integer.MIN_VALUE;
            } else {
                pressGestureScopeImpl$reset$1 = new PressGestureScopeImpl$reset$1(this, continuationImpl);
            }
        } else {
            pressGestureScopeImpl$reset$1 = new PressGestureScopeImpl$reset$1(this, continuationImpl);
        }
        Object obj = pressGestureScopeImpl$reset$1.f3194a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = pressGestureScopeImpl$reset$1.f3195c;
        if (i3 == 0) {
            kotlin.l.b(obj);
            pressGestureScopeImpl$reset$1.f3195c = 1;
            if (this.f3469d.a(pressGestureScopeImpl$reset$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.l.b(obj);
        }
        this.b = false;
        this.f3468c = false;
        return Unit.f87273a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ContinuationImpl continuationImpl) {
        PressGestureScopeImpl$tryAwaitRelease$1 pressGestureScopeImpl$tryAwaitRelease$1;
        if (continuationImpl instanceof PressGestureScopeImpl$tryAwaitRelease$1) {
            pressGestureScopeImpl$tryAwaitRelease$1 = (PressGestureScopeImpl$tryAwaitRelease$1) continuationImpl;
            int i2 = pressGestureScopeImpl$tryAwaitRelease$1.f3197c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pressGestureScopeImpl$tryAwaitRelease$1.f3197c = i2 - Integer.MIN_VALUE;
            } else {
                pressGestureScopeImpl$tryAwaitRelease$1 = new PressGestureScopeImpl$tryAwaitRelease$1(this, continuationImpl);
            }
        } else {
            pressGestureScopeImpl$tryAwaitRelease$1 = new PressGestureScopeImpl$tryAwaitRelease$1(this, continuationImpl);
        }
        Object obj = pressGestureScopeImpl$tryAwaitRelease$1.f3196a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = pressGestureScopeImpl$tryAwaitRelease$1.f3197c;
        kotlinx.coroutines.sync.c cVar = this.f3469d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            if (!this.b && !this.f3468c) {
                pressGestureScopeImpl$tryAwaitRelease$1.f3197c = 1;
                if (cVar.a(pressGestureScopeImpl$tryAwaitRelease$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Boolean.valueOf(this.b);
        }
        if (i3 != 1) {
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.l.b(obj);
        cVar.e(null);
        return Boolean.valueOf(this.b);
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.f3467a.l0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float n0(int i2) {
        return this.f3467a.n0(i2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float o0(float f2) {
        return this.f3467a.o0(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long p(float f2) {
        return this.f3467a.p(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long q(long j2) {
        return this.f3467a.q(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.f3467a.s0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float v(long j2) {
        return this.f3467a.v(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float v0(float f2) {
        return this.f3467a.v0(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long z(int i2) {
        return this.f3467a.z(i2);
    }
}
