package androidx.camera.core.impl.utils.executor;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes3.dex */
public final class k implements Executor {
    public final Executor b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayDeque f1568a = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f1569c = new j(this, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public SequentialExecutor$WorkerRunningState f1570d = SequentialExecutor$WorkerRunningState.IDLE;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f1571e = 0;

    public k(Executor executor) {
        executor.getClass();
        this.b = executor;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0062  */
    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        SequentialExecutor$WorkerRunningState sequentialExecutor$WorkerRunningState;
        boolean z;
        runnable.getClass();
        synchronized (this.f1568a) {
            SequentialExecutor$WorkerRunningState sequentialExecutor$WorkerRunningState2 = this.f1570d;
            if (sequentialExecutor$WorkerRunningState2 != SequentialExecutor$WorkerRunningState.RUNNING && sequentialExecutor$WorkerRunningState2 != (sequentialExecutor$WorkerRunningState = SequentialExecutor$WorkerRunningState.QUEUED)) {
                long j2 = this.f1571e;
                j jVar = new j(runnable, 2);
                this.f1568a.add(jVar);
                SequentialExecutor$WorkerRunningState sequentialExecutor$WorkerRunningState3 = SequentialExecutor$WorkerRunningState.QUEUING;
                this.f1570d = sequentialExecutor$WorkerRunningState3;
                try {
                    this.b.execute(this.f1569c);
                    if (this.f1570d != sequentialExecutor$WorkerRunningState3) {
                        return;
                    }
                    synchronized (this.f1568a) {
                        try {
                            if (this.f1571e == j2 && this.f1570d == sequentialExecutor$WorkerRunningState3) {
                                this.f1570d = sequentialExecutor$WorkerRunningState;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    return;
                } catch (Error | RuntimeException e2) {
                    synchronized (this.f1568a) {
                        try {
                            SequentialExecutor$WorkerRunningState sequentialExecutor$WorkerRunningState4 = this.f1570d;
                            if (sequentialExecutor$WorkerRunningState4 != SequentialExecutor$WorkerRunningState.IDLE && sequentialExecutor$WorkerRunningState4 != SequentialExecutor$WorkerRunningState.QUEUING) {
                                z = false;
                            } else if (this.f1568a.removeLastOccurrence(jVar)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (!(e2 instanceof RejectedExecutionException) || z) {
                                throw e2;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    return;
                }
            }
            this.f1568a.add(runnable);
        }
    }
}
