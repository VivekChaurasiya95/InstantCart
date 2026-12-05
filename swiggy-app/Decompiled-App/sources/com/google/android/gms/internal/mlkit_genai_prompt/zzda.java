package com.google.android.gms.internal.mlkit_genai_prompt;

import android.content.Context;
import com.google.gson.internal.c;
import defpackage.e;
import j$.time.Duration;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
final class zzda extends zzct {
    private Context zza;
    private ExecutorService zzb;
    private Executor zzc;
    private boolean zzd;
    private Duration zze;
    private ScheduledExecutorService zzf;
    private Optional zzg = Optional.empty();
    private byte zzh;

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzct
    public final zzct zza(Optional optional) {
        if (optional != null) {
            this.zzg = optional;
            return this;
        }
        c.s("Null autoDownloadEnabled");
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzct
    public final zzct zzb(ScheduledExecutorService scheduledExecutorService) {
        if (scheduledExecutorService != null) {
            this.zzf = scheduledExecutorService;
            return this;
        }
        c.s("Null autoUnbindScheduledExecutor");
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzct
    public final zzct zzc(Duration duration) {
        if (duration != null) {
            this.zze = duration;
            return this;
        }
        c.s("Null autoUnbindTimeoutMs");
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzct
    public final zzct zzd(boolean z) {
        this.zzd = true;
        this.zzh = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzct
    public final zzct zze(Executor executor) {
        if (executor != null) {
            this.zzc = executor;
            return this;
        }
        c.s("Null callbackExecutor");
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzct
    public final zzct zzf(ExecutorService executorService) {
        if (executorService != null) {
            this.zzb = executorService;
            return this;
        }
        c.s("Null workerExecutor");
        return null;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzct
    public final zzcw zzg() {
        Context context;
        ExecutorService executorService;
        Executor executor;
        Duration duration;
        ScheduledExecutorService scheduledExecutorService;
        if (this.zzh == 1 && (context = this.zza) != null && (executorService = this.zzb) != null && (executor = this.zzc) != null && (duration = this.zze) != null && (scheduledExecutorService = this.zzf) != null) {
            return new zzdc(context, executorService, executor, this.zzd, duration, scheduledExecutorService, this.zzg, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" context");
        }
        if (this.zzb == null) {
            sb.append(" workerExecutor");
        }
        if (this.zzc == null) {
            sb.append(" callbackExecutor");
        }
        if (this.zzh == 0) {
            sb.append(" bindImportantEnabled");
        }
        if (this.zze == null) {
            sb.append(" autoUnbindTimeoutMs");
        }
        if (this.zzf == null) {
            sb.append(" autoUnbindScheduledExecutor");
        }
        e.f("Missing required properties:".concat(sb.toString()));
        return null;
    }

    public final zzct zzh(Context context) {
        if (context != null) {
            this.zza = context;
            return this;
        }
        c.s("Null context");
        return null;
    }
}
