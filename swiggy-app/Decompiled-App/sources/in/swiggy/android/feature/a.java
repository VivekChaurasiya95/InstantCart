package in.swiggy.android.feature;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.newrelic.agent.android.sessionReplay.compose.ComposeSessionReplayConstants;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import in.swiggy.android.feature.featureFlags.impl.LaunchSafeFeatureFlags;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\f\u0010\u0006R\u001a\u0010\u000f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u001a\u0010\u0012\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u000e\u0010\u0006R\u001a\u0010\u0014\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0004\u001a\u0004\b\u0010\u0010\u0006R\u001a\u0010\u0016\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\u0015\u0010\u0006R\u001a\u0010\u0017\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0004\u001a\u0004\b\u0013\u0010\u0006R\u001a\u0010\u0018\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006¨\u0006\u0019"}, d2 = {"Lin/swiggy/android/feature/a;", "", "", "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "maxPages", "b", "j", "uploadHalfCardLottieUrl", "c", "h", "pollingDurationMs", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "allowedMimeTypes", "e", "fileLimit", "fileSizeLimitMB", "g", "individualFileSizeMB", "i", "successLottieUrl", "parallelismCount", "allowMultipleFiles", "instamart-print"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("max_pages")
    @NotNull
    private final String maxPages;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("upload_half_card_lottie_url")
    @NotNull
    private final String uploadHalfCardLottieUrl;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("polling_duration_ms")
    @NotNull
    private final String pollingDurationMs;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("allowed_mime_types")
    @NotNull
    private final String allowedMimeTypes;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("file_limit")
    @NotNull
    private final String fileLimit;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @SerializedName("file_size_limit_mb")
    @NotNull
    private final String fileSizeLimitMB;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @SerializedName("individual_file_size_mb")
    @NotNull
    private final String individualFileSizeMB;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @SerializedName("success_lottie_url")
    @NotNull
    private final String successLottieUrl;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @SerializedName("parallelism_count")
    @NotNull
    private final String parallelismCount;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @SerializedName("allow_multiple_files")
    @NotNull
    private final String allowMultipleFiles;

    public a(int i2) {
        this.maxPages = ComposeSessionReplayConstants.CSS.WEIGHT_LIGHT;
        this.uploadHalfCardLottieUrl = "https://instamart-media-assets.swiggy.com/instamart-print-store/printer-loader.json";
        this.pollingDurationMs = "30000";
        this.allowedMimeTypes = "application/pdf,image/*";
        this.fileLimit = "30";
        this.fileSizeLimitMB = "100";
        this.individualFileSizeMB = "25";
        this.successLottieUrl = "https://instamart-media-assets.swiggy.com/IM-PD-Assets/Print-Store/Success_Lottie.json";
        this.parallelismCount = LaunchSafeFeatureFlags.PRE_LAUNCH_CRASH_QUEUE_SIZE_DEFAULT;
        this.allowMultipleFiles = "true";
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAllowMultipleFiles() {
        return this.allowMultipleFiles;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getAllowedMimeTypes() {
        return this.allowedMimeTypes;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFileLimit() {
        return this.fileLimit;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getFileSizeLimitMB() {
        return this.fileSizeLimitMB;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIndividualFileSizeMB() {
        return this.individualFileSizeMB;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.maxPages, aVar.maxPages) && Intrinsics.e(this.uploadHalfCardLottieUrl, aVar.uploadHalfCardLottieUrl) && Intrinsics.e(this.pollingDurationMs, aVar.pollingDurationMs) && Intrinsics.e(this.allowedMimeTypes, aVar.allowedMimeTypes) && Intrinsics.e(this.fileLimit, aVar.fileLimit) && Intrinsics.e(this.fileSizeLimitMB, aVar.fileSizeLimitMB) && Intrinsics.e(this.individualFileSizeMB, aVar.individualFileSizeMB) && Intrinsics.e(this.successLottieUrl, aVar.successLottieUrl) && Intrinsics.e(this.parallelismCount, aVar.parallelismCount) && Intrinsics.e(this.allowMultipleFiles, aVar.allowMultipleFiles);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getMaxPages() {
        return this.maxPages;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getParallelismCount() {
        return this.parallelismCount;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getPollingDurationMs() {
        return this.pollingDurationMs;
    }

    public final int hashCode() {
        return this.allowMultipleFiles.hashCode() + w.b(w.b(w.b(w.b(w.b(w.b(w.b(w.b(this.maxPages.hashCode() * 31, 31, this.uploadHalfCardLottieUrl), 31, this.pollingDurationMs), 31, this.allowedMimeTypes), 31, this.fileLimit), 31, this.fileSizeLimitMB), 31, this.individualFileSizeMB), 31, this.successLottieUrl), 31, this.parallelismCount);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getSuccessLottieUrl() {
        return this.successLottieUrl;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getUploadHalfCardLottieUrl() {
        return this.uploadHalfCardLottieUrl;
    }

    public final String toString() {
        String str = this.maxPages;
        String str2 = this.uploadHalfCardLottieUrl;
        String str3 = this.pollingDurationMs;
        String str4 = this.allowedMimeTypes;
        String str5 = this.fileLimit;
        String str6 = this.fileSizeLimitMB;
        String str7 = this.individualFileSizeMB;
        String str8 = this.successLottieUrl;
        String str9 = this.parallelismCount;
        String str10 = this.allowMultipleFiles;
        StringBuilder sbW = w.w("PrintFeatureFlagConfig(maxPages=", str, ", uploadHalfCardLottieUrl=", str2, ", pollingDurationMs=");
        androidx.compose.ui.unit.a.z(sbW, str3, ", allowedMimeTypes=", str4, ", fileLimit=");
        androidx.compose.ui.unit.a.z(sbW, str5, ", fileSizeLimitMB=", str6, ", individualFileSizeMB=");
        androidx.compose.ui.unit.a.z(sbW, str7, ", successLottieUrl=", str8, ", parallelismCount=");
        return l.w(sbW, str9, ", allowMultipleFiles=", str10, ")");
    }

    public a() {
        this(0);
    }
}
