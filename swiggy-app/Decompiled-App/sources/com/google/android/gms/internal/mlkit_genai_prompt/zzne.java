package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.concurrent.Callable;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
final class zzne extends zznb implements ScheduledExecutorService, AutoCloseable, zzmz {
    final ScheduledExecutorService zza;

    public zzne(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        this.zza = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzmb, java.lang.AutoCloseable, com.google.android.gms.internal.mlkit_genai_prompt.zzmz
    public final /* synthetic */ void close() {
        if (this == ForkJoinPool.commonPool() || isTerminated()) {
            return;
        }
        shutdown();
        boolean zAwaitTermination = false;
        boolean z = false;
        while (!zAwaitTermination) {
            try {
                zAwaitTermination = awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    shutdownNow();
                }
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Runnable runnable, long j2, TimeUnit timeUnit) {
        ScheduledExecutorService scheduledExecutorService = this.zza;
        zznj zznjVarZza = zznj.zza(runnable, null);
        return new zznc(zznjVarZza, scheduledExecutorService.schedule(zznjVarZza, j2, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j2, long j3, TimeUnit timeUnit) {
        zznd zzndVar = new zznd(runnable);
        return new zznc(zzndVar, this.zza.scheduleAtFixedRate(zzndVar, j2, j3, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j2, long j3, TimeUnit timeUnit) {
        zznd zzndVar = new zznd(runnable);
        return new zznc(zzndVar, this.zza.scheduleWithFixedDelay(zzndVar, j2, j3, timeUnit));
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public final /* bridge */ /* synthetic */ ScheduledFuture schedule(Callable callable, long j2, TimeUnit timeUnit) {
        zznj zznjVar = new zznj(callable);
        return new zznc(zznjVar, this.zza.schedule(zznjVar, j2, timeUnit));
    }
}
