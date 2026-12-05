package com.google.mlkit.genai.common;

import androidx.annotation.NonNull;
import defpackage.w;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, d2 = {"Lcom/google/mlkit/genai/common/DownloadStatus;", "", "<init>", "()V", "DownloadStarted", "DownloadFailed", "DownloadProgress", "DownloadCompleted", "Lcom/google/mlkit/genai/common/DownloadStatus$DownloadCompleted;", "Lcom/google/mlkit/genai/common/DownloadStatus$DownloadFailed;", "Lcom/google/mlkit/genai/common/DownloadStatus$DownloadProgress;", "Lcom/google/mlkit/genai/common/DownloadStatus$DownloadStarted;", "java.com.google.android.libraries.mlkit.granules.genai.common_mlkit_genai_common"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public abstract class DownloadStatus {

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/google/mlkit/genai/common/DownloadStatus$DownloadCompleted;", "Lcom/google/mlkit/genai/common/DownloadStatus;", "<init>", "()V", "java.com.google.android.libraries.mlkit.granules.genai.common_mlkit_genai_common"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final class DownloadCompleted extends DownloadStatus {

        @NotNull
        public static final DownloadCompleted INSTANCE = new DownloadCompleted();

        private DownloadCompleted() {
            super(null);
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/mlkit/genai/common/DownloadStatus$DownloadFailed;", "Lcom/google/mlkit/genai/common/DownloadStatus;", "e", "Lcom/google/mlkit/genai/common/GenAiException;", "<init>", "(Lcom/google/mlkit/genai/common/GenAiException;)V", "getE", "()Lcom/google/mlkit/genai/common/GenAiException;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "java.com.google.android.libraries.mlkit.granules.genai.common_mlkit_genai_common"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DownloadFailed extends DownloadStatus {

        @NotNull
        private final GenAiException zza;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DownloadFailed(@NonNull GenAiException genAiException) {
            super(null);
            genAiException.getClass();
            this.zza = genAiException;
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GenAiException getZza() {
            return this.zza;
        }

        @NotNull
        public final DownloadFailed copy(@NonNull GenAiException e2) {
            e2.getClass();
            return new DownloadFailed(e2);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DownloadFailed) && Intrinsics.e(this.zza, ((DownloadFailed) other).zza);
        }

        @NotNull
        public final GenAiException getE() {
            return this.zza;
        }

        public int hashCode() {
            return this.zza.hashCode();
        }

        @NotNull
        public String toString() {
            return "DownloadFailed(e=" + this.zza + ")";
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/mlkit/genai/common/DownloadStatus$DownloadProgress;", "Lcom/google/mlkit/genai/common/DownloadStatus;", "totalBytesDownloaded", "", "<init>", "(J)V", "getTotalBytesDownloaded", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "java.com.google.android.libraries.mlkit.granules.genai.common_mlkit_genai_common"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DownloadProgress extends DownloadStatus {
        private final long zza;

        public DownloadProgress(long j2) {
            super(null);
            this.zza = j2;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getZza() {
            return this.zza;
        }

        @NotNull
        public final DownloadProgress copy(long totalBytesDownloaded) {
            return new DownloadProgress(totalBytesDownloaded);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DownloadProgress) && this.zza == ((DownloadProgress) other).zza;
        }

        public final long getTotalBytesDownloaded() {
            return this.zza;
        }

        public int hashCode() {
            long j2 = this.zza;
            return (int) (j2 ^ (j2 >>> 32));
        }

        @NotNull
        public String toString() {
            return w.i(this.zza, ")", new StringBuilder("DownloadProgress(totalBytesDownloaded="));
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/google/mlkit/genai/common/DownloadStatus$DownloadStarted;", "Lcom/google/mlkit/genai/common/DownloadStatus;", "bytesToDownload", "", "<init>", "(J)V", "getBytesToDownload", "()J", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "java.com.google.android.libraries.mlkit.granules.genai.common_mlkit_genai_common"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
    public static final /* data */ class DownloadStarted extends DownloadStatus {
        private final long zza;

        public DownloadStarted(long j2) {
            super(null);
            this.zza = j2;
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getZza() {
            return this.zza;
        }

        @NotNull
        public final DownloadStarted copy(long bytesToDownload) {
            return new DownloadStarted(bytesToDownload);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DownloadStarted) && this.zza == ((DownloadStarted) other).zza;
        }

        public final long getBytesToDownload() {
            return this.zza;
        }

        public int hashCode() {
            long j2 = this.zza;
            return (int) (j2 ^ (j2 >>> 32));
        }

        @NotNull
        public String toString() {
            return w.i(this.zza, ")", new StringBuilder("DownloadStarted(bytesToDownload="));
        }
    }

    public /* synthetic */ DownloadStatus(@NonNull DefaultConstructorMarker defaultConstructorMarker) {
    }

    private DownloadStatus() {
        throw null;
    }
}
