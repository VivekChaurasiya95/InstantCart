package androidx.camera.core.impl.utils.executor;

import android.os.Handler;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1567a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j(Object obj, int i2) {
        this.f1567a = i2;
        this.b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0043, code lost:
    
        if (r1 == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004c, code lost:
    
        r1 = r1 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x004d, code lost:
    
        r3.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0053, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        in.swiggy.android.instamart_widgets.di.b.v("SequentialExecutor", "Exception while executing runnable " + r3, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a() {
        Runnable runnable;
        boolean z = false;
        boolean zInterrupted = false;
        while (true) {
            try {
                synchronized (((k) this.b).f1568a) {
                    if (z) {
                        runnable = (Runnable) ((k) this.b).f1568a.poll();
                        if (runnable == null) {
                            ((k) this.b).f1570d = SequentialExecutor$WorkerRunningState.IDLE;
                        }
                    } else {
                        k kVar = (k) this.b;
                        SequentialExecutor$WorkerRunningState sequentialExecutor$WorkerRunningState = kVar.f1570d;
                        SequentialExecutor$WorkerRunningState sequentialExecutor$WorkerRunningState2 = SequentialExecutor$WorkerRunningState.RUNNING;
                        if (sequentialExecutor$WorkerRunningState != sequentialExecutor$WorkerRunningState2) {
                            kVar.f1571e++;
                            kVar.f1570d = sequentialExecutor$WorkerRunningState2;
                            z = true;
                            runnable = (Runnable) ((k) this.b).f1568a.poll();
                            if (runnable == null) {
                                ((k) this.b).f1570d = SequentialExecutor$WorkerRunningState.IDLE;
                            }
                        }
                    }
                }
                if (zInterrupted) {
                    break;
                } else {
                    return;
                }
            } catch (Throwable th) {
                if (zInterrupted) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        Thread.currentThread().interrupt();
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1567a) {
            case 0:
                try {
                    a();
                    return;
                } catch (Error e2) {
                    synchronized (((k) this.b).f1568a) {
                        ((k) this.b).f1570d = SequentialExecutor$WorkerRunningState.IDLE;
                        throw e2;
                    }
                }
            case 1:
                in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a aVar = (in.swiggy.android.widget.horizontal.rx.dish.revamped.toing.item.compose.factory.a) this.b;
                c cVar = (c) aVar.f73384d;
                if (cVar.f1556a.getAndSet(null) != null) {
                    ((Handler) aVar.b).removeCallbacks(cVar);
                    return;
                }
                return;
            default:
                ((Runnable) this.b).run();
                return;
        }
    }
}
