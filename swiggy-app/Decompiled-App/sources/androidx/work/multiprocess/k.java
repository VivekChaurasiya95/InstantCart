package androidx.work.multiprocess;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {
    public static final androidx.concurrent.futures.p a(androidx.concurrent.futures.p pVar, androidx.arch.core.util.a aVar, Executor executor) {
        aVar.getClass();
        executor.getClass();
        androidx.concurrent.futures.q qVar = androidx.concurrent.futures.r.f8887a;
        return androidx.concurrent.futures.r.a(kotlinx.coroutines.n.p(executor), false, new RemoteClientUtilsKt$map$1(aVar, pVar, null));
    }
}
