package in.swiggy.android.tejas.feature.referee.models;

import androidx.camera.camera2.internal.l;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0006¨\u0006\t"}, d2 = {"Lin/swiggy/android/tejas/feature/referee/models/a;", "", "", "referralCode", "Ljava/lang/String;", "getReferralCode", "()Ljava/lang/String;", "campaignId", "getCampaignId", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class a {

    @SerializedName(FirebaseAnalytics.Param.CAMPAIGN_ID)
    @NotNull
    private final String campaignId;

    @SerializedName("referral_code")
    @NotNull
    private final String referralCode;

    public a(String str, String str2) {
        this.referralCode = str;
        this.campaignId = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.e(this.referralCode, aVar.referralCode) && Intrinsics.e(this.campaignId, aVar.campaignId);
    }

    public final int hashCode() {
        return this.campaignId.hashCode() + (this.referralCode.hashCode() * 31);
    }

    public final String toString() {
        return l.q("RefereeRequestData(referralCode=", this.referralCode, ", campaignId=", this.campaignId, ")");
    }
}
