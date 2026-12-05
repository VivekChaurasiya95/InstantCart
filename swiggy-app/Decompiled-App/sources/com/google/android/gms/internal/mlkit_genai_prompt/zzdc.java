package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import androidx.camera.camera2.internal.l;
import defpackage.w;
import j$.time.Duration;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
final class zzdc extends zzcw {
    private final Context zza;
    private final ExecutorService zzb;
    private final Executor zzc;
    private final boolean zzd;
    private final Duration zze;
    private final ScheduledExecutorService zzf;
    private final Optional zzg;

    public /* synthetic */ zzdc(Context context, ExecutorService executorService, Executor executor, boolean z, Duration duration, ScheduledExecutorService scheduledExecutorService, Optional optional, zzdb zzdbVar) {
        this.zza = context;
        this.zzb = executorService;
        this.zzc = executor;
        this.zzd = z;
        this.zze = duration;
        this.zzf = scheduledExecutorService;
        this.zzg = optional;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcw) {
            zzcw zzcwVar = (zzcw) obj;
            if (this.zza.equals(zzcwVar.zza()) && this.zzb.equals(zzcwVar.zzf()) && this.zzc.equals(zzcwVar.zze()) && this.zzd == zzcwVar.zzh() && this.zze.equals(zzcwVar.zzc()) && this.zzf.equals(zzcwVar.zzg()) && this.zzg.equals(zzcwVar.zzd())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.zzg.hashCode() ^ ((((((((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ (true != this.zzd ? 1237 : 1231)) * 1000003) ^ this.zze.hashCode()) * 1000003) ^ this.zzf.hashCode()) * 1000003);
    }

    public final String toString() {
        Optional optional = this.zzg;
        ScheduledExecutorService scheduledExecutorService = this.zzf;
        Duration duration = this.zze;
        Executor executor = this.zzc;
        ExecutorService executorService = this.zzb;
        String string = this.zza.toString();
        String string2 = executorService.toString();
        String string3 = executor.toString();
        String string4 = duration.toString();
        String string5 = scheduledExecutorService.toString();
        String strValueOf = String.valueOf(optional);
        StringBuilder sbW = w.w("AiCoreClientOptions{context=", string, ", workerExecutor=", string2, ", callbackExecutor=");
        sbW.append(string3);
        sbW.append(", bindImportantEnabled=");
        androidx.compose.ui.unit.a.B(sbW, this.zzd, ", autoUnbindTimeoutMs=", string4, ", autoUnbindScheduledExecutor=");
        return l.w(sbW, string5, ", autoDownloadEnabled=", strValueOf, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcw
    public final Context zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcw
    public final Duration zzc() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcw
    public final Optional zzd() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcw
    public final Executor zze() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcw
    public final ExecutorService zzf() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcw
    public final ScheduledExecutorService zzg() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzcw
    public final boolean zzh() {
        return this.zzd;
    }
}
