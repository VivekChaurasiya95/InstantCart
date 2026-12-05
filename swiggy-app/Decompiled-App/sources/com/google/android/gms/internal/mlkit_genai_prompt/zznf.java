package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class zznf {
    public static zzmz zza(ExecutorService executorService) {
        if (executorService instanceof zzmz) {
            return (zzmz) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new zzne((ScheduledExecutorService) executorService) : new zznb(executorService);
    }

    public static Executor zzb() {
        return zzmg.INSTANCE;
    }

    public static Executor zzc(final Executor executor, final zzlv zzlvVar) {
        executor.getClass();
        return executor == zzmg.INSTANCE ? executor : new Executor() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzna
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                zznf.zzd(executor, zzlvVar, runnable);
            }
        };
    }

    public static /* synthetic */ void zzd(Executor executor, zzlv zzlvVar, Runnable runnable) {
        try {
            executor.execute(runnable);
        } catch (RejectedExecutionException e2) {
            zzlvVar.zzl(e2);
        }
    }
}
