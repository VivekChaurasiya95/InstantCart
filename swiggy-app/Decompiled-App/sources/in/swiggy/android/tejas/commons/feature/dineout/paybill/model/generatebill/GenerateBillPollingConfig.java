package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill;

import androidx.appcompat.widget.a1;
import androidx.camera.camera2.internal.l;
import androidx.compose.ui.unit.a;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillPollingConfig;", "", "exponentialBackoff", "", "exponentialBackoffFactor", "", "pollingIntervalSeconds", "", "maxAttempts", "<init>", "(ZFII)V", "getExponentialBackoff", "()Z", "getExponentialBackoffFactor", "()F", "getPollingIntervalSeconds", "()I", "getMaxAttempts", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GenerateBillPollingConfig {
    private final boolean exponentialBackoff;
    private final float exponentialBackoffFactor;
    private final int maxAttempts;
    private final int pollingIntervalSeconds;

    public GenerateBillPollingConfig(boolean z, float f2, int i2, int i3) {
        this.exponentialBackoff = z;
        this.exponentialBackoffFactor = f2;
        this.pollingIntervalSeconds = i2;
        this.maxAttempts = i3;
    }

    public static /* synthetic */ GenerateBillPollingConfig copy$default(GenerateBillPollingConfig generateBillPollingConfig, boolean z, float f2, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            z = generateBillPollingConfig.exponentialBackoff;
        }
        if ((i4 & 2) != 0) {
            f2 = generateBillPollingConfig.exponentialBackoffFactor;
        }
        if ((i4 & 4) != 0) {
            i2 = generateBillPollingConfig.pollingIntervalSeconds;
        }
        if ((i4 & 8) != 0) {
            i3 = generateBillPollingConfig.maxAttempts;
        }
        return generateBillPollingConfig.copy(z, f2, i2, i3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getExponentialBackoff() {
        return this.exponentialBackoff;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getExponentialBackoffFactor() {
        return this.exponentialBackoffFactor;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPollingIntervalSeconds() {
        return this.pollingIntervalSeconds;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    @NotNull
    public final GenerateBillPollingConfig copy(boolean exponentialBackoff, float exponentialBackoffFactor, int pollingIntervalSeconds, int maxAttempts) {
        return new GenerateBillPollingConfig(exponentialBackoff, exponentialBackoffFactor, pollingIntervalSeconds, maxAttempts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerateBillPollingConfig)) {
            return false;
        }
        GenerateBillPollingConfig generateBillPollingConfig = (GenerateBillPollingConfig) other;
        return this.exponentialBackoff == generateBillPollingConfig.exponentialBackoff && Float.compare(this.exponentialBackoffFactor, generateBillPollingConfig.exponentialBackoffFactor) == 0 && this.pollingIntervalSeconds == generateBillPollingConfig.pollingIntervalSeconds && this.maxAttempts == generateBillPollingConfig.maxAttempts;
    }

    public final boolean getExponentialBackoff() {
        return this.exponentialBackoff;
    }

    public final float getExponentialBackoffFactor() {
        return this.exponentialBackoffFactor;
    }

    public final int getMaxAttempts() {
        return this.maxAttempts;
    }

    public final int getPollingIntervalSeconds() {
        return this.pollingIntervalSeconds;
    }

    public int hashCode() {
        return Integer.hashCode(this.maxAttempts) + l.b(this.pollingIntervalSeconds, a1.c(this.exponentialBackoffFactor, Boolean.hashCode(this.exponentialBackoff) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        boolean z = this.exponentialBackoff;
        float f2 = this.exponentialBackoffFactor;
        int i2 = this.pollingIntervalSeconds;
        int i3 = this.maxAttempts;
        StringBuilder sb = new StringBuilder("GenerateBillPollingConfig(exponentialBackoff=");
        sb.append(z);
        sb.append(", exponentialBackoffFactor=");
        sb.append(f2);
        sb.append(", pollingIntervalSeconds=");
        return a.h(i2, i3, ", maxAttempts=", ")", sb);
    }
}
