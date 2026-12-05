package com.google.mlkit.genai.common;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public interface DownloadCallback {
    void onDownloadCompleted();

    void onDownloadFailed(@NonNull GenAiException genAiException);

    void onDownloadProgress(long j2);

    void onDownloadStarted(long j2);
}
