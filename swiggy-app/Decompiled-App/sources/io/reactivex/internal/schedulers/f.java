package io.reactivex.internal.schedulers;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ExecutorScheduler$DelayedRunnable f86808a;
    public final /* synthetic */ h b;

    public f(h hVar, ExecutorScheduler$DelayedRunnable executorScheduler$DelayedRunnable) {
        this.b = hVar;
        this.f86808a = executorScheduler$DelayedRunnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExecutorScheduler$DelayedRunnable executorScheduler$DelayedRunnable = this.f86808a;
        SequentialDisposable sequentialDisposable = executorScheduler$DelayedRunnable.b;
        io.reactivex.disposables.b bVarB = this.b.b(executorScheduler$DelayedRunnable);
        sequentialDisposable.getClass();
        DisposableHelper.replace(sequentialDisposable, bVarB);
    }
}
