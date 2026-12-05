package in.swiggy.android.tejas.feature.referral.model;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/referral/model/i;", "", "", "isValid", "Z", "b", "()Z", "Lin/swiggy/android/tejas/feature/referral/model/m;", "referralTab", "Lin/swiggy/android/tejas/feature/referral/model/m;", "a", "()Lin/swiggy/android/tejas/feature/referral/model/m;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final class i {

    @SerializedName("is_valid")
    private final boolean isValid;

    @SerializedName("referral_tab")
    @NotNull
    private final m referralTab;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final m getReferralTab() {
        return this.referralTab;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsValid() {
        return this.isValid;
    }
}
