package androidx.compose.runtime;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public final class p1 implements x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x0 f6626a;
    public final t0 b = new t0(0, false);

    public p1(x0 x0Var) {
        this.f6626a = x0Var;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext.Element get(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.g.a(this, hVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext minusKey(kotlin.coroutines.h hVar) {
        return kotlin.coroutines.g.b(this, hVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public final CoroutineContext plus(CoroutineContext coroutineContext) {
        return kotlin.coroutines.g.c(this, coroutineContext);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.runtime.x0
    public final Object v(Function1 function1, kotlin.coroutines.d dVar) {
        PausableMonotonicFrameClock$withFrameNanos$1 pausableMonotonicFrameClock$withFrameNanos$1;
        boolean z;
        Object objS;
        if (dVar instanceof PausableMonotonicFrameClock$withFrameNanos$1) {
            pausableMonotonicFrameClock$withFrameNanos$1 = (PausableMonotonicFrameClock$withFrameNanos$1) dVar;
            int i2 = pausableMonotonicFrameClock$withFrameNanos$1.f6224d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pausableMonotonicFrameClock$withFrameNanos$1.f6224d = i2 - Integer.MIN_VALUE;
            } else {
                pausableMonotonicFrameClock$withFrameNanos$1 = new PausableMonotonicFrameClock$withFrameNanos$1(this, dVar);
            }
        } else {
            pausableMonotonicFrameClock$withFrameNanos$1 = new PausableMonotonicFrameClock$withFrameNanos$1(this, dVar);
        }
        Object obj = pausableMonotonicFrameClock$withFrameNanos$1.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = pausableMonotonicFrameClock$withFrameNanos$1.f6224d;
        if (i3 == 0) {
            kotlin.l.b(obj);
            t0 t0Var = this.b;
            pausableMonotonicFrameClock$withFrameNanos$1.f6222a = function1;
            pausableMonotonicFrameClock$withFrameNanos$1.f6224d = 1;
            synchronized (t0Var.b) {
                z = t0Var.f6798a;
            }
            if (z) {
                objS = Unit.f87273a;
            } else {
                kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(pausableMonotonicFrameClock$withFrameNanos$1));
                mVar.t();
                synchronized (t0Var.b) {
                    ((ArrayList) t0Var.f6799c).add(mVar);
                }
                mVar.v(new s0(0, t0Var, mVar));
                objS = mVar.s();
                if (objS != coroutineSingletons) {
                    objS = Unit.f87273a;
                }
            }
            if (objS != coroutineSingletons) {
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                kotlin.l.b(obj);
                return obj;
            }
            defpackage.e.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        function1 = pausableMonotonicFrameClock$withFrameNanos$1.f6222a;
        kotlin.l.b(obj);
        x0 x0Var = this.f6626a;
        pausableMonotonicFrameClock$withFrameNanos$1.f6222a = null;
        pausableMonotonicFrameClock$withFrameNanos$1.f6224d = 2;
        Object objV = x0Var.v(function1, pausableMonotonicFrameClock$withFrameNanos$1);
        return objV == coroutineSingletons ? coroutineSingletons : objV;
    }
}
