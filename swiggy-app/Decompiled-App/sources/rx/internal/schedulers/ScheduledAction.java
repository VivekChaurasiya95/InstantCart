package rx.internal.schedulers;

import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rx.exceptions.OnErrorNotImplementedException;

/* JADX INFO: loaded from: classes8.dex */
public final class ScheduledAction extends AtomicReference<Thread> implements Runnable, rx.k {
    private static final long serialVersionUID = -3962399486978279857L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final rx.internal.util.f f91012a;
    public final rx.functions.a b;

    public static final class Remover extends AtomicBoolean implements rx.k {
        private static final long serialVersionUID = 247232374289553518L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ScheduledAction f91013a;
        public final rx.internal.util.f b;

        public Remover(ScheduledAction scheduledAction, rx.internal.util.f fVar) {
            this.f91013a = scheduledAction;
            this.b = fVar;
        }

        @Override // rx.k
        public final boolean a() {
            return this.f91013a.f91012a.b;
        }

        @Override // rx.k
        public final void b() {
            if (compareAndSet(false, true)) {
                this.b.d(this.f91013a);
            }
        }
    }

    public static final class Remover2 extends AtomicBoolean implements rx.k {
        private static final long serialVersionUID = 247232374289553518L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ScheduledAction f91014a;
        public final rx.internal.util.f b;

        public Remover2(ScheduledAction scheduledAction, rx.internal.util.f fVar) {
            this.f91014a = scheduledAction;
            this.b = fVar;
        }

        @Override // rx.k
        public final boolean a() {
            return this.f91014a.f91012a.b;
        }

        @Override // rx.k
        public final void b() {
            if (compareAndSet(false, true)) {
                rx.internal.util.f fVar = this.b;
                ScheduledAction scheduledAction = this.f91014a;
                if (fVar.b) {
                    return;
                }
                synchronized (fVar) {
                    LinkedList linkedList = (LinkedList) fVar.f91065c;
                    if (!fVar.b && linkedList != null) {
                        boolean zRemove = linkedList.remove(scheduledAction);
                        if (zRemove) {
                            scheduledAction.b();
                        }
                    }
                }
            }
        }
    }

    public ScheduledAction(b bVar, rx.internal.util.f fVar) {
        this.b = bVar;
        this.f91012a = new rx.internal.util.f(new Remover(this, fVar));
    }

    @Override // rx.k
    public final boolean a() {
        return this.f91012a.b;
    }

    @Override // rx.k
    public final void b() {
        if (this.f91012a.b) {
            return;
        }
        this.f91012a.b();
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            lazySet(Thread.currentThread());
            this.b.call();
            b();
        } catch (Throwable th) {
            try {
                IllegalStateException illegalStateException = th instanceof OnErrorNotImplementedException ? new IllegalStateException("Exception thrown on Scheduler.Worker thread. Add `onError` handling.", th) : new IllegalStateException("Fatal Exception thrown on Scheduler.Worker thread.", th);
                rx.plugins.c.f91072d.a().getClass();
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, illegalStateException);
            } finally {
                b();
            }
        }
    }

    public ScheduledAction(rx.functions.a aVar) {
        this.b = aVar;
        this.f91012a = new rx.internal.util.f(0);
    }

    public ScheduledAction(b bVar, rx.internal.util.f fVar, boolean z) {
        this.b = bVar;
        this.f91012a = new rx.internal.util.f(new Remover2(this, fVar));
    }
}
