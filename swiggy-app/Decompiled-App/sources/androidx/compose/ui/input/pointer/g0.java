package androidx.compose.ui.input.pointer;

import androidx.compose.ui.platform.r2;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements androidx.compose.ui.unit.d, kotlin.coroutines.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f7530a;
    public final kotlinx.coroutines.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public kotlinx.coroutines.m f7531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PointerEventPass f7532d = PointerEventPass.Main;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EmptyCoroutineContext f7533e = EmptyCoroutineContext.f87364a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f7534f;

    public g0(i0 i0Var, kotlinx.coroutines.m mVar) {
        this.f7534f = i0Var;
        this.f7530a = i0Var;
        this.b = mVar;
    }

    @Override // androidx.compose.ui.unit.d
    public final long B(float f2) {
        return this.f7530a.B(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final int B0(long j2) {
        return this.f7530a.B0(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long H0(long j2) {
        return this.f7530a.H0(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final int S(float f2) {
        return this.f7530a.S(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float U(long j2) {
        return this.f7530a.U(j2);
    }

    public final Object a(PointerEventPass pointerEventPass, kotlin.coroutines.d dVar) {
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        this.f7532d = pointerEventPass;
        this.f7531c = mVar;
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }

    public final long e() {
        i0 i0Var = this.f7534f;
        long jH0 = i0Var.H0(androidx.compose.ui.node.k.j(i0Var).B.d());
        long j2 = i0Var.x;
        return (((long) Float.floatToRawIntBits(Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (jH0 >> 32)) - ((int) (j2 >> 32))) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(Math.max(in.swiggy.android.tejas.feature.listing.clusterwidget.datamodel.b.DEFAULT_ASPECT_RATIO, Float.intBitsToFloat((int) (jH0 & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f)) & 4294967295L);
    }

    public final r2 g() {
        return androidx.compose.ui.node.k.j(this.f7534f).B;
    }

    @Override // kotlin.coroutines.d
    public final CoroutineContext getContext() {
        return this.f7533e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(long j2, Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1;
        Throwable th;
        u1 u1Var;
        kotlinx.coroutines.m mVar;
        if (continuationImpl instanceof SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1) {
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 = (SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1) continuationImpl;
            int i2 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.f7498d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.f7498d = i2 - Integer.MIN_VALUE;
            } else {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 = new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1(this, continuationImpl);
            }
        } else {
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1 = new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1(this, continuationImpl);
        }
        Object objInvoke = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.b;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.f7498d;
        if (i3 != 0) {
            if (i3 != 1) {
                defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            u1Var = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.f7496a;
            try {
                kotlin.l.b(objInvoke);
                u1Var.e(CancelTimeoutCancellationException.f7493a);
                return objInvoke;
            } catch (Throwable th2) {
                th = th2;
                u1Var.e(CancelTimeoutCancellationException.f7493a);
                throw th;
            }
        }
        kotlin.l.b(objInvoke);
        if (j2 <= 0 && (mVar = this.f7531c) != null) {
            kotlin.k kVar = Result.b;
            mVar.resumeWith(new Result.Failure(new PointerEventTimeoutCancellationException(j2)));
        }
        u1 u1VarW = kotlinx.coroutines.n.w(this.f7534f.O0(), null, null, new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$job$1(j2, this, null), 3);
        try {
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.f7496a = u1VarW;
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1.f7498d = 1;
            objInvoke = function2.invoke(this, suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeout$1);
            if (objInvoke == obj) {
                return obj;
            }
            u1Var = u1VarW;
            u1Var.e(CancelTimeoutCancellationException.f7493a);
            return objInvoke;
        } catch (Throwable th3) {
            th = th3;
            u1Var = u1VarW;
            u1Var.e(CancelTimeoutCancellationException.f7493a);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(long j2, Function2 function2, ContinuationImpl continuationImpl) throws Throwable {
        SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1;
        if (continuationImpl instanceof SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1) {
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 = (SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1) continuationImpl;
            int i2 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.f7502c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.f7502c = i2 - Integer.MIN_VALUE;
            } else {
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 = new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1(this, continuationImpl);
            }
        } else {
            suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1 = new SuspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1(this, continuationImpl);
        }
        Object obj = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.f7501a;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.f7502c;
        try {
            if (i3 == 0) {
                kotlin.l.b(obj);
                suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1.f7502c = 1;
                Object objI = i(j2, function2, suspendingPointerInputModifierNodeImpl$PointerEventHandlerCoroutine$withTimeoutOrNull$1);
                return objI == obj2 ? obj2 : objI;
            }
            if (i3 == 1) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        } catch (PointerEventTimeoutCancellationException unused) {
            return null;
        }
    }

    @Override // androidx.compose.ui.unit.d
    public final float l0() {
        return this.f7530a.l0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float n0(int i2) {
        return this.f7530a.n0(i2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float o0(float f2) {
        return f2 / this.f7530a.l0();
    }

    @Override // androidx.compose.ui.unit.d
    public final long p(float f2) {
        return this.f7530a.p(f2);
    }

    @Override // androidx.compose.ui.unit.d
    public final long q(long j2) {
        return this.f7530a.q(j2);
    }

    @Override // kotlin.coroutines.d
    public final void resumeWith(Object obj) {
        i0 i0Var = this.f7534f;
        synchronized (i0Var.u) {
            i0Var.t.j(this);
        }
        this.b.resumeWith(obj);
    }

    @Override // androidx.compose.ui.unit.d
    public final float s0() {
        return this.f7530a.s0();
    }

    @Override // androidx.compose.ui.unit.d
    public final float v(long j2) {
        return this.f7530a.v(j2);
    }

    @Override // androidx.compose.ui.unit.d
    public final float v0(float f2) {
        return this.f7530a.l0() * f2;
    }

    @Override // androidx.compose.ui.unit.d
    public final long z(int i2) {
        return this.f7530a.z(i2);
    }
}
