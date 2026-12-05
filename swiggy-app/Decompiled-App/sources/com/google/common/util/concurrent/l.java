package com.google.common.util.concurrent;

import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends in.swiggy.android.foodcartcommons.services.c implements ScheduledFuture, j, Future {
    public final AbstractFuture b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScheduledFuture f23146c;

    public l(AbstractFuture abstractFuture, ScheduledFuture scheduledFuture) {
        super(7);
        this.b = abstractFuture;
        this.f23146c = scheduledFuture;
    }

    @Override // com.google.common.util.concurrent.j
    public final void addListener(Runnable runnable, Executor executor) {
        this.b.addListener(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zL0 = l0(z);
        if (zL0) {
            this.f23146c.cancel(z);
        }
        return zL0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Delayed delayed) {
        return this.f23146c.compareTo(delayed);
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        return this.b.get();
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f23146c.getDelay(timeUnit);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.b.isDone();
    }

    public final boolean l0(boolean z) {
        return this.b.cancel(z);
    }

    @Override // in.swiggy.android.foodcartcommons.services.c
    public final Object p() {
        return this.b;
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j2, TimeUnit timeUnit) {
        return this.b.get(j2, timeUnit);
    }
}
