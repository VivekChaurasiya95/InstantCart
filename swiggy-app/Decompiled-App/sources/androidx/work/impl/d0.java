package androidx.work.impl;

import androidx.work.DirectExecutor;
import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f12575a = androidx.work.r.g("WorkerWrapper");

    public static final Object a(final com.google.common.util.concurrent.j jVar, final androidx.work.q qVar, SuspendLambda suspendLambda) {
        Object obj;
        try {
            if (!jVar.isDone()) {
                kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(suspendLambda));
                mVar.t();
                jVar.addListener(new androidx.concurrent.futures.s(jVar, mVar, 1), DirectExecutor.INSTANCE);
                mVar.v(new Function1<Throwable, Unit>() { // from class: androidx.work.impl.WorkerWrapperKt$awaitWithin$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        Throwable th = (Throwable) obj2;
                        if (th instanceof WorkerStoppedException) {
                            qVar.stop(((WorkerStoppedException) th).f12401a);
                        }
                        jVar.cancel(false);
                        return Unit.f87273a;
                    }
                });
                Object objS = mVar.s();
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                return objS;
            }
            boolean z = false;
            while (true) {
                try {
                    obj = jVar.get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            return obj;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            cause.getClass();
            throw cause;
        }
    }
}
