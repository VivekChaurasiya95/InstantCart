package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.r;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
@KeepName
@Instrumented
public abstract class BasePendingResult<R extends com.google.android.gms.common.api.r> extends com.google.android.gms.common.api.q {
    static final ThreadLocal zaa = new androidx.camera.core.impl.utils.e(8);
    public static final /* synthetic */ int zad = 0;

    @KeepName
    private y0 resultGuardian;

    @NonNull
    protected final f zab;

    @NonNull
    protected final WeakReference zac;
    private com.google.android.gms.common.api.s zah;
    private com.google.android.gms.common.api.r zaj;
    private Status zak;
    private volatile boolean zal;
    private boolean zam;
    private boolean zan;
    private com.google.android.gms.common.internal.n zao;
    private volatile r0 zap;
    private final Object zae = new Object();
    private final CountDownLatch zaf = new CountDownLatch(1);
    private final ArrayList zag = new ArrayList();
    private final AtomicReference zai = new AtomicReference();
    private boolean zaq = false;

    public BasePendingResult(com.google.android.gms.common.api.n nVar) {
        this.zab = new f(nVar != null ? ((f0) nVar).b.getLooper() : Looper.getMainLooper());
        this.zac = new WeakReference(nVar);
    }

    public static void zal(com.google.android.gms.common.api.r rVar) {
    }

    public final com.google.android.gms.common.api.r a() {
        com.google.android.gms.common.api.r rVar;
        synchronized (this.zae) {
            com.google.android.gms.common.internal.c0.l(!this.zal, "Result has already been consumed.");
            com.google.android.gms.common.internal.c0.l(isReady(), "Result is not ready.");
            rVar = this.zaj;
            this.zaj = null;
            this.zah = null;
            this.zal = true;
        }
        if (this.zai.getAndSet(null) == null) {
            com.google.android.gms.common.internal.c0.i(rVar);
            return rVar;
        }
        defpackage.e.c();
        return null;
    }

