package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f1555a;

    public b(Runnable runnable) {
        this.f1555a = runnable;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        this.f1555a.run();
        return null;
    }
}
