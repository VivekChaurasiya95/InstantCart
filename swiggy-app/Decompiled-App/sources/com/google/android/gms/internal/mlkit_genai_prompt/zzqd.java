package com.google.android.gms.internal.mlkit_genai_prompt;

import com.google.mlkit.genai.common.DownloadCallback;
import com.google.mlkit.genai.common.DownloadStatus;
import com.google.mlkit.genai.common.GenAiException;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.n;

/* JADX INFO: loaded from: classes4.dex */
public final class zzqd implements DownloadCallback {
    final /* synthetic */ n zza;

    public zzqd(n nVar) {
        this.zza = nVar;
    }

    @Override // com.google.mlkit.genai.common.DownloadCallback
    public final void onDownloadCompleted() {
        m mVar = (m) this.zza;
        mVar.g(DownloadStatus.DownloadCompleted.INSTANCE);
        mVar.k0(null);
    }

    @Override // com.google.mlkit.genai.common.DownloadCallback
    public final void onDownloadFailed(GenAiException genAiException) {
        genAiException.getClass();
        DownloadStatus.DownloadFailed downloadFailed = new DownloadStatus.DownloadFailed(genAiException);
        m mVar = (m) this.zza;
        mVar.g(downloadFailed);
        mVar.k0(genAiException);
    }

    @Override // com.google.mlkit.genai.common.DownloadCallback
    public final void onDownloadProgress(long j2) {
        ((m) this.zza).g(new DownloadStatus.DownloadProgress(j2));
    }

    @Override // com.google.mlkit.genai.common.DownloadCallback
    public final void onDownloadStarted(long j2) {
        ((m) this.zza).g(new DownloadStatus.DownloadStarted(j2));
    }
}
