package com.google.android.gms.measurement.internal;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes4.dex */
public final class c1 extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f21360a;
    public final BlockingQueue b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21361c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f21362d;

    public c1(a1 a1Var, String str, BlockingQueue blockingQueue) {
        this.f21362d = a1Var;
        com.google.android.gms.common.internal.c0.i(blockingQueue);
        this.f21360a = new Object();
        this.b = blockingQueue;
        setName(str);
    }

    public final void a(InterruptedException interruptedException) {
        this.f21362d.zzj().f21446j.c(getName() + " was interrupted", interruptedException);
    }

    public final void b() {
        synchronized (this.f21362d.f21330j) {
            try {
                if (!this.f21361c) {
                    this.f21362d.f21331k.release();
                    this.f21362d.f21330j.notifyAll();
                    a1 a1Var = this.f21362d;
                    if (this == a1Var.f21324d) {
                        a1Var.f21324d = null;
                    } else if (this == a1Var.f21325e) {
                        a1Var.f21325e = null;
                    } else {
                        a1Var.zzj().f21443g.b("Current scheduler thread is neither worker nor network");
                    }
                    this.f21361c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z = false;
        while (!z) {
            try {
                this.f21362d.f21331k.acquire();
                z = true;
            } catch (InterruptedException e2) {
                a(e2);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                d1 d1Var = (d1) this.b.poll();
                if (d1Var != null) {
                    Process.setThreadPriority(d1Var.b ? threadPriority : 10);
                    d1Var.run();
                } else {
                    synchronized (this.f21360a) {
                        if (this.b.peek() == null) {
                            try {
                                this.f21360a.wait(30000L);
                            } catch (InterruptedException e3) {
                                a(e3);
                            }
                        }
                    }
                    synchronized (this.f21362d.f21330j) {
                        if (this.b.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
