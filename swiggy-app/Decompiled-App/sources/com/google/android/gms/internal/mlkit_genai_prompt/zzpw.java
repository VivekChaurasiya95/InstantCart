package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.common.DownloadCallback;
import com.google.mlkit.genai.common.GenAiException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.s;
import kotlinx.coroutines.t;

/* JADX INFO: loaded from: classes4.dex */
public final class zzpw implements DownloadCallback {
    final /* synthetic */ boolean zza;
    final /* synthetic */ DownloadCallback zzb;
    final /* synthetic */ s zzc;
    final /* synthetic */ zzpx zzd;
    final /* synthetic */ zzamc zze;
    final /* synthetic */ Function0 zzf;

    public zzpw(boolean z, DownloadCallback downloadCallback, s sVar, zzpx zzpxVar, zzamc zzamcVar, Function0 function0) {
        this.zza = z;
        this.zzb = downloadCallback;
        this.zzc = sVar;
        this.zzd = zzpxVar;
        this.zze = zzamcVar;
        this.zzf = function0;
    }

    @Override // com.google.mlkit.genai.common.DownloadCallback
    public final void onDownloadCompleted() {
        this.zzf.invoke();
    }

    @Override // com.google.mlkit.genai.common.DownloadCallback
    public final void onDownloadFailed(GenAiException genAiException) {
        genAiException.getClass();
        s sVar = this.zzc;
        if (sVar != null) {
            ((t) sVar).i0(genAiException);
        }
        this.zzd.zzk(this.zze, genAiException, this.zzb);
        this.zzf.invoke();
    }

    @Override // com.google.mlkit.genai.common.DownloadCallback
    public final void onDownloadProgress(long j2) {
        if (this.zza) {
            this.zzb.onDownloadProgress(j2);
        }
    }

    @Override // com.google.mlkit.genai.common.DownloadCallback
    public final void onDownloadStarted(long j2) {
        if (this.zza) {
            this.zzb.onDownloadStarted(j2);
        }
        s sVar = this.zzc;
        if (sVar != null) {
            ((t) sVar).W(Unit.f87273a);
        }
    }
}