    public final void addStatusListener(@NonNull com.google.android.gms.common.api.p pVar) {
        com.google.android.gms.common.internal.c0.b(pVar != null, "Callback cannot be null.");
        synchronized (this.zae) {
            try {
                if (isReady()) {
                    pVar.a(this.zak);
                } else {
                    this.zag.add(pVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.api.q
    @NonNull
    public final R await(long j2, @NonNull TimeUnit timeUnit) {
        if (j2 > 0) {
            com.google.android.gms.common.internal.c0.h("await must not be called on the UI thread when time is greater than zero.");
        }
        com.google.android.gms.common.internal.c0.l(!this.zal, "Result has already been consumed.");
        com.google.android.gms.common.internal.c0.l(this.zap == null, "Cannot await if then() has been called.");
        try {
            if (!this.zaf.await(j2, timeUnit)) {
                forceFailureUnlessReady(Status.f20589h);
            }
        } catch (InterruptedException unused) {
            forceFailureUnlessReady(Status.f20587f);
        }
        com.google.android.gms.common.internal.c0.l(isReady(), "Result is not ready.");
        return (R) a();
    }

    public final void b(com.google.android.gms.common.api.r rVar) {
        this.zaj = rVar;
        this.zak = rVar.getStatus();
        this.zao = null;
        this.zaf.countDown();
        if (this.zam) {
            this.zah = null;
        } else {
            com.google.android.gms.common.api.s sVar = this.zah;
            if (sVar != null) {
                f fVar = this.zab;
                fVar.removeMessages(2);
                fVar.a(sVar, a());
            }
        }
        ArrayList arrayList = this.zag;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((com.google.android.gms.common.api.p) arrayList.get(i2)).a(this.zak);
        }
        arrayList.clear();
    }

    public void cancel() {
        synchronized (this.zae) {
            try {
                if (!this.zam && !this.zal) {
                    com.google.android.gms.common.internal.n nVar = this.zao;
                    if (nVar != null) {
                        try {
                            com.google.android.gms.common.internal.p0 p0Var = (com.google.android.gms.common.internal.p0) nVar;
                            p0Var.zzC(2, p0Var.zza());
                        } catch (RemoteException unused) {
                        }
                    }
                    zal(this.zaj);
                    this.zam = true;
                    b(createFailedResult(Status.f20590i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract com.google.android.gms.common.api.r createFailedResult(Status status);

    @Deprecated
    public final void forceFailureUnlessReady(@NonNull Status status) {
        synchronized (this.zae) {
            try {
                if (!isReady()) {
                    setResult(createFailedResult(status));
                    this.zan = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isCanceled() {
        boolean z;
        synchronized (this.zae) {
            z = this.zam;
        }
        return z;
    }

    public final boolean isReady() {
        return this.zaf.getCount() == 0;
    }

    public final void setCancelToken(@NonNull com.google.android.gms.common.internal.n nVar) {
        synchronized (this.zae) {
            this.zao = nVar;
        }
    }

    public final void setResult(@NonNull R r) {
        synchronized (this.zae) {
            try {
                if (this.zan || this.zam) {
                    zal(r);
                    return;
                }
                isReady();
                com.google.android.gms.common.internal.c0.l(!isReady(), "Results have already been set");
                com.google.android.gms.common.internal.c0.l(!this.zal, "Result has already been consumed");
                b(r);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setResultCallback(@NonNull com.google.android.gms.common.api.s sVar, long j2, @NonNull TimeUnit timeUnit) {
        synchronized (this.zae) {
            try {
                if (sVar == null) {
                    this.zah = null;
                    return;
                }
                boolean z = true;
                com.google.android.gms.common.internal.c0.l(!this.zal, "Result has already been consumed.");
                if (this.zap != null) {
                    z = false;
                }
                com.google.android.gms.common.internal.c0.l(z, "Cannot set callbacks if then() has been called.");
                if (isCanceled()) {
                    return;
                }
                if (isReady()) {
                    this.zab.a(sVar, a());
                } else {
                    this.zah = sVar;
                    f fVar = this.zab;
                    fVar.sendMessageDelayed(fVar.obtainMessage(2, this), timeUnit.toMillis(j2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NonNull
    public final <S extends com.google.android.gms.common.api.r> com.google.android.gms.common.api.u then(@NonNull com.google.android.gms.common.api.t tVar) {
        r0 r0Var;
        com.google.android.gms.common.internal.c0.l(!this.zal, "Result has already been consumed.");
        synchronized (this.zae) {
            try {
                com.google.android.gms.common.internal.c0.l(this.zap == null, "Cannot call then() twice.");
                com.google.android.gms.common.internal.c0.l(this.zah == null, "Cannot call then() if callbacks are set.");
                com.google.android.gms.common.internal.c0.l(!this.zam, "Cannot call then() if result was canceled.");
                this.zaq = true;
                this.zap = new r0(this.zac);
                r0 r0Var2 = this.zap;
                synchronized (r0Var2.b) {
                    r0Var = new r0(r0Var2.f20666c);
                    r0Var2.f20665a = r0Var;
                }
                if (isReady()) {
                    this.zab.a(this.zap, a());
                } else {
                    this.zah = this.zap;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return r0Var;
    }

    public final boolean zaj() {
        boolean zIsCanceled;
        synchronized (this.zae) {
            try {
                if (((com.google.android.gms.common.api.n) this.zac.get()) == null || !this.zaq) {
                    cancel();
                }
                zIsCanceled = isCanceled();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zIsCanceled;
    }

    public final void zak() {
        boolean z = true;
        if (!this.zaq && !((Boolean) zaa.get()).booleanValue()) {
            z = false;
        }
        this.zaq = z;
    }

    public final /* synthetic */ com.google.android.gms.common.api.r zam() {
        return this.zaj;
    }

    public final void zan(s0 s0Var) {
        this.zai.set(s0Var);
    }

    @NonNull
    public final R await() {
        com.google.android.gms.common.internal.c0.h("await must not be called on the UI thread");
        com.google.android.gms.common.internal.c0.l(!this.zal, "Result has already been consumed");
        com.google.android.gms.common.internal.c0.l(this.zap == null, "Cannot await if then() has been called.");
        try {
            this.zaf.await();
        } catch (InterruptedException unused) {
            forceFailureUnlessReady(Status.f20587f);
        }
        com.google.android.gms.common.internal.c0.l(isReady(), "Result is not ready.");
        return (R) a();
    }

    public final void setResultCallback(com.google.android.gms.common.api.s sVar) {
        synchronized (this.zae) {
            try {
                if (sVar == null) {
                    this.zah = null;
                    return;
                }
                boolean z = true;
                com.google.android.gms.common.internal.c0.l(!this.zal, "Result has already been consumed.");
                if (this.zap != null) {
                    z = false;
                }
                com.google.android.gms.common.internal.c0.l(z, "Cannot set callbacks if then() has been called.");
                if (isCanceled()) {
                    return;
                }
                if (isReady()) {
                    this.zab.a(sVar, a());
                } else {
                    this.zah = sVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
