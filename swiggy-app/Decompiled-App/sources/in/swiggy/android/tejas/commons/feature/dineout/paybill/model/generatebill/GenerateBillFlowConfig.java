package in.swiggy.android.tejas.commons.feature.dineout.paybill.model.generatebill;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillFlowConfig;", "", "billPollingConfig", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillPollingConfig;", "pendingStateConfig", "Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillPendingStateConfig;", "<init>", "(Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillPollingConfig;Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillPendingStateConfig;)V", "getBillPollingConfig", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillPollingConfig;", "getPendingStateConfig", "()Lin/swiggy/android/tejas/commons/feature/dineout/paybill/model/generatebill/GenerateBillPendingStateConfig;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class GenerateBillFlowConfig {
    private final GenerateBillPollingConfig billPollingConfig;
    private final GenerateBillPendingStateConfig pendingStateConfig;

    public GenerateBillFlowConfig(GenerateBillPollingConfig generateBillPollingConfig, GenerateBillPendingStateConfig generateBillPendingStateConfig) {
        this.billPollingConfig = generateBillPollingConfig;
        this.pendingStateConfig = generateBillPendingStateConfig;
    }

    public static /* synthetic */ GenerateBillFlowConfig copy$default(GenerateBillFlowConfig generateBillFlowConfig, GenerateBillPollingConfig generateBillPollingConfig, GenerateBillPendingStateConfig generateBillPendingStateConfig, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            generateBillPollingConfig = generateBillFlowConfig.billPollingConfig;
        }
        if ((i2 & 2) != 0) {
            generateBillPendingStateConfig = generateBillFlowConfig.pendingStateConfig;
        }
        return generateBillFlowConfig.copy(generateBillPollingConfig, generateBillPendingStateConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final GenerateBillPollingConfig getBillPollingConfig() {
        return this.billPollingConfig;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GenerateBillPendingStateConfig getPendingStateConfig() {
        return this.pendingStateConfig;
    }

    @NotNull
    public final GenerateBillFlowConfig copy(GenerateBillPollingConfig billPollingConfig, GenerateBillPendingStateConfig pendingStateConfig) {
        return new GenerateBillFlowConfig(billPollingConfig, pendingStateConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenerateBillFlowConfig)) {
            return false;
        }
        GenerateBillFlowConfig generateBillFlowConfig = (GenerateBillFlowConfig) other;
        return Intrinsics.e(this.billPollingConfig, generateBillFlowConfig.billPollingConfig) && Intrinsics.e(this.pendingStateConfig, generateBillFlowConfig.pendingStateConfig);
    }

    public final GenerateBillPollingConfig getBillPollingConfig() {
        return this.billPollingConfig;
    }

    public final GenerateBillPendingStateConfig getPendingStateConfig() {
        return this.pendingStateConfig;
    }

    public int hashCode() {
        GenerateBillPollingConfig generateBillPollingConfig = this.billPollingConfig;
        int iHashCode = (generateBillPollingConfig == null ? 0 : generateBillPollingConfig.hashCode()) * 31;
        GenerateBillPendingStateConfig generateBillPendingStateConfig = this.pendingStateConfig;
        return iHashCode + (generateBillPendingStateConfig != null ? generateBillPendingStateConfig.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GenerateBillFlowConfig(billPollingConfig=" + this.billPollingConfig + ", pendingStateConfig=" + this.pendingStateConfig + ")";
    }
}
