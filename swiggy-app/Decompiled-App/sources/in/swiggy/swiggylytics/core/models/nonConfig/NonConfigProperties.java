package in.swiggy.swiggylytics.core.models.nonConfig;

import androidx.camera.camera2.internal.l;
import com.google.gson.annotations.SerializedName;
import com.payu.payuanalytics.analytics.utils.PayUAnalyticsConstant;
import defpackage.w;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\u000b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0004\u001a\u0004\b\u0003\u0010\u0006R\u001a\u0010\r\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010\u0004\u001a\u0004\b\b\u0010\u0006R\u001a\u0010\u0010\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u0004\u001a\u0004\b\u000f\u0010\u0006¨\u0006\u0011"}, d2 = {"Lin/swiggy/swiggylytics/core/models/nonConfig/NonConfigProperties;", "", "", "a", "I", "c", "()I", "maxInMemory", "b", "getRetryTimes", "retryTimes", "backgroundBatchSize", PayUAnalyticsConstant.PA_CT_DATA_PARAM, "batchSize", "e", "getRejectEventAfterDays", "rejectEventAfterDays", "swiggylytics"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class NonConfigProperties {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @SerializedName("max_in_memory")
    private final int maxInMemory = 100;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("retry_times")
    private final int retryTimes = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @SerializedName("background_batch_size")
    private final int backgroundBatchSize = 50;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @SerializedName("batch_size")
    private final int batchSize = 15;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @SerializedName("reject_event_after_days")
    private final int rejectEventAfterDays = 1;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getBackgroundBatchSize() {
        return this.backgroundBatchSize;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getBatchSize() {
        return this.batchSize;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getMaxInMemory() {
        return this.maxInMemory;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NonConfigProperties)) {
            return false;
        }
        NonConfigProperties nonConfigProperties = (NonConfigProperties) obj;
        return this.maxInMemory == nonConfigProperties.maxInMemory && this.retryTimes == nonConfigProperties.retryTimes && this.backgroundBatchSize == nonConfigProperties.backgroundBatchSize && this.batchSize == nonConfigProperties.batchSize && this.rejectEventAfterDays == nonConfigProperties.rejectEventAfterDays;
    }

    public final int hashCode() {
        return Integer.hashCode(this.rejectEventAfterDays) + l.b(this.batchSize, l.b(this.backgroundBatchSize, l.b(this.retryTimes, Integer.hashCode(this.maxInMemory) * 31, 31), 31), 31);
    }

    public final String toString() {
        int i2 = this.maxInMemory;
        int i3 = this.retryTimes;
        int i4 = this.backgroundBatchSize;
        int i5 = this.batchSize;
        int i6 = this.rejectEventAfterDays;
        StringBuilder sbU = w.u("NonConfigProperties(maxInMemory=", ", retryTimes=", i2, i3, ", backgroundBatchSize=");
        l.B(i4, i5, ", batchSize=", ", rejectEventAfterDays=", sbU);
        return l.r(sbU, i6, ")");
    }
}
