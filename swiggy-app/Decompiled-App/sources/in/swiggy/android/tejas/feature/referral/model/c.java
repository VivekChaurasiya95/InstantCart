package in.swiggy.android.tejas.feature.referral.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.params.SkeinParameters;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00078\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lin/swiggy/android/tejas/feature/referral/model/c;", "", "", "campaignId", "Ljava/lang/String;", "getCampaignId", "()Ljava/lang/String;", "", "phoneNumbers", "Ljava/util/List;", "getPhoneNumbers", "()Ljava/util/List;", "tejas"}, k = 1, mv = {2, 2, 0}, xi = SkeinParameters.PARAM_TYPE_MESSAGE)
public final /* data */ class c {

    @SerializedName(FirebaseAnalytics.Param.CAMPAIGN_ID)
    @NotNull
    private final String campaignId;

    @SerializedName("phone_numbers")
    @NotNull
    private final List<String> phoneNumbers;

    public c(String str, ArrayList arrayList) {
        str.getClass();
        this.campaignId = str;
        this.phoneNumbers = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.e(this.campaignId, cVar.campaignId) && Intrinsics.e(this.phoneNumbers, cVar.phoneNumbers);
    }

    public final int hashCode() {
        return this.phoneNumbers.hashCode() + (this.campaignId.hashCode() * 31);
    }

    public final String toString() {
        return androidx.activity.a.j("ContactSyncPostPhoneNoRequest(campaignId=", this.campaignId, ", phoneNumbers=", this.phoneNumbers, ")");
    }
}
