package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzdd;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes4.dex */
public final class d1 extends FutureTask implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f21382a;
    public final boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f21383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f21384d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(a1 a1Var, Callable callable, boolean z) {
        super(zzdd.zza().zza(callable));
        this.f21384d = a1Var;
        long andIncrement = a1.f21323l.getAndIncrement();
        this.f21382a = andIncrement;
        this.f21383c = "Task exception on worker thread";
        this.b = z;
        if (andIncrement == Long.MAX_VALUE) {
            a1Var.zzj().f21443g.b("Tasks index overflow");
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d1 d1Var = (d1) obj;
        boolean z = d1Var.b;
        boolean z2 = this.b;
        if (z2 != z) {
            return z2 ? -1 : 1;
        }
        long j2 = d1Var.f21382a;
        long j3 = this.f21382a;
        if (j3 < j2) {
            return -1;
        }
        if (j3 > j2) {
            return 1;
        }
        this.f21384d.zzj().f21444h.c("Two tasks share the same index. index", Long.valueOf(j3));
        return 0;
    }

    @Override // java.util.concurrent.FutureTask
    public final void setException(Throwable th) {
        this.f21384d.zzj().f21443g.c(this.f21383c, th);
        super.setException(th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(a1 a1Var, Runnable runnable, boolean z, String str) {
        super(zzdd.zza().zza(runnable), null);
        this.f21384d = a1Var;
        long andIncrement = a1.f21323l.getAndIncrement();
        this.f21382a = andIncrement;
        this.f21383c = str;
        this.b = z;
        if (andIncrement == Long.MAX_VALUE) {
            a1Var.zzj().f21443g.b("Tasks index overflow");
        }
    }
}
