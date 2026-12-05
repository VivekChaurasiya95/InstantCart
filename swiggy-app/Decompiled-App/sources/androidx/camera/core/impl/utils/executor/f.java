package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Executor {
    public static volatile f b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f1561a = Executors.newSingleThreadExecutor(new e(0));

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f1561a.execute(runnable);
    }
}
