package in.swiggy.android.tejas.commons.feature.referral.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralConfig;", "", "dynamicValues", "", "Lin/swiggy/android/tejas/commons/feature/referral/model/ReferralDynamicValues;", "aspectRatio", "", "<init>", "(Ljava/util/List;F)V", "getDynamicValues", "()Ljava/util/List;", "getAspectRatio", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class ReferralConfig {

    @SerializedName("aspect_ratio")
    private final float aspectRatio;

    @SerializedName("dynamic_values")
    private final List<ReferralDynamicValues> dynamicValues;

    public ReferralConfig(List<ReferralDynamicValues> list, float f2) {
        this.dynamicValues = list;
        this.aspectRatio = f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReferralConfig copy$default(ReferralConfig referralConfig, List list, float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = referralConfig.dynamicValues;
        }
        if ((i2 & 2) != 0) {
            f2 = referralConfig.aspectRatio;
        }
        return referralConfig.copy(list, f2);
    }

    public final List<ReferralDynamicValues> component1() {
        return this.dynamicValues;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    @NotNull
    public final ReferralConfig copy(List<ReferralDynamicValues> dynamicValues, float aspectRatio) {
        return new ReferralConfig(dynamicValues, aspectRatio);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReferralConfig)) {
            return false;
        }
        ReferralConfig referralConfig = (ReferralConfig) other;
        return Intrinsics.e(this.dynamicValues, referralConfig.dynamicValues) && Float.compare(this.aspectRatio, referralConfig.aspectRatio) == 0;
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final List<ReferralDynamicValues> getDynamicValues() {
        return this.dynamicValues;
    }

    public int hashCode() {
        List<ReferralDynamicValues> list = this.dynamicValues;
        return Float.hashCode(this.aspectRatio) + ((list == null ? 0 : list.hashCode()) * 31);
    }

    @NotNull
    public String toString() {
        return "ReferralConfig(dynamicValues=" + this.dynamicValues + ", aspectRatio=" + this.aspectRatio + ")";
    }
}
