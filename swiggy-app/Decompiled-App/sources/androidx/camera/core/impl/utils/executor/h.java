package androidx.camera.core.impl.utils.executor;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Executor {
    public static volatile h b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorService f1563a = Executors.newFixedThreadPool(2, new g());

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.f1563a.execute(runnable);
    }
}
