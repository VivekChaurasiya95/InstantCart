package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: classes8.dex */
public final class v1 extends kotlinx.coroutines.internal.q {
    public v1(CoroutineContext coroutineContext, ContinuationImpl continuationImpl) {
        super(continuationImpl, coroutineContext);
    }

    @Override // kotlinx.coroutines.m1
    public final boolean B(Throwable th) {
        return false;
    }
}
