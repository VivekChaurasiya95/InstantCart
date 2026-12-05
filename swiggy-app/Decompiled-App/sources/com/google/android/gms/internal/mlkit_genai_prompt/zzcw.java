package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import j$.time.Duration;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzcw {
    public static zzct zzb(Context context) {
        ExecutorService executorServiceNewCachedThreadPool = Executors.newCachedThreadPool(new zzcv("AiCoreClientWorker"));
        zzda zzdaVar = new zzda();
        zzdaVar.zzh(context);
        zzdaVar.zze(zzcu.zza);
        zzdaVar.zzf(executorServiceNewCachedThreadPool);
        zzdaVar.zzd(true);
        zzdaVar.zzc(Duration.ZERO);
        zzdaVar.zzb(zzcs.zza);
        zzdaVar.zza(Optional.empty());
        return zzdaVar;
    }

    public abstract Context zza();

    public abstract Duration zzc();

    public abstract Optional zzd();

    public abstract Executor zze();

    public abstract ExecutorService zzf();

    public abstract ScheduledExecutorService zzg();

    public abstract boolean zzh();
}
