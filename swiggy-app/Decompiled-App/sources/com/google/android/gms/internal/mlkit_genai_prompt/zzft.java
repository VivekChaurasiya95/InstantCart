package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.camera.camera2.internal.l;
import androidx.concurrent.futures.j;
import com.google.mlkit.genai.common.GenAiException;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.npci.upi.security.pinactivitycomponent.CLConstants;

/* JADX INFO: loaded from: classes4.dex */
final class zzft extends zzbb {
    final /* synthetic */ zzdj zza;
    final /* synthetic */ zzcz zzb;
    final /* synthetic */ j zzc;
    final /* synthetic */ zzgd zzd;

    public zzft(zzgd zzgdVar, zzdj zzdjVar, zzcz zzczVar, j jVar) {
        this.zza = zzdjVar;
        this.zzb = zzczVar;
        this.zzc = jVar;
        Objects.requireNonNull(zzgdVar);
        this.zzd = zzgdVar;
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbc
    public final void zzb(String str) {
        Executor executor = this.zzd.zzg;
        final zzdj zzdjVar = this.zza;
        final zzcz zzczVar = this.zzb;
        executor.execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfr
            @Override // java.lang.Runnable
            public final void run() {
                zzdjVar.zza(zzczVar);
            }
        });
        this.zzc.b(null);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbc
    public final void zzc(String str, final int i2, String str2) {
        Locale locale = Locale.ENGLISH;
        final zzcx zzcxVarZzc = zzcx.zzc(i2 == 1 ? GenAiException.ErrorCode.NOT_ENOUGH_DISK_SPACE : 0, l.v(androidx.activity.a.r(i2, "Feature ", str, " failed with failure status ", " and error "), str2, CLConstants.DOT_SALT_DELIMETER), null);
        zzgd zzgdVar = this.zzd;
        final zzcz zzczVar = this.zzb;
        final zzdj zzdjVar = this.zza;
        zzgdVar.zzg.execute(new Runnable(this) { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfp
            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i2 != 1 ? 0 : 1;
                zzdjVar.zzb(zzczVar, i3, zzcxVarZzc);
            }
        });
        this.zzc.d(zzcxVarZzc);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbc
    public final void zzd(String str, final long j2) {
        Executor executor = this.zzd.zzg;
        final zzdj zzdjVar = this.zza;
        final zzcz zzczVar = this.zzb;
        executor.execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfs
            @Override // java.lang.Runnable
            public final void run() {
                zzdjVar.zzc(zzczVar, j2);
            }
        });
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzbc
    public final void zze(String str, final long j2) {
        Executor executor = this.zzd.zzg;
        final zzdj zzdjVar = this.zza;
        final zzcz zzczVar = this.zzb;
        executor.execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_genai_prompt.zzfq
            @Override // java.lang.Runnable
            public final void run() {
                zzdjVar.zzd(zzczVar, j2);
            }
        });
    }
}
