package androidx.room;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class b0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f11677a;
    public final ArrayDeque b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Runnable f11678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f11679d;

    public b0(Executor executor) {
        executor.getClass();
        this.f11677a = executor;
        this.b = new ArrayDeque();
        this.f11679d = new Object();
    }

    public final void a() {
        synchronized (this.f11679d) {
            Object objPoll = this.b.poll();
            Runnable runnable = (Runnable) objPoll;
            this.f11678c = runnable;
            if (objPoll != null) {
                this.f11677a.execute(runnable);
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        synchronized (this.f11679d) {
            this.b.offer(new androidx.appcompat.app.q(runnable, this));
            if (this.f11678c == null) {
                a();
            }
        }
    }
}
