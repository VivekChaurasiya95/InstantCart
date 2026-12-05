package com.google.android.exoplayer2.upstream;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import java.io.IOException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes3.dex */
public final class e0 extends Handler implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19564a;
    public final f0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f19565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d0 f19566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IOException f19567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19568f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Thread f19569g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19570h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f19571i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h0 f19572j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(h0 h0Var, Looper looper, f0 f0Var, d0 d0Var, int i2, long j2) {
        super(looper);
        this.f19572j = h0Var;
        this.b = f0Var;
        this.f19566d = d0Var;
        this.f19564a = i2;
        this.f19565c = j2;
    }

    public final void a(boolean z) {
        this.f19571i = z;
        this.f19567e = null;
        if (hasMessages(0)) {
            this.f19570h = true;
            removeMessages(0);
            if (!z) {
                sendEmptyMessage(1);
            }
        } else {
            synchronized (this) {
                try {
                    this.f19570h = true;
                    this.b.A();
                    Thread thread = this.f19569g;
                    if (thread != null) {
                        thread.interrupt();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (z) {
            this.f19572j.b = null;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            d0 d0Var = this.f19566d;
            d0Var.getClass();
            d0Var.j(this.b, jElapsedRealtime, jElapsedRealtime - this.f19565c, true);
            this.f19566d = null;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        if (this.f19571i) {
            return;
        }
        int i2 = message.what;
        if (i2 == 0) {
            this.f19567e = null;
            h0 h0Var = this.f19572j;
            ExecutorService executorService = h0Var.f19586a;
            e0 e0Var = h0Var.b;
            e0Var.getClass();
            executorService.execute(e0Var);
            return;
        }
        if (i2 == 3) {
            throw ((Error) message.obj);
        }
        this.f19572j.b = null;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = jElapsedRealtime - this.f19565c;
        d0 d0Var = this.f19566d;
        d0Var.getClass();
        if (this.f19570h) {
            d0Var.j(this.b, jElapsedRealtime, j2, false);
            return;
        }
        int i3 = message.what;
        if (i3 == 1) {
            try {
                d0Var.m(this.b, jElapsedRealtime, j2);
                return;
            } catch (RuntimeException e2) {
                com.google.android.exoplayer2.util.b.d("LoadTask", "Unexpected exception handling load completed", e2);
                this.f19572j.f19587c = new Loader$UnexpectedLoaderException(e2);
                return;
            }
        }
        if (i3 != 2) {
            return;
        }
        IOException iOException = (IOException) message.obj;
        this.f19567e = iOException;
        int i4 = this.f19568f + 1;
        this.f19568f = i4;
        com.caverock.androidsvg.n nVarT = d0Var.t(this.b, jElapsedRealtime, j2, iOException, i4);
        int i5 = nVarT.f15795a;
        if (i5 == 3) {
            this.f19572j.f19587c = this.f19567e;
            return;
        }
        if (i5 != 2) {
            if (i5 == 1) {
                this.f19568f = 1;
            }
            long jMin = nVarT.b;
            if (jMin == -9223372036854775807L) {
                jMin = Math.min((this.f19568f - 1) * 1000, 5000);
            }
            h0 h0Var2 = this.f19572j;
            com.google.android.exoplayer2.util.c.i(h0Var2.b == null);
            h0Var2.b = this;
            if (jMin > 0) {
                sendEmptyMessageDelayed(0, jMin);
            } else {
                this.f19567e = null;
                h0Var2.f19586a.execute(this);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        try {
            synchronized (this) {
                z = this.f19570h;
                this.f19569g = Thread.currentThread();
            }
            if (!z) {
                String simpleName = this.b.getClass().getSimpleName();
                com.google.android.exoplayer2.util.c.b(simpleName.length() != 0 ? "load:".concat(simpleName) : new String("load:"));
                try {
                    this.b.m();
                    com.google.android.exoplayer2.util.c.m();
                } catch (Throwable th) {
                    com.google.android.exoplayer2.util.c.m();
                    throw th;
                }
            }
            synchronized (this) {
                this.f19569g = null;
                Thread.interrupted();
            }
            if (this.f19571i) {
                return;
            }
            sendEmptyMessage(1);
        } catch (IOException e2) {
            if (this.f19571i) {
                return;
            }
            obtainMessage(2, e2).sendToTarget();
        } catch (Error e3) {
            if (!this.f19571i) {
                com.google.android.exoplayer2.util.b.d("LoadTask", "Unexpected error loading stream", e3);
                obtainMessage(3, e3).sendToTarget();
            }
            throw e3;
        } catch (Exception e4) {
            if (this.f19571i) {
                return;
            }
            com.google.android.exoplayer2.util.b.d("LoadTask", "Unexpected exception loading stream", e4);
            obtainMessage(2, new Loader$UnexpectedLoaderException(e4)).sendToTarget();
        } catch (OutOfMemoryError e5) {
            if (this.f19571i) {
                return;
            }
            com.google.android.exoplayer2.util.b.d("LoadTask", "OutOfMemory error loading stream", e5);
            obtainMessage(2, new Loader$UnexpectedLoaderException(e5)).sendToTarget();
        }
    }
}
