package androidx.room.coroutines;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final Object a(Function2 function2) {
        Thread.interrupted();
        return kotlinx.coroutines.n.z(EmptyCoroutineContext.f87364a, new RunBlockingUninterruptible_androidKt$runBlockingUninterruptible$1(function2, null));
    }
}
