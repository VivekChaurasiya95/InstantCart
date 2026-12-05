package com.google.android.gms.internal.mlkit_genai_prompt;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
final class zzmo implements Runnable {
    final Future zza;
    final zzmn zzb;

    public zzmo(Future future, zzmn zzmnVar) {
        this.zza = future;
        this.zzb = zzmnVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable thZza;
        Future future = this.zza;
        if ((future instanceof zznk) && (thZza = zznl.zza((zznk) future)) != null) {
            this.zzb.zza(thZza);
            return;
        }
        try {
            this.zzb.zzb(zzmp.zzh(future));
        } catch (ExecutionException e2) {
            this.zzb.zza(e2.getCause());
        } catch (Throwable th) {
            this.zzb.zza(th);
        }
    }

    public final String toString() {
        zzis zzisVarZza = zziu.zza(this);
        zzisVarZza.zzc(this.zzb);
        return zzisVarZza.toString();
    }
}
