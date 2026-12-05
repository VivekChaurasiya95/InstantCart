package androidx.compose.ui.platform;

import android.view.Choreographer;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements androidx.compose.runtime.x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Choreographer f8102a;
    public final m0 b;

    public o0(Choreographer choreographer, m0 m0Var) {
        this.f8102a = choreographer;
        this.b = m0Var;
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

    @Override // androidx.compose.runtime.x0
    public final Object v(Function1 function1, kotlin.coroutines.d dVar) {
        final m0 m0Var = this.b;
        kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(dVar));
        mVar.t();
        final n0 n0Var = new n0(mVar, this, function1);
        if (Intrinsics.e(m0Var.f8086a, this.f8102a)) {
            synchronized (m0Var.f8087c) {
                m0Var.f8089e.add(n0Var);
                if (!m0Var.f8092h) {
                    m0Var.f8092h = true;
                    m0Var.f8086a.postFrameCallback(m0Var.f8093i);
                }
            }
            mVar.v(new Function1<Throwable, Unit>() { // from class: androidx.compose.ui.platform.AndroidUiFrameClock$withFrameNanos$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    m0 m0Var2 = m0Var;
                    n0 n0Var2 = n0Var;
                    synchronized (m0Var2.f8087c) {
                        m0Var2.f8089e.remove(n0Var2);
                    }
                    return Unit.f87273a;
                }
            });
        } else {
            this.f8102a.postFrameCallback(n0Var);
            mVar.v(new Function1<Throwable, Unit>() { // from class: androidx.compose.ui.platform.AndroidUiFrameClock$withFrameNanos$2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    this.b.f8102a.removeFrameCallback(n0Var);
                    return Unit.f87273a;
                }
            });
        }
        Object objS = mVar.s();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objS;
    }
}
