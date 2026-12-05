package kotlinx.coroutines;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes3.dex */
public final class b2 extends z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b2 f87718a = new b2();

    @Override // kotlinx.coroutines.z
    public final void dispatch(CoroutineContext coroutineContext, Runnable runnable) {
        f2 f2Var = (f2) coroutineContext.get(f2.b);
        if (f2Var != null) {
            f2Var.f87776a = true;
        } else {
            kotlinx.io.a.y("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // kotlinx.coroutines.z
    public final z limitedParallelism(int i2, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // kotlinx.coroutines.z
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
