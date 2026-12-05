package androidx.work;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public abstract class RxWorker extends q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final androidx.camera.core.impl.utils.executor.a f12338e = new androidx.camera.core.impl.utils.executor.a(1);

    public RxWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public abstract io.reactivex.t a();

    @Override // androidx.work.q
    public final com.google.common.util.concurrent.j getForegroundInfoAsync() {
        return in.swiggy.android.network.interceptors.v.p(new androidx.camera.camera2.interop.d(10, this, new io.reactivex.internal.operators.maybe.e(new androidx.loader.content.b(new IllegalStateException("Expedited WorkRequests require a RxWorker to provide an implementation for `getForegroundInfo()`"), 2), 3)));
    }

    @Override // androidx.work.q
    public final com.google.common.util.concurrent.j startWork() {
        return in.swiggy.android.network.interceptors.v.p(new androidx.camera.camera2.interop.d(10, this, a()));
    }
}
