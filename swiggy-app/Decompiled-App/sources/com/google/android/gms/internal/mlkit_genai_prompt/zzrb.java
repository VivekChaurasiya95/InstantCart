package com.google.android.gms.internal.mlkit_genai_prompt;

import androidx.work.impl.model.p;
import com.google.mlkit.genai.common.DownloadCallback;
import com.google.mlkit.genai.common.DownloadStatus;
import kotlin.Unit;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.h;

/* JADX INFO: loaded from: classes4.dex */
final class zzrb implements h {
    final /* synthetic */ DownloadCallback zza;

    public zzrb(DownloadCallback downloadCallback) {
        this.zza = downloadCallback;
    }

    @Override // kotlinx.coroutines.flow.h
    public final Object emit(Object obj, d dVar) {
        DownloadStatus downloadStatus = (DownloadStatus) obj;
        if (downloadStatus instanceof DownloadStatus.DownloadStarted) {
            this.zza.onDownloadStarted(((DownloadStatus.DownloadStarted) downloadStatus).getBytesToDownload());
        } else if (downloadStatus instanceof DownloadStatus.DownloadProgress) {
            this.zza.onDownloadProgress(((DownloadStatus.DownloadProgress) downloadStatus).getTotalBytesDownloaded());
        } else if (downloadStatus instanceof DownloadStatus.DownloadFailed) {
            this.zza.onDownloadFailed(((DownloadStatus.DownloadFailed) downloadStatus).getE());
        } else {
            if (!(downloadStatus instanceof DownloadStatus.DownloadCompleted)) {
                p.j();
                return null;
            }
            this.zza.onDownloadCompleted();
        }
        return Unit.f87273a;
    }
}
