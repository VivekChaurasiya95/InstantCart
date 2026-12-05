package com.google.android.gms.internal.mlkit_genai_prompt;

import android.annotation.SuppressLint;
import com.google.mlkit.genai.common.DownloadCallback;
import com.google.mlkit.genai.common.GenAiException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzalt implements zzdj {
    final /* synthetic */ DownloadCallback zza;

    public zzalt(zzaly zzalyVar, DownloadCallback downloadCallback) {
        this.zza = downloadCallback;
        Objects.requireNonNull(zzalyVar);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdj
    public final void zza(zzcz zzczVar) {
        this.zza.onDownloadCompleted();
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdj
    @SuppressLint({"WrongConstant"})
    public final void zzb(zzcz zzczVar, int i2, zzcx zzcxVar) {
        this.zza.onDownloadFailed(new GenAiException(zzcxVar, zzcxVar.zza()));
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdj
    public final void zzc(zzcz zzczVar, long j2) {
        this.zza.onDownloadProgress(j2);
    }

    @Override // com.google.android.gms.internal.mlkit_genai_prompt.zzdj
    public final void zzd(zzcz zzczVar, long j2) {
        this.zza.onDownloadStarted(j2);
    }
}
