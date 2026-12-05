package androidx.concurrent.futures;

import java.util.concurrent.ExecutionException;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {
    public static final Object a(final com.google.common.util.concurrent.j jVar, ContinuationImpl continuationImpl) throws Throwable {
        try {
            if (jVar.isDone()) {
                return i.getUninterruptibly(jVar);
            }
            kotlinx.coroutines.m mVar = new kotlinx.coroutines.m(1, kotlin.coroutines.intrinsics.a.c(continuationImpl));
            mVar.t();
            jVar.addListener(new s(jVar, mVar, 0), DirectExecutor.INSTANCE);
            mVar.v(new Function1<Throwable, Unit>() { // from class: androidx.concurrent.futures.ListenableFutureKt$await$2$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    jVar.cancel(false);
                    return Unit.f87273a;
                }
            });
            Object objS = mVar.s();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            return objS;
        } catch (ExecutionException e2) {
            Throwable cause = e2.getCause();
            cause.getClass();
            throw cause;
        }
    }
}
