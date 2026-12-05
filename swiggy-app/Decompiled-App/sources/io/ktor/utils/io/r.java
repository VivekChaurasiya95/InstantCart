package io.ktor.utils.io;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.d0;
import kotlinx.coroutines.u1;

/* JADX INFO: loaded from: classes8.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f86419a = new q();

    public static final void a(o oVar, Throwable th) throws Throwable {
        oVar.getClass();
        if (th == null) {
            com.bumptech.glide.e.T(new ByteWriteChannelOperationsKt$close$1(1, oVar, o.class, "flushAndClose", "flushAndClose(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0), f86419a);
        } else {
            oVar.b(th);
        }
    }

    public static in.swiggy.android.mndutils.m b(d0 d0Var, CoroutineContext coroutineContext, Function2 function2, int i2) {
        if ((i2 & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.f87364a;
        }
        d0Var.getClass();
        coroutineContext.getClass();
        h hVar = new h();
        u1 u1VarW = kotlinx.coroutines.n.w(d0Var, coroutineContext, null, new ByteWriteChannelOperationsKt$writer$job$1(function2, hVar, null), 2);
        u1VarW.E(new p(hVar, 0));
        return new in.swiggy.android.mndutils.m(26, hVar, u1VarW);
    }
}
