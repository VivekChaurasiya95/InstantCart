package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import androidx.concurrent.futures.j;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzfy extends zzba {
    final /* synthetic */ zzdj zza;
    final /* synthetic */ zzcz zzb;
    final /* synthetic */ j zzc;
    final /* synthetic */ zzgd zzd;

    public zzfy(zzgd zzgdVar, zzdj zzdjVar, zzcz zzczVar, j jVar) {
        this.zza = zzdjVar;
        this.zzb = zzczVar;
        this.zzc = jVar;
        Objects.requireNonNull(zzgdVar);
        this.zzd = zzgdVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbd
    public final void zzb(String str) {
        Executor executor = this.zzd.zzg;
        final zzdj zzdjVar = this.zza;
        final zzcz zzczVar = this.zzb;
        executor.execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfw
            @Override // java.lang.Runnable
            public final void run() {
                zzdjVar.zza(zzczVar);
            }
        });
        this.zzc.b(null);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbd
    public final void zzc(String str, String str2) {
        Locale locale = Locale.ENGLISH;
        final zzcx zzcxVarZzc = zzcx.zzc(0, l.q("Feature ", str, " failed with failure ", str2, CLConstants.DOT_SALT_DELIMETER), null);
        Executor executor = this.zzd.zzg;
        final zzdj zzdjVar = this.zza;
        final zzcz zzczVar = this.zzb;
        executor.execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfx
            @Override // java.lang.Runnable
            public final void run() {
                zzdjVar.zzb(zzczVar, 0, zzcxVarZzc);
            }
        });
        this.zzc.d(zzcxVarZzc);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbd
    public final void zzd(String str, final long j2) {
        Executor executor = this.zzd.zzg;
        final zzdj zzdjVar = this.zza;
        final zzcz zzczVar = this.zzb;
        executor.execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfv
            @Override // java.lang.Runnable
            public final void run() {
                zzdjVar.zzc(zzczVar, j2);
            }
        });
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbd
    public final void zze(String str, final long j2) {
        Executor executor = this.zzd.zzg;
        final zzdj zzdjVar = this.zza;
        final zzcz zzczVar = this.zzb;
        executor.execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfu
            @Override // java.lang.Runnable
            public final void run() {
                zzdjVar.zzd(zzczVar, j2);
            }
        });
    }
}
